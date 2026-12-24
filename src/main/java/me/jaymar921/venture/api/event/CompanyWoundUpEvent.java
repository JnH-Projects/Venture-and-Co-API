package me.jaymar921.venture.api.event;

import org.bukkit.event.HandlerList;

import java.util.UUID;

/**
 * A company was wound up: its cash went to wages owed, then debts, then shareholders, and it no longer exists.
 */
public final class CompanyWoundUpEvent extends VentureEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String companyId;
    private final String code;
    private final String name;
    private final UUID owner;
    private final String reason;
    private final long cash;
    private final long wages;
    private final long debts;
    private final long shareholders;

    public CompanyWoundUpEvent(String companyId, String code, String name, UUID owner, String reason, long cash, long wages, long debts, long shareholders) {
        this.companyId = companyId;
        this.code = code;
        this.name = name;
        this.owner = owner;
        this.reason = reason;
        this.cash = cash;
        this.wages = wages;
        this.debts = debts;
        this.shareholders = shareholders;
    }

    /** @return the company's id, never used again */
    public String getCompanyId() {
        return companyId;
    }

    /** @return its stock code, free again */
    public String getCode() {
        return code;
    }

    /** @return its name */
    public String getName() {
        return name;
    }

    /** @return its owner when it was wound up */
    public UUID getOwner() {
        return owner;
    }

    /** @return why: {@code owner} (declared bankrupt), {@code admin}, {@code unpaid-wages} or {@code unpaid-debts} (its lenders) */
    public String getReason() {
        return reason;
    }

    /** @return what its treasury held and was split, in minor units */
    public long getCash() {
        return cash;
    }

    /** @return paid to members owed wages */
    public long getWages() {
        return wages;
    }

    /** @return paid to creditors */
    public long getDebts() {
        return debts;
    }

    /** @return paid to shareholders */
    public long getShareholders() {
        return shareholders;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
