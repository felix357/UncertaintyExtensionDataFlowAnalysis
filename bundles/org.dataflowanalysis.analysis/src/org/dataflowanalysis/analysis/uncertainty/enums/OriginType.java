package org.dataflowanalysis.analysis.uncertainty.enums;

/**
 * Origin type of an uncertainty in a coupled analysis.
 * 
 * <p>
 * SINGLE_ANALYSIS: Uncertainty from a single analysis component.<p>
 * COUPLING_INDUCED: Uncertainty caused by the interaction of multiple analyses.
 */
public enum OriginType {
	SINGLE_ANALYSIS, COUPLING_INDUCED
}
