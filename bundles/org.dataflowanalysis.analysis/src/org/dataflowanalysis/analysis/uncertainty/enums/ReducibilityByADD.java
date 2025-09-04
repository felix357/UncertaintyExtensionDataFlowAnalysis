package org.dataflowanalysis.analysis.uncertainty.enums;

/**
 * Enumeration indicating whether a particular uncertainty in a 
 * coupled, model-based analysis can be mitigated or reduced 
 * through an Architectural Design Decision (ADD).
 *
 * <p>
 * - {@code YES}: The uncertainty can be reduced or resolved via a design decision 
 *   that constrains the system architecture or analysis workflow.<p>
 * - {@code NO}: The uncertainty cannot be reduced through architectural design decisions.
 */

public enum ReducibilityByADD {
    YES,
    NO
}
