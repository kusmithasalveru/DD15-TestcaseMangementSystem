const statusStyles = {
  Pass: 'bg-emerald-100 text-emerald-800 dark:bg-emerald-900/30 dark:text-emerald-400',
  Fail: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400',
  Pending: 'bg-amber-100 text-amber-800 dark:bg-amber-900/30 dark:text-amber-400',
};

export function StatusBadge({ status }) {
  const style = statusStyles[status] || statusStyles.Pending;
  return (
    <span
      className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${style}`}
    >
      {status}
    </span>
  );
}

const priorityStyles = {
  High: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400',
  Medium: 'bg-amber-100 text-amber-800 dark:bg-amber-900/30 dark:text-amber-400',
  Low: 'bg-slate-100 text-slate-700 dark:bg-slate-700 dark:text-slate-300',
};

export function PriorityBadge({ priority }) {
  const style = priorityStyles[priority] || priorityStyles.Medium;
  return (
    <span
      className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${style}`}
    >
      {priority}
    </span>
  );
}
