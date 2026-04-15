package br.com.saulosena.newtodolist.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private ITaksRepository taksRepository;

    @PostMapping("/")
    public TaskModel create(@RequestBody TaskModel taskModel){

        System.out.println("Arrived in controller");
        TaskModel task = this.taksRepository.save(taskModel);
        return taskModel;
    }
}
