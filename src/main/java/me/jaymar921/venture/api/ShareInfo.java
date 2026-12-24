package me.jaymar921.venture.api;

import java.util.Objects;
import java.util.OptionalLong;

/** A company's shares as they were when read. Amounts are minor units. */
public final class ShareInfo {

    private final String companyId;
    private final boolean listed;
    private final long shares;
    private final long ipoPrice;
    private final long lastPrice;
    private final boolean traded;
    private final Long bookValue;
    private final boolean ipoOpen;

    public ShareInfo(String companyId, boolean listed, long shares, long ipoPrice, long lastPrice, boolean traded,
                     Long bookValue, boolean ipoOpen) {
        this.companyId = Objects.requireNonNull(companyId, "companyId");
        this.listed = listed;
        this.shares = shares;
        this.ipoPrice = ipoPrice;
        this.lastPrice = lastPrice;
        this.traded = traded;
        this.bookValue = bookValue;
        this.ipoOpen = ipoOpen;
    }

    /** @return the company */
    public String getCompanyId() {
        return companyId;
    }

    /** @return whether the shares trade on the market */
    public boolean isListed() {
        return listed;
    }

    /** @return how many shares exist; 0 before the company lists */
    public long getShares() {
        return shares;
    }

    /** @return the price at its IPO; 0 before it lists */
    public long getIpoPrice() {
        return ipoPrice;
    }

    /** @return the last trade's price, or the IPO price before the first trade; 0 before it lists */
    public long getLastPrice() {
        return lastPrice;
    }

    /** @return whether a trade has happened yet */
    public boolean hasTraded() {
        return traded;
    }

    /** @return equity in the newest statement over the shares, rounded down; empty before the first statement or listing */
    public OptionalLong getBookValuePerShare() {
        return bookValue == null ? OptionalLong.empty() : OptionalLong.of(bookValue);
    }

    /** @return {@link #getLastPrice()} times {@link #getShares()} */
    public long getMarketValue() {
        return lastPrice * shares;
    }

    /** @return whether an IPO, or an offering of new shares, takes subscriptions now */
    public boolean isIpoOpen() {
        return ipoOpen;
    }

    @Override
    public String toString() {
        return "ShareInfo{" + companyId + ", shares=" + shares + ", last=" + lastPrice + "}";
    }
}
