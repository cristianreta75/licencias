package com.hu.licencias.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hu.licencias.model.Licencia;
import com.hu.licencias.servicio.ILicenciaServicio;

@Controller
@RequestMapping("/licencias")
public class LicenciasControlaror {

	 @Autowired
	    private ILicenciaServicio servicioLicencia;

	    @GetMapping("/obtener")
	    public String getLicencias(Model model) {
	        model.addAttribute("licencias", servicioLicencia.getLicencias());
	        return "licencias_view"; // => templates/licencias/lista.html
	    }

	    @GetMapping("/personas/nuevo")
	    public String mostrarFormulario(Model model) {
	        model.addAttribute("licenciaForm", new Licencia()); // <-- NECESARIO
	        return "personas/form"; // => templates/licencias/form.html
	    }

	    @PostMapping
	    public String crear(@Validated @ModelAttribute("licenciaForm") Licencia form,
	                        BindingResult br,
	                        RedirectAttributes ra) {
	        if (br.hasErrors()) {
	            return "licencias/form"; // <-- misma vista y MISMO nombre de atributo
	        }
	        servicioLicencia.crear(form);
	        ra.addFlashAttribute("ok", "Creado con éxito");
	        return "redirect:/licencias/obtener";
	    }
	
}
