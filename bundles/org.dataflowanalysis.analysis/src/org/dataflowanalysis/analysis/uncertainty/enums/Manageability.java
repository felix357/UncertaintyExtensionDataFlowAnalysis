package org.dataflowanalysis.analysis.uncertainty.enums;

/**
 * Represents the degree to which an uncertainty can be controlled or mitigated
 * during a coupled analysis.
 * 
 * <p>FULLY_REDUCIBLE: The uncertainty can be completely addressed with appropriate measures.
 * <p>PARTIALLY_REDUCIBLE: The uncertainty can be partially reduced, lowering its potential impact.
 * <p>IRREDUCIBLE: The uncertainty cannot be reduced further at this stage.
 */
public enum Manageability {
    FULLY_REDUCIBLE,
    PARTIALLY_REDUCIBLE,
    IRREDUCIBLE
}
