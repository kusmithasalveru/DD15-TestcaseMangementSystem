import { createContext, useContext, useState, useCallback, useEffect } from 'react';
import { loginApi, registerApi, setToken, getToken } from '../utils/api';

const AuthContext = createContext(null);

const USER_KEY = 'tcm_user';

function loadStoredUser() {
  try {
    const raw = localStorage.getItem(USER_KEY);
    return raw ? JSON.parse(raw) : null;
  } catch {
    return null;
  }
}

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  const [isAuthenticated, setIsAuthenticated] = useState(false);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const token = getToken();
    const stored = loadStoredUser();
    if (token && stored) {
      setUser(stored);
      setIsAuthenticated(true);
    }
    setLoading(false);
  }, []);

  const login = useCallback(async (username, password) => {
    const data = await loginApi(username, password);
    const userInfo = {
      id: data.id,
      username: data.username,
      email: data.email,
      role: data.role,
    };
    setToken(data.token);
    localStorage.setItem(USER_KEY, JSON.stringify(userInfo));
    setUser(userInfo);
    setIsAuthenticated(true);
    return userInfo;
  }, []);

  const register = useCallback(async (username, password, email, role = 'TESTER') => {
    const data = await registerApi({ username, password, email, role });
    const userInfo = {
      id: data.id,
      username: data.username,
      email: data.email,
      role: data.role,
    };
    setToken(data.token);
    localStorage.setItem(USER_KEY, JSON.stringify(userInfo));
    setUser(userInfo);
    setIsAuthenticated(true);
    return userInfo;
  }, []);

  const logout = useCallback(() => {
    setUser(null);
    setIsAuthenticated(false);
    setToken(null);
    localStorage.removeItem(USER_KEY);
  }, []);

  return (
    <AuthContext.Provider value={{ user, isAuthenticated, loading, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be used within AuthProvider');
  return ctx;
}
