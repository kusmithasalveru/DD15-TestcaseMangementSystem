/**
 * API base URL for backend. Must match backend server (e.g. Spring Boot on 8081).
 */
const API_BASE = import.meta.env.VITE_API_URL || 'http://localhost:8081';

/**
 * Get stored JWT token (from localStorage). AuthContext sets this on login/register.
 */
export function getToken() {
  return localStorage.getItem('tcm_token');
}

export function setToken(token) {
  if (token) localStorage.setItem('tcm_token', token);
  else localStorage.removeItem('tcm_token');
}

/**
 * Fetch helper: JSON body, Authorization header when token exists, parse JSON or throw.
 */
export async function api(endpoint, options = {}) {
  const url = endpoint.startsWith('http') ? endpoint : `${API_BASE}${endpoint}`;
  const headers = {
    'Content-Type': 'application/json',
    ...options.headers,
  };
  const token = getToken();
  if (token) headers['Authorization'] = `Bearer ${token}`;

  const res = await fetch(url, {
    ...options,
    headers,
  });
  const data = await res.json().catch(() => ({}));
  if (!res.ok) {
    let message = data.message || `Request failed (${res.status})`;
    if (data.errors && typeof data.errors === 'object') {
      const parts = Object.entries(data.errors).map(([k, v]) => `${k}: ${v}`);
      if (parts.length) message = parts.join('. ');
    }
    throw new Error(message);
  }
  return data;
}

/** POST /api/auth/login */
export async function loginApi(username, password) {
  return api('/api/auth/login', {
    method: 'POST',
    body: JSON.stringify({ username, password }),
  });
}

/** POST /api/auth/register */
export async function registerApi(body) {
  return api('/api/auth/register', {
    method: 'POST',
    body: JSON.stringify(body),
  });
}

/** POST /api/auth/forgot-password (no auth header) */
export async function forgotPasswordApi(email) {
  return fetch(`${API_BASE}/api/auth/forgot-password`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email }),
  }).then(async (res) => {
    const data = await res.json().catch(() => ({}));
    if (!res.ok) throw new Error(data.message || 'Request failed');
    return data;
  });
}

/** POST /api/tests/run-bdd — trigger BDD (Cucumber) test run, returns summary */
export async function runBddApi() {
  return api('/api/tests/run-bdd', { method: 'POST' });
}

/** POST /api/auth/reset-password (no auth header) */
export async function resetPasswordApi(token, newPassword) {
  return fetch(`${API_BASE}/api/auth/reset-password`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ token, newPassword }),
  }).then(async (res) => {
    const data = await res.json().catch(() => ({}));
    if (!res.ok) throw new Error(data.message || 'Request failed');
    return data;
  });
}
