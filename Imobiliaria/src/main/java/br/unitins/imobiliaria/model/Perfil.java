package br.unitins.imobiliaria.model;

public enum Perfil {
	
	PENDENTE(1,"Pendente"),
	APROVADO(2,"APROVADO");
	private int id;
	private String label;
	
	Perfil(int id ,String label){
		
		this.id=id;
		this.label=label;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}
	
	public static Perfil valueOf(int id) {
		for (Perfil perfil : Perfil.values()) {
			if (perfil.getId() == id)
				return perfil;
		}
		return null;
	}
	
	
	
	
	
	
	

}
