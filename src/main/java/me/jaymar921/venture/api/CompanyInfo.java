package me.jaymar921.venture.api;

import java.time.Instant;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** A company as it was when it was read. */
public final class CompanyInfo {

    private final String id;
    private final String code;
    private final String name;
    private final String industry;
    private final UUID owner;
    private final Instant founded;
    private final Map<UUID, CompanyRole> members;
    private final boolean listed;

    public CompanyInfo(String id, String code, String name, String industry, UUID owner, Instant founded,
                       Map<UUID, CompanyRole> members, boolean listed) {
        this.id = Objects.requireNonNull(id, "id");
        this.code = Objects.requireNonNull(code, "code");
        this.name = Objects.requireNonNull(name, "name");
        this.industry = Objects.requireNonNull(industry, "industry");
        this.owner = Objects.requireNonNull(owner, "owner");
        this.founded = Objects.requireNonNull(founded, "founded");
        this.members = Collections.unmodifiableMap(new LinkedHashMap<>(members));
        this.listed = listed;
    }

    /** @return the id, which never changes */
    public String getId() {
        return id;
    }

    /** @return the stock code, 3 to 5 capital letters */
    public String getCode() {
        return code;
    }

    /** @return the name */
    public String getName() {
        return name;
    }

    /** @return the industry, as the server lists it */
    public String getIndustry() {
        return industry;
    }

    /** @return the owner */
    public UUID getOwner() {
        return owner;
    }

    /** @return when it was founded */
    public Instant getFounded() {
        return founded;
    }

    /** @return the current members and their roles, the owner included; not former members still owed wages */
    public Map<UUID, CompanyRole> getMembers() {
        return members;
    }

    /**
     * @param player a player
     * @return their role, or null when they are not a member
     */
    public CompanyRole getRole(UUID player) {
        return members.get(player);
    }

    /** @return whether its shares trade on the market */
    public boolean isListed() {
        return listed;
    }

    @Override
    public String toString() {
        return "CompanyInfo{" + code + ", " + name + ", " + industry + "}";
    }
}
