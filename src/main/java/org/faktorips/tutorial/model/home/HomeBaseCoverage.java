package org.faktorips.tutorial.model.home;

import org.faktorips.runtime.model.annotation.IpsPolicyCmptType;
import org.faktorips.runtime.model.annotation.IpsAssociations;
import org.faktorips.runtime.model.annotation.IpsDocumented;
import org.faktorips.runtime.internal.AbstractModelObject;
import org.faktorips.runtime.IDeltaSupport;
import org.faktorips.runtime.ICopySupport;
import org.faktorips.runtime.IVisitorSupport;
import org.faktorips.runtime.IDependantObject;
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
 * Implementation for HomeBaseCoverage.
 *
 * @since 1.0
 *
 * @generated
 */
@IpsPolicyCmptType(name = "home.HomeBaseCoverage")
@IpsAssociations({ "HomeContract" })
@IpsDocumented(bundleName = "org.faktorips.tutorial.model.model-label-and-descriptions", defaultLocale = "en")
public class HomeBaseCoverage extends AbstractModelObject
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
	 * Member variable for the parent object: HomeContract.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private HomeContract homeContract;

	/**
	 * Creates a new HomeBaseCoverage.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeBaseCoverage() {
		super();
	}

	/**
	 * Returns the referenced HomeContract.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAssociation(name = "HomeContract", pluralName = "", kind = AssociationKind.CompositionToMaster, targetClass = HomeContract.class, min = 0, max = 1)
	@IpsInverseAssociation("HomeBaseCoverage")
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
					"HomeBaseCoverage (\"%s\") can't be assigned to parent object of class HomeContract (\"%s\"), because object already belongs to the parent object (\"%s\").",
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
		if (!HomeBaseCoverage.class.isAssignableFrom(otherObject.getClass())) {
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
	public HomeBaseCoverage newCopy() {
		Map<IModelObject, IModelObject> copyMap = new HashMap<>();
		HomeBaseCoverage newCopy = newCopyInternal(copyMap);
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
	public HomeBaseCoverage newCopyInternal(Map<IModelObject, IModelObject> copyMap) {
		HomeBaseCoverage newCopy = (HomeBaseCoverage) copyMap.get(this);
		if (newCopy == null) {
			newCopy = new HomeBaseCoverage();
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
	 * Creates a new instance of HomeBaseCoverageBuilder to edit this policy.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeBaseCoverageBuilder modify() {
		return HomeBaseCoverageBuilder.from(this, null);
	}

	/**
	 * The runtime repository is used to create configured association targets from
	 * existing product components.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeBaseCoverageBuilder modify(IRuntimeRepository runtimeRepository) {
		return HomeBaseCoverageBuilder.from(this, runtimeRepository);
	}

	/**
	 * Creates a new HomeBaseCoverageBuilder with a new instance of policy. Runtime
	 * repository is set to null.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeBaseCoverageBuilder builder() {
		return HomeBaseCoverageBuilder.from(new HomeBaseCoverage(), null);
	}

	/**
	 * Creates a new HomeBaseCoverageBuilder with a new instance of policy. Runtime
	 * repository is set to null. The runtime repository is required as association
	 * targets exists that are configured by a product. The product components of
	 * the targets must be in the given runtime repository.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeBaseCoverageBuilder builder(IRuntimeRepository runtimeRepository) {
		return HomeBaseCoverageBuilder.from(new HomeBaseCoverage(), runtimeRepository);
	}

}
