package br.com.saulosena.newtodolist.task;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private ITaksRepository taksRepository;

    @PostMapping("/")
    public ResponseEntity create(@RequestBody TaskModel taskModel, HttpServletRequest request){

        //Get id from user logged and set to userId in task
        Object userID = request.getAttribute("userID");
        taskModel.setUserID((UUID) userID);

        //Stating the current date
        LocalDateTime currentDate = LocalDateTime.now();

        //If the start/end date is later than current date this will return error
        if(currentDate.isAfter(taskModel.getStartAt()) || currentDate.isAfter(taskModel.getEntAt())){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("The start/end date must be later than the current date.");
        }

        //if the start date is later than end date this will return error
        if(taskModel.getStartAt().isAfter(taskModel.getEntAt())){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("The end date must be later than start date.");
        }

        //Save the task
        TaskModel task = this.taksRepository.save(taskModel);
        return ResponseEntity.status(HttpStatus.OK).body(task);
    }

    //Method to list all tasks of a specific user
    public List<TaskModel> list(HttpServletRequest request){
       return this.taksRepository.findByIdUser((UUID) request.getAttribute("userID"));
    }
}
