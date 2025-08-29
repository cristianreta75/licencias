package com.hu.licencias.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;

@Entity
public class Licencia {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotNull(message = "La fecha de inicio es obligatoria")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate fechaInicio;
	
	@NotNull(message = "La fecha de fin es obligatoria")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate fechaHasta;
	
	@AssertTrue(message = "La fecha hasta debe ser posterior o igual a la fecha de inicio")
	@Transient
	public boolean isRangoValido() {
	    if (fechaInicio == null || fechaHasta == null) return true;
	    return !fechaHasta.isBefore(fechaInicio);
	}
	
	public Licencia() {
		super();
	}

	public Licencia(Long id, LocalDate fechaInicio, LocalDate fechaHasta) {
		super();
		this.id = id;
		this.fechaInicio = fechaInicio;
		this.fechaHasta = fechaHasta;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaHasta() {
		return fechaHasta;
	}

	public void setFechaHasta(LocalDate fechaHasta) {
		this.fechaHasta = fechaHasta;
	}

}
