package me.jaymar921.venture.api.event;

import org.bukkit.event.HandlerList;

import java.util.UUID;

/**
 * Shareholders were asked to vote on a question. Each share held at this moment is one vote.
 */
public final class VoteOpenedEvent extends VentureEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String companyId;
    private final String code;
    private final long voteId;
    private final String kind;
    private final UUID proposer;
    private final long votes;
    private final long closes;

    public VoteOpenedEvent(String companyId, String code, long voteId, String kind, UUID proposer, long votes, long closes) {
        this.companyId = companyId;
        this.code = code;
        this.voteId = voteId;
        this.kind = kind;
        this.proposer = proposer;
        this.votes = votes;
        this.closes = closes;
    }

    /** @return the company's id */
    public String getCompanyId() {
        return companyId;
    }

    /** @return its stock code */
    public String getCode() {
        return code;
    }

    /** @return the vote's number */
    public long getVoteId() {
        return voteId;
    }

    /** @return what it decides: {@code dividend}, {@code new-shares} or {@code remove-owner} */
    public String getKind() {
        return kind;
    }

    /** @return who put it to the vote */
    public UUID getProposer() {
        return proposer;
    }

    /** @return how many votes there are in all */
    public long getVotes() {
        return votes;
    }

    /** @return when it ends at the latest, in epoch milliseconds */
    public long getCloses() {
        return closes;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
