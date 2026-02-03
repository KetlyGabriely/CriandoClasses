package Escola;

public class Turma {
	
	private long codigo;
	private int ano;
	private String periodo;
	
	public Turma() {
		
	}
	
	public Turma(long codigo, int ano, String periodo) {
		this.codigo = codigo;
		this.ano = ano;
		this.periodo = periodo;
	}

	public long getCodigo() {
		return codigo;
	}

	public int getAno() {
		return ano;
	}

	public String getPeriodo() {
		return periodo;
	}

}
