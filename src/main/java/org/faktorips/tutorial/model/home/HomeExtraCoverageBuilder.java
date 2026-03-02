package org.faktorips.tutorial.model.home;

import org.faktorips.runtime.IRuntimeRepository;
import org.faktorips.runtime.annotation.IpsGenerated;

/**
 * This class provides methods to edit a HomeExtraCoverage.
 *
 * @since 1.0
 *
 * @generated
 */
public class HomeExtraCoverageBuilder {
	/**
	 * @generated
	 */
	private final HomeExtraCoverage homeExtraCoverage;

	/**
	 * @generated
	 */
	private IRuntimeRepository runtimeRepository;

	/**
	 * Creates a new HomeExtraCoverageBuilder with a given policy and runtime
	 * repository. This constructor is only to be used internally by the builder!
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected HomeExtraCoverageBuilder(HomeExtraCoverage policy, IRuntimeRepository runtimeRepository) {
		this.homeExtraCoverage = policy;
		this.runtimeRepository = runtimeRepository;
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	public HomeExtraCoverageBuilder setRepository(IRuntimeRepository runtimeRepository) {
		this.runtimeRepository = runtimeRepository;
		return this;
	}

	/**
	 * Returns the HomeExtraCoverage that is built by this instance.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeExtraCoverage getResult() {
		return homeExtraCoverage;
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	public IRuntimeRepository getRepository() {
		return runtimeRepository;
	}

	/**
	 *
	 *
	 * @generated
	 */
	@IpsGenerated
	public static Class<?> getPolicyClass() {
		return HomeExtraCoverage.class;
	}

	/**
	 * Creates a new HomeExtraCoverageBuilder with a given HomeExtraCoverage.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeExtraCoverageBuilder from(HomeExtraCoverage policy) {
		return new HomeExtraCoverageBuilder(policy, null);
	}

	/**
	 * Creates a new HomeExtraCoverageBuilder with a given HomeExtraCoverage and a
	 * runtime repository.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeExtraCoverageBuilder from(HomeExtraCoverage policy, IRuntimeRepository runtimeRepository) {
		return new HomeExtraCoverageBuilder(policy, runtimeRepository);
	}

}
