package org.dataflowanalysis.analysis.uncertainty.enums;

/**
 * Represents the effect of an uncertainty on the accuracy of a coupled analysis.
 * 
 * <p>DIRECT: The uncertainty directly affects analysis accuracy.
 * <p>INDIRECT: The uncertainty has an indirect effect on analysis accuracy.
 * <p>NONE: The uncertainty does not affect analysis accuracy.
 */
public enum ImpactOnAccuracy {
    DIRECT,
    INDIRECT,
    NONE
}
