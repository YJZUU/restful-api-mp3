package project.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import project.service.Mp3Service;
import project.repository.Mp3Repository;
import java.util.ArrayList;
import java.util.List;
import project.model.Mp3;

import project.exception.ResourceNotFoundException;

@Service
public class Mp3ServiceImpl implements Mp3Service{
    @Autowired
    private Mp3Repository mp3Repository;

    @Override
    public List<Mp3> findAll(){
        List<Mp3> sfs = new ArrayList<>();
        
        mp3Repository.findAll().forEach(e -> sfs.add(e));
        return sfs;
    }
    
    @Override
    public Mp3 save(Mp3 mp3){
        mp3Repository.save(mp3);
        return mp3;
    }
    
    @Override
    public void updateById(int idx, Mp3 mp3){
        Mp3 m = mp3Repository.findById(idx).orElseThrow(() -> new ResourceNotFoundException("Mp3", "idx", idx));
       
        m.setTitle(mp3.getTitle());
        m.setAlbum(mp3.getAlbum());
        m.setArtist(mp3.getArtist());
        m.setReleasedate(mp3.getReleasedate());
        m.setGenre(mp3.getGenre());

        mp3Repository.save(m);
    }

    
    @Override
    public void deleteById(int idx){
        mp3Repository.deleteById(idx);
    }
}