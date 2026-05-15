package project.model;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Id;
import javax.persistence.*;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.*;

@Entity
@Table(name="song")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Mp3 implements Serializable{
    private static final long serialVersionUID = 1l;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idx;
    
        @Column(name="title")
    private String title;
    
        @Column(name="album")
    private String album;
    
        @Column(name="artist")
    private String artist;
    
        @Column(name="releasedate")
    private String releasedate;
    
        @Column(name="genre")
    private String genre;
    
        @Column(name="regdate")
    private String regdate;
}
