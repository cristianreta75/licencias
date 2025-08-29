package com.hu.licencias.servicio;

import java.util.List;

import com.hu.licencias.model.Licencia;

public interface ILicenciaServicio {
	public List<Licencia> getLicencias();
	public void crear(Licencia licencia);
}
