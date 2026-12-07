
public class Sistema {
	
	
	public static void main (String []args) {
		//declarado o objeto cliente1 do tipo Cliente
		Pessoa cliente1 = null;
		
		//instanciado um objeto do tipo cliente 
		//e atribuido à cliente1
		cliente1 = new PessoaFisica("Jose da Silva",
				"123.456.789-00", "445566");

		Pessoa cliente2 = null;
		cliente2 = new PessoaJuridica("Coca Cola ME", 
				"77.7878.878.0001-00", "65489");

		System.out.println(cliente1);
		System.out.println(cliente2);
		
		if (cliente1 instanceof PessoaFisica) {
			PessoaFisica pf = (PessoaFisica)cliente1;
			System.out.println("Nome do Cliente: "+pf.getNome());
		}
		
		ContaCorrente c1 = new ContaCorrente(cliente1);
		
		System.out.println("Saldo da Conta c1: "+c1.getSaldo());
		c1.depositar(1600.0);
		System.out.println("Saldo da Conta c1: "+c1.getSaldo());
		c1.depositar(158, 65);
		System.out.println("Saldo da Conta c1: "+c1.getSaldo());
		try {
			c1.sacar(350.00);
			System.out.println("Saque efetuado com sucesso");
			System.out.println("Saldo da Conta c1: "+c1.getSaldo());
			c1.sacar(2000.00);
		} catch (SaldoInsuficienteException ex) {
			System.err.println("O saldo não é sufiente para o saque");
		}
		
		System.out.println("Saldo da Conta c1: "+c1.getSaldo());
	}

}
