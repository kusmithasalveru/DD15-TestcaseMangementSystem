import { forwardRef } from 'react';

export const FormInput = forwardRef(
  (
    {
      label,
      name,
      type = 'text',
      placeholder = '',
      error,
      required = false,
      className = '',
      ...props
    },
    ref
  ) => {
    const isTextarea = type === 'textarea';
    const InputComponent = isTextarea ? 'textarea' : 'input';

    return (
      <div className={className}>
        {label && (
          <label
            htmlFor={name}
            className="block text-sm font-medium text-slate-700 dark:text-slate-300 mb-1.5"
          >
            {label}
            {required && <span className="text-red-500 ml-0.5">*</span>}
          </label>
        )}
        <InputComponent
          ref={ref}
          id={name}
          name={name}
          type={isTextarea ? undefined : type}
          placeholder={placeholder}
          required={required}
          rows={isTextarea ? 4 : undefined}
          className={`
            w-full rounded-lg border bg-white px-3 py-2 text-slate-900
            placeholder-slate-400
            focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-transparent
            dark:bg-slate-800 dark:border-slate-600 dark:text-slate-100
            disabled:opacity-50
            ${error ? 'border-red-500' : 'border-slate-300 dark:border-slate-600'}
          `}
          {...props}
        />
        {error && <p className="mt-1 text-sm text-red-500">{error}</p>}
      </div>
    );
  }
);
FormInput.displayName = 'FormInput';

export function FormSelect({ label, name, options, value, onChange, required = false, className = '' }) {
  return (
    <div className={className}>
      {label && (
        <label
          htmlFor={name}
          className="block text-sm font-medium text-slate-700 dark:text-slate-300 mb-1.5"
        >
          {label}
          {required && <span className="text-red-500 ml-0.5">*</span>}
        </label>
      )}
      <select
        id={name}
        name={name}
        value={value}
        onChange={onChange}
        required={required}
        className="
          w-full rounded-lg border border-slate-300 bg-white px-3 py-2 text-slate-900
          focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-transparent
          dark:bg-slate-800 dark:border-slate-600 dark:text-slate-100
        "
      >
        {options.map((opt) => (
          <option key={opt.value} value={opt.value}>
            {opt.label}
          </option>
        ))}
      </select>
    </div>
  );
}
