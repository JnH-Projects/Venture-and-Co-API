package me.jaymar921.venture.api;

import java.util.Set;

/**
 * Another plugin that earns money for companies in some industries, such as a fishing plugin
 * paying a fishing company from its members' sales. Register it with
 * {@link VentureAPI#registerIndustryProvider}.
 */
public interface IndustryProvider {

    /**
     * A short unique name, lower case: letters, digits and {@code -}, at most 23. Revenue is booked
     * as {@code provider:<id>}.
     *
     * @return the id
     */
    String id();

    /**
     * The industries it earns for, matched without case against {@link VentureAPI#getIndustries()}.
     *
     * @return at least one industry
     */
    Set<String> industries();
}
