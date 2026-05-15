package project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import project.model.Mp3;

public interface Mp3Repository extends JpaRepository<Mp3, Integer>{
    List<Mp3> findAll();
}
