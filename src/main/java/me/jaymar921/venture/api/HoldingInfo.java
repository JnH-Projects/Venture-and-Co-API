package me.jaymar921.venture.api;

import java.util.Objects;
import java.util.UUID;

/** How many shares a player holds in a company. */
public final class HoldingInfo {

    private final String companyId;
    private final UUID player;
    private final long shares;
    private final long forSale;

    public HoldingInfo(String companyId, UUID player, long shares, long forSale) {
        this.companyId = Objects.requireNonNull(companyId, "companyId");
        this.player = Objects.requireNonNull(player, "player");
        this.shares = shares;
        this.forSale = forSale;
    }

    /** @return the company */
    public String getCompanyId() {
        return companyId;
    }

    /** @return the holder */
    public UUID getPlayer() {
        return player;
    }

    /** @return the shares held, those in open sell orders or promised to a takeover offer included */
    public long getShares() {
        return shares;
    }

    /** @return the shares in open sell orders or promised to a takeover offer */
    public long getForSale() {
        return forSale;
    }

    @Override
    public String toString() {
        return "HoldingInfo{" + companyId + " " + player + " shares=" + shares + "}";
    }
}
