package Escola;

public class Disciplina {
	
	private String nome;
	private double cargahor;
	private String descricao;
	
	public Disciplina() {
		
	}
	
	public Disciplina(String nome, double cargahor, String descricao) {
		this.nome = nome;
		this.cargahor = cargahor;
		this.descricao = descricao;
	}

	public String getNome() {
		return nome;
	}

	public double getCargahor() {
		return cargahor;
	}

	public String getDescricao() {
		return descricao;
	}

}
