package br.unitins.imobiliaria.model;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Boleto implements Cloneable {
	
	
	
	private Integer id;
	private Perfil perfil;
	private LocalDate datavencimento;
	private LocalDate datainicio;
	
	
	
	
	
	public Boleto getClone() {
		try {
			return (Boleto) super.clone();
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}

		return null;
	}

	
	
	
	
	
	
	
	
	

	
	
	
	public LocalDate getDatavencimento() {
		return datavencimento;
	}
	public void setDatavencimento(LocalDate datavencimento) {
		this.datavencimento = datavencimento;
	}
	public Perfil getPerfil() {
		return perfil;
	}
	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}
	public LocalDate getDatainicio() {
		return datainicio;
	}
	public void setDatainicio(LocalDate datainicio) {
		this.datainicio = datainicio;
	}

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	
	
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Boleto other = (Boleto) obj;
		return Objects.equals(id, other.id);
	}

	
	
	
	
	
	
	
	

}
