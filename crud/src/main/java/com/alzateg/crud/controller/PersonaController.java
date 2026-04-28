package com.alzateg.crud.controller;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alzateg.crud.dto.PersonaDto;
import com.alzateg.crud.service.PersonaService;

@RestController
@RequestMapping("/servicio")
public class PersonaController {

    private final PersonaService personaService;

    
    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping("hola")
    public String saludo() {
        return "Este es un saludo desde el proyecto alzateg-crud";
    }

    @GetMapping("personas")
    public ResponseEntity<?> getPersona(
            @RequestParam(value = "id", required = false) String documento) {

        if (documento == null || documento.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("El parámetro 'id' es obligatorio.");
        }

        PersonaDto persona = personaService.obtenerPersonaPorDocumento(documento);

        if (persona == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Persona no encontrada para el documento: " + documento);
        }

        return ResponseEntity.ok(persona);
    }

    @GetMapping("profesion")
    public ResponseEntity<?> getPersonaIdProfesion(
            @RequestParam(value = "id") String documento,
            @RequestParam String profesion) {

        PersonaDto persona =
                personaService.consultarPersonaIdProfesion(documento, profesion);

        if (persona == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Persona no encontrada para el documento: "
                            + documento + " y profesión: " + profesion);
        }

        return ResponseEntity.ok(persona);
    }

    @GetMapping("personas/{id}")
    public ResponseEntity<?> getPersonaId(
            @PathVariable("id") String documento) {

        if (documento == null || documento.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("El parámetro 'id' es obligatorio.");
        }

        PersonaDto persona = personaService.obtenerPersonaPorDocumento(documento);

        if (persona == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Persona no encontrada para el documento: " + documento);
        }

        return ResponseEntity.ok(persona);
    }

    @GetMapping("personas/{id}/{profesion}")
    public ResponseEntity<?> getPersonaIdProfesion2(
            @PathVariable("id") String documento,
            @PathVariable String profesion) {

        PersonaDto persona =
                personaService.consultarPersonaIdProfesion(documento, profesion);

        if (persona == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Persona no encontrada para el documento: "
                            + documento + " y profesión: " + profesion);
        }

        return ResponseEntity.ok(persona);
    }

    @GetMapping("personas-list")
    public ResponseEntity<?> getPersonas() {
        try {
            List<PersonaDto> personas = personaService.obtenerListaPersonas();

            if (personas.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }

            return ResponseEntity.ok(personas);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ocurrió un error al obtener la lista de personas.");
        }
    }

    @PostMapping("guardar")
    public ResponseEntity<PersonaDto> guardarPersona(
            @RequestBody PersonaDto persona) {

        PersonaDto miPersona = personaService.registrarPersona(persona);

        if (miPersona != null) {
            return ResponseEntity.ok(miPersona);
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("login")
    public ResponseEntity<?> validarUsuario(
            @RequestBody PersonaDto persona) {

        PersonaDto miPersona = personaService.consultarLogin(persona);

        if (miPersona != null) {
            return ResponseEntity.ok(miPersona);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Credenciales incorrectas.");
        }
    }

    @PutMapping("actualizar")
    public ResponseEntity<?> actualizarPersona(
            @RequestBody PersonaDto persona) {

        PersonaDto personaActualizada = personaService.actualizarPersona(persona);

        if (personaActualizada == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontró una persona con el documento especificado.");
        }

        return ResponseEntity.ok(personaActualizada);
    }

    @DeleteMapping("eliminar/{id}")
    public ResponseEntity<?> eliminarPersona(
            @PathVariable String id) {

        if (id == null || id.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("El documento es obligatorio para eliminar una persona.");
        }

        boolean eliminado = personaService.eliminarPersona(id);

        if (eliminado) {
            return ResponseEntity.ok("Persona eliminada exitosamente.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se encontró una persona con el documento especificado.");
        }
    }
}