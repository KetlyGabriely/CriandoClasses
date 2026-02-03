package Escola;

public class Aluno {
	
	private String nome;
	private String email;
	private String dataNasc;
	private String cpf;
	
	public Aluno () {
		
	}
	
	public Aluno (String nome,String email, String dataNasc, String cpf) {
		this.nome = nome;
		this.email = email;
		this.dataNasc = dataNasc;
		this.cpf = cpf;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}

	public String getDataNasc() {
		return dataNasc;
	}

	public String getCpf() {
		return cpf;
	}

}
