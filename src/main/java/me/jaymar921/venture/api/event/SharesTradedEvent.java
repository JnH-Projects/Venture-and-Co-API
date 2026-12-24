package me.jaymar921.venture.api.event;

import org.bukkit.event.HandlerList;

import java.util.UUID;

/**
 * Two orders met on the market and shares changed hands. One event per trade.
 */
public final class SharesTradedEvent extends VentureEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String companyId;
    private final String code;
    private final long tradeId;
    private final UUID buyer;
    private final UUID seller;
    private final long shares;
    private final long price;
    private final long buyerFee;
    private final long sellerFee;

    public SharesTradedEvent(String companyId, String code, long tradeId, UUID buyer, UUID seller, long shares, long price, long buyerFee, long sellerFee) {
        this.companyId = companyId;
        this.code = code;
        this.tradeId = tradeId;
        this.buyer = buyer;
        this.seller = seller;
        this.shares = shares;
        this.price = price;
        this.buyerFee = buyerFee;
        this.sellerFee = sellerFee;
    }

    /** @return the company's id */
    public String getCompanyId() {
        return companyId;
    }

    /** @return its stock code */
    public String getCode() {
        return code;
    }

    /** @return the trade's number */
    public long getTradeId() {
        return tradeId;
    }

    /** @return who bought: a player, or a company, whose id this then is */
    public UUID getBuyer() {
        return buyer;
    }

    /** @return who sold: a player, or a company, whose id this then is */
    public UUID getSeller() {
        return seller;
    }

    /** @return how many shares */
    public long getShares() {
        return shares;
    }

    /** @return the price of one share, in minor units */
    public long getPrice() {
        return price;
    }

    /** @return the fee the buyer paid, in minor units */
    public long getBuyerFee() {
        return buyerFee;
    }

    /** @return the fee the seller paid, in minor units */
    public long getSellerFee() {
        return sellerFee;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
