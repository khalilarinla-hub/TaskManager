const API = '/api/tasks';

async function fetchTasks() {
    const res = await fetch(API);
    const tasks = await res.json();
    const container = document.getElementById('tasks');
    container.innerHTML = '';
    tasks.forEach(task => {
        const div = document.createElement('div');
        div.className = 'task';
        div.innerHTML = `
      <span class="${task.completed ? 'done' : ''}">${task.title} - ${task.description}</span>
      <button onclick="toggle(${task.id}, ${task.completed})">✓</button>
      <button onclick="remove(${task.id})">✕</button>
    `;
        container.appendChild(div);
    });
}

async function addTask() {
    const title = document.getElementById('title').value;
    const description = document.getElementById('description').value;
    if (!title) return alert('Title required');
    await fetch(API, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ title, description, completed: false })
    });
    document.getElementById('title').value = '';
    document.getElementById('description').value = '';
    fetchTasks();
}

async function toggle(id, completed) {
    const res = await fetch(`${API}/${id}`);
    const task = await res.json();

    await fetch(`${API}/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
            title: task.title,
            description: task.description,
            completed: !completed
        })
    });

    fetchTasks();
}

async function remove(id) {
    await fetch(`${API}/${id}`, { method: 'DELETE' });
    fetchTasks();
}

fetchTasks();
