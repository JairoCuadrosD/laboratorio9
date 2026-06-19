package org.example.laboratorio9.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.web.WebProperties;


@Entity
@Table(name="apis")
@Getter
@Setter

public class api {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="ApiID",nullable = false)
    private Integer ApiID;

    @Column(name="ApiName",nullable = false,length = 15)
    private String apiName;

    @Column(name="Version",nullable = false,length = 25)
    private String version;

    @Column(name="fecha_registro",nullable = false,length = 25)
    private String fechaRegistro;

    @Column(name="estado",nullable = false,length = 25)
    private String estado;

    @ManyToOne
    @JoinColumn(name="EquipoID")
    private String EquipoID;


}