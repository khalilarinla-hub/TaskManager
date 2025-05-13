package be.kdg.infra3.taskmanager_backend;

import be.kdg.infra3.taskmanager_backend.Task;
import be.kdg.infra3.taskmanager_backend.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

        private final TaskService service;

        public TaskController(TaskService service) {
            this.service = service;
        }

        @GetMapping
        public List<Task> all() {
            return service.getAll();
        }

        @PostMapping
        public Task create(@RequestBody Task task) {
            return service.create(task);
        }

        @PatchMapping("/{id}")
        public ResponseEntity<Task> update(@PathVariable Long id, @RequestBody Task task) {
            return service.update(id, task)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable Long id) {
            service.delete(id);
            return ResponseEntity.noContent().build();
        }

    @PatchMapping("/{id}")
    public ResponseEntity<Task> toggleCompleted(@PathVariable Long id, @RequestBody Task update) {
        return service.toggleCompleted(id, update.isCompleted())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }



}
