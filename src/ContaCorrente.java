
/*
 * Classe que representa uma Conta Corrente
 * no sistema bancário
 */

public class ContaCorrente {
	
	//atributos
	private String numero;	
	private double saldo;
	private Pessoa cliente;
	
	public ContaCorrente(Pessoa cliente) {
		this.cliente = cliente;
		this.saldo = 0;
		this.numero = "";
	}
	
	public String getNumero() {
		return this.numero;
	}
	
	public void setNumero(String numero) {
		if (numero !=null &&
				!numero.isEmpty()) {
			/* modifico o atributo de
			 * numero, apenas se o parametro
			 * numero passar nas regras de 
			 * validação 
			 */
			this.numero = numero;
		} else {
			System.err.println("O numero da conta não pode ser nulo ou vazio");
		}
	}
	
	
	public double getSaldo() {
		return saldo;
	}
	
	
	public Pessoa getCliente() {
		return cliente;
	}
	
	public void setCliente(Pessoa cliente) {
		if (cliente != null) {
			this.cliente = cliente;
		} else {
			System.err.println("Cliente da conta não pode ser nulo");
		}
	}
	
	//nome: depositar
	//lista de parametros: <double>
	public void depositar (double valor) {
		if (valor > 0) {
			this.saldo = this.saldo + valor;
		} else {
			System.err.println("O valor a ser deposito precisa ser maior que zero");
		}
	}
	
	//nome: depositar
	//lista de parâmetros: <int, int>
	public void depositar (int reais, int centavos) {
		if (reais > 0 || centavos > 0) {
			this.saldo = this.saldo + reais;
			this.saldo = this.saldo + (centavos/100.0);
		} else {
			System.err.println("O valor a ser deposito precisa ser maior que zero");
		}
	}
	
	public void sacar (double valor) 
	throws SaldoInsuficienteException{
		if (valor <= this.saldo) {
			this.saldo = this.saldo - valor;
		} else {
			/* Estou instanciando um objeto do tipo
			 * SaldoInsuficienteException
			 * e estou lançando uma exceção
			 * desse tipo
			 */
			throw new SaldoInsuficienteException();
		}
	}
	
	//public boolean equals (ContaCorrente) {
		
	//}
	
	//metodos
	

}

