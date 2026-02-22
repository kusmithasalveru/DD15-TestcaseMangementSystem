# TCM Frontend — Test Case Management Platform

Modern React frontend for the centralized Test Case Management platform (hackathon demo).

## Tech Stack

- **React 18** (functional components)
- **Vite** — build tool
- **Tailwind CSS** — styling
- **React Router v6** — navigation
- **Context API** — state (Auth + Test Cases)
- **lucide-react** — icons

## Folder Structure

```
src/
├── components/     # Reusable UI (Button, Card, Table, Sidebar, Header, etc.)
├── contexts/       # AuthContext, TestCaseContext
├── layouts/        # DashboardLayout (sidebar + main)
├── pages/          # Login, Dashboard, Create/Manage/Execute/Reports/AI Insights
├── utils/          # mockData
├── App.jsx
├── main.jsx
└── index.css
```

## Run Locally

```bash
cd tcm_frontend
npm install
npm run dev
```

Open `http://localhost:5173`. Login with any username/password (mock auth).

## Features

- **Login** — Mock auth; any credentials work
- **Dashboard** — Stats cards, recent executions, activity timeline
- **Create Test Case** — Form (title, module, preconditions, steps, expected result, priority)
- **Manage Test Cases** — Table with search/filter, edit/delete, status badges
- **Execute Tests** — Run button, execution status, automation results list
- **Reports** — Pass/fail ratio, execution history (mock data)
- **AI Insights** — Suggested regression, risk analysis, recommendations (mock UI)

## Build

```bash
npm run build
npm run preview   # preview production build
```

No backend required; all data is mock and in-memory.
