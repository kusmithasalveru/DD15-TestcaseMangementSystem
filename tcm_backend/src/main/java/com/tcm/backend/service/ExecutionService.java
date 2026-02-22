package com.tcm.backend.service;

import com.tcm.backend.dto.ExecutionResponse;
import com.tcm.backend.dto.RunExecutionRequest;

import java.util.List;

public interface ExecutionService {

    List<ExecutionResponse> runExecutions(RunExecutionRequest request, String executedBy);

    List<ExecutionResponse> getExecutionHistory(int limit);
}
