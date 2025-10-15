package Polimorfismo_Atividade;

public class Fisioterapeuta extends ProfissionalSaude {
	
	private String crefito;
	
	public Fisioterapeuta (String nome,String especialidade, int valorConsulta,String crefito) {
		super (nome, especialidade,valorConsulta);
		this.crefito = crefito;
	}
	
	@Override
	public String agendarConsulta(String consultadata) {
		return "Consulta de Fisioterapeuta com CREFITO " + crefito + " agendada para " + consultadata;
	}
}
