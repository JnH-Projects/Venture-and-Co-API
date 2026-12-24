package me.jaymar921.venture.api.event;

import org.bukkit.event.HandlerList;

/**
 * An IPO, or an offering of new shares that shareholders voted for, began taking subscriptions.
 */
public final class IpoOpenedEvent extends VentureEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String companyId;
    private final String code;
    private final long sharesOffered;
    private final long price;
    private final long minimum;
    private final long closes;
    private final boolean followOn;

    public IpoOpenedEvent(String companyId, String code, long sharesOffered, long price, long minimum, long closes, boolean followOn) {
        this.companyId = companyId;
        this.code = code;
        this.sharesOffered = sharesOffered;
        this.price = price;
        this.minimum = minimum;
        this.closes = closes;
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

    /** @return the shares on offer */
    public long getSharesOffered() {
        return sharesOffered;
    }

    /** @return the price of one share, in minor units */
    public long getPrice() {
        return price;
    }

    /** @return the fewest shares that must sell for it to go ahead */
    public long getMinimum() {
        return minimum;
    }

    /** @return when the window ends, in epoch milliseconds */
    public long getCloses() {
        return closes;
    }

    /** @return true for new shares in a company already listed, false for a first IPO */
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
