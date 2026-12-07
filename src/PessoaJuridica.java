
public class PessoaJuridica extends Pessoa{
	private String razaoSocial;
	private String CNPJ;
	private String IE;
	
	public PessoaJuridica(String razaoSocial, String cNPJ, String iE) {
		super();
		this.razaoSocial = razaoSocial;
		CNPJ = cNPJ;
		IE = iE;
	}

	public String getRazaoSocial() {
		return razaoSocial;
	}
	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}
	public String getCNPJ() {
		return CNPJ;
	}
	public void setCNPJ(String cNPJ) {
		CNPJ = cNPJ;
	}
	public String getIE() {
		return IE;
	}
	public void setIE(String iE) {
		IE = iE;
	}
	
	
	
}
