package metodoConstrutor;

public class ConstrutorConsulta {

	public static void main(String[] args) {
		Consulta consulta1 = new Consulta("Eduardo", "Luís", "7 de outubro de 2025");
		Consulta consulta2 = new Consulta("29 de setembro de 2025", "Cardoso");
		Consulta consulta3 = new Consulta("Alisson", "João", "2 de agosto de 2025");
		
		System.out.println("-------------");
		System.out.println("Consulta 1");
		System.out.println("Nome do dentista : " + consulta1.getNomePaciente());
		System.out.println("Nome do paciente : " + consulta1.getNomeDentista());
		System.out.println("Data da consulta : " + consulta1.getData());
		System.out.println("-------------");
		System.out.println("Consulta 2");
		System.out.println("Nome do dentista : " + consulta2.getNomePaciente());
		System.out.println("Data da consulta : " + consulta2.getData());
		System.out.println("-------------");
		System.out.println("Consulta 3");
		System.out.println("Data da consulta : " + consulta3.getData());
		System.out.println("-------------");
		
		

	}

}
