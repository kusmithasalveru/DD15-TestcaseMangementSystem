import { useTestCase } from '../contexts/TestCaseContext';
import { Card, CardHeader, CardContent } from '../components/Card';
import { BarChart3, TrendingUp, FileText } from 'lucide-react';

export function Reports() {
  const { reports } = useTestCase();
  const { passCount, failCount, pendingCount, history } = reports;
  const total = passCount + failCount + pendingCount;
  const passRatio = total ? Math.round((passCount / (passCount + failCount)) * 100) : 0;

  return (
    <div className="space-y-6 animate-fade-in">
      <div>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-slate-100">Reports</h1>
        <p className="mt-1 text-slate-500 dark:text-slate-400">Pass vs fail ratio and execution history</p>
      </div>

      <div className="grid gap-4 sm:grid-cols-3">
        <Card hover>
          <div className="flex items-center gap-4">
            <div className="rounded-lg bg-emerald-100 p-3 dark:bg-emerald-900/30">
              <BarChart3 className="text-emerald-600 dark:text-emerald-400" size={24} />
            </div>
            <div>
              <p className="text-sm font-medium text-slate-500 dark:text-slate-400">Pass Rate</p>
              <p className="text-2xl font-bold text-slate-900 dark:text-slate-100">{passRatio}%</p>
            </div>
          </div>
        </Card>
        <Card hover>
          <div className="flex items-center gap-4">
            <div className="rounded-lg bg-primary-100 p-3 dark:bg-primary-900/30">
              <FileText className="text-primary-600 dark:text-primary-400" size={24} />
            </div>
            <div>
              <p className="text-sm font-medium text-slate-500 dark:text-slate-400">Total Executed</p>
              <p className="text-2xl font-bold text-slate-900 dark:text-slate-100">{passCount + failCount}</p>
            </div>
          </div>
        </Card>
        <Card hover>
          <div className="flex items-center gap-4">
            <div className="rounded-lg bg-amber-100 p-3 dark:bg-amber-900/30">
              <TrendingUp className="text-amber-600 dark:text-amber-400" size={24} />
            </div>
            <div>
              <p className="text-sm font-medium text-slate-500 dark:text-slate-400">Pending</p>
              <p className="text-2xl font-bold text-slate-900 dark:text-slate-100">{pendingCount}</p>
            </div>
          </div>
        </Card>
      </div>

      <div className="grid gap-6 lg:grid-cols-2">
        <Card>
          <CardHeader title="Pass vs Fail Ratio" subtitle="Current cycle" />
          <CardContent>
            <div className="flex h-40 items-end gap-2">
              <div className="flex-1 flex flex-col items-center gap-2">
                <div
                  className="w-full rounded-t bg-emerald-500 dark:bg-emerald-600 transition-all"
                  style={{ height: `${passRatio}%`, minHeight: passRatio ? 8 : 0 }}
                />
                <span className="text-xs font-medium text-slate-600 dark:text-slate-400">Pass</span>
              </div>
              <div className="flex-1 flex flex-col items-center gap-2">
                <div
                  className="w-full rounded-t bg-red-500 dark:bg-red-600 transition-all"
                  style={{ height: `${100 - passRatio}%`, minHeight: 100 - passRatio ? 8 : 0 }}
                />
                <span className="text-xs font-medium text-slate-600 dark:text-slate-400">Fail</span>
              </div>
            </div>
            <div className="mt-4 flex justify-between text-sm text-slate-500">
              <span>Passed: {passCount}</span>
              <span>Failed: {failCount}</span>
            </div>
          </CardContent>
        </Card>

        <Card>
          <CardHeader title="Execution History" subtitle="Last 5 days" />
          <CardContent>
            <div className="space-y-3">
              {history.map((day) => {
                const totalDay = day.pass + day.fail;
                const passPct = totalDay ? (day.pass / totalDay) * 100 : 0;
                return (
                  <div key={day.date} className="flex items-center gap-3">
                    <span className="w-24 text-sm text-slate-600 dark:text-slate-400">{day.date}</span>
                    <div className="flex-1 h-6 rounded-full overflow-hidden bg-slate-200 dark:bg-slate-700 flex">
                      <div
                        className="bg-emerald-500 dark:bg-emerald-600"
                        style={{ width: `${passPct}%` }}
                      />
                      <div
                        className="bg-red-500 dark:bg-red-600"
                        style={{ width: `${100 - passPct}%` }}
                      />
                    </div>
                    <span className="w-20 text-right text-xs text-slate-500">
                      {day.pass}P / {day.fail}F
                    </span>
                  </div>
                );
              })}
            </div>
          </CardContent>
        </Card>
      </div>
    </div>
  );
}
