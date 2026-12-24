package me.jaymar921.venture.api;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * What other plugins can read from Venture &amp; Co., and the ways they can feed it: companies and
 * their shares, revenue and expenses with a reason, and industry providers.
 *
 * <p>Venture registers it as a Bukkit service while it enables. Declare
 * {@code softdepend: [VentureAndCo]} in your plugin.yml and fetch it in {@code onEnable}:</p>
 *
 * <pre>{@code
 * RegisteredServiceProvider<VentureAPI> found = getServer().getServicesManager().getRegistration(VentureAPI.class);
 * VentureAPI venture = found == null ? null : found.getProvider();   // null: not installed
 * }</pre>
 *
 * <p><b>Ready.</b> Venture reads its ledger, companies and market off the server threads after it
 * enables, so for a moment after start {@link #isReady()} is false: reads return nothing and money
 * calls answer {@link MoneyResult#NOT_READY}. Try again later, or wait for the first event.</p>
 *
 * <p><b>Money.</b> Amounts are whole minor units of the server's one currency: cents when
 * {@link #getCurrencyScale()} is 2, whole units when it is 0 (XP levels are always 0). Venture
 * never makes money: revenue is money a player actually pays into a company, and an expense is
 * money a company actually pays out to a player. Both move the money and book it in one step.</p>
 *
 * <p><b>Threads.</b> Every method may be called from any thread, async tasks included, and on
 * Folia from any region. Reads come from memory and never wait on the database. Money calls return
 * at once with a future that completes off the server threads: never wait on it from a server
 * thread.</p>
 *
 * <p><b>Returns.</b> Lists are never null and cannot be changed; they are copies. A lookup returns
 * null when there is nothing by that id.</p>
 *
 * <p><b>Compatibility.</b> Methods are only ever added. {@link #getApiVersion()} rises when one is,
 * so check it before calling a method newer than the version you compiled against.</p>
 */
public interface VentureAPI {

    /**
     * The version of this contract. 1 for the first release. It rises when methods, events or
     * values are added, and never falls.
     *
     * @return the API version
     */
    int getApiVersion();

    /**
     * The running Venture &amp; Co. version, as its plugin.yml gives it.
     *
     * @return the version
     */
    String getPluginVersion();

    /**
     * Whether the ledger, companies and market are loaded. Until then reads are empty and money
     * calls answer {@link MoneyResult#NOT_READY}.
     *
     * @return true once everything is loaded
     */
    boolean isReady();

    /* ------------------------------------------------------------------ currency */

    /**
     * The currency in use, such as {@code vault}, {@code kumandra} or {@code xp}.
     *
     * @return its provider id, lower case
     */
    String getCurrency();

    /**
     * How many decimals the currency has: an amount of 150 is 1.50 at scale 2.
     *
     * @return the number of decimals, 0 or more
     */
    int getCurrencyScale();

    /**
     * Writes an amount the way Venture shows it to players.
     *
     * @param amount in minor units
     * @return the amount with the currency's symbol or name
     */
    String format(long amount);

    /* ------------------------------------------------------------------ companies */

    /**
     * Every active company.
     *
     * @return the companies, by stock code
     */
    List<CompanyInfo> getCompanies();

    /**
     * A company by its id.
     *
     * @param companyId the id from {@link CompanyInfo#getId()}
     * @return the company, or null
     */
    CompanyInfo getCompany(String companyId);

    /**
     * A company by its stock code, without case.
     *
     * @param code 3 to 5 letters
     * @return the company, or null
     */
    CompanyInfo getCompanyByCode(String code);

    /**
     * The companies a player owns or works for, owned first.
     *
     * @param player the player
     * @return their companies
     */
    List<CompanyInfo> getCompaniesOf(UUID player);

    /**
     * The industries a company can be founded in, as the server lists them.
     *
     * @return the industries
     */
    List<String> getIndustries();

    /* ------------------------------------------------------------------ shares */

    /**
     * A company's shares: how many, the last price and the book value per share.
     *
     * @param companyId the company
     * @return its shares, or null when there is no such company
     */
    ShareInfo getShares(String companyId);

    /**
     * Everyone who holds shares in a company, the most shares first. An unlisted company has no
     * shareholders here.
     *
     * @param companyId the company
     * @return the holdings
     */
    List<HoldingInfo> getShareholders(String companyId);

    /**
     * Every company a player holds shares in.
     *
     * @param player the player
     * @return the holdings
     */
    List<HoldingInfo> getHoldings(UUID player);

    /* ------------------------------------------------------------------ money */

    /**
     * Records revenue for a company: the payer's wallet pays the company's treasury, and the
     * amount is booked as revenue under {@code api:<category>} in its statements.
     *
     * @param companyId the company that earns it
     * @param payer     the player who pays; not the owner, as that is the owner's own money
     * @param amount    in minor units, more than 0
     * @param category  a short name your statement lines are grouped by: lower case letters, digits and {@code -}, at most 23
     * @param reason    what it was for, shown in the ledger; 1 to 64 letters
     * @param key       makes it happen once: the same key never moves revenue twice; at most 100 letters. Keys are
     *                  shared by every plugin, so start yours with your plugin's name. Null to always move it
     * @return how it went
     */
    CompletableFuture<MoneyResult> recordRevenue(String companyId, UUID payer, long amount, String category,
                                                 String reason, String key);

    /**
     * Records an expense for a company: the company's treasury pays the payee's wallet, and the
     * amount is booked as an expense under {@code api:<category>} in its statements. Refused when
     * the treasury cannot cover it. The owner cannot be the payee, as that is a withdrawal.
     *
     * @param companyId the company that pays
     * @param payee     the player who is paid
     * @param amount    in minor units, more than 0
     * @param category  as for {@link #recordRevenue}
     * @param reason    what it was for; 1 to 64 letters
     * @param key       makes it happen once, or null
     * @return how it went
     */
    CompletableFuture<MoneyResult> recordExpense(String companyId, UUID payee, long amount, String category,
                                                 String reason, String key);

    /* ------------------------------------------------------------------ industry providers */

    /**
     * Adds an industry provider, which can then earn for companies in its industries with
     * {@link #earn}. Register again after Venture restarts; providers are not saved.
     *
     * @param provider the provider
     * @return false when its id is not valid, is taken, or it names no industry
     */
    boolean registerIndustryProvider(IndustryProvider provider);

    /**
     * Removes an industry provider. Call it when your plugin disables.
     *
     * @param providerId its id
     */
    void unregisterIndustryProvider(String providerId);

    /**
     * Earns for a company through a provider: the payer's wallet pays the treasury, booked as
     * revenue under {@code provider:<id>}. Refused when the company is not in one of the
     * provider's industries.
     *
     * @param providerId the provider's id
     * @param companyId  the company that earns
     * @param payer      the player who pays; not the owner
     * @param amount     in minor units, more than 0
     * @param reason     what it was for; 1 to 64 letters
     * @param key        makes it happen once, or null
     * @return how it went
     */
    CompletableFuture<MoneyResult> earn(String providerId, String companyId, UUID payer, long amount, String reason,
                                        String key);
}
