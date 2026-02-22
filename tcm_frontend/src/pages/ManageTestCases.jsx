import { useState, useMemo } from 'react';
import { useTestCase } from '../contexts/TestCaseContext';
import { Card } from '../components/Card';
import { Button } from '../components/Button';
import { Table } from '../components/Table';
import { Modal, ModalFooter } from '../components/Modal';
import { StatusBadge, PriorityBadge } from '../components/StatusBadge';
import { Search, Pencil, Trash2 } from 'lucide-react';

export function ManageTestCases() {
  const { testCases, updateTestCase, deleteTestCase } = useTestCase();
  const [search, setSearch] = useState('');
  const [filterStatus, setFilterStatus] = useState('all');
  const [editing, setEditing] = useState(null);
  const [deleteConfirm, setDeleteConfirm] = useState(null);
  const [editForm, setEditForm] = useState({});

  const filtered = useMemo(() => {
    return testCases.filter((tc) => {
      const matchSearch =
        !search ||
        tc.title.toLowerCase().includes(search.toLowerCase()) ||
        tc.module.toLowerCase().includes(search.toLowerCase());
      const matchStatus = filterStatus === 'all' || tc.status === filterStatus;
      return matchSearch && matchStatus;
    });
  }, [testCases, search, filterStatus]);

  const openEdit = (tc) => {
    setEditing(tc.id);
    setEditForm({
      title: tc.title,
      module: tc.module,
      preconditions: tc.preconditions,
      steps: tc.steps,
      expectedResult: tc.expectedResult,
      priority: tc.priority,
      status: tc.status,
    });
  };

  const saveEdit = () => {
    updateTestCase(editing, editForm);
    setEditing(null);
  };

  const handleDelete = (id) => {
    deleteTestCase(id);
    setDeleteConfirm(null);
  };

  const columns = [
    { key: 'title', label: 'Title', render: (v, row) => <span className="font-medium">{v}</span> },
    { key: 'module', label: 'Module' },
    {
      key: 'priority',
      label: 'Priority',
      render: (v) => <PriorityBadge priority={v} />,
    },
    {
      key: 'status',
      label: 'Status',
      render: (v) => <StatusBadge status={v} />,
    },
    {
      key: 'id',
      label: 'Actions',
      render: (_, row) => (
        <div className="flex items-center gap-2">
          <button
            type="button"
            onClick={() => openEdit(row)}
            className="rounded p-1.5 text-slate-500 hover:bg-slate-100 hover:text-primary-600 dark:hover:bg-slate-700 dark:hover:text-primary-400"
            aria-label="Edit"
          >
            <Pencil size={18} />
          </button>
          <button
            type="button"
            onClick={() => setDeleteConfirm(row)}
            className="rounded p-1.5 text-slate-500 hover:bg-slate-100 hover:text-red-600 dark:hover:bg-slate-700 dark:hover:text-red-400"
            aria-label="Delete"
          >
            <Trash2 size={18} />
          </button>
        </div>
      ),
    },
  ];

  return (
    <div className="space-y-6 animate-fade-in">
      <div>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-slate-100">Manage Test Cases</h1>
        <p className="mt-1 text-slate-500 dark:text-slate-400">Search, filter, and edit test cases</p>
      </div>

      <Card>
        <div className="mb-4 flex flex-wrap items-center gap-3">
          <div className="relative flex-1 min-w-[200px]">
            <Search
              size={18}
              className="absolute left-3 top-1/2 -translate-y-1/2 text-slate-400"
            />
            <input
              type="text"
              placeholder="Search by title or module..."
              value={search}
              onChange={(e) => setSearch(e.target.value)}
              className="w-full rounded-lg border border-slate-300 bg-white py-2 pl-9 pr-3 text-sm focus:border-primary-500 focus:outline-none focus:ring-1 focus:ring-primary-500 dark:border-slate-600 dark:bg-slate-800 dark:text-slate-100"
            />
          </div>
          <select
            value={filterStatus}
            onChange={(e) => setFilterStatus(e.target.value)}
            className="rounded-lg border border-slate-300 bg-white px-3 py-2 text-sm dark:border-slate-600 dark:bg-slate-800 dark:text-slate-100"
          >
            <option value="all">All statuses</option>
            <option value="Pass">Pass</option>
            <option value="Fail">Fail</option>
            <option value="Pending">Pending</option>
          </select>
        </div>
        <Table columns={columns} data={filtered} keyField="id" emptyMessage="No test cases match your filters." />
      </Card>

      <Modal open={!!editing} onClose={() => setEditing(null)} title="Edit Test Case" size="lg">
        {editing && (
          <>
            <div className="space-y-4">
              <div>
                <label className="block text-sm font-medium text-slate-700 dark:text-slate-300 mb-1">Title</label>
                <input
                  value={editForm.title}
                  onChange={(e) => setEditForm((f) => ({ ...f, title: e.target.value }))}
                  className="w-full rounded-lg border border-slate-300 px-3 py-2 dark:border-slate-600 dark:bg-slate-800 dark:text-slate-100"
                />
              </div>
              <div>
                <label className="block text-sm font-medium text-slate-700 dark:text-slate-300 mb-1">Module</label>
                <input
                  value={editForm.module}
                  onChange={(e) => setEditForm((f) => ({ ...f, module: e.target.value }))}
                  className="w-full rounded-lg border border-slate-300 px-3 py-2 dark:border-slate-600 dark:bg-slate-800 dark:text-slate-100"
                />
              </div>
              <div>
                <label className="block text-sm font-medium text-slate-700 dark:text-slate-300 mb-1">Status</label>
                <select
                  value={editForm.status}
                  onChange={(e) => setEditForm((f) => ({ ...f, status: e.target.value }))}
                  className="w-full rounded-lg border border-slate-300 px-3 py-2 dark:border-slate-600 dark:bg-slate-800 dark:text-slate-100"
                >
                  <option value="Pass">Pass</option>
                  <option value="Fail">Fail</option>
                  <option value="Pending">Pending</option>
                </select>
              </div>
            </div>
            <ModalFooter>
              <Button variant="secondary" onClick={() => setEditing(null)}>Cancel</Button>
              <Button onClick={saveEdit}>Save</Button>
            </ModalFooter>
          </>
        )}
      </Modal>

      <Modal open={!!deleteConfirm} onClose={() => setDeleteConfirm(null)} title="Delete Test Case">
        {deleteConfirm && (
          <>
            <p className="text-slate-600 dark:text-slate-400">
              Are you sure you want to delete &quot;{deleteConfirm.title}&quot;? This cannot be undone.
            </p>
            <ModalFooter>
              <Button variant="secondary" onClick={() => setDeleteConfirm(null)}>Cancel</Button>
              <Button variant="danger" onClick={() => handleDelete(deleteConfirm.id)}>Delete</Button>
            </ModalFooter>
          </>
        )}
      </Modal>
    </div>
  );
}
