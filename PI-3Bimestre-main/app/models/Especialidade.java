package models;

import javax.persistence.Entity;

import play.db.jpa.Model;

@Entity
public class Especialidade extends Model {

	public String especialidade;
	
	public Especialidade() {
		
	}
	
	public Especialidade(String especialidade) {
		this.especialidade = especialidade;
	}

	@Override
	public String toString() {
		return "Especialidade: " + especialidade;
	}

}
