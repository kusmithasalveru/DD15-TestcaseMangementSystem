import { createContext, useContext, useState, useCallback } from 'react';
import { mockTestCases, mockExecutions, mockReports } from '../utils/mockData';

const TestCaseContext = createContext(null);

export function TestCaseProvider({ children }) {
  const [testCases, setTestCases] = useState(mockTestCases);
  const [executions, setExecutions] = useState(mockExecutions);
  const [reports] = useState(mockReports);

  const addTestCase = useCallback((tc) => {
    const newTc = {
      id: String(Date.now()),
      ...tc,
      status: 'Pending',
      createdAt: new Date().toISOString(),
    };
    setTestCases((prev) => [newTc, ...prev]);
    return newTc.id;
  }, []);

  const updateTestCase = useCallback((id, updates) => {
    setTestCases((prev) =>
      prev.map((tc) => (tc.id === id ? { ...tc, ...updates } : tc))
    );
  }, []);

  const deleteTestCase = useCallback((id) => {
    setTestCases((prev) => prev.filter((tc) => tc.id !== id));
  }, []);

  const addExecution = useCallback((exec) => {
    setExecutions((prev) => [{ id: String(Date.now()), ...exec }, ...prev]);
  }, []);

  return (
    <TestCaseContext.Provider
      value={{
        testCases,
        executions,
        reports,
        addTestCase,
        updateTestCase,
        deleteTestCase,
        addExecution,
      }}
    >
      {children}
    </TestCaseContext.Provider>
  );
}

export function useTestCase() {
  const ctx = useContext(TestCaseContext);
  if (!ctx) throw new Error('useTestCase must be used within TestCaseProvider');
  return ctx;
}
