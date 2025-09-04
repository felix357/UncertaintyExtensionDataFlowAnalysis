package org.dataflowanalysis.analysis.uncertainty;

import java.util.EnumMap;
import java.util.List;

import org.dataflowanalysis.analysis.uncertainty.enums.ImpactOnAccuracy;
import org.dataflowanalysis.analysis.uncertainty.enums.Location;
import org.dataflowanalysis.analysis.uncertainty.enums.Manageability;
import org.dataflowanalysis.analysis.uncertainty.enums.OriginType;
import org.dataflowanalysis.analysis.uncertainty.enums.ReducibilityByADD;
import org.dataflowanalysis.analysis.uncertainty.enums.ResolutionTime;
import org.dataflowanalysis.analysis.uncertainty.enums.SeverityOfImpact;
import org.dataflowanalysis.analysis.uncertainty.enums.UncertaintySource;

/**
 * Represents a classification label for uncertainty in result-exchange
 * model-based coupled analyses. Each label captures a dimension of uncertainty,
 * including source, origin, location, resolution time, manageability,
 * reducibility, impact, severity, and relations to other uncertainties.
 * 
 * <p>
 * This class is designed to support systematic propagation and tracking of
 * uncertainty across coupled analyses.
 */
public class UncertaintyLabel {
	private final UncertaintySource source;
	private OriginType originType;
	private Location location;
	private ResolutionTime resolutionTime;
	private Manageability manageability;
	private ReducibilityByADD reducibilityByADD;
	private ImpactOnAccuracy impactOnAccuracy;
	private SeverityOfImpact severityOfImpact;

	// Dependency to other uncertainties: e.g. "Depends on" or "Influences"
	private final EnumMap<UncertaintySource, List<String>> relations;

	public UncertaintyLabel(UncertaintySource source) {
		this.source = source;
		this.relations = new EnumMap<>(UncertaintySource.class);
	}

	public UncertaintySource getSource() {
		return source;
	}

	public OriginType getOriginType() {
		return originType;
	}

	public void setOriginType(OriginType originType) {
		this.originType = originType;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	public ResolutionTime getResolutionTime() {
		return resolutionTime;
	}

	public void setResolutionTime(ResolutionTime resolutionTime) {
		this.resolutionTime = resolutionTime;
	}

	public Manageability getManageability() {
		return manageability;
	}

	public void setManageability(Manageability manageability) {
		this.manageability = manageability;
	}

	public ReducibilityByADD getReducibilityByADD() {
		return reducibilityByADD;
	}

	public void setReducibilityByADD(ReducibilityByADD reducibilityByADD) {
		this.reducibilityByADD = reducibilityByADD;
	}

	public ImpactOnAccuracy getImpactOnAccuracy() {
		return impactOnAccuracy;
	}

	public void setImpactOnAccuracy(ImpactOnAccuracy impactOnAccuracy) {
		this.impactOnAccuracy = impactOnAccuracy;
	}

	public SeverityOfImpact getSeverityOfImpact() {
		return severityOfImpact;
	}

	public void setSeverityOfImpact(SeverityOfImpact severityOfImpact) {
		this.severityOfImpact = severityOfImpact;
	}

	public EnumMap<UncertaintySource, List<String>> getRelations() {
		return relations;
	}

	@Override
	public String toString() {
		return "UncertaintyLabel{" + "source=" + source + ", originType=" + originType + ", location=" + location
				+ ", resolutionTime=" + resolutionTime + ", manageability=" + manageability + ", reducibility="
				+ reducibilityByADD + ", impactOnAccuracy=" + impactOnAccuracy + ", severityOfImpact="
				+ severityOfImpact + ", relations=" + relations.size() + '}';
	}

}
