package view;

import java.awt.EventQueue;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import dao.DAO;
import model.Cliente;
import model.ModeloTabela;

import javax.swing.JScrollPane;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;

public class TelaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTable table;
	private ArrayList<Cliente> clientes;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaPrincipal frame = new TelaPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public TelaPrincipal() {
		setTitle("Agenda de contatos");
		DAO dao = new DAO();
		try {
			clientes = dao.listarClientes();
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 732, 512);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(198, 13, 13));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaCadastro telaCadastro = new TelaCadastro(null);
				telaCadastro.setLocationRelativeTo(telaCadastro);
				telaCadastro.setDefaultCloseOperation(DISPOSE_ON_CLOSE); //Esse código faz com que feche somente a tela de cadastro
				telaCadastro.setVisible(true); //Acesso da tela pricipal para a tela de cadastro
			}
		});
		btnCadastrar.setBounds(31, 99, 106, 30);
		contentPane.add(btnCadastrar);
		
		textField = new JTextField();
		textField.setBounds(174, 102, 505, 26);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(31, 173, 661, 262);
		contentPane.add(scrollPane);
		
		ModeloTabela modeloTabela = new ModeloTabela(clientes);
		
		table = new JTable();
		table.setModel(modeloTabela);
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(e.getButton()==1) {
					try {
					Cliente clienteSelecionado = dao.consultarCliente(modeloTabela.getValueAt(table.getSelectedRow(),0).toString());
					TelaCadastro telaCadastro = new TelaCadastro(clienteSelecionado);
					telaCadastro.setLocationRelativeTo(telaCadastro);
					telaCadastro.setDefaultCloseOperation(DISPOSE_ON_CLOSE); //Esse código faz com que feche somente a tela de cadastro
					telaCadastro.setVisible(true); //Acesso da tela pricipal para a tela de cadastro
					}catch (Exception e1) {
						e1.printStackTrace();
					}
				}
			}
		});
		scrollPane.setViewportView(table);
		
			
		JLabel lblNewLabel = new JLabel("Cadastro de Contatos de Emergência");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblNewLabel.setBounds(105, 21, 486, 45);
		contentPane.add(lblNewLabel);
		
		JLabel lbllogo = new JLabel("");
		lbllogo.setIcon(new ImageIcon("C:\\Users\\natal\\Downloads\\adicionar-usuario (1).png"));
		lbllogo.setBounds(19, 10, 71, 64);
		contentPane.add(lbllogo);
		
		JLabel lblNewLabel_2 = new JLabel("Cadastre e gerencie seus contatos de emergência");
		lblNewLabel_2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setBounds(111, 66, 369, 19);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Mantenha seus contatos sempre atualizados para garantir sua segurança.");
		lblNewLabel_3.setFont(new Font("Segoe UI", Font.PLAIN, 9));
		lblNewLabel_3.setForeground(new Color(255, 255, 255));
		lblNewLabel_3.setBounds(186, 447, 474, 18);
		contentPane.add(lblNewLabel_3);

	}
}
