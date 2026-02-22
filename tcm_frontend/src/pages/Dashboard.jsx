import { useTestCase } from '../contexts/TestCaseContext';
import { Card, CardHeader, CardContent } from '../components/Card';
import { StatusBadge } from '../components/StatusBadge';
import {
  FileText,
  CheckCircle,
  XCircle,
  Clock,
  Activity,
} from 'lucide-react';

export function Dashboard() {
  const { testCases, executions } = useTestCase();
  const total = testCases.length;
  const passed = testCases.filter((t) => t.status === 'Pass').length;
  const failed = testCases.filter((t) => t.status === 'Fail').length;
  const pending = testCases.filter((t) => t.status === 'Pending').length;
  const recentExecutions = executions.slice(0, 5);

  const statCards = [
    { label: 'Total Test Cases', value: total, icon: FileText, color: 'text-primary-600 dark:text-primary-400' },
    { label: 'Passed', value: passed, icon: CheckCircle, color: 'text-emerald-600 dark:text-emerald-400' },
    { label: 'Failed', value: failed, icon: XCircle, color: 'text-red-600 dark:text-red-400' },
    { label: 'Pending', value: pending, icon: Clock, color: 'text-amber-600 dark:text-amber-400' },
  ];

  return (
    <div className="space-y-8 animate-fade-in">
      <div>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-slate-100">Dashboard</h1>
        <p className="mt-1 text-slate-500 dark:text-slate-400">Project overview and recent activity</p>
      </div>

      <div className="grid gap-4 sm:grid-cols-2 lg:grid-cols-4">
        {statCards.map(({ label, value, icon: Icon, color }) => (
          <Card key={label} hover padding>
            <div className="flex items-center justify-between">
              <div>
                <p className="text-sm font-medium text-slate-500 dark:text-slate-400">{label}</p>
                <p className="mt-1 text-2xl font-bold text-slate-900 dark:text-slate-100">{value}</p>
              </div>
              <div className={`rounded-lg bg-slate-100 p-3 dark:bg-slate-700 ${color}`}>
                <Icon size={24} />
              </div>
            </div>
          </Card>
        ))}
      </div>

      <div className="grid gap-6 lg:grid-cols-2">
        <Card>
          <CardHeader
            title="Recent Test Executions"
            subtitle="Latest automation and manual runs"
          />
          <CardContent>
            <ul className="space-y-3">
              {recentExecutions.length === 0 ? (
                <li className="py-4 text-center text-sm text-slate-500">No executions yet</li>
              ) : (
                recentExecutions.map((exec) => (
                  <li
                    key={exec.id}
                    className="flex items-center justify-between rounded-lg border border-slate-200 py-2.5 px-3 dark:border-slate-700"
                  >
                    <span className="text-sm text-slate-700 dark:text-slate-300">
                      Execution #{exec.id}
                    </span>
                    <div className="flex items-center gap-2">
                      <span className="text-xs text-slate-500">{exec.duration}</span>
                      <StatusBadge status={exec.status} />
                    </div>
                  </li>
                ))
              )}
            </ul>
          </CardContent>
        </Card>

        <Card>
          <CardHeader
            title="Activity Timeline"
            subtitle="Recent test case updates"
          />
          <CardContent>
            <ul className="space-y-3">
              {testCases.slice(0, 5).map((tc) => (
                <li
                  key={tc.id}
                  className="flex items-center gap-3 rounded-lg border border-slate-200 py-2.5 px-3 dark:border-slate-700"
                >
                  <Activity size={18} className="shrink-0 text-slate-400" />
                  <div className="min-w-0 flex-1">
                    <p className="truncate text-sm font-medium text-slate-900 dark:text-slate-100">
                      {tc.title}
                    </p>
                    <p className="text-xs text-slate-500">{tc.module}</p>
                  </div>
                  <StatusBadge status={tc.status} />
                </li>
              ))}
            </ul>
          </CardContent>
        </Card>
      </div>
    </div>
  );
}
