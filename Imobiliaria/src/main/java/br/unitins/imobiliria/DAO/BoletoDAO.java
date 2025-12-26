package br.unitins.imobiliria.DAO;


import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.unitins.imobilaria.connection.Conn;
import br.unitins.imobiliaria.model.Boleto;
import br.unitins.imobiliaria.model.Perfil;







public class BoletoDAO implements DAO<Boleto> {
	
	

//Meto de incluir informações na base de dados
	@Override
	public boolean incluir(Boleto boleto) {
		Connection conn = DAO.getConnection();
		if (conn == null) 
			return false;
		
		boolean resultado = true;
		
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO boletos ( ");
		sql.append("  datavencimento, ");
		sql.append("  datainicio, ");
		sql.append("  perfilpag ");
		sql.append(") VALUES (");
		sql.append("  ?,  ");
		sql.append("  ?,  ");
		sql.append("  ?  ");
		sql.append(") ");
		
		PreparedStatement stat = null;
		try {
			stat = conn.prepareStatement(sql.toString(), Statement.RETURN_GENERATED_KEYS);
			
			
			stat.setDate(1, boleto.getDatavencimento() == null ? null : Date.valueOf(boleto.getDatavencimento()));
			stat.setDate(2, boleto.getDatainicio() == null ? null : Date.valueOf(boleto.getDatainicio()));
			if (boleto.getPerfil() == null)
				stat.setObject(3, null);
			else
				stat.setInt(3, boleto.getPerfil().getId());
		
		
			
			stat.execute();
			
		
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
			resultado = false;
		} finally {
			try {
				stat.close();
			} catch (SQLException e) {
			}
			try {
				conn.close();
			} catch (SQLException e) {
			}
		}
		return resultado;
	
		
	}
	@Override
	public boolean alterar(Boleto boleto) {
		Connection conn = Conn.getConnection();
		if (conn == null) 
			return false;
		
		boolean resultado = true;
		
		StringBuffer sql = new StringBuffer();
		sql.append(" UPDATE boletos SET ");
		sql.append("  datavencimento = ?, ");
		sql.append("  datainicio = ? ");
		sql.append(" WHERE ");
		sql.append("  idboleto = ? ");
		
		PreparedStatement stat = null;
		try {
			stat = conn.prepareStatement(sql.toString());
		
			stat.setDate(1, boleto.getDatavencimento() == null ? null : Date.valueOf(boleto.getDatavencimento()));
			stat.setDate(2, boleto.getDatainicio() == null ? null : Date.valueOf(boleto.getDatainicio()));
			if (boleto.getPerfil() == null)
				stat.setObject(3, null);
			else
				stat.setInt(3, boleto.getPerfil().getId());
		
			
			
			
	
			
			
			stat.execute();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
			resultado = false;
		} finally {
			try {
				stat.close();
			} catch (SQLException e) {
			}
			try {
				conn.close();
			} catch (SQLException e) {
			}
		}
		return resultado;
	}
	//Metodo para exclui informações da minha base de dados

	@Override
	public boolean excluir(Integer id) {
		Connection conn = DAO.getConnection();
		
		
		
		

		if (conn == null) 
			return false;
		
		boolean resultado = true;
		
		StringBuffer sql = new StringBuffer();
		sql.append("DELETE FROM boletos WHERE idboleto = ? ");
		
		PreparedStatement stat = null;
		try {
			stat = conn.prepareStatement(sql.toString());
			stat.setInt(1, id);
			
			stat.execute();
			
		} catch (SQLException e) {
			e.printStackTrace();
			resultado = false;
		} finally {
			try {
				stat.close();
			} catch (SQLException e) {
			}
			try {
				conn.close();
			} catch (SQLException e) {
			}
		}
		return resultado;
	}

	@Override
	public List<Boleto> obterTodos() {
	Connection conn = Conn.getConnection();
		
		List<Boleto> listaBoleto = new ArrayList<Boleto>();
		
		if (conn == null) 
			return null;
			
		ResultSet rs = null;
		try {
			StringBuffer sql = new StringBuffer();
			sql.append("SELECT ");
			sql.append("  b.idboleto, ");
			sql.append("  b.datavencimento, ");
			sql.append("  b.datainicio, ");
			sql.append("  b.perfilpag ");
			sql.append("    FROM    ");
			sql.append(" boletos b ");
			sql.append("ORDER BY ");
			sql.append("  b.idboleto ");
			
			rs = conn.createStatement().executeQuery(sql.toString());
			while(rs.next()) {
				Boleto boleto = new Boleto();
				boleto.setId(rs.getInt("idboleto"));
				Date data= rs.getDate("datavencimento");
				if(data == null) {
					boleto.setDatavencimento(null);
				}else
					boleto.setDatavencimento(data.toLocalDate());
				Date data1=rs.getDate("datainicio");
				if(data1 == null) {
					boleto.setDatainicio(null);
				}else
					boleto.setDatainicio(data1.toLocalDate());
				
				boleto.setPerfil(Perfil.valueOf(rs.getInt("perfilpag")));
			
	
				listaBoleto.add(boleto);
			}
			
		} catch (SQLException e) {
			listaBoleto = null;
			e.printStackTrace();
		} finally {
			try {
				rs.close();
			} catch (SQLException e) {
			}
			try {
				conn.close();
			} catch (SQLException e) {
			}
		}
		
		return listaBoleto;
	}
	
	
	
	//Metodo de buscar da minha base de dados
	
	
	
	
	
	public List<Boleto> buscarContaspagas() {

		
		Connection conn = Conn.getConnection();
		
		List<Boleto> listaBoleto = new ArrayList<Boleto>();
		
		if (conn == null) 
			return null;
			
		ResultSet rs = null;
		try {
			StringBuffer sql = new StringBuffer();
			sql.append("SELECT ");
			sql.append("  b.idboleto, ");
			sql.append("  b.datavencimento, ");
			sql.append("  b.datainicio, ");
			sql.append("  b.perfilpag ");
			sql.append("    FROM    ");
			sql.append(" boletos b ");
			sql.append(" where ");
			sql.append(" b.perfilpag = 2 ");
			
			rs = conn.createStatement().executeQuery(sql.toString());
			while(rs.next()) {
				Boleto boleto = new Boleto();
				boleto.setId(rs.getInt("idboleto"));
				Date data= rs.getDate("datavencimento");
				if(data == null) {
					boleto.setDatavencimento(null);
				}else
					boleto.setDatavencimento(data.toLocalDate());
				Date data1=rs.getDate("datainicio");
				if(data1 == null) {
					boleto.setDatainicio(null);
				}else
					boleto.setDatainicio(data1.toLocalDate());
				
				boleto.setPerfil(Perfil.valueOf(rs.getInt("perfilpag")));
			
	
				listaBoleto.add(boleto);
			}
			
		} catch (SQLException e) {
			listaBoleto = null;
			e.printStackTrace();
		} finally {
			try {
				rs.close();
			} catch (SQLException e) {
			}
			try {
				conn.close();
			} catch (SQLException e) {
			}
		}
		
		return listaBoleto;
		
		
	}
	
	public List<Boleto> buscarContasnaopagas() {
		
		
		Connection conn = Conn.getConnection();
		
		List<Boleto> listaBoleto = new ArrayList<Boleto>();
		
		if (conn == null) 
			return null;
		
		ResultSet rs = null;
		try {
			StringBuffer sql = new StringBuffer();
			sql.append("SELECT ");
			sql.append("  b.idboleto, ");
			sql.append("  b.datavencimento, ");
			sql.append("  b.datainicio, ");
			sql.append("  b.perfilpag ");
			sql.append("    FROM    ");
			sql.append(" boletos b ");
			sql.append(" where ");
			sql.append(" b.perfilpag = 1 ");
			
			rs = conn.createStatement().executeQuery(sql.toString());
			while(rs.next()) {
				Boleto boleto = new Boleto();
				boleto.setId(rs.getInt("idboleto"));
				Date data= rs.getDate("datavencimento");
				if(data == null) {
					boleto.setDatavencimento(null);
				}else
					boleto.setDatavencimento(data.toLocalDate());
				Date data1=rs.getDate("datainicio");
				if(data1 == null) {
					boleto.setDatainicio(null);
				}else
					boleto.setDatainicio(data1.toLocalDate());
				
				boleto.setPerfil(Perfil.valueOf(rs.getInt("perfilpag")));
				
				
				listaBoleto.add(boleto);
			}
			
		} catch (SQLException e) {
			listaBoleto = null;
			e.printStackTrace();
		} finally {
			try {
				rs.close();
			} catch (SQLException e) {
			}
			try {
				conn.close();
			} catch (SQLException e) {
			}
		}
		
		return listaBoleto;
		
		
	}
	
	
public List<Boleto> buscarContasDatavencimento() {
		
		
		Connection conn = Conn.getConnection();
		
		List<Boleto> listaBoleto = new ArrayList<Boleto>();
		
		if (conn == null) 
			return null;
		
		ResultSet rs = null;
		try {
			StringBuffer sql = new StringBuffer();
			sql.append("SELECT ");
			sql.append("  b.idboleto, ");
			sql.append("  b.datavencimento, ");
			sql.append("  b.datainicio, ");
			sql.append("  b.perfilpag ");
			sql.append("    FROM    ");
			sql.append(" boletos b ");
			sql.append(" order by b.datavencimento ");
		
			
			rs = conn.createStatement().executeQuery(sql.toString());
			while(rs.next()) {
				Boleto boleto = new Boleto();
				boleto.setId(rs.getInt("idboleto"));
				Date data= rs.getDate("datavencimento");
				if(data == null) {
					boleto.setDatavencimento(null);
				}else
					boleto.setDatavencimento(data.toLocalDate());
				Date data1=rs.getDate("datainicio");
				if(data1 == null) {
					boleto.setDatainicio(null);
				}else
					boleto.setDatainicio(data1.toLocalDate());
				
				boleto.setPerfil(Perfil.valueOf(rs.getInt("perfilpag")));
				
				
				listaBoleto.add(boleto);
			}
			
		} catch (SQLException e) {
			listaBoleto = null;
			e.printStackTrace();
		} finally {
			try {
				rs.close();
			} catch (SQLException e) {
			}
			try {
				conn.close();
			} catch (SQLException e) {
			}
		}
		
		return listaBoleto;
		
		
	}
	
	
	
	
	

	
	
	
	
	
	

}
