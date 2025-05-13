package be.kdg.infra3.taskmanager_backend;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getAll() {
        return repository.findAll();
    }

    public Task create(Task task) {
        return repository.save(task);
    }

    public Optional<Task> update(Long id, Task updatedTask) {
        return repository.findById(id).map(task -> {
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            return repository.save(task);
        });
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }


    public Optional<Task> toggleCompleted(Long id, boolean completed) {
        return repository.findById(id).map(task -> {
            task.setCompleted(completed);
            return repository.save(task);
        });
    }

}
