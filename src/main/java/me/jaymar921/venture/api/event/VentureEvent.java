package me.jaymar921.venture.api.event;

import org.bukkit.event.Event;

/**
 * Every Venture &amp; Co. event. Each tells of something that has already happened and is
 * written down, so none can be cancelled.
 *
 * <p>They are fired off the server threads ({@link #isAsynchronous()} is true), shortly after
 * the change. Do not touch the world or a player from a handler: schedule that on the right
 * thread (on Folia, the player's or region's scheduler). Venture's API may be called from the
 * handler.</p>
 */
public abstract class VentureEvent extends Event {

    protected VentureEvent() {
        super(true);
    }
}
