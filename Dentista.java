package Polimorfismo_Atividade;

public class Dentista extends ProfissionalSaude{
	
	private String cro;
	
	public Dentista (String nome,String especialidade, int valorConsulta,String cro) {
		super(nome, especialidade, valorConsulta);
		this.cro=cro;
	}
	@Override 
	public String agendarConsulta(String consultadata) {
		return "Consulta de Dentista com CRO " + cro + " agendada para " + consultadata;
    }
}
