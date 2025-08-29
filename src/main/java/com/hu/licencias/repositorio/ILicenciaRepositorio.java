package com.hu.licencias.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hu.licencias.model.Licencia;

@Repository
public interface ILicenciaRepositorio extends JpaRepository<Licencia, Long>{

}
