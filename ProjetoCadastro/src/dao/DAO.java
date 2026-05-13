package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import controller.Conexao;
import model.Cliente;
import model.Usuario;

public class DAO {
	private static PreparedStatement preparedStatement = null;
	private static ResultSet resultSet = null;
	
	private static String CADASTRAR_CLIENTE = " INSERT INTO CLIENTE "
			+ "(ID, NOME, CPF, TELEFONE, PRIORIDADE, TIPOCONTATO)"
			+ " VALUES (NULL, ?, ?, ?, ?, ? )";
	
	private static String CONSULTAR_CLIENTE = " SELECT * FROM CLIENTE "
			+ " WHERE ID = ? ";
	
	private static String ALTERAR_CLIENTE = "UPDATE CLIENTE SET"
			+ " NOME = ?, CPF = ?, TELEFONE = ?, PRIORIDADE = ?, TIPOCONTATO = ?"
			+" WHERE ID = ?";
	
	private static String EXCLUIR_CLIENTE = "DELETE FROM CLIENTE"
			+" WHERE ID = ?";
	
	private static String LISTAR_CLIENTES = " SELECT * FROM CLIENTE"
			+" WHERE 1=1";
	
	private static String CONSULTAR_USUARIO = "SELECT USUARIO, SENHA"
			+ "(ID, NOME, CPF, TELEFONE, PRIORIDADE, TIPOCONTATO)" 
			+ " FROM USUARIO "
			+ " WHERE USUARIO = ? "
			+ " AND SENHA = ? ";
	
	public DAO() {
		
	}
	
	public void cadastrarCliente(Cliente cliente) {
		Connection connection = Conexao.getInstancia().abrirConexao();
		
		String query = CADASTRAR_CLIENTE;
		try {
			preparedStatement = connection.prepareStatement(query);
			int i = 1;
			
			// NOME, CPF, TELEFONE, PRIORIDADE, TIPOCONTATO
			preparedStatement.setString(i++, cliente.getNome());
			preparedStatement.setString(i++, cliente.getCpf());
			preparedStatement.setString(i++, cliente.getTelefone());
			preparedStatement.setString(i++, cliente.getPrioridade());
			preparedStatement.setString(i++, cliente.getTipoContato());
			
			preparedStatement.execute();
			connection.commit();
			
			JOptionPane.showInternalMessageDialog(null, "Contato incluido com sucesso!");
		} catch (SQLException e) {
			e.printStackTrace();	
		} finally {
			fecharConexao();
		}
		
		
	}
		
		
		public Cliente consultarCliente(String id) throws Exception {	
		Connection connection = Conexao.getInstancia().abrirConexao();
		Cliente cliente = null;
		String query = CONSULTAR_CLIENTE;
		try {
			preparedStatement = connection.prepareStatement(query);
			int i = 1;
			
			// NOME, CPF, TELEFONE, PRIORIDADE, TIPOCONTATO
			preparedStatement.setString(i++, id);
			
			resultSet = preparedStatement.executeQuery();
			while (resultSet.next()) {
				/*String id, String nome, String cpf, String telefone, String tipoContato, String prioridade*/
				cliente = new Cliente(resultSet.getString("ID"),
								resultSet.getString("nome"),
								resultSet.getString("cpf"),
								resultSet.getString("telefone"),
								resultSet.getString("prioridade"),
								resultSet.getString("tipoContato"));
						
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			
		} finally {
			fecharConexao();
		}
		if(cliente == null) {
			JOptionPane.showInternalMessageDialog(null, "Não foi possível localizar o contato selecionado!", "", JOptionPane.WARNING_MESSAGE);
			throw new Exception("Não foi possível localizar o contato selecionado");
		}
		return cliente;
	}
		
		public void alterarCliente(String id, Cliente cliente) {
			Connection connection = Conexao.getInstancia().abrirConexao();
			
			String query = ALTERAR_CLIENTE;
			try {
				preparedStatement = connection.prepareStatement(query);
				int i = 1;
				
				preparedStatement.setString(i++, cliente.getNome());
				preparedStatement.setString(i++, cliente.getCpf());
				preparedStatement.setString(i++, cliente.getTelefone());
				preparedStatement.setString(i++, cliente.getPrioridade());
				preparedStatement.setString(i++, cliente.getTipoContato());
				preparedStatement.setString(i++, id);
				
				preparedStatement.execute();
				connection.commit();
				
				JOptionPane.showInternalMessageDialog(null, "Contato alterado com sucesso!");
			} catch (SQLException e) {
				e.printStackTrace();
				
			} finally {
				fecharConexao();
			}
		}
		
		public void excluirCliente(String id) {
			Connection connection = Conexao.getInstancia().abrirConexao();
			
			String query = EXCLUIR_CLIENTE;
			try {
				
				preparedStatement = connection.prepareStatement(query);
				int i = 1;
				
				preparedStatement.setString(i++, id);
				
				preparedStatement.execute();
				connection.commit();
				
				JOptionPane.showInternalMessageDialog(null, "Contato excluído com sucesso!");
			} catch (SQLException e) {
				e.printStackTrace();
				
			} finally {
				fecharConexao();
			}
		}
		
		public ArrayList<Cliente> listarClientes() throws Exception {	
			Connection connection = Conexao.getInstancia().abrirConexao();
			ArrayList<Cliente> clientes = new ArrayList<>();
			String query = LISTAR_CLIENTES; /*CLIENTES*/
			try {
				preparedStatement = connection.prepareStatement(query);
				
				resultSet = preparedStatement.executeQuery();
				while (resultSet.next()) {
					/*String id, String nomeCompleto, String cpf, String telefone, String tipoContato, String prioridade*/
					clientes.add( new Cliente(resultSet.getString("ID"),
									resultSet.getString("NOME"),
									resultSet.getString("CPF"),
									resultSet.getString("TELEFONE"),
									resultSet.getString("PRIORIDADE"),
									resultSet.getString("TIPOCONTATO")));
							
				}
				
			} catch (SQLException e) {
				e.printStackTrace();
				
			} finally {
				fecharConexao();
			}
			if(clientes.size() < 0) {
				JOptionPane.showInternalMessageDialog(null, "Não há contatos cadastrados!", "", JOptionPane.WARNING_MESSAGE);
				throw new Exception("Não há contatos cadastrados");
			}
			return clientes;
		}
		
		public Usuario consultarUsuario(String nomeUsuario, String senhaCriptografada) throws Exception {	
			Connection connection = Conexao.getInstancia().abrirConexao();
			Usuario usuario = null;
			String query = CONSULTAR_USUARIO;
			try {
				preparedStatement = connection.prepareStatement(query);
				int i = 1;
				
				
				preparedStatement.setString(i++, nomeUsuario);
				preparedStatement.setString(i++, senhaCriptografada);
				
				resultSet = preparedStatement.executeQuery();
				while (resultSet.next()) {
					/*String id, String nomeCompleto, String cpf, String telefone, String tipoContato, String prioridade*/
					usuario = new Usuario(resultSet.getInt("ID"),
									resultSet.getString("USUARIO"),
									resultSet.getString("SENHA"));
									
				}
				
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
			} finally {
				fecharConexao();
			}
			if(usuario == null) {
				JOptionPane.showInternalMessageDialog(null, "Não foi possível localizar o usuário selecionado!", "", JOptionPane.WARNING_MESSAGE);
				throw new Exception("Não foi possível localizar o usuário selecionado");
			}
			return usuario;
		}
	
	private void fecharConexao() {
		
			try {
				if(resultSet != null) {
				resultSet.close();
			}
				if(preparedStatement != null) {
					preparedStatement.close();
				}
				Conexao.getInstancia().fecharConexao();;
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

