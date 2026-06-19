package org.example.laboratorio9.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.web.WebProperties;


@Entity
@Table(name="equipos")
@Getter
@Setter

public class equipo {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)


    @Column(name="EquipoID",nullable = false)
    private Integer equipoID;

    @Column(name="EquipoName",nullable = false,length = 15)
    private String nombreName;

    @Lob
    @Column(name="EquipoArea")
    private String area;



}
