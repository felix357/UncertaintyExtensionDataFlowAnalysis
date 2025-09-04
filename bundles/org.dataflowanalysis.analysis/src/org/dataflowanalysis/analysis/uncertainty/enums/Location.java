package org.dataflowanalysis.analysis.uncertainty.enums;

/**
 * Specifies where an uncertainty manifests within a coupled analysis workflow.
 * 
 * <p>EXTERNAL_INPUT: Uncertainty originates from inputs entering the first analysis component.
 * <p>INTERNAL_ANALYSIS: Uncertainty arises during the internal processing of an analysis component.
 * <p>COUPLING_OUTPUT: Uncertainty occurs in the outputs passed downstream to other analysis components.
 */
public enum Location {
    EXTERNAL_INPUT,
    INTERNAL_ANALYSIS,
    COUPLING_OUTPUT
}
