import { useState } from 'react';
import { useTestCase } from '../contexts/TestCaseContext';
import { Card, CardHeader, CardContent } from '../components/Card';
import { Button } from '../components/Button';
import { StatusBadge } from '../components/StatusBadge';
import { runBddApi } from '../utils/api';
import { PlayCircle, CheckCircle, XCircle, Loader2, FileCode } from 'lucide-react';

export function ExecuteTests() {
  const { testCases, executions, addExecution } = useTestCase();
  const [running, setRunning] = useState(false);
  const [lastResult, setLastResult] = useState(null);
  const [bddRunning, setBddRunning] = useState(false);
  const [bddResult, setBddResult] = useState(null);
  const [bddError, setBddError] = useState(null);

  const runTests = () => {
    setRunning(true);
    setLastResult(null);
    setTimeout(() => {
      const results = testCases.slice(0, 3).map((tc) => ({
        testCaseId: tc.id,
        status: Math.random() > 0.3 ? 'Pass' : 'Fail',
        executedAt: new Date().toISOString(),
        duration: `${Math.floor(Math.random() * 3) + 1}s`,
      }));
      results.forEach((r) => addExecution(r));
      setLastResult(results);
      setRunning(false);
    }, 2500);
  };

  const runBDDTests = async () => {
    setBddRunning(true);
    setBddResult(null);
    setBddError(null);
    try {
      const data = await runBddApi();
      setBddResult(data);
    } catch (err) {
      setBddError(err.message || 'BDD run failed');
    } finally {
      setBddRunning(false);
    }
  };

  const passCount = executions.filter((e) => e.status === 'Pass').length;
  const failCount = executions.filter((e) => e.status === 'Fail').length;

  return (
    <div className="space-y-6 animate-fade-in">
      <div>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-slate-100">Execute Tests</h1>
        <p className="mt-1 text-slate-500 dark:text-slate-400">Run test cases and view automation results</p>
      </div>

      <div className="grid gap-6 lg:grid-cols-2">
        <Card>
          <CardHeader title="Test Execution" subtitle="Run selected or all test cases" />
          <CardContent className="space-y-4">
            <Button
              size="lg"
              onClick={runTests}
              disabled={running}
              className="gap-2"
            >
              {running ? (
                <>
                  <Loader2 size={20} className="animate-spin" />
                  Running tests...
                </>
              ) : (
                <>
                  <PlayCircle size={20} />
                  Execute Tests
                </>
              )}
            </Button>
            {lastResult && (
              <div className="rounded-lg border border-slate-200 bg-slate-50 p-3 dark:border-slate-700 dark:bg-slate-800/50">
                <p className="text-sm font-medium text-slate-700 dark:text-slate-300">Last run summary</p>
                <div className="mt-2 flex gap-4">
                  <span className="flex items-center gap-1 text-sm text-emerald-600">
                    <CheckCircle size={16} /> {lastResult.filter((r) => r.status === 'Pass').length} passed
                  </span>
                  <span className="flex items-center gap-1 text-sm text-red-600">
                    <XCircle size={16} /> {lastResult.filter((r) => r.status === 'Fail').length} failed
                  </span>
                </div>
              </div>
            )}
          </CardContent>
        </Card>

        <Card>
          <CardHeader title="Execution Status" subtitle="Cumulative execution stats" />
          <CardContent>
            <div className="flex gap-4">
              <div className="flex items-center gap-2 rounded-lg bg-emerald-50 px-4 py-3 dark:bg-emerald-900/20">
                <CheckCircle size={24} className="text-emerald-600 dark:text-emerald-400" />
                <div>
                  <p className="text-2xl font-bold text-emerald-700 dark:text-emerald-300">{passCount}</p>
                  <p className="text-xs text-emerald-600 dark:text-emerald-400">Passed</p>
                </div>
              </div>
              <div className="flex items-center gap-2 rounded-lg bg-red-50 px-4 py-3 dark:bg-red-900/20">
                <XCircle size={24} className="text-red-600 dark:text-red-400" />
                <div>
                  <p className="text-2xl font-bold text-red-700 dark:text-red-300">{failCount}</p>
                  <p className="text-xs text-red-600 dark:text-red-400">Failed</p>
                </div>
              </div>
            </div>
          </CardContent>
        </Card>
      </div>

      <Card>
        <CardHeader title="Run BDD Tests (Cucumber)" subtitle="Execute all Gherkin feature files and save results" />
        <CardContent className="space-y-4">
          <Button size="lg" onClick={runBDDTests} disabled={bddRunning} variant="secondary" className="gap-2">
            {bddRunning ? (
              <>
                <Loader2 size={20} className="animate-spin" />
                Running BDD scenarios...
              </>
            ) : (
              <>
                <FileCode size={20} />
                Run BDD Tests
              </>
            )}
          </Button>
          {bddError && (
            <div className="rounded-lg border border-red-200 bg-red-50 px-3 py-2 text-sm text-red-700 dark:border-red-800 dark:bg-red-900/20 dark:text-red-400">
              {bddError}
            </div>
          )}
          {bddResult && (
            <div className="rounded-lg border border-slate-200 bg-slate-50 p-4 dark:border-slate-700 dark:bg-slate-800/50">
              <p className="text-sm font-medium text-slate-700 dark:text-slate-300">BDD run summary</p>
              <div className="mt-3 flex flex-wrap gap-4">
                <span className="text-slate-600 dark:text-slate-400">Total: <strong>{bddResult.totalScenarios}</strong></span>
                <span className="flex items-center gap-1 text-emerald-600 dark:text-emerald-400">
                  <CheckCircle size={16} /> Passed: <strong>{bddResult.passed}</strong>
                </span>
                <span className="flex items-center gap-1 text-red-600 dark:text-red-400">
                  <XCircle size={16} /> Failed: <strong>{bddResult.failed}</strong>
                </span>
                {bddResult.skipped != null && bddResult.skipped > 0 && (
                  <span className="text-amber-600 dark:text-amber-400">Skipped: <strong>{bddResult.skipped}</strong></span>
                )}
              </div>
              {bddResult.reportUrl && (
                <p className="mt-2 text-xs text-slate-500">
                  Report: {bddResult.reportUrl}
                </p>
              )}
              {bddResult.scenarios && bddResult.scenarios.length > 0 && (
                <ul className="mt-3 space-y-1.5 border-t border-slate-200 pt-3 dark:border-slate-700">
                  {bddResult.scenarios.map((s, i) => (
                    <li key={i} className="flex items-center justify-between text-sm">
                      <span className="truncate text-slate-700 dark:text-slate-300">{s.scenarioName}</span>
                      <StatusBadge status={s.status === 'PASSED' ? 'Pass' : s.status === 'FAILED' ? 'Fail' : 'Pending'} />
                    </li>
                  ))}
                </ul>
              )}
            </div>
          )}
        </CardContent>
      </Card>

      <Card>
        <CardHeader title="Automation Results" subtitle="Recent test run results" />
        <CardContent>
          <ul className="space-y-2">
            {executions.slice(0, 8).map((exec) => (
              <li
                key={exec.id}
                className="flex items-center justify-between rounded-lg border border-slate-200 py-2.5 px-3 dark:border-slate-700"
              >
                <span className="text-sm text-slate-700 dark:text-slate-300">
                  Test case #{exec.testCaseId} · {new Date(exec.executedAt).toLocaleString()}
                </span>
                <div className="flex items-center gap-2">
                  <span className="text-xs text-slate-500">{exec.duration}</span>
                  <StatusBadge status={exec.status} />
                </div>
              </li>
            ))}
            {executions.length === 0 && (
              <li className="py-6 text-center text-sm text-slate-500">No executions yet. Click &quot;Execute Tests&quot; to run.</li>
            )}
          </ul>
        </CardContent>
      </Card>
    </div>
  );
}
