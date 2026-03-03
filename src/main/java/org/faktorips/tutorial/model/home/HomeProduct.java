package org.faktorips.tutorial.model.home;

import org.faktorips.runtime.model.annotation.IpsProductCmptType;
import org.faktorips.runtime.model.annotation.IpsAttributes;
import org.faktorips.runtime.model.annotation.IpsAssociations;
import org.faktorips.runtime.model.annotation.IpsConfigures;
import org.faktorips.runtime.model.annotation.IpsDocumented;
import org.faktorips.runtime.internal.ProductComponent;
import org.faktorips.runtime.model.annotation.IpsAllowedValues;
import org.faktorips.valueset.ValueSet;
import org.faktorips.valueset.UnrestrictedValueSet;
import org.faktorips.runtime.model.annotation.IpsDefaultValue;
import java.util.List;
import org.faktorips.values.ListUtil;
import org.faktorips.valueset.IntegerRange;
import org.faktorips.values.Money;
import org.faktorips.valueset.MoneyRange;
import org.faktorips.runtime.IProductComponentLink;
import org.faktorips.runtime.IRuntimeRepository;
import org.faktorips.runtime.model.annotation.IpsAttribute;
import org.faktorips.runtime.model.type.AttributeKind;
import org.faktorips.runtime.model.type.ValueSetKind;
import org.faktorips.runtime.model.annotation.IpsAttributeSetter;
import org.faktorips.runtime.IllegalRepositoryModificationException;
import java.util.ArrayList;
import org.faktorips.runtime.model.annotation.IpsDefaultValueSetter;
import org.faktorips.runtime.model.annotation.IpsAllowedValuesSetter;
import org.faktorips.runtime.model.annotation.IpsAssociation;
import org.faktorips.runtime.model.type.AssociationKind;
import org.faktorips.runtime.model.annotation.IpsMatchingAssociation;
import org.faktorips.runtime.model.annotation.IpsAssociationAdder;
import org.faktorips.runtime.internal.ProductComponentLink;
import org.faktorips.runtime.CardinalityRange;
import org.faktorips.runtime.model.annotation.IpsAssociationLinks;
import org.w3c.dom.Element;
import java.util.Map;
import org.faktorips.runtime.internal.ValueToXmlHelper;
import org.faktorips.runtime.internal.IpsStringUtils;
import org.faktorips.runtime.internal.MultiValueXmlHelper;
import org.faktorips.runtime.internal.EnumValues;
import org.faktorips.valueset.OrderedValueSet;
import org.faktorips.runtime.internal.Range;
import org.faktorips.runtime.IProductComponent;
import org.faktorips.runtime.IModifiableRuntimeRepository;
import org.faktorips.runtime.internal.DateTime;
import org.faktorips.runtime.annotation.IpsGenerated;

/**
 * Implementation for HomeProduct.
 *
 * @since 1.0
 *
 * @generated
 */
@IpsProductCmptType(name = "home.HomeProduct")
@IpsAttributes({ "productName", "defaultPaymentMode", "allowedPaymentModes", "allowedRangeLivingSpace",
		"proposedSumInsuredPerSqm", "allowedRangeSumInsured" })
@IpsAssociations({ "HomeBaseCoverageType" })
@IpsConfigures(HomeContract.class)
@IpsDocumented(bundleName = "org.faktorips.tutorial.model.model-label-and-descriptions", defaultLocale = "en")
public class HomeProduct extends ProductComponent {

	/**
	 * The name of the XML tag for the association homeBaseCoverageType.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private static final String XML_TAG_HOME_BASE_COVERAGE_TYPE = "HomeBaseCoverageType";
	/**
	 * The name of the property productName.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_PRODUCTNAME = "productName";
	/**
	 * Max allowed values for property productName.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("productName")
	public static final ValueSet<String> MAX_ALLOWED_VALUES_FOR_PRODUCT_NAME = new UnrestrictedValueSet<>(false);
	/**
	 * The default value for productName.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("productName")
	public static final String DEFAULT_VALUE_FOR_PRODUCT_NAME = null;
	/**
	 * The name of the property defaultPaymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_DEFAULTPAYMENTMODE = "defaultPaymentMode";
	/**
	 * Max allowed values for property defaultPaymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("defaultPaymentMode")
	public static final ValueSet<Integer> MAX_ALLOWED_VALUES_FOR_DEFAULT_PAYMENT_MODE = new UnrestrictedValueSet<>(
			false);
	/**
	 * The default value for defaultPaymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("defaultPaymentMode")
	public static final Integer DEFAULT_VALUE_FOR_DEFAULT_PAYMENT_MODE = null;
	/**
	 * The name of the property allowedPaymentModes.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_ALLOWEDPAYMENTMODES = "allowedPaymentModes";
	/**
	 * Max allowed values for property allowedPaymentModes.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("allowedPaymentModes")
	public static final ValueSet<Integer> MAX_ALLOWED_VALUES_FOR_ALLOWED_PAYMENT_MODES = new UnrestrictedValueSet<>(
			false);
	/**
	 * The default value for allowedPaymentModes.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("allowedPaymentModes")
	public static final List<Integer> DEFAULT_VALUE_FOR_ALLOWED_PAYMENT_MODES = ListUtil.newList(null);
	/**
	 * The name of the property allowedRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_ALLOWEDRANGELIVINGSPACE = "allowedRangeLivingSpace";
	/**
	 * Max allowed range for the property allowedRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("allowedRangeLivingSpace")
	public static final IntegerRange MAX_ALLOWED_RANGE_FOR_ALLOWED_RANGE_LIVING_SPACE = IntegerRange
			.valueOf(Integer.valueOf("0"), (Integer) null, (Integer) null, false);
	/**
	 * The default value for allowedRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("allowedRangeLivingSpace")
	public static final Integer DEFAULT_VALUE_FOR_ALLOWED_RANGE_LIVING_SPACE = null;
	/**
	 * The name of the property proposedSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_PROPOSEDSUMINSUREDPERSQM = "proposedSumInsuredPerSqm";
	/**
	 * Max allowed values for property proposedSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("proposedSumInsuredPerSqm")
	public static final ValueSet<Money> MAX_ALLOWED_VALUES_FOR_PROPOSED_SUM_INSURED_PER_SQM = new UnrestrictedValueSet<>(
			false);
	/**
	 * The default value for proposedSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("proposedSumInsuredPerSqm")
	public static final Money DEFAULT_VALUE_FOR_PROPOSED_SUM_INSURED_PER_SQM = Money.valueOf("0.00 EUR");
	/**
	 * The name of the property allowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_ALLOWEDRANGESUMINSURED = "allowedRangeSumInsured";
	/**
	 * Max allowed range for the property allowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("allowedRangeSumInsured")
	public static final MoneyRange MAX_ALLOWED_RANGE_FOR_ALLOWED_RANGE_SUM_INSURED = MoneyRange
			.valueOf(Money.valueOf("0.00 EUR"), Money.NULL, Money.NULL, false);
	/**
	 * The default value for allowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("allowedRangeSumInsured")
	public static final Money DEFAULT_VALUE_FOR_ALLOWED_RANGE_SUM_INSURED = Money.valueOf("0.00 EUR");
	/**
	 * The product component property ProductName.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private String productName = DEFAULT_VALUE_FOR_PRODUCT_NAME;
	/**
	 * The product component property DefaultPaymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private Integer defaultPaymentMode = DEFAULT_VALUE_FOR_DEFAULT_PAYMENT_MODE;
	/**
	 * The product component property AllowedPaymentModes.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private List<Integer> allowedPaymentModes = DEFAULT_VALUE_FOR_ALLOWED_PAYMENT_MODES;
	/**
	 * The product component property AllowedRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private Integer allowedRangeLivingSpace = DEFAULT_VALUE_FOR_ALLOWED_RANGE_LIVING_SPACE;
	/**
	 * The product component property ProposedSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private Money proposedSumInsuredPerSqm = DEFAULT_VALUE_FOR_PROPOSED_SUM_INSURED_PER_SQM;
	/**
	 * The product component property AllowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private Money allowedRangeSumInsured = DEFAULT_VALUE_FOR_ALLOWED_RANGE_SUM_INSURED;

	/**
	 * The default value for paymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private Integer defaultValuePaymentMode = Integer.valueOf("0");
	/**
	 * Allowed set of values for property paymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private ValueSet<Integer> setOfAllowedValuesPaymentMode = HomeContract.MAX_ALLOWED_VALUES_FOR_PAYMENT_MODE;

	/**
	 * Member variable for the association HomeBaseCoverageType.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private IProductComponentLink<HomeBaseCoverageType> homeBaseCoverageType = null;

	/**
	 * Creates a new HomeProduct.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProduct(IRuntimeRepository repository, String id, String kindId, String versionId) {
		super(repository, id, kindId, versionId);
	}

	/**
	 * {@inheritDoc}
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public boolean isChangingOverTime() {
		return false;
	}

	/**
	 * Returns the value of productName.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttribute(name = "productName", kind = AttributeKind.CONSTANT, valueSetKind = ValueSetKind.AllValues)
	@IpsGenerated
	public String getProductName() {
		return productName;
	}

	/**
	 * Sets the value of attribute productName.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttributeSetter("productName")
	@IpsGenerated
	public void setProductName(String newValue) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		setProductNameInternal(newValue);
	}

	/**
	 * Sets the value of attribute productName.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected final void setProductNameInternal(String newValue) {
		this.productName = newValue;
	}

	/**
	 * Returns the value of defaultPaymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttribute(name = "defaultPaymentMode", kind = AttributeKind.CONSTANT, valueSetKind = ValueSetKind.AllValues)
	@IpsGenerated
	public Integer getDefaultPaymentMode() {
		return defaultPaymentMode;
	}

	/**
	 * Sets the value of attribute defaultPaymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttributeSetter("defaultPaymentMode")
	@IpsGenerated
	public void setDefaultPaymentMode(Integer newValue) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		setDefaultPaymentModeInternal(newValue);
	}

	/**
	 * Sets the value of attribute defaultPaymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected final void setDefaultPaymentModeInternal(Integer newValue) {
		this.defaultPaymentMode = newValue;
	}

	/**
	 * Returns the value of allowedPaymentModes.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttribute(name = "allowedPaymentModes", kind = AttributeKind.CONSTANT, valueSetKind = ValueSetKind.AllValues)
	@IpsGenerated
	public List<Integer> getAllowedPaymentModes() {
		return new ArrayList<>(allowedPaymentModes);
	}

	/**
	 * Sets the value of attribute allowedPaymentModes.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttributeSetter("allowedPaymentModes")
	@IpsGenerated
	public void setAllowedPaymentModes(List<Integer> newValue) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		setAllowedPaymentModesInternal(new ArrayList<>(newValue));
	}

	/**
	 * Sets the value of attribute allowedPaymentModes.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected final void setAllowedPaymentModesInternal(List<Integer> newValue) {
		this.allowedPaymentModes = newValue;
	}

	/**
	 * Returns the value of allowedRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttribute(name = "allowedRangeLivingSpace", kind = AttributeKind.CONSTANT, valueSetKind = ValueSetKind.Range)
	@IpsGenerated
	public Integer getAllowedRangeLivingSpace() {
		return allowedRangeLivingSpace;
	}

	/**
	 * Sets the value of attribute allowedRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttributeSetter("allowedRangeLivingSpace")
	@IpsGenerated
	public void setAllowedRangeLivingSpace(Integer newValue) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		setAllowedRangeLivingSpaceInternal(newValue);
	}

	/**
	 * Sets the value of attribute allowedRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected final void setAllowedRangeLivingSpaceInternal(Integer newValue) {
		this.allowedRangeLivingSpace = newValue;
	}

	/**
	 * Returns the value of proposedSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttribute(name = "proposedSumInsuredPerSqm", kind = AttributeKind.CONSTANT, valueSetKind = ValueSetKind.AllValues)
	@IpsGenerated
	public Money getProposedSumInsuredPerSqm() {
		return proposedSumInsuredPerSqm;
	}

	/**
	 * Sets the value of attribute proposedSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttributeSetter("proposedSumInsuredPerSqm")
	@IpsGenerated
	public void setProposedSumInsuredPerSqm(Money newValue) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		setProposedSumInsuredPerSqmInternal(newValue);
	}

	/**
	 * Sets the value of attribute proposedSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected final void setProposedSumInsuredPerSqmInternal(Money newValue) {
		this.proposedSumInsuredPerSqm = newValue;
	}

	/**
	 * Returns the value of allowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttribute(name = "allowedRangeSumInsured", kind = AttributeKind.CONSTANT, valueSetKind = ValueSetKind.Range)
	@IpsGenerated
	public Money getAllowedRangeSumInsured() {
		return allowedRangeSumInsured;
	}

	/**
	 * Sets the value of attribute allowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttributeSetter("allowedRangeSumInsured")
	@IpsGenerated
	public void setAllowedRangeSumInsured(Money newValue) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		setAllowedRangeSumInsuredInternal(newValue);
	}

	/**
	 * Sets the value of attribute allowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected final void setAllowedRangeSumInsuredInternal(Money newValue) {
		this.allowedRangeSumInsured = newValue;
	}

	/**
	 * Returns the default value for paymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("paymentMode")
	@IpsGenerated
	public Integer getDefaultValuePaymentMode() {
		return defaultValuePaymentMode;
	}

	/**
	 * Sets the default value for paymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValueSetter("paymentMode")
	@IpsGenerated
	public void setDefaultValuePaymentMode(Integer defaultValuePaymentMode) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		this.defaultValuePaymentMode = defaultValuePaymentMode;
	}

	/**
	 * Returns the set of allowed values for the property paymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("paymentMode")
	@IpsGenerated
	public ValueSet<Integer> getAllowedValuesForPaymentMode() {
		return setOfAllowedValuesPaymentMode;
	}

	/**
	 * Sets the set of allowed values for the property paymentMode.
	 *
	 * @throws ClassCastException if the type of value set does not match the
	 *                            property's configuration.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValuesSetter("paymentMode")
	@IpsGenerated
	public void setAllowedValuesForPaymentMode(ValueSet<Integer> setOfAllowedValuesPaymentMode) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		this.setOfAllowedValuesPaymentMode = setOfAllowedValuesPaymentMode;
	}

	/**
	 * Returns the referenced HomeBaseCoverageType or <code>null</code> if there is
	 * no referenced HomeBaseCoverageType.
	 * 
	 * @throws org.faktorips.runtime.ProductCmptNotFoundException if a product
	 *                                                            component is
	 *                                                            referenced but can
	 *                                                            not be found.
	 * @since 1.0
	 * @generated
	 */
	@IpsAssociation(name = "HomeBaseCoverageType", pluralName = "", kind = AssociationKind.Composition, targetClass = HomeBaseCoverageType.class, min = 1, max = 1)
	@IpsMatchingAssociation(source = HomeContract.class, name = "HomeBaseCoverage")
	@IpsGenerated
	public HomeBaseCoverageType getHomeBaseCoverageType() {
		if (homeBaseCoverageType != null && !homeBaseCoverageType.getCardinality().isEmpty()) {
			return homeBaseCoverageType.getTarget();
		}
		return null;
	}

	/**
	 * Sets the new HomeBaseCoverageType.
	 * 
	 * @since 1.0
	 * @generated
	 */
	@IpsAssociationAdder(association = "HomeBaseCoverageType")
	@IpsGenerated
	public void setHomeBaseCoverageType(HomeBaseCoverageType target) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		homeBaseCoverageType = (target == null ? null
				: new ProductComponentLink<>(this, target, "HomeBaseCoverageType"));
	}

	/**
	 * Sets the new HomeBaseCoverageType with the given cardinality.
	 * 
	 * @since 1.0
	 * @generated
	 */
	@IpsAssociationAdder(association = "HomeBaseCoverageType", withCardinality = true)
	@IpsGenerated
	public void setHomeBaseCoverageType(HomeBaseCoverageType target, CardinalityRange cardinality) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		homeBaseCoverageType = (target == null ? null
				: new ProductComponentLink<>(this, target, cardinality, "HomeBaseCoverageType"));
	}

	/**
	 * Returns the <code>ILink</code> to the HomeBaseCoverageType or
	 * <code>null</code>, if no object is referenced.
	 * 
	 * @since 1.0
	 * @generated
	 */
	@IpsAssociationLinks(association = "HomeBaseCoverageType")
	@IpsGenerated
	public IProductComponentLink<HomeBaseCoverageType> getLinkForHomeBaseCoverageType() {
		return homeBaseCoverageType;
	}

	/**
	 * Returns the <code>ILink</code> to the HomeBaseCoverageType at the indicated
	 * index.
	 * 
	 * @since 1.0
	 * @generated
	 */
	@IpsGenerated
	public IProductComponentLink<HomeBaseCoverageType> getLinkForHomeBaseCoverageType(
			HomeBaseCoverageType productComponent) {
		return homeBaseCoverageType != null && homeBaseCoverageType.getTargetId().equals(productComponent.getId())
				? homeBaseCoverageType
				: null;
	}

	/**
	 * Returns the cardinality for the number of allowed instanced for
	 * HomeBaseCoverage.
	 * 
	 * @since 1.0
	 * @generated
	 */
	@IpsGenerated
	public CardinalityRange getCardinalityForHomeBaseCoverage(HomeBaseCoverageType productCmpt) {
		if (productCmpt != null) {
			return homeBaseCoverageType != null && homeBaseCoverageType.getTargetId().equals(productCmpt.getId())
					? homeBaseCoverageType.getCardinality()
					: null;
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
	protected void doInitPropertiesFromXml(Map<String, Element> configMap) {
		super.doInitPropertiesFromXml(configMap);
		doInitProductName(configMap);
		doInitDefaultPaymentMode(configMap);
		doInitAllowedPaymentModes(configMap);
		doInitAllowedRangeLivingSpace(configMap);
		doInitProposedSumInsuredPerSqm(configMap);
		doInitAllowedRangeSumInsured(configMap);
		doInitPaymentMode(configMap);
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitProductName(Map<String, Element> configMap) {
		Element configElement = configMap.get(PROPERTY_PRODUCTNAME);
		if (configElement != null) {
			String value = ValueToXmlHelper.getValueFromElement(configElement, ValueToXmlHelper.XML_TAG_VALUE);
			this.productName = value;
		}
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitDefaultPaymentMode(Map<String, Element> configMap) {
		Element configElement = configMap.get(PROPERTY_DEFAULTPAYMENTMODE);
		if (configElement != null) {
			String value = ValueToXmlHelper.getValueFromElement(configElement, ValueToXmlHelper.XML_TAG_VALUE);
			this.defaultPaymentMode = IpsStringUtils.isEmpty(value) ? null : Integer.valueOf(value);
		}
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitAllowedPaymentModes(Map<String, Element> configMap) {
		Element configElement = configMap.get(PROPERTY_ALLOWEDPAYMENTMODES);
		if (configElement != null) {
			List<Integer> valueList = new ArrayList<>();
			List<String> stringList = MultiValueXmlHelper.getValuesFromXML(configElement);
			for (String stringValue : stringList) {
				Integer convertedValue = IpsStringUtils.isEmpty(stringValue) ? null : Integer.valueOf(stringValue);
				valueList.add(convertedValue);
			}
			this.allowedPaymentModes = valueList;
		}
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitAllowedRangeLivingSpace(Map<String, Element> configMap) {
		Element configElement = configMap.get(PROPERTY_ALLOWEDRANGELIVINGSPACE);
		if (configElement != null) {
			String value = ValueToXmlHelper.getValueFromElement(configElement, ValueToXmlHelper.XML_TAG_VALUE);
			this.allowedRangeLivingSpace = IpsStringUtils.isEmpty(value) ? null : Integer.valueOf(value);
		}
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitProposedSumInsuredPerSqm(Map<String, Element> configMap) {
		Element configElement = configMap.get(PROPERTY_PROPOSEDSUMINSUREDPERSQM);
		if (configElement != null) {
			String value = ValueToXmlHelper.getValueFromElement(configElement, ValueToXmlHelper.XML_TAG_VALUE);
			this.proposedSumInsuredPerSqm = Money.valueOf(value);
		}
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitAllowedRangeSumInsured(Map<String, Element> configMap) {
		Element configElement = configMap.get(PROPERTY_ALLOWEDRANGESUMINSURED);
		if (configElement != null) {
			String value = ValueToXmlHelper.getValueFromElement(configElement, ValueToXmlHelper.XML_TAG_VALUE);
			this.allowedRangeSumInsured = Money.valueOf(value);
		}
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitPaymentMode(Map<String, Element> configMap) {
		Element defaultValueElement = configMap
				.get(ValueToXmlHelper.CONFIGURED_DEFAULT_PREFIX + HomeContract.PROPERTY_PAYMENTMODE);
		if (defaultValueElement != null) {
			String value = ValueToXmlHelper.getValueFromElement(defaultValueElement);
			defaultValuePaymentMode = IpsStringUtils.isEmpty(value) ? null : Integer.valueOf(value);
		}
		Element valueSetElement = configMap
				.get(ValueToXmlHelper.CONFIGURED_VALUE_SET_PREFIX + HomeContract.PROPERTY_PAYMENTMODE);
		if (valueSetElement != null) {
			setOfAllowedValuesPaymentMode = ValueToXmlHelper.getUnrestrictedValueSet(valueSetElement,
					ValueToXmlHelper.XML_TAG_VALUE_SET);
			EnumValues values = ValueToXmlHelper.getEnumValueSetFromElement(valueSetElement,
					ValueToXmlHelper.XML_TAG_VALUE_SET);
			if (values != null) {
				List<Integer> enumValues = new ArrayList<>();
				for (int i = 0; i < values.getNumberOfValues(); i++) {
					enumValues.add(
							IpsStringUtils.isEmpty(values.getValue(i)) ? null : Integer.valueOf(values.getValue(i)));
				}
				setOfAllowedValuesPaymentMode = new OrderedValueSet<>(enumValues, values.containsNull(), null);
			}
			Range range = ValueToXmlHelper.getRangeFromElement(valueSetElement, ValueToXmlHelper.XML_TAG_VALUE_SET);
			if (range != null) {
				if (range.isEmpty()) {
					setOfAllowedValuesPaymentMode = IntegerRange.empty();
				} else {
					setOfAllowedValuesPaymentMode = IntegerRange.valueOf(range.getLower(), range.getUpper(),
							range.getStep(), range.containsNull());
				}
			}
		}
	}

	/**
	 * @generated
	 */
	@Override
	@IpsGenerated
	protected void doInitReferencesFromXml(Map<String, List<Element>> elementsMap) {
		super.doInitReferencesFromXml(elementsMap);
		doInitHomeBaseCoverageType(elementsMap);
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitHomeBaseCoverageType(Map<String, List<Element>> elementsMap) {
		List<Element> associationElements = elementsMap.get(XML_TAG_HOME_BASE_COVERAGE_TYPE);
		if (associationElements != null) {
			for (Element element : associationElements) {
				if (!"0".equals(element.getAttribute("maxCardinality"))) {
					homeBaseCoverageType = new ProductComponentLink<>(this);
					homeBaseCoverageType.initFromXml(element);
				}
			}
		}
	}

	/**
	 * Creates a new HomeContract that is configured.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeContract createHomeContract() {
		HomeContract policy = new HomeContract(this);
		policy.initialize();
		return policy;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public HomeContract createPolicyComponent() {
		return createHomeContract();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @generated
	 */
	@Override
	@IpsGenerated
	public IProductComponentLink<? extends IProductComponent> getLink(String linkName, IProductComponent target) {
		if ("HomeBaseCoverageType".equals(linkName)) {
			return getLinkForHomeBaseCoverageType((HomeBaseCoverageType) target);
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
	public List<IProductComponentLink<? extends IProductComponent>> getLinks() {
		List<IProductComponentLink<? extends IProductComponent>> list = new ArrayList<>();
		if (getLinkForHomeBaseCoverageType() != null) {
			list.add(getLinkForHomeBaseCoverageType());
		}
		return list;
	}

	/**
	 * Creates a new instance of HomeProductBuilder to edit this product.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProductBuilder modify() {
		return HomeProductBuilder.from(this, (IModifiableRuntimeRepository) this.getRepository());
	}

	/**
	 * Generates a new instance of HomeProduct with a given
	 * {@link IModifiableRuntimeRepository}, ID, kindID and versionID. The new
	 * product is set to be valid from 1900/1/1.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeProductBuilder builder(IModifiableRuntimeRepository runtimeRepository, String id, String kindId,
			String versionId) {
		HomeProduct product = new HomeProduct(runtimeRepository, id, kindId, versionId);
		product.setValidFrom(new DateTime(1900, 1, 1));
		runtimeRepository.putProductComponent(product);

		return new HomeProductBuilder(product, runtimeRepository);
	}

	/**
	 * Generates a new instance of HomeProduct with a given
	 * {@link IModifiableRuntimeRepository}, ID, kindID and versionID.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeProductBuilder builder(IModifiableRuntimeRepository runtimeRepository, String id, String kindId,
			String versionId, DateTime validFrom) {
		HomeProduct product = new HomeProduct(runtimeRepository, id, kindId, versionId);
		product.setValidFrom(validFrom);
		runtimeRepository.putProductComponent(product);

		return new HomeProductBuilder(product, runtimeRepository);
	}

	/**
	 * Generates a new instance of HomeProduct with the ID of an existing product
	 * component.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeProductBuilder builder(IModifiableRuntimeRepository runtimeRepository, String prodCmptId) {
		HomeProduct product = (HomeProduct) runtimeRepository.getProductComponent(prodCmptId);

		if (product == null) {
			throw new RuntimeException("No product component found with given ID!");
		} else {
			return HomeProductBuilder.from(product, runtimeRepository);
		}
	}
}
