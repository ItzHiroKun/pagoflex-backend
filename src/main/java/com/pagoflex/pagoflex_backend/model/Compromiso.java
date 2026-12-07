package com.pagoflex.pagoflex_backend.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity
@Table(name = "compromisos")
@Schema(description = "Compromiso de pago de un usuario con una empresa")
public class Compromiso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador autogenerado", accessMode = Schema.AccessMode.READ_ONLY, example = "1")
    private Long id;

    @Schema(example = "12.345.678-5")
    private String usuarioRut;
    @Schema(example = "Juan Pérez")
    private String usuarioNombre;
    @Schema(example = "Servicios Eléctricos S.A.")
    private String empresaNombre;
    @Schema(example = "Cuenta de luz diciembre")
    private String descripcion;
    @Schema(description = "Monto en pesos chilenos", example = "45000")
    private Integer monto;
    @Schema(description = "Formato AAAA-MM-DD", example = "2026-12-31")
    private String fechaVencimiento;
    @Schema(allowableValues = {"PENDIENTE", "PAGADO", "ANULADO"}, example = "PENDIENTE")
    private String estado; // "PENDIENTE", "PAGADO", "ANULADO"

    public Compromiso() {}

    public Compromiso(String usuarioRut, String usuarioNombre, String empresaNombre,
                        String descripcion, Integer monto, String fechaVencimiento, String estado) {
        this.usuarioRut = usuarioRut;
        this.usuarioNombre = usuarioNombre;
        this.empresaNombre = empresaNombre;
        this.descripcion = descripcion;
        this.monto = monto;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsuarioRut() { return usuarioRut; }
    public void setUsuarioRut(String usuarioRut) { this.usuarioRut = usuarioRut; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public String getEmpresaNombre() { return empresaNombre; }
    public void setEmpresaNombre(String empresaNombre) { this.empresaNombre = empresaNombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getMonto() { return monto; }
    public void setMonto(Integer monto) { this.monto = monto; }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}