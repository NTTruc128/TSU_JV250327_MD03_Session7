package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.com.model.Task;
import ra.com.service.TaskService;

import java.util.List;

@Controller
@RequestMapping("/TaskController")

public class TaskController {
    @Autowired
    private TaskService taskService;

    @GetMapping("/findAll")
    public String findAllTasks(Model model) {
        List<Task> tasks = taskService.findAll();
        model.addAttribute("tasks", tasks);
        return "listTask";
    }

    @GetMapping ("/initAdd")
    public String initAdd(Model model) {
        Task task = new Task();
        model.addAttribute("task", task);
        return "addTask";
    }

    @PostMapping("/addTask")
    public String addTask(Task task) {
        boolean result = taskService.addTask(task);
        if (result) {
            return "redirect:/TaskController/findAll";
        } else {
            return "fail";
        }
    }

    @GetMapping("/initUpdate")
    public String initUpdate(Model model, Long taskId) {
        Task task = taskService.findById(taskId);
        model.addAttribute("task", task);
        return "editTask";
    }

    @PostMapping("/updateTask")
    public String updateTask(Task task) {
        boolean result = taskService.updateTask(task);
        if (result) {
            return "redirect:/TaskController/findAll";
        } else {
            return "fail";
        }
    }

    @GetMapping("/deleteTask")
    public String deleteTask(Long taskId) {
        boolean result = taskService.deleteTask(taskId);
        if (result) {
            return "redirect:/TaskController/findAll";
        } else {
            return "fail";
        }
    }


}
