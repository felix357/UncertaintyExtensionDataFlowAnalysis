package org.dataflowanalysis.analysis.uncertainty.enums;

/**
 * Enumeration representing the expected stage in a coupled, model-based
 * analysis process when a particular uncertainty can be resolved.
 *
 * <p>
 * - {@code REQUIREMENTS_TIME}: The uncertainty can be resolved as soon as the system requirements are defined.<p>
 * - {@code DESIGN_TIME}: The uncertainty can be resolved once the coupled analysis is designed.<p>
 * - {@code REALIZATION_TIME}: The uncertainty can be resolved once the analysis is implemented.<p>
 * - {@code RUNTIME}: The uncertainty is expected to be resolved during execution.<p>
 * - {@code UNRESOLVABLE}: The uncertainty cannot be resolved at any stage of the analysis.
 */

public enum ResolutionTime {
    REQUIREMENTS_TIME,
    DESIGN_TIME,
    REALIZATION_TIME,
    RUNTIME,
    UNRESOLVABLE
}
