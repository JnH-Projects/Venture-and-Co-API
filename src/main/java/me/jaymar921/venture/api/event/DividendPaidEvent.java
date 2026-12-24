package me.jaymar921.venture.api.event;

import org.bukkit.event.HandlerList;

/**
 * A company paid a dividend out of its cash. Each holder is owed their part, paid at once or, for currencies that only reach online players, when they next join.
 */
public final class DividendPaidEvent extends VentureEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String companyId;
    private final String code;
    private final int statement;
    private final long amount;
    private final long perShare;
    private final long shares;
    private final int holders;

    public DividendPaidEvent(String companyId, String code, int statement, long amount, long perShare, long shares, int holders) {
        this.companyId = companyId;
        this.code = code;
        this.statement = statement;
        this.amount = amount;
        this.perShare = perShare;
        this.shares = shares;
        this.holders = holders;
    }

    /** @return the company's id */
    public String getCompanyId() {
        return companyId;
    }

    /** @return its stock code */
    public String getCode() {
        return code;
    }

    /** @return the number of the statement whose profit it comes from */
    public int getStatement() {
        return statement;
    }

    /** @return what was paid out in all, in minor units */
    public long getAmount() {
        return amount;
    }

    /** @return what each share got, in minor units */
    public long getPerShare() {
        return perShare;
    }

    /** @return how many shares it was split over */
    public long getShares() {
        return shares;
    }

    /** @return how many shareholders were paid */
    public int getHolders() {
        return holders;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
