package metodoConstrutor;

public class Consulta {
	private String nomeDentista;
	private String nomePaciente;
	private String data;
	
	public Consulta() {
		nomeDentista = "Não informado";
		nomePaciente = "Não informado";
		data = "Não informado";
	}

	public Consulta(String nomeDentista, String nomePaciente, String data) {
		this.data = data;
		this.nomePaciente = nomePaciente;
		this.nomeDentista = nomeDentista;
	}

	public Consulta(String data, String nomePaciente) {
		this.data = data;
		this.nomePaciente = nomePaciente;

	}

	public Consulta(String nomeDentista) {
		this.nomeDentista = nomeDentista;
	}

	public String getNomeDentista() {
		return nomeDentista;

	}

	public void setNomeDentista(String nomeDentista) {
		this.nomeDentista = nomeDentista;

	}

	public String getNomePaciente() {
		return nomePaciente;
	}

	public void setNomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

}
