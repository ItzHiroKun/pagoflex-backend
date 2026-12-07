package com.pagoflex.pagoflex_backend.controller;

import com.pagoflex.pagoflex_backend.model.Compromiso;
import com.pagoflex.pagoflex_backend.repository.CompromisoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compromisos")
@CrossOrigin(origins = "*")
@Tag(name = "Compromisos", description = "CRUD de compromisos de pago usado por la app móvil PagoFlex")
public class CompromisoController {

    private final CompromisoRepository repository;

    public CompromisoController(CompromisoRepository repository) {
        this.repository = repository;
    }

    // 1. GET: Obtener todos los compromisos (Agente / Ejecutivo)
    @Operation(summary = "Listar todos los compromisos", description = "Usado por los roles Agente y Ejecutivo.")
    @GetMapping
    public List<Compromiso> listarTodos() {
        return repository.findAll();
    }

    // 2. GET: Obtener compromisos por RUT de usuario (Usuario Final)
    @Operation(summary = "Listar compromisos de un usuario por RUT", description = "Usado por el rol Usuario Final.")
    @GetMapping("/usuario/{rut}")
    public List<Compromiso> listarPorRut(
            @Parameter(description = "RUT del usuario, ej: 12.345.678-5", example = "12.345.678-5")
            @PathVariable String rut) {
        return repository.findByUsuarioRut(rut);
    }

    // 3. POST: Crear nuevo compromiso (Ejecutivo)
    @Operation(summary = "Crear un compromiso", description = "Si no se envía estado, se guarda como PENDIENTE. Usado por el rol Ejecutivo.")
    @PostMapping
    public Compromiso crear(@RequestBody Compromiso compromiso) {
        if (compromiso.getEstado() == null || compromiso.getEstado().isBlank()) {
            compromiso.setEstado("PENDIENTE");
        }
        return repository.save(compromiso);
    }

    // 4. PUT: Marcar compromiso como PAGADO (Usuario Final)
    @Operation(summary = "Marcar un compromiso como PAGADO")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Compromiso actualizado"),
            @ApiResponse(responseCode = "404", description = "No existe un compromiso con ese id", content = @io.swagger.v3.oas.annotations.media.Content)
    })
    @PutMapping("/{id}/pagar")
    public ResponseEntity<Compromiso> pagar(@Parameter(description = "Id del compromiso") @PathVariable Long id) {
        return repository.findById(id)
                .map(c -> {
                    c.setEstado("PAGADO");
                    return ResponseEntity.ok(repository.save(c));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. PUT: Actualizar datos generales de un compromiso
    @Operation(summary = "Actualizar los datos de un compromiso")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Compromiso actualizado"),
            @ApiResponse(responseCode = "404", description = "No existe un compromiso con ese id", content = @io.swagger.v3.oas.annotations.media.Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<Compromiso> actualizar(@Parameter(description = "Id del compromiso") @PathVariable Long id, @RequestBody Compromiso datos) {
        return repository.findById(id)
                .map(c -> {
                    c.setEmpresaNombre(datos.getEmpresaNombre());
                    c.setDescripcion(datos.getDescripcion());
                    c.setMonto(datos.getMonto());
                    c.setFechaVencimiento(datos.getFechaVencimiento());
                    c.setEstado(datos.getEstado());
                    return ResponseEntity.ok(repository.save(c));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 6. DELETE: Anular / Eliminar compromiso (Agente / Ejecutivo)
    @Operation(summary = "Eliminar un compromiso")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Eliminado"),
            @ApiResponse(responseCode = "404", description = "No existe un compromiso con ese id", content = @io.swagger.v3.oas.annotations.media.Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@Parameter(description = "Id del compromiso") @PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}