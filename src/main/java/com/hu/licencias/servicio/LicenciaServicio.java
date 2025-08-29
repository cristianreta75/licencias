package com.hu.licencias.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hu.licencias.model.Licencia;
import com.hu.licencias.repositorio.ILicenciaRepositorio;

@Service
public class LicenciaServicio implements ILicenciaServicio {

	@Autowired
	private ILicenciaRepositorio repositorio;
	
	@Override
	public List<Licencia> getLicencias() {
		return repositorio.findAll();
	}

	@Override
	public void crear(Licencia licencia) {
		repositorio.save(licencia);
	}

}
