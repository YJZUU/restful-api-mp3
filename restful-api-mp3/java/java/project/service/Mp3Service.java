package project.service;

import java.util.List;
import project.model.Mp3;

public interface Mp3Service {    
    List<Mp3> findAll();
    Mp3 save(Mp3 mp3);
     void updateById(int idx, Mp3 mp3);
     void deleteById(int idx);
}