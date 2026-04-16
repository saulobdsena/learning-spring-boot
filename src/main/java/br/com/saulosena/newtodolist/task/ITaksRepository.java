package br.com.saulosena.newtodolist.task;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ITaksRepository extends JpaRepository<TaskModel, UUID> {

    List<TaskModel> findByIdUser(UUID userID);
}
