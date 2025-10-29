package models;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.ManyToOne;

import play.data.validation.Min;
import play.data.validation.MinSize;
import play.data.validation.Required;
import play.db.jpa.Model;

@Entity
public class Medico extends Model {

	@Required(message="O nome deve está preenchido.")
	public String nome;
	
	@Required
	@Min(value = 1, message="O CRM deve ser maior que zero.")
	public Integer crm;
	
	@Required
	public Date dataNascimento;
	
	@Required
	@ManyToOne
	public Especialidade especialidade;
	
	@Override
	public String toString() {
		return "Nome: " + nome + " CRM: " + crm + " Nasc. : " + dataNascimento + " " + especialidade ;
	}

	public Medico(String nome, Integer crm, Date dataNascimento, Especialidade especialidade) {
		this.nome = nome;
		this.crm = crm;
		this.dataNascimento = dataNascimento;
		this.especialidade = especialidade;
	}

}
