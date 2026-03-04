package edu.ucentral.vinni.equipos.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import lombok.extern.jackson.Jacksonized;


@Table(name="EQUIPOS")
@Entity
@Getter                     // Genera Getters, Setters, toString, equals y hashCode
@Setter
@AllArgsConstructor         // Genera constructor con todos los campos
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Builder                    // Permite usar el patrón Builder
public class Equipo extends PanacheEntity{
    @Column(name = "equ_nombre")
    private String nombre;
    @Column(name = "equ_direccion")
    private String direccion;
}
