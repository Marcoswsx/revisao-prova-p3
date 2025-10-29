package controllers;

import models.Operador;
import play.mvc.Controller;

public class Logins extends Controller {

	public static void form() {
		render();
	}

	public static void logar(String username, String senha) {
		Operador operador = Operador.find("userName = ?1 and senha = ?2", username, senha).first();
		if (operador == null) {
			flash.error("Login ou senha inválidos");
			form(); // Redireciona para form de login
		} else {
			session.put("operadorLogado", operador.username);
			// session.put("operadorPerfil", operador.perfil.name());

			session.put("operadorAdmin", String.valueOf(operador.admin));

			flash.success("Logado com sucesso!");
			Medicos.form(); // Página inicial
		}

	}

	public static void sair() {
		session.clear();
		flash.success("Você saiu do sistema!");
		form();
	}

}
