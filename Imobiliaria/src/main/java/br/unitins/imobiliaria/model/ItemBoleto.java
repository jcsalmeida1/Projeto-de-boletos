package br.unitins.imobiliaria.model;

import java.time.LocalDate;
import java.util.Objects;

public class ItemBoleto {
	private Integer id;
	private LocalDate Datavencimento;
	private Boleto boleto;
	private Perfil perfil;
	
	
	
	
	
	@Override
	public int hashCode() {
		return Objects.hash(boleto);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ItemBoleto other = (ItemBoleto) obj;
		return Objects.equals(boleto, other.boleto);
	}
	public Boleto getBoleto() {
		return boleto;
	}
	public void setBoleto(Boleto boleto) {
		this.boleto = boleto;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public LocalDate getDatavencimento() {
		return Datavencimento;
	}
	public void setDatavencimento(LocalDate datavencimento) {
		Datavencimento = datavencimento;
	}
	public Perfil getPerfil() {
		return perfil;
	}
	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}
	
	
	
	

}
