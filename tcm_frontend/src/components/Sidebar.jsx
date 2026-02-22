import { NavLink } from 'react-router-dom';
import {
  LayoutDashboard,
  FilePlus,
  ListChecks,
  PlayCircle,
  BarChart3,
  Sparkles,
} from 'lucide-react';

const navItems = [
  { to: '/', label: 'Dashboard', icon: LayoutDashboard },
  { to: '/create-test-case', label: 'Create Test Case', icon: FilePlus },
  { to: '/manage-test-cases', label: 'Manage Test Cases', icon: ListChecks },
  { to: '/execute-tests', label: 'Execute Tests', icon: PlayCircle },
  { to: '/reports', label: 'Reports', icon: BarChart3 },
  { to: '/ai-insights', label: 'AI Insights', icon: Sparkles },
];

export function Sidebar() {
  return (
    <aside className="fixed left-0 top-0 z-40 h-screen w-64 border-r border-slate-200 bg-white dark:border-slate-700 dark:bg-slate-900 flex flex-col max-lg:w-20 lg:w-64">
      <div className="flex h-14 items-center gap-2 border-b border-slate-200 px-3 dark:border-slate-700 lg:px-4">
        <div className="flex h-8 w-8 shrink-0 items-center justify-center rounded-lg bg-primary-600 text-white">
          <ListChecks size={18} />
        </div>
        <span className="font-semibold text-slate-900 dark:text-slate-100 max-lg:sr-only">TCM</span>
      </div>
      <nav className="flex-1 space-y-0.5 overflow-y-auto p-3">
        {navItems.map(({ to, label, icon: Icon }) => (
          <NavLink
            key={to}
            to={to}
            end={to === '/'}
            className={({ isActive }) =>
              `flex items-center gap-3 rounded-lg px-3 py-2.5 text-sm font-medium transition-colors
              ${isActive
                ? 'bg-primary-50 text-primary-700 dark:bg-primary-900/30 dark:text-primary-300'
                : 'text-slate-600 hover:bg-slate-100 dark:text-slate-400 dark:hover:bg-slate-800'
              }`
            }
          >
            <Icon size={20} className="shrink-0" />
            <span className="max-lg:sr-only">{label}</span>
          </NavLink>
        ))}
      </nav>
    </aside>
  );
}
