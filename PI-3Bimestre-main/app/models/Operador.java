package models;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import play.db.jpa.Model;

@Entity
public class Operador extends Model {

	public String nome;
	public String username;
	public String senha;
	public boolean admin;

	@Enumerated(EnumType.STRING)
	public Perfil perfil;
	
	public Operador() {
		this.perfil = Perfil.ASSISTENTE;
	}

}
