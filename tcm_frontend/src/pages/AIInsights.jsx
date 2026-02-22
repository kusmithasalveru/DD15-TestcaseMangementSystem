import { Card, CardHeader, CardContent } from '../components/Card';
import { Sparkles, AlertTriangle, Lightbulb, FileCheck } from 'lucide-react';
import { mockAiInsights } from '../utils/mockData';

export function AIInsights() {
  const { suggestedRegression, riskAnalysis, recommendations } = mockAiInsights;

  return (
    <div className="space-y-6 animate-fade-in">
      <div>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-slate-100">AI Insights</h1>
        <p className="mt-1 text-slate-500 dark:text-slate-400">Suggested regression tests and risk analysis (mock UI)</p>
      </div>

      <Card className="border-primary-200 bg-primary-50/50 dark:border-primary-800 dark:bg-primary-900/20">
        <div className="flex items-center gap-3">
          <div className="rounded-lg bg-primary-100 p-2 dark:bg-primary-900/40">
            <Sparkles className="text-primary-600 dark:text-primary-400" size={24} />
          </div>
          <div>
            <p className="font-medium text-primary-900 dark:text-primary-100">Smart recommendations</p>
            <p className="text-sm text-primary-700 dark:text-primary-300">Powered by mock AI — connect your model for live insights.</p>
          </div>
        </div>
      </Card>

      <div className="grid gap-6 lg:grid-cols-2">
        <Card>
          <CardHeader
            title="Suggested Regression Tests"
            subtitle="Tests to run after recent changes"
            action={<FileCheck size={20} className="text-slate-400" />}
          />
          <CardContent>
            <ul className="space-y-3">
              {suggestedRegression.map((item) => (
                <li
                  key={item.id}
                  className="rounded-lg border border-slate-200 p-3 dark:border-slate-700"
                >
                  <p className="font-medium text-slate-900 dark:text-slate-100">{item.title}</p>
                  <p className="mt-1 text-xs text-slate-500 dark:text-slate-400">{item.reason}</p>
                </li>
              ))}
            </ul>
          </CardContent>
        </Card>

        <Card>
          <CardHeader
            title="Risk Analysis"
            subtitle="Module risk scores"
            action={<AlertTriangle size={20} className="text-slate-400" />}
          />
          <CardContent>
            <ul className="space-y-3">
              {riskAnalysis.map((item) => (
                <li
                  key={item.module}
                  className="flex items-center justify-between rounded-lg border border-slate-200 p-3 dark:border-slate-700"
                >
                  <span className="font-medium text-slate-900 dark:text-slate-100">{item.module}</span>
                  <div className="flex items-center gap-2">
                    <span className="text-sm text-slate-600 dark:text-slate-400">Score: {item.score}</span>
                    <span
                      className={`rounded px-2 py-0.5 text-xs font-medium ${
                        item.level === 'High'
                          ? 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400'
                          : 'bg-amber-100 text-amber-800 dark:bg-amber-900/30 dark:text-amber-400'
                      }`}
                    >
                      {item.level}
                    </span>
                  </div>
                </li>
              ))}
            </ul>
          </CardContent>
        </Card>
      </div>

      <Card>
        <CardHeader
          title="Smart Recommendations"
          subtitle="Actionable suggestions"
          action={<Lightbulb size={20} className="text-amber-500" />}
        />
        <CardContent>
          <ul className="space-y-2">
            {recommendations.map((rec, i) => (
              <li
                key={i}
                className="flex items-start gap-2 rounded-lg border border-slate-200 py-2.5 px-3 dark:border-slate-700"
              >
                <span className="mt-0.5 h-2 w-2 shrink-0 rounded-full bg-primary-500" />
                <span className="text-sm text-slate-700 dark:text-slate-300">{rec}</span>
              </li>
            ))}
          </ul>
        </CardContent>
      </Card>
    </div>
  );
}
