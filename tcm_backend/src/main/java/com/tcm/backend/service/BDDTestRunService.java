package com.tcm.backend.service;

import com.tcm.backend.dto.BDDRunResponse;

/**
 * Runs BDD (Cucumber) scenarios programmatically and persists results.
 */
public interface BDDTestRunService {

    BDDRunResponse runBDDTests();
}
