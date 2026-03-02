package org.faktorips.tutorial.model.home;

import org.faktorips.runtime.model.annotation.IpsProductCmptType;
import org.faktorips.runtime.model.annotation.IpsAttributes;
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
import org.faktorips.valueset.OrderedValueSet;
import org.faktorips.runtime.IRuntimeRepository;
import org.faktorips.runtime.IValidationContext;
import org.faktorips.runtime.model.annotation.IpsAttribute;
import org.faktorips.runtime.model.type.AttributeKind;
import org.faktorips.runtime.model.type.ValueSetKind;
import org.faktorips.runtime.model.annotation.IpsAttributeSetter;
import org.faktorips.runtime.IllegalRepositoryModificationException;
import java.util.ArrayList;
import org.w3c.dom.Element;
import java.util.Map;
import org.faktorips.runtime.internal.ValueToXmlHelper;
import org.faktorips.runtime.internal.IpsStringUtils;
import org.faktorips.runtime.internal.MultiValueXmlHelper;
import org.faktorips.runtime.IConfigurableModelObject;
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
@IpsAttributes({ "productName", "defaultPaymentMode", "allowedPaymentModes", "allowingRangeLivingSpace",
		"prognoseSumInsuredPerSqm", "allowedRangeSumInsured" })
@IpsDocumented(bundleName = "org.faktorips.tutorial.model.model-label-and-descriptions", defaultLocale = "en")
public class HomeProduct extends ProductComponent {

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
	 * The name of the property allowingRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_ALLOWINGRANGELIVINGSPACE = "allowingRangeLivingSpace";
	/**
	 * Max allowed range for the property allowingRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("allowingRangeLivingSpace")
	public static final IntegerRange MAX_ALLOWED_RANGE_FOR_ALLOWING_RANGE_LIVING_SPACE = IntegerRange
			.valueOf(Integer.valueOf("0"), (Integer) null, (Integer) null, false);
	/**
	 * The default value for allowingRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("allowingRangeLivingSpace")
	public static final Integer DEFAULT_VALUE_FOR_ALLOWING_RANGE_LIVING_SPACE = null;
	/**
	 * The name of the property prognoseSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	public static final String PROPERTY_PROGNOSESUMINSUREDPERSQM = "prognoseSumInsuredPerSqm";
	/**
	 * Max allowed values for property prognoseSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAllowedValues("prognoseSumInsuredPerSqm")
	public static final ValueSet<Money> MAX_ALLOWED_VALUES_FOR_PROGNOSE_SUM_INSURED_PER_SQM = new UnrestrictedValueSet<>(
			false);
	/**
	 * The default value for prognoseSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsDefaultValue("prognoseSumInsuredPerSqm")
	public static final Money DEFAULT_VALUE_FOR_PROGNOSE_SUM_INSURED_PER_SQM = Money.valueOf("0.00 EUR");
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
	 * The product component property AllowingRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private Integer allowingRangeLivingSpace = DEFAULT_VALUE_FOR_ALLOWING_RANGE_LIVING_SPACE;
	/**
	 * The product component property PrognoseSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private Money prognoseSumInsuredPerSqm = DEFAULT_VALUE_FOR_PROGNOSE_SUM_INSURED_PER_SQM;
	/**
	 * The product component property AllowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	private Money allowedRangeSumInsured = DEFAULT_VALUE_FOR_ALLOWED_RANGE_SUM_INSURED;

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
	 * Returns the value of allowingRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttribute(name = "allowingRangeLivingSpace", kind = AttributeKind.CONSTANT, valueSetKind = ValueSetKind.Range)
	@IpsGenerated
	public Integer getAllowingRangeLivingSpace() {
		return allowingRangeLivingSpace;
	}

	/**
	 * Sets the value of attribute allowingRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttributeSetter("allowingRangeLivingSpace")
	@IpsGenerated
	public void setAllowingRangeLivingSpace(Integer newValue) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		setAllowingRangeLivingSpaceInternal(newValue);
	}

	/**
	 * Sets the value of attribute allowingRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected final void setAllowingRangeLivingSpaceInternal(Integer newValue) {
		this.allowingRangeLivingSpace = newValue;
	}

	/**
	 * Returns the value of prognoseSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttribute(name = "prognoseSumInsuredPerSqm", kind = AttributeKind.CONSTANT, valueSetKind = ValueSetKind.AllValues)
	@IpsGenerated
	public Money getPrognoseSumInsuredPerSqm() {
		return prognoseSumInsuredPerSqm;
	}

	/**
	 * Sets the value of attribute prognoseSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsAttributeSetter("prognoseSumInsuredPerSqm")
	@IpsGenerated
	public void setPrognoseSumInsuredPerSqm(Money newValue) {
		if (getRepository() != null && !getRepository().isModifiable()) {
			throw new IllegalRepositoryModificationException();
		}
		setPrognoseSumInsuredPerSqmInternal(newValue);
	}

	/**
	 * Sets the value of attribute prognoseSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected final void setPrognoseSumInsuredPerSqmInternal(Money newValue) {
		this.prognoseSumInsuredPerSqm = newValue;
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
		doInitAllowingRangeLivingSpace(configMap);
		doInitPrognoseSumInsuredPerSqm(configMap);
		doInitAllowedRangeSumInsured(configMap);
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
	private void doInitAllowingRangeLivingSpace(Map<String, Element> configMap) {
		Element configElement = configMap.get(PROPERTY_ALLOWINGRANGELIVINGSPACE);
		if (configElement != null) {
			String value = ValueToXmlHelper.getValueFromElement(configElement, ValueToXmlHelper.XML_TAG_VALUE);
			this.allowingRangeLivingSpace = IpsStringUtils.isEmpty(value) ? null : Integer.valueOf(value);
		}
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	private void doInitPrognoseSumInsuredPerSqm(Map<String, Element> configMap) {
		Element configElement = configMap.get(PROPERTY_PROGNOSESUMINSUREDPERSQM);
		if (configElement != null) {
			String value = ValueToXmlHelper.getValueFromElement(configElement, ValueToXmlHelper.XML_TAG_VALUE);
			this.prognoseSumInsuredPerSqm = Money.valueOf(value);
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
	 * {@inheritDoc}
	 *
	 * @generated
	 */
	@Override
	@IpsGenerated
	public IConfigurableModelObject createPolicyComponent() {
		throw new UnsupportedOperationException(
				"This product component type does not configure a policy component type.");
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

	/**
	 * Returns the default value for paymentMode.
	 *
	 * @generated
	 */
	@IpsDefaultValue("paymentMode")
	@IpsGenerated
	public Integer getValuePaymentMode() {
	    return defaultPaymentMode;
	}

	/**
	 * Returns the set of allowed values for the property paymentMode.
	 *
	 * @generated
	 */
	@IpsAllowedValues("paymentMode")
	@IpsGenerated
	public List<Integer> getAllowedPaymentModes(IValidationContext context) {
		return getAllowedPaymentModes();
	}

}