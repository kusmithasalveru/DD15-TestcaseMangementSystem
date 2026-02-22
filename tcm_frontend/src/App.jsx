import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider, useAuth } from './contexts/AuthContext';
import { TestCaseProvider } from './contexts/TestCaseContext';
import { DashboardLayout } from './layouts/DashboardLayout';
import {
  Login,
  Register,
  ForgotPassword,
  ResetPassword,
  Dashboard,
  CreateTestCase,
  ManageTestCases,
  ExecuteTests,
  Reports,
  AIInsights,
} from './pages';

function ProtectedRoute({ children }) {
  const { isAuthenticated } = useAuth();
  if (!isAuthenticated) return <Navigate to="/login" replace />;
  return children;
}

function AppRoutes() {
  return (
    <Routes>
      <Route path="/login" element={<Login />} />
      <Route path="/register" element={<Register />} />
      <Route path="/forgot-password" element={<ForgotPassword />} />
      <Route path="/reset-password" element={<ResetPassword />} />
      <Route
        path="/"
        element={
          <ProtectedRoute>
            <DashboardLayout />
          </ProtectedRoute>
        }
      >
        <Route index element={<Dashboard />} />
        <Route path="create-test-case" element={<CreateTestCase />} />
        <Route path="manage-test-cases" element={<ManageTestCases />} />
        <Route path="execute-tests" element={<ExecuteTests />} />
        <Route path="reports" element={<Reports />} />
        <Route path="ai-insights" element={<AIInsights />} />
      </Route>
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}

export default function App() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <TestCaseProvider>
          <AppRoutes />
        </TestCaseProvider>
      </AuthProvider>
    </BrowserRouter>
  );
}
