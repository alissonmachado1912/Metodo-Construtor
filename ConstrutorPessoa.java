package metodoConstrutor;

public class ConstrutorPessoa {

	public static void main(String[] args) {
		Pessoa jogador1 = new Pessoa();
		Pessoa jogador2 = new Pessoa("Messi", 39);
		Pessoa jogador3 = new Pessoa("Neymar", 33);
		Pessoa jogador4 = new Pessoa("Vitor Roque", 22);
		
		
		System.out.println(jogador1.getNome());
		System.out.println(jogador1.getIdade());
		System.out.println("-------------");
		System.out.println(jogador2.getNome());
		System.out.println(jogador2.getIdade());
		System.out.println("-------------");
		System.out.println(jogador3.getNome());
		System.out.println(jogador3.getIdade());
		System.out.println("-------------");
		System.out.println(jogador4.getNome());
		System.out.println(jogador4.getIdade());


	}

}
