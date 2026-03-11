package com.jira.jira.service;

import com.jira.jira.model.Task;
import com.jira.jira.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // create task
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    // get all tasks
    public List<Task> getTasks() {
        return taskRepository.findAll();
    }

    // get task by id
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow();
    }

    // update task
    public Task updateTask(Long id, Task updatedTask) {
        Task task = taskRepository.findById(id).orElseThrow();

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());
        task.setProject(updatedTask.getProject());
        task.setAssignee(updatedTask.getAssignee());

        return taskRepository.save(task);
    }

    // delete task
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    // get tasks by project
    public List<Task> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }
}