package controllers;

import java.util.List;

import models.Especialidade;
import models.Medico;
import play.data.validation.Valid;
import play.mvc.Controller;
import play.mvc.With;
import security.Administrador;

@With(Seguranca.class)
public class Medicos extends Controller {
	@Administrador
	public static void form() {
		List<Especialidade> especialidades = Especialidade.findAll();
		render(especialidades);
	}

	public static void listar() {
		List<Medico> medicos = Medico.findAll();
		render(medicos);
	}
	@Administrador
	public static void salvar(@Valid Medico medico) {
		if (validation.hasErrors()) {
			params.flash();
			validation.keep();
			form();
		}
		
		flash.success(medico.nome + " cadastrado com sucesso!");
		medico.save();
		listar();
	}
	@Administrador
	public static void editar(Long id) {
		Medico m = Medico.findById(id);
		List<Especialidade> especialidades = Especialidade.findAll();
		
		renderTemplate("Medicos/form.html", m, especialidades);
	}
	@Administrador
	public static void deletar(Long id) {
		Medico medico = Medico.findById(id);
		medico.delete();
		listar();
	}
}
