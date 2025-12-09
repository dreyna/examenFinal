
package com.example.examen.controller;

import com.example.examen.entity.Alumno;
import com.example.examen.service.AlumnoService;
import com.example.examen.service.ExportService;
import com.itextpdf.text.DocumentException;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 *
 * @author Admin
 */

@Controller
@RequestMapping("/alumnos")
@RequiredArgsConstructor
public class AlumnoController {
    
    private final AlumnoService alumnoService;
    private final ExportService exportService;
    
    @GetMapping
    public String listar(Model model){
        model.addAttribute("alumnos", alumnoService.readAll());
        return "alumnos/listar";
    }
    
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("alumno") Alumno alumno, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return  "alumnos/form";
        }
        
        alumnoService.create(alumno);
        return "redirect:/alumnos";        
    }
    
    @GetMapping("/{id}")
    @ResponseBody
    public ResponseEntity<Alumno> editar(@PathVariable Long id){
        Alumno alumno = alumnoService.read(id).orElseThrow(()->new IllegalArgumentException("Alumno no encontrado: "+id));
        return ResponseEntity.ok(alumno);        
    }
    
    @DeleteMapping("delete/{id}")
    @ResponseBody
    public String eliminar(@PathVariable Long id){
        alumnoService.delete(id);
        return "redirect:/alumnos"; 
    }
    
    @GetMapping("/export/excel")
    public void exportExcel(HttpServletResponse response) throws IOException {
        List<Alumno> alumnos = alumnoService.readAll();
        exportService.exportToExcel(response, alumnos);
    }

    @GetMapping("/export/pdf")
    public void exportPdf(HttpServletResponse response) throws IOException, DocumentException {
        List<Alumno> alumnos = alumnoService.readAll();
        exportService.exportToPdf(response, alumnos);
    }
}
