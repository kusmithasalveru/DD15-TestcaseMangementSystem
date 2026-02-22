import { useNavigate } from 'react-router-dom';
import { LogOut, User } from 'lucide-react';
import { useAuth } from '../contexts/AuthContext';
import { Button } from './Button';

export function Header({ title, subtitle }) {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <header className="sticky top-0 z-30 flex h-14 items-center justify-between border-b border-slate-200 bg-white/95 px-6 backdrop-blur dark:border-slate-700 dark:bg-slate-900/95">
      <div>
        {title && <h1 className="text-lg font-semibold text-slate-900 dark:text-slate-100">{title}</h1>}
        {subtitle && <p className="text-sm text-slate-500 dark:text-slate-400">{subtitle}</p>}
      </div>
      <div className="flex items-center gap-3">
        <span className="flex items-center gap-2 text-sm text-slate-600 dark:text-slate-400">
          <User size={18} />
          {user?.username}
        </span>
        <Button variant="ghost" size="sm" onClick={handleLogout} className="gap-1.5">
          <LogOut size={18} />
          Logout
        </Button>
      </div>
    </header>
  );
}
