package me.jaymar921.venture.api;

/** How a money call went. Only {@link #DONE} and {@link #ALREADY_DONE} mean the money is where it should be. */
public enum MoneyResult {
    /** The money moved and is booked. */
    DONE,
    /** The key was used by a movement that already happened. Nothing moved this time. */
    ALREADY_DONE,
    /** Venture is still loading. Nothing moved. */
    NOT_READY,
    /** No active company by that id. */
    UNKNOWN_COMPANY,
    /** No provider by that id. */
    UNKNOWN_PROVIDER,
    /** The provider does not work with the company's industry. */
    WRONG_INDUSTRY,
    /** Not a positive amount. */
    BAD_AMOUNT,
    /** The category or reason is empty, too long or has letters that are not allowed. */
    BAD_REASON,
    /** The owner paying their own company, or being paid by it: that is owner money, not revenue or an expense. */
    OWN_COMPANY,
    /** The player's wallet cannot cover it. */
    NOT_ENOUGH_WALLET,
    /** The treasury cannot cover it. */
    NOT_ENOUGH_FUNDS,
    /** The player has no account in the currency. */
    NO_ACCOUNT,
    /** The currency can only reach online players, and the player is offline. */
    OFFLINE,
    /** The same key is still being handled. Nothing moved this time; ask again later. */
    BUSY,
    /** Something went wrong. Nothing is known to have moved; the server log says more. */
    ERROR;

    /**
     * Whether the money is where it should be.
     *
     * @return true for {@link #DONE} and {@link #ALREADY_DONE}
     */
    public boolean isSuccess() {
        return this == DONE || this == ALREADY_DONE;
    }
}
