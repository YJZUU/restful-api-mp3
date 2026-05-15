package project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import project.service.Mp3Service;
import project.model.Mp3;

import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = {"https://mp-hvvwm.run.goorm.site" })
@RestController
@RequestMapping("/mp3")

public class Mp3Controller {
    @Autowired
    private Mp3Service mp3Service;
    
        @GetMapping(produces = { MediaType.APPLICATION_JSON_VALUE })
    public ResponseEntity<List<Mp3>> getAllMp3() {
         List<Mp3> sfs = mp3Service.findAll();
         return new ResponseEntity<List<Mp3>>(sfs, HttpStatus.OK);
    }
    
    @PostMapping
    public ResponseEntity<Mp3> save(@RequestBody Mp3 mp3){
        return new ResponseEntity<Mp3>(mp3Service.save(mp3), HttpStatus.OK);
    }
    
    @PutMapping(value="/{idx}", produces={MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<Mp3> updateMp3(@PathVariable("idx") int idx, @RequestBody Mp3 mp3){
        mp3Service.updateById(idx, mp3);
        return new ResponseEntity<Mp3>(mp3, HttpStatus.OK);
    }
    
    @DeleteMapping(value="/{idx}", produces={MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<Void> deleteMp3(@PathVariable("idx") int idx){
        mp3Service.deleteById(idx);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }
}