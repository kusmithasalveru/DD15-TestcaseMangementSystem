import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useTestCase } from '../contexts/TestCaseContext';
import { Card } from '../components/Card';
import { Button } from '../components/Button';
import { FormInput, FormSelect } from '../components/FormInput';

const priorityOptions = [
  { value: 'High', label: 'High' },
  { value: 'Medium', label: 'Medium' },
  { value: 'Low', label: 'Low' },
];

export function CreateTestCase() {
  const { addTestCase } = useTestCase();
  const navigate = useNavigate();
  const [saved, setSaved] = useState(false);
  const [form, setForm] = useState({
    title: '',
    module: '',
    preconditions: '',
    steps: '',
    expectedResult: '',
    priority: 'Medium',
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    addTestCase(form);
    setSaved(true);
    setForm({
      title: '',
      module: '',
      preconditions: '',
      steps: '',
      expectedResult: '',
      priority: 'Medium',
    });
    setTimeout(() => setSaved(false), 3000);
  };

  return (
    <div className="space-y-6 animate-fade-in">
      <div>
        <h1 className="text-2xl font-bold text-slate-900 dark:text-slate-100">Create Test Case</h1>
        <p className="mt-1 text-slate-500 dark:text-slate-400">Add a new test case to your project</p>
      </div>

      <Card>
        <form onSubmit={handleSubmit} className="space-y-5">
          <FormInput
            label="Test Case Title"
            name="title"
            placeholder="e.g. User login with valid credentials"
            value={form.title}
            onChange={handleChange}
            required
          />
          <FormInput
            label="Module Name"
            name="module"
            placeholder="e.g. Authentication"
            value={form.module}
            onChange={handleChange}
            required
          />
          <FormInput
            label="Preconditions"
            name="preconditions"
            type="textarea"
            placeholder="Describe preconditions for this test"
            value={form.preconditions}
            onChange={handleChange}
          />
          <FormInput
            label="Test Steps"
            name="steps"
            type="textarea"
            placeholder="Step-by-step instructions"
            value={form.steps}
            onChange={handleChange}
            required
          />
          <FormInput
            label="Expected Result"
            name="expectedResult"
            type="textarea"
            placeholder="What should happen when the test passes"
            value={form.expectedResult}
            onChange={handleChange}
            required
          />
          <FormSelect
            label="Priority"
            name="priority"
            options={priorityOptions}
            value={form.priority}
            onChange={handleChange}
            required
          />
          <div className="flex items-center gap-3 pt-2">
            <Button type="submit">Save Test Case</Button>
            <Button
              type="button"
              variant="secondary"
              onClick={() => navigate('/manage-test-cases')}
            >
              View All Test Cases
            </Button>
            {saved && (
              <span className="text-sm font-medium text-emerald-600 dark:text-emerald-400">
                Saved successfully!
              </span>
            )}
          </div>
        </form>
      </Card>
    </div>
  );
}
