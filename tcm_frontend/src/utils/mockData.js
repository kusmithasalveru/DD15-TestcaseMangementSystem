export const mockTestCases = [
  {
    id: '1',
    title: 'User Login with valid credentials',
    module: 'Authentication',
    preconditions: 'User is on login page',
    steps: 'Enter email and password, click Login',
    expectedResult: 'User is redirected to dashboard',
    priority: 'High',
    status: 'Pass',
    createdAt: '2025-02-18T10:00:00Z',
  },
  {
    id: '2',
    title: 'Password reset flow',
    module: 'Authentication',
    preconditions: 'User has forgotten password',
    steps: 'Click Forgot password, enter email, submit',
    expectedResult: 'Reset email is sent',
    priority: 'High',
    status: 'Pass',
    createdAt: '2025-02-17T14:30:00Z',
  },
  {
    id: '3',
    title: 'Create new test case',
    module: 'Test Management',
    preconditions: 'User is logged in',
    steps: 'Navigate to Create Test Case, fill form, Save',
    expectedResult: 'Test case appears in list',
    priority: 'Medium',
    status: 'Pending',
    createdAt: '2025-02-16T09:15:00Z',
  },
  {
    id: '4',
    title: 'Export test report to PDF',
    module: 'Reports',
    preconditions: 'At least one execution exists',
    steps: 'Open Reports, click Export PDF',
    expectedResult: 'PDF downloads successfully',
    priority: 'Low',
    status: 'Fail',
    createdAt: '2025-02-15T16:00:00Z',
  },
  {
    id: '5',
    title: 'Filter test cases by module',
    module: 'Test Management',
    preconditions: 'Multiple test cases exist',
    steps: 'Open Manage Test Cases, select module filter',
    expectedResult: 'List shows only selected module',
    priority: 'Medium',
    status: 'Pass',
    createdAt: '2025-02-14T11:20:00Z',
  },
];

export const mockExecutions = [
  { id: 'e1', testCaseId: '1', status: 'Pass', executedAt: '2025-02-20T09:00:00Z', duration: '2s' },
  { id: 'e2', testCaseId: '2', status: 'Pass', executedAt: '2025-02-20T09:05:00Z', duration: '3s' },
  { id: 'e3', testCaseId: '4', status: 'Fail', executedAt: '2025-02-19T15:00:00Z', duration: '1s' },
  { id: 'e4', testCaseId: '5', status: 'Pass', executedAt: '2025-02-19T14:30:00Z', duration: '2s' },
];

export const mockReports = {
  passCount: 42,
  failCount: 8,
  pendingCount: 15,
  history: [
    { date: '2025-02-20', pass: 12, fail: 2 },
    { date: '2025-02-19', pass: 15, fail: 3 },
    { date: '2025-02-18', pass: 10, fail: 1 },
    { date: '2025-02-17', pass: 8, fail: 2 },
    { date: '2025-02-16', pass: 14, fail: 0 },
  ],
};

export const mockAiInsights = {
  suggestedRegression: [
    { id: '1', title: 'User Login with valid credentials', reason: 'Core auth flow' },
    { id: '2', title: 'Password reset flow', reason: 'Security critical' },
  ],
  riskAnalysis: [
    { module: 'Authentication', score: 85, level: 'High' },
    { module: 'Reports', score: 45, level: 'Medium' },
  ],
  recommendations: [
    'Run full regression on Authentication module after last deploy.',
    'Consider adding E2E tests for export flows.',
  ],
};
