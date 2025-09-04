package org.dataflowanalysis.analysis.uncertainty.enums;

/**
 * Enumeration representing the potential severity of impact that an uncertainty
 * can have on the accuracy of a result-exchange, model-based coupled analysis.
 *
 * <p>
 * - {@code NONE}: The uncertainty has no impact on analysis accuracy.
 * <p>
 * - {@code LOW}: The uncertainty may cause a limited reduction in accuracy.
 * <p>
 * - {@code HIGH}: The uncertainty may cause a significant or total loss of accuracy.
 */
public enum SeverityOfImpact {
    NONE,
    LOW,
    HIGH
}
