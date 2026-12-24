package me.jaymar921.venture.api.event;

import org.bukkit.event.HandlerList;

/**
 * A shareholder vote ended. What passed is already carried out.
 */
public final class VoteEndedEvent extends VentureEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String companyId;
    private final String code;
    private final long voteId;
    private final String kind;
    private final String result;
    private final long yes;
    private final long no;

    public VoteEndedEvent(String companyId, String code, long voteId, String kind, String result, long yes, long no) {
        this.companyId = companyId;
        this.code = code;
        this.voteId = voteId;
        this.kind = kind;
        this.result = result;
        this.yes = yes;
        this.no = no;
    }

    /** @return the company's id */
    public String getCompanyId() {
        return companyId;
    }

    /** @return its stock code, or empty when the vote was cancelled because the company was wound up */
    public String getCode() {
        return code;
    }

    /** @return the vote's number */
    public long getVoteId() {
        return voteId;
    }

    /** @return what it decided: {@code dividend}, {@code new-shares} or {@code remove-owner} */
    public String getKind() {
        return kind;
    }

    /** @return how it ended: {@code passed}, {@code failed}, {@code lapsed} (its dividend was settled first) or {@code cancelled} (the company was wound up) */
    public String getResult() {
        return result;
    }

    /** @return votes for */
    public long getYes() {
        return yes;
    }

    /** @return votes against */
    public long getNo() {
        return no;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
