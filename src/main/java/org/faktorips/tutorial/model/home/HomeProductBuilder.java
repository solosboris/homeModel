package org.faktorips.tutorial.model.home;

import org.faktorips.runtime.IModifiableRuntimeRepository;
import java.util.List;
import org.faktorips.values.Money;
import org.faktorips.runtime.annotation.IpsGenerated;

/**
 * Implementation of HomeProductBuilder. A HomeProductBuilder provides all
 * functionalities that are needed to edit a HomeProduct. Note that this is only
 * for testing purpose. All instances of product have to be created in a new
 * {@link IModifiableRuntimeRepository} as Product Component in the runtime
 * repository can not be edited.
 *
 * @since 1.0
 *
 * @generated
 */
public class HomeProductBuilder {
	/**
	 * @generated
	 */
	private final IModifiableRuntimeRepository runtimeRepository;

	/**
	 * @generated
	 */
	private final HomeProduct homeProduct;

	/**
	 * Generates a new instance of HomeProductBuilder with a given product. The
	 * product must exist in the given {@link IModifiableRuntimeRepository} that is
	 * not allowed to be null.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected HomeProductBuilder(HomeProduct product, IModifiableRuntimeRepository runtimeRepository) {
		if (product == null || runtimeRepository == null) {
			throw new RuntimeException("Product and repository can not be null!");
		} else {
			runtimeRepository.getExistingProductComponent(product.getId());

			this.runtimeRepository = runtimeRepository;
			this.homeProduct = product;
		}
	}

	/**
	 * Sets the value of attribute productName.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProductBuilder productName(String productName) {
		homeProduct.setProductName(productName);
		return this;
	}

	/**
	 * Sets the value of attribute defaultPaymentMode.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProductBuilder defaultPaymentMode(Integer defaultPaymentMode) {
		homeProduct.setDefaultPaymentMode(defaultPaymentMode);
		return this;
	}

	/**
	 * Sets the value of attribute allowedPaymentModes.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProductBuilder allowedPaymentModes(List<Integer> allowedPaymentModes) {
		homeProduct.setAllowedPaymentModes(allowedPaymentModes);
		return this;
	}

	/**
	 * Sets the value of attribute allowingRangeLivingSpace.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProductBuilder allowingRangeLivingSpace(Integer allowingRangeLivingSpace) {
		homeProduct.setAllowingRangeLivingSpace(allowingRangeLivingSpace);
		return this;
	}

	/**
	 * Sets the value of attribute prognoseSumInsuredPerSqm.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProductBuilder prognoseSumInsuredPerSqm(Money prognoseSumInsuredPerSqm) {
		homeProduct.setPrognoseSumInsuredPerSqm(prognoseSumInsuredPerSqm);
		return this;
	}

	/**
	 * Sets the value of attribute allowedRangeSumInsured.
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProductBuilder allowedRangeSumInsured(Money allowedRangeSumInsured) {
		homeProduct.setAllowedRangeSumInsured(allowedRangeSumInsured);
		return this;
	}

	/**
	 * @return {@link IModifiableRuntimeRepository} that is saved.
	 *
	 * @generated
	 */
	@IpsGenerated
	public IModifiableRuntimeRepository getRepository() {
		return this.runtimeRepository;
	}

	/**
	 * @return instance of HomeProduct that is built.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeProduct getResult() {
		return homeProduct;
	}

	/**
	 * Interne Methode
	 *
	 * @generated
	 */
	@IpsGenerated
	public static Class<?> getProductClass() {
		return HomeProduct.class;
	}

	/**
	 * Creates a new HomeProductBuilder with a given HomeProduct and a runtime
	 * repository.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeProductBuilder from(HomeProduct product, IModifiableRuntimeRepository runtimeRepository) {
		return new HomeProductBuilder(product, runtimeRepository);
	}

}
