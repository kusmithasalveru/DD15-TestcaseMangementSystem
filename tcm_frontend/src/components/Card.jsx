export function Card({ children, className = '', hover = false, padding = true }) {
  return (
    <div
      className={`
        rounded-xl border border-slate-200 bg-white shadow-sm
        dark:border-slate-700 dark:bg-slate-800
        ${padding ? 'p-5' : ''}
        ${hover ? 'card-hover cursor-default' : ''}
        ${className}
      `}
    >
      {children}
    </div>
  );
}

export function CardHeader({ title, subtitle, action }) {
  return (
    <div className="flex items-start justify-between gap-4 mb-4">
      <div>
        {title && <h3 className="text-lg font-semibold text-slate-900 dark:text-slate-100">{title}</h3>}
        {subtitle && <p className="text-sm text-slate-500 dark:text-slate-400 mt-0.5">{subtitle}</p>}
      </div>
      {action && <div className="shrink-0">{action}</div>}
    </div>
  );
}

export function CardContent({ children, className = '' }) {
  return <div className={className}>{children}</div>;
}
