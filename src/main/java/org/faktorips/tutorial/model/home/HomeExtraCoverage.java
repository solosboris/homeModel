package org.faktorips.tutorial.model.home;

import org.faktorips.runtime.model.annotation.IpsPolicyCmptType;
import org.faktorips.runtime.model.annotation.IpsAttributes;
import org.faktorips.runtime.model.annotation.IpsAssociations;
import org.faktorips.runtime.model.annotation.IpsDocumented;
import org.faktorips.runtime.internal.AbstractModelObject;
import org.faktorips.runtime.IDeltaSupport;
import org.faktorips.runtime.ICopySupport;
import org.faktorips.runtime.IVisitorSupport;
import org.faktorips.runtime.IDependantObject;
import org.faktorips.runtime.model.annotation.IpsAllowedValues;
import org.faktorips.valueset.MoneyRange;
import org.faktorips.values.Money;
import org.faktorips.valueset.ValueSet;
import org.faktorips.runtime.model.annotation.IpsAttribute;
import org.faktorips.runtime.model.type.AttributeKind;
import org.faktorips.runtime.model.type.ValueSetKind;
import org.faktorips.runtime.model.annotation.IpsAssociation;
import org.faktorips.runtime.model.type.AssociationKind;
import org.faktorips.runtime.model.annotation.IpsInverseAssociation;
import org.faktorips.runtime.model.annotation.IpsAssociationAdder;
import org.w3c.dom.Element;
import org.faktorips.runtime.IModelObjectDelta;
import org.faktorips.runtime.IModelObject;
import org.faktorips.runtime.IDeltaComputationOptions;
import org.faktorips.runtime.internal.ModelObjectDelta;
import java.util.Map;
import java.util.HashMap;
import org.faktorips.runtime.IModelObjectVisitor;
import org.faktorips.runtime.MessageList;
import org.faktorips.runtime.IValidationContext;
import org.faktorips.runtime.IRuntimeRepository;
import org.faktorips.runtime.annotation.IpsGenerated;

/**
 * Implementation for HomeExtraCoverage.
 *
 * @since 1.0
 *
 * @generated
 */
@IpsPolicyCmptType(name = "home.HomeExtraCoverage")
@IpsAttributes({ "sumInsured" })
@IpsAssociations({ "HomeContract" })
@IpsDocumented(bundleName = "org.faktorips.tutorial.model.model-label-and-descriptions", defaultLocale = "en")
public class HomeExtraCoverage extends AbstractModelObject
		implements IDeltaSupport, ICopySupport, IVisitorSupport, IDependantObject {

	/**
	 * The name of the association homeContract.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String ASSOCIATION_HOME_CONTRACT = "homeContract";
	/**
	 * The name of the property sumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_SUMINSURED = "sumInsured";
	/**
	 * Max allowed range for the property sumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("sumInsured")
	public static final MoneyRange MAX_ALLOWED_RANGE_FOR_SUM_INSURED = MoneyRange.valueOf(Money.valueOf("0.00 EUR"),
			Money.NULL, Money.NULL, false);

	/**
	 * Member variable for the parent object: HomeContract.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private HomeContract homeContract;

	/**
	 * Creates a new HomeExtraCoverage.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeExtraCoverage() {
		super();
	}

	/**
	 * Returns the range of allowed values for the property sumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("sumInsured")
	@IpsGenerated
	public ValueSet<Money> getAllowedValuesForSumInsured() {
		return MAX_ALLOWED_RANGE_FOR_SUM_INSURED;
	}

	/**
	 * Returns the sumInsured.
	 *
	 * @since 1.0
	 *
	 * @restrainedmodifiable
	 */
	@IpsAttribute(name = "sumInsured", kind = AttributeKind.DERIVED_ON_THE_FLY, valueSetKind = ValueSetKind.Range)
	@IpsGenerated
	public Money getSumInsured() {
		// begin-user-code
		return Money.valueOf("0.00 EUR");
		// end-user-code
	}

	/**
	 * Returns the referenced HomeContract.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAssociation(name = "HomeContract", pluralName = "", kind = AssociationKind.CompositionToMaster, targetClass = HomeContract.class, min = 1, max = 1)
	@IpsInverseAssociation("HomeExtraCoverage")
	@IpsGenerated
	public HomeContract getHomeContract() {
		return homeContract;
	}

	/**
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAssociationAdder(association = "HomeContract")
	@IpsGenerated
	public void setHomeContractInternal(HomeContract newParent) {
		if (getHomeContract() == newParent) {
			return;
		}
		IModelObject parent = getParentModelObject();
		if (newParent != null && parent != null) {
			throw new IllegalStateException(String.format(
					"HomeExtraCoverage (\"%s\") can't be assigned to parent object of class HomeContract (\"%s\"), because object already belongs to the parent object (\"%s\").",
					toString(), newParent.toString(), parent.toString()));
		}
		this.homeContract = newParent;
	}

	/**
	 * Initializes the object with the configured defaults.
	 *
	 * @restrainedmodifiable
	 */
	@IpsGenerated
	public void initialize() {
		// begin-user-code
		// end-user-code
	}

	/**
	 * {@inheritDoc}
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public IModelObject getParentModelObject() {
		if (homeContract != null) {
			return homeContract;
		}
		return null;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	protected AbstractModelObject createChildFromXml(Element childEl) {
		AbstractModelObject newChild = super.createChildFromXml(childEl);
		if (newChild != null) {
			return newChild;
		}
		return null;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public IModelObjectDelta computeDelta(IModelObject otherObject, IDeltaComputationOptions options) {
		ModelObjectDelta delta = ModelObjectDelta.newDelta(this, otherObject, options);
		if (!HomeExtraCoverage.class.isAssignableFrom(otherObject.getClass())) {
			return delta;
		}
		return delta;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public HomeExtraCoverage newCopy() {
		Map<IModelObject, IModelObject> copyMap = new HashMap<>();
		HomeExtraCoverage newCopy = newCopyInternal(copyMap);
		copyAssociationsInternal(newCopy, copyMap);
		return newCopy;
	}

	/**
	 * Internal copy method with a {@link Map} containing already copied instances.
	 *
	 * @param copyMap the map contains the copied instances
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeExtraCoverage newCopyInternal(Map<IModelObject, IModelObject> copyMap) {
		HomeExtraCoverage newCopy = (HomeExtraCoverage) copyMap.get(this);
		if (newCopy == null) {
			newCopy = new HomeExtraCoverage();
			copyMap.put(this, newCopy);
			copyProperties(newCopy, copyMap);
		}
		return newCopy;
	}

	/**
	 * This method sets all properties in the copy with the values of this object.
	 * If there are copied associated objects they are added to the copyMap in
	 * {@link #newCopyInternal(Map)}.
	 *
	 * @param copy    The copy object
	 * @param copyMap a map containing copied associated objects
	 *
	 * @generated
	 */
	@IpsGenerated
	protected void copyProperties(IModelObject copy, Map<IModelObject, IModelObject> copyMap) {
		// Nothing to do.
	}

	/**
	 * Internal method for setting copied associations. For copied targets, the
	 * associations have to be retargeted to the new copied instances. This method
	 * have to call {@link #copyAssociationsInternal(IModelObject, Map)} in other
	 * instances associated by composite.
	 *
	 * @param abstractCopy the copy of this policy component
	 * @param copyMap      the map contains the copied instances
	 *
	 * @generated
	 */
	@IpsGenerated
	public void copyAssociationsInternal(IModelObject abstractCopy, Map<IModelObject, IModelObject> copyMap) {
		// Nothing to do.
	}

	/**
	 * {@inheritDoc}
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public boolean accept(IModelObjectVisitor visitor) {
		if (!visitor.visit(this)) {
			return false;
		}
		return true;
	}

	/**
	 * Validates the object (but not its children). Returns <code>true</code> if
	 * this object should continue validating, <code>false</code> otherwise.
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public boolean validateSelf(MessageList ml, IValidationContext context) {
		if (!super.validateSelf(ml, context)) {
			return STOP_VALIDATION;
		}
		return CONTINUE_VALIDATION;
	}

	/**
	 * Validates the object's children.
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public void validateDependants(MessageList ml, IValidationContext context) {
		super.validateDependants(ml, context);
	}

	/**
	 * Creates a new instance of HomeExtraCoverageBuilder to edit this policy.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeExtraCoverageBuilder modify() {
		return HomeExtraCoverageBuilder.from(this, null);
	}

	/**
	 * The runtime repository is used to create configured association targets from
	 * existing product components.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeExtraCoverageBuilder modify(IRuntimeRepository runtimeRepository) {
		return HomeExtraCoverageBuilder.from(this, runtimeRepository);
	}

	/**
	 * Creates a new HomeExtraCoverageBuilder with a new instance of policy. Runtime
	 * repository is set to null.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeExtraCoverageBuilder builder() {
		return HomeExtraCoverageBuilder.from(new HomeExtraCoverage(), null);
	}

	/**
	 * Creates a new HomeExtraCoverageBuilder with a new instance of policy. Runtime
	 * repository is set to null. The runtime repository is required as association
	 * targets exists that are configured by a product. The product components of
	 * the targets must be in the given runtime repository.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeExtraCoverageBuilder builder(IRuntimeRepository runtimeRepository) {
		return HomeExtraCoverageBuilder.from(new HomeExtraCoverage(), runtimeRepository);
	}

}
