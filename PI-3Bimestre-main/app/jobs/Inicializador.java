package jobs;

import models.Operador;
import models.Perfil;
import models.Especialidade;
import play.jobs.Job;
import play.jobs.OnApplicationStart;

@OnApplicationStart
public class Inicializador extends Job {

	@Override
	public void doJob() throws Exception {
		if (Operador.count() == 0) {
			Operador op1 = new Operador();
			op1.nome = "Joao Silva";
			op1.username = "joao";
			op1.senha = "joao";
			op1.admin = false;
			op1.save();

			Operador op2 = new Operador();
			op2.nome = "Administrador";
			op2.username = "admin";
			op2.senha = "admin";
			op2.admin = true;
			op2.save();
			
			Operador op3 = new Operador();
			op3.nome = "Root";
			op3.username = "root";
			op3.senha = "root";
			op3.admin = true;
			op3.perfil = Perfil.ADMINISTRADOR;
			op3.save();
		}

		if (Especialidade.count() == 0) {
			Especialidade ta1 = new Especialidade();
			ta1.especialidade = "Clínico Geral";
			ta1.save();

			Especialidade ta2 = new Especialidade();
			ta2.especialidade = "Cardiologista";
			ta2.save();

			Especialidade ta3 = new Especialidade();
			ta3.especialidade = "Dermatologista";
			ta3.save();

			Especialidade ta4 = new Especialidade();
			ta4.especialidade = "Ortopedista";
			ta4.save();

			Especialidade ta5 = new Especialidade();
			ta5.especialidade = "Pediatra";
			ta5.save();
		}
	}
}
