/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.examen.service;

import com.example.examen.entity.Alumno;
import com.example.examen.repository.AlumnoRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author Admin
 */
@RequiredArgsConstructor
@Service
public class AlumnoService {
    
    private final AlumnoRepository alumnoRepository;
    
    public Alumno create(Alumno a){
        return alumnoRepository.save(a);
    }
    public Alumno update(Alumno a){
        return alumnoRepository.save(a);
    }
    public void delete(Long id){
        alumnoRepository.deleteById(id);
    }
    public Optional<Alumno> read(Long id){
        return alumnoRepository.findById(id);
    }
    
    public List<Alumno> readAll(){
        return alumnoRepository.findAll();
    }
    
}
