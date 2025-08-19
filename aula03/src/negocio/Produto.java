package negocio;

public class Produto {
	
	private String nome = "";
	private Estante objEstante = null ;
	private int quantidade = 0;

	
	public Produto() {
		super();
	}

	public Produto(String nome, Estante objEstante, int quantidde) {
		super();
		this.nome = nome;
		this.objEstante = objEstante;
		this.quantidade = quantidde;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Estante getObjEstante() {
		return objEstante;
	}

	public void setObjEstante(Estante objEstante) {
		this.objEstante = objEstante;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	
	
}

