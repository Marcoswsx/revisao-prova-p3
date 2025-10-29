package controllers;

import models.Perfil;
import play.mvc.Before;
import play.mvc.Controller;
import security.Administrador;

public class Seguranca extends Controller{
	@Before
	static void verificarAutenticacao() {
		if (!session.contains("operadorLogado")) {
			flash.error("Você deve logar no sistema.");
			Logins.form();
		}
	}
	
	
	@Before
 	static void verificarAdministrador() {
  	    String perfil = session.get("operadorPerfil");
  	    Administrador adminAnnotation = getActionAnnotation(Administrador.class);
  	    
  	  // if (adminAnnotation != null && !Perfil.ADMINISTRADOR.name().equals(perfil)) {
  	  //  	flash.error("Acesso restrito aos administradores do sistema.");
  	    	//  	Medicos.listar();
  	  //  }
  	    
  	  // Só verifica se o método tiver @Administrador
  	    if (adminAnnotation != null) {
  	        String isAdmin = session.get("operadorAdmin"); // vem da sessão

  	        if (!"true".equals(isAdmin)) {
  	            flash.error("Acesso restrito aos administradores do sistema.");
  	            Medicos.listar();
  	        }
  	    }
 	}
}
