package me.jaymar921.venture.api.event;

import org.bukkit.event.HandlerList;

import java.util.UUID;

/**
 * A company was founded: the fee and capital are paid and it is active.
 */
public final class CompanyFoundedEvent extends VentureEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String companyId;
    private final String code;
    private final String name;
    private final String industry;
    private final UUID owner;
    private final long capital;

    public CompanyFoundedEvent(String companyId, String code, String name, String industry, UUID owner, long capital) {
        this.companyId = companyId;
        this.code = code;
        this.name = name;
        this.industry = industry;
        this.owner = owner;
        this.capital = capital;
    }

    /** @return the company's id */
    public String getCompanyId() {
        return companyId;
    }

    /** @return its stock code */
    public String getCode() {
        return code;
    }

    /** @return its name */
    public String getName() {
        return name;
    }

    /** @return its industry */
    public String getIndustry() {
        return industry;
    }

    /** @return the founder, now its owner */
    public UUID getOwner() {
        return owner;
    }

    /** @return the starting capital paid into its treasury, in minor units */
    public long getCapital() {
        return capital;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
