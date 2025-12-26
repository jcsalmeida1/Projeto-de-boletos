package br.unitins.imobiliaria.controller;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;

import javax.faces.view.ViewScoped;
import javax.inject.Named;
import br.unitins.imobiliaria.aplication.Util;
import br.unitins.imobiliaria.model.Boleto;
import br.unitins.imobiliaria.model.Perfil;
import br.unitins.imobiliria.DAO.BoletoDAO;






@Named
@ViewScoped
public class BoletoController implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 690597866042276940L;
	
	
	private Boleto boleto;
	private List<Boleto> listaBoleto;
	private int tipoFiltro;
	private Perfil filtro;
	
	
	//metodo de buscar de dados no banco de dados

	

	public Perfil getFiltro() {
		return filtro;
	}

	public void setFiltro( Perfil filtro) {
		this.filtro = filtro;
	}

	public List<Boleto> getListaProduto() {
		return listaBoleto;
	}

	public void setListaBoleto(List<Boleto> listaBoleto) {
		this.listaBoleto = listaBoleto;
	}

	public int getTipoFiltro() {
		return tipoFiltro;
	}

	public void setTipoFiltro(int tipoFiltro) {
		this.tipoFiltro = tipoFiltro;
	}

	
	


	public Boleto getBoleto() {
		if(boleto == null) {
			boleto= new Boleto();
		}
		return boleto;
	}
	
	
	
	public void setBoleto(Boleto boleto) {
		this.boleto = boleto;
	}
	
	public void editar(Boleto boleto) {
		setBoleto(boleto.getClone());
		
	}
	
	
	
	
	
	//Metodo para criação de um boleto
	public void incluir() {
		
			BoletoDAO dao = new BoletoDAO();
			
			
			if (dao.incluir(getBoleto())) {
			
				limpar();
				Util.addInfoMessage("Inclusao realizada com sucesso.");
			} else 
				Util.addErrorMessage("Erro ao salvar no banco.");
		}
	
	
	//Metodo para editar um boleto
	public void alterar() {
		BoletoDAO dao = new BoletoDAO();
		
		if (dao.alterar(getBoleto())) {
			limpar();
			Util.addInfoMessage("Alteração realizada com sucesso.");
		} else 
			Util.addErrorMessage("Erro ao alterar os dados no banco.");
	}
	
	
	
	public void excluir() {
		excluir(getBoleto());
		limpar();
	}
	
	//excluir,
	public void excluir(Boleto boleto) {
		BoletoDAO dao = new BoletoDAO();
		if (dao.excluir(boleto.getId())) {
			Util.addInfoMessage("Exclusão realizada com sucesso.");
			listaBoleto = null;
		} else 
			Util.addErrorMessage("Problema ao excluir.");
		
	}
	
	
	//Metodo para consultar todos presentes na base de dados
	public List<Boleto> getListaBoleto() {
		if(listaBoleto == null) {
			BoletoDAO dao = new BoletoDAO();
			listaBoleto = dao.obterTodos();
			
			// verificando se o resultado eh nulo, se sim cria um estrutura vazia.
			if (listaBoleto == null)
				listaBoleto = new ArrayList<Boleto>();
			
		}
		return listaBoleto;
	}
	
	

	
	public List<Boleto> getListaBoletopagos() {
		if(listaBoleto == null) {
			BoletoDAO dao = new BoletoDAO();
			listaBoleto = dao.buscarContaspagas();
			
			// verificando se o resultado eh nulo, se sim cria um estrutura vazia.
			if (listaBoleto == null)
				listaBoleto = new ArrayList<Boleto>();
			
		}
		return listaBoleto;
	}
	public List<Boleto> getListaBoletoDatavencimento() {
		if(listaBoleto == null) {
			BoletoDAO dao = new BoletoDAO();
			listaBoleto = dao.buscarContasDatavencimento();
			
			// verificando se o resultado eh nulo, se sim cria um estrutura vazia.
			if (listaBoleto == null)
				listaBoleto = new ArrayList<Boleto>();
			
		}
		return listaBoleto;
	}
	
	public List<Boleto> getListaBoletonaopagos() {
		if(listaBoleto == null) {
			BoletoDAO dao = new BoletoDAO();
			listaBoleto = dao.buscarContasnaopagas();
			
			// verificando se o resultado eh nulo, se sim cria um estrutura vazia.
			if (listaBoleto == null)
				listaBoleto = new ArrayList<Boleto>();
			
		}
		return listaBoleto;
	}
	
	
			
			
			
		
			
		
	

	
	public Perfil[] getListaBoletos() {
		return Perfil.values();
		
		
		
	}
	
	public void limpar() {
		boleto = null;
		listaBoleto = null;
	}



	

	
	
	
	
	
	

	
	

}
