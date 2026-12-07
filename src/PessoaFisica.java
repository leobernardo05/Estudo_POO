
public class PessoaFisica extends Pessoa {
	private String nome;
	private String CPF;
	private String RG;
	
	public PessoaFisica(String nome, String cPF, String rG) {
		super();
		this.nome = nome;
		CPF = cPF;
		RG = rG;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCPF() {
		return CPF;
	}
	public void setCPF(String cPF) {
		CPF = cPF;
	}
	public String getRG() {
		return RG;
	}
	public void setRG(String rG) {
		RG = rG;
	}
	
	

}
