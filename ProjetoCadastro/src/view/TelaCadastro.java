package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import dao.DAO;
import model.Cliente;

import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class TelaCadastro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldNome;
	private JTextField textFieldCpf;
	private JTextField textFieldTelefone;
	private JTextField textFieldPrioridade;
	private JTextField textFieldTipoContato;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaCadastro frame = new TelaCadastro(null);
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
	public TelaCadastro(Cliente clienteSelecionado) {
		setTitle("Cadastrar Contato SOS Connect");
		DAO dao = new DAO();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 586, 391);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(180, 14, 27));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(198, 13, 13));
		panel.setBounds(26, 67, 520, 259);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNome = new JLabel("Nome:");
		lblNome.setForeground(new Color(255, 255, 255));
		lblNome.setFont(new Font("Segoe UI", Font.BOLD, 12));
		lblNome.setBounds(31, 10, 50, 20);
		panel.add(lblNome);
		
		textFieldCpf = new JTextField();
		textFieldCpf.setBounds(31, 94, 210, 20);
		panel.add(textFieldCpf);
		textFieldCpf.setColumns(10);
		
		JLabel lblCpf = new JLabel("CPF:");
		lblCpf.setForeground(new Color(255, 255, 255));
		lblCpf.setBackground(new Color(198, 13, 13));
		lblCpf.setFont(new Font("Segoe UI", Font.BOLD, 12));
		lblCpf.setBounds(31, 72, 44, 12);
		panel.add(lblCpf);
		
		textFieldNome = new JTextField();
		textFieldNome.setBounds(31, 40, 463, 20);
		panel.add(textFieldNome);
		textFieldNome.setColumns(10);
		
		JLabel lblTelefone = new JLabel("Telefone:");
		lblTelefone.setForeground(Color.WHITE);
		lblTelefone.setFont(new Font("Segoe UI", Font.BOLD, 12));
		lblTelefone.setBounds(284, 72, 65, 12);
		panel.add(lblTelefone);
		
		textFieldTelefone = new JTextField();
		textFieldTelefone.setBounds(284, 94, 210, 20);
		panel.add(textFieldTelefone);
		textFieldTelefone.setColumns(10);
		
		JLabel lblPrioridade = new JLabel("Prioridade:");
		lblPrioridade.setForeground(Color.WHITE);
		lblPrioridade.setFont(new Font("Segoe UI", Font.BOLD, 12));
		lblPrioridade.setBounds(31, 126, 75, 12);
		panel.add(lblPrioridade);
		
		textFieldPrioridade = new JTextField();
		textFieldPrioridade.setBounds(31, 148, 210, 20);
		panel.add(textFieldPrioridade);
		textFieldPrioridade.setColumns(10);
		
		JLabel lblTipoContato = new JLabel("Tipo de Contato:");
		lblTipoContato.setForeground(Color.WHITE);
		lblTipoContato.setFont(new Font("Segoe UI", Font.BOLD, 12));
		lblTipoContato.setBounds(284, 124, 102, 12);
		panel.add(lblTipoContato);
		
		textFieldTipoContato = new JTextField();
		textFieldTipoContato.setBounds(284, 148, 210, 20);
		panel.add(textFieldTipoContato);
		textFieldTipoContato.setColumns(10);
		
		JButton btnIncluir = new JButton(clienteSelecionado==null?"Incluir":"Alterar");
		btnIncluir.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnIncluir.setBounds(380, 212, 110, 21);
		panel.add(btnIncluir);
		
		JButton btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dao.excluirCliente(clienteSelecionado.getId());
			}
		});
		btnExcluir.setFont(new Font("Segoe UI", Font.BOLD, 13));
		btnExcluir.setBounds(31, 213, 110, 20);
		panel.add(btnExcluir);
		
		JLabel lblNewLabel = new JLabel("Cadastrar Contato");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblNewLabel.setBounds(122, 10, 313, 30);
		contentPane.add(lblNewLabel);
		btnIncluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//String id, String nome, String cpf, String telefone, String prioridade, String tipoContato
				Cliente cliente = new Cliente(null, textFieldNome.getText(), textFieldCpf.getText(), 
						textFieldTelefone.getText(), textFieldPrioridade.getText(), textFieldTipoContato.getText());
				if (clienteSelecionado == null) {
				dao.cadastrarCliente(cliente); //aqui foi possivel conectar o botão de cadastrar um novo contato
			}else {
				dao.alterarCliente(clienteSelecionado.getId(), cliente);
			}
		}
		});

		if(clienteSelecionado!=null) {
			preencherCampos(clienteSelecionado);
		}
	}
	private void preencherCampos(Cliente clienteSelecionado) {
		textFieldNome.setText(clienteSelecionado.getNome());
		textFieldCpf.setText(clienteSelecionado.getCpf());
		textFieldTelefone.setText(clienteSelecionado.getTelefone());
		textFieldPrioridade.setText(clienteSelecionado.getPrioridade());
		textFieldTipoContato.setText(clienteSelecionado.getTipoContato());
	}
}
