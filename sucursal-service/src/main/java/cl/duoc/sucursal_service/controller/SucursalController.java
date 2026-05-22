package cl.duoc.sucursal_service.controller;

import cl.duoc.sucursal_service.dto.SucursalDTO;
import cl.duoc.sucursal_service.model.Sucursal;
import cl.duoc.sucursal_service.service.SucursalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sucursales")
public class SucursalController {

    @Autowired
    private SucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucursalDTO>> listar() {
        return ResponseEntity.ok(sucursalService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SucursalDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(sucursalService.findById(id));
    }

    @PostMapping
    public ResponseEntity<SucursalDTO> crear(@Valid @RequestBody Sucursal sucursal) {
        return ResponseEntity.status(201).body(sucursalService.save(sucursal));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalDTO> actualizar(@PathVariable Long id, @Valid @RequestBody Sucursal sucursal) {
        return ResponseEntity.ok(sucursalService.update(id, sucursal));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        sucursalService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<SucursalDTO>> buscarPorComuna(@RequestParam String comuna) {
        return ResponseEntity.ok(sucursalService.findByComuna(comuna));
    }

    @GetMapping("/con-empleados")
    public ResponseEntity<List<SucursalDTO>> listarConEmpleados() {
        return ResponseEntity.ok(sucursalService.findConEmpleados());
    }

    @GetMapping("/sin-empleados")
    public ResponseEntity<List<SucursalDTO>> listarSinEmpleados() {
        return ResponseEntity.ok(sucursalService.findSinEmpleados());
    }

    @GetMapping("/dotacion-hasta")
    public ResponseEntity<List<SucursalDTO>> listarPorDotacionMaxima(@RequestParam Integer maximo) {
        return ResponseEntity.ok(sucursalService.findConDotacionHasta(maximo));
    }

    @GetMapping("/total")
    public ResponseEntity<Long> contarSucursales() {
        return ResponseEntity.ok(sucursalService.count());
    }
}
