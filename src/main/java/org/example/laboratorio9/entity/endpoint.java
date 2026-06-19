package org.example.laboratorio9.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.web.WebProperties;



@Entity
@Table(name="endpoints")
@Getter
@Setter

public class endpoint {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="EndpointID",nullable = false)
    private Integer endpointID;

    @Column(name="ruta",nullable = false,length = 15)
    private String ruta;

    @Column(name="metodo_http")
    private String metodo_http;

    @Column(name="descripcion",nullable = false,length = 20)
    private String descripcion;

    @ManyToOne
    @JoinColumn(name="ApiID")
    private api api;

}
