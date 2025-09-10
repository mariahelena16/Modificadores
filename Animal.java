package Modificadores;

class Animal {
	private String nome;
	private String cor;
	private String tamanho;
	private String peso;
	private String raca;

	protected String getNome() {
		return nome;

	}

	protected void serNome(String nome) {
		this.nome = nome;
	}

	protected String getCor() {
		return cor;

	}

	protected void serCor(String cor) {
		this.cor = cor;
	}

	protected String getTamanho() {
		return tamanho;

	}

	protected void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	protected String getPeso() {
		return peso;

	}

	protected void serPeso(String peso) {
		this.peso = peso;
	}

	protected String getRaca() {
		return raca;

	}

	protected void serRaca(String raca) {
		this.raca = raca;
	}
}
