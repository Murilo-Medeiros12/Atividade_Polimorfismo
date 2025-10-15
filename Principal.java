package Polimorfismo_Atividade;

public class Principal {

	public static void main(String[] args) {
		
		ProfissionalSaude medico = new Medico("José", "Médico", 1000, "CRM-0001");
		ProfissionalSaude dentista = new Dentista("Rogério", "Dentista", 2000, "CREFITO-0001");
		ProfissionalSaude fisioterapeuta = new Fisioterapeuta("Tiago", "Fisioterapeuta", 1500, "");

		
		System.out.println("Médico: " + medico.getNome() + " | Especialidade: " + medico.getEspecialidade() + " | Valor: R$" + medico.getValorConsulta());
		System.out.println(medico.agendarConsulta("10/10/2025"));
		System.out.println();
		System.out.println("Dentista: " + dentista.getNome() + " | Especialidade: " + dentista.getEspecialidade() + " | Valor: R$" + dentista.getValorConsulta());
		System.out.println(dentista.agendarConsulta("02/1/2026"));
		System.out.println();
		System.out.println("Fisioterapeuta: " + fisioterapeuta.getNome() + " | Especialidade: " + fisioterapeuta.getEspecialidade() + " | Valor: R$" + fisioterapeuta.getValorConsulta());
		System.out.println(fisioterapeuta.agendarConsulta("17/11/2025"));

	}
	
}

