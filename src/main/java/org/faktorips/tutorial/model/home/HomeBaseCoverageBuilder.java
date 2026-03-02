package org.faktorips.tutorial.model.home;

import org.faktorips.runtime.IRuntimeRepository;
import org.faktorips.runtime.annotation.IpsGenerated;

/**
 * This class provides methods to edit a HomeBaseCoverage.
 *
 * @since 1.0
 *
 * @generated
 */
public class HomeBaseCoverageBuilder {
	/**
	 * @generated
	 */
	private final HomeBaseCoverage homeBaseCoverage;

	/**
	 * @generated
	 */
	private IRuntimeRepository runtimeRepository;

	/**
	 * Creates a new HomeBaseCoverageBuilder with a given policy and runtime
	 * repository. This constructor is only to be used internally by the builder!
	 *
	 * @since 1.0
	 *
	 * @generated
	 */
	@IpsGenerated
	protected HomeBaseCoverageBuilder(HomeBaseCoverage policy, IRuntimeRepository runtimeRepository) {
		this.homeBaseCoverage = policy;
		this.runtimeRepository = runtimeRepository;
	}

	/**
	 * @generated
	 */
	@IpsGenerated
	public HomeBaseCoverageBuilder setRepository(IRuntimeRepository runtimeRepository) {
		this.runtimeRepository = runtimeRepository;
		return this;
	}

	/**
	 * Returns the HomeBaseCoverage that is built by this instance.
	 *
	 * @generated
	 */
	@IpsGenerated
	public HomeBaseCoverage getResult() {
		return homeBaseCoverage;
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
		return HomeBaseCoverage.class;
	}

	/**
	 * Creates a new HomeBaseCoverageBuilder with a given HomeBaseCoverage.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeBaseCoverageBuilder from(HomeBaseCoverage policy) {
		return new HomeBaseCoverageBuilder(policy, null);
	}

	/**
	 * Creates a new HomeBaseCoverageBuilder with a given HomeBaseCoverage and a
	 * runtime repository.
	 *
	 * @generated
	 */
	@IpsGenerated
	public static HomeBaseCoverageBuilder from(HomeBaseCoverage policy, IRuntimeRepository runtimeRepository) {
		return new HomeBaseCoverageBuilder(policy, runtimeRepository);
	}

}
