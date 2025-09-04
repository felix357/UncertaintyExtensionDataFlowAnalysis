package org.dataflowanalysis.analysis.uncertainty.enums;

/**
 * Enumeration of the primary sources of uncertainty in result-exchange
 * model-based coupled analyses.
 *
 * <p>
 * Each value represents a distinct source of uncertainty that can arise during
 * a coupled analysis workflow.
 */
public enum UncertaintySource {
	INPUT_DATA_INDUCED, SCENARIO_ASSUMPTION_INDUCED, METHODOLOGY_INDUCED, MODELING_INDUCED, OUTPUT_DATA_INDUCED,
	ORCHESTRATION_DECISION_INDUCED
}
