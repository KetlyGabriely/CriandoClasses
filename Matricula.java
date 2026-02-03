package Escola;

public class Matricula {
	
	private String dataMatric;
	private String status;
	private long codigo;
	
	public Matricula() {
		
	}
	
	public Matricula(String dataMatric, String status, long codigo) {
		this.dataMatric = dataMatric;
		this.status = status;
		this.codigo = codigo;
	}

	public String getDataMatric() {
		return dataMatric;
	}

	public String getStatus() {
		return status;
	}

	public long getCodigo() {
		return codigo;
	}

}
