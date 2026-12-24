package me.jaymar921.venture.api.event;

import org.bukkit.event.HandlerList;

/**
 * An IPO, or an offering of new shares, ended. When it failed every subscriber is owed their money back.
 */
public final class IpoEndedEvent extends VentureEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String companyId;
    private final String code;
    private final boolean succeeded;
    private final long sharesSold;
    private final long raised;
    private final long totalShares;
    private final boolean followOn;

    public IpoEndedEvent(String companyId, String code, boolean succeeded, long sharesSold, long raised, long totalShares, boolean followOn) {
        this.companyId = companyId;
        this.code = code;
        this.succeeded = succeeded;
        this.sharesSold = sharesSold;
        this.raised = raised;
        this.totalShares = totalShares;
        this.followOn = followOn;
    }

    /** @return the company's id */
    public String getCompanyId() {
        return companyId;
    }

    /** @return its stock code */
    public String getCode() {
        return code;
    }

    /** @return whether it went ahead; false when it did not sell its minimum */
    public boolean isSucceeded() {
        return succeeded;
    }

    /** @return the shares sold; on a failure, those that were subscribed */
    public long getSharesSold() {
        return sharesSold;
    }

    /** @return the money paid into the treasury, in minor units; 0 on a failure */
    public long getRaised() {
        return raised;
    }

    /** @return the company's shares after it; 0 when a first IPO failed */
    public long getTotalShares() {
        return totalShares;
    }

    /** @return true for new shares in a company already listed */
    public boolean isFollowOn() {
        return followOn;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
