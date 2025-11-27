package org.jeno.core;

/**
 * Represents a unit of work that TaskEngine can execute
 */

@FunctionalInterface
public interface Task {
    void execute();
}
