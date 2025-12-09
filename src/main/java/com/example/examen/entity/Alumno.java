
package com.example.examen.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
/**
 *
 * @author Admin
 */
@Entity
@Table(name = "alumnos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String apellidos;
    private LocalDate fechaNacimiento;
}
