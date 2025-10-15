package Polimorfismo_Atividade;

public class Medico extends ProfissionalSaude{
	private String crm;
	
	public Medico(String nome, String especialidade, int valorConsulta,String crm) {
        super(nome, especialidade, valorConsulta);
        this.crm = crm;
    }
	@Override
	public String agendarConsulta(String consultadata) {
       return "Consulta de Médico com CRM " + crm + " agendada para " + consultadata;
    }
}
