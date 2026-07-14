package model;

public class Raca {
	
	private int id;
	private String nome;
	private String caracteristicas;
	
	public Raca(int id, String nome, String caracteristicas) {
		this.id = id;
		this.nome = nome;
		this.caracteristicas = caracteristicas;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCaracteristicas() {
		return caracteristicas;
	}
	public void setCaracteristicas(String caracteristicas) {
		this.caracteristicas = caracteristicas;
	}

}
