package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.Criptografia;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.HeadlessException;

import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.security.NoSuchAlgorithmException;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;

public class TelaLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldUsuario;
	private JPasswordField password;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaLogin frame = new TelaLogin();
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
	public TelaLogin() {
		setOpacity(1.0f);
		setTitle("SOS connect/login");
		setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 10));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 707, 525);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(180, 14, 27));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(198, 13, 13));
		panel.setBounds(69, 27, 562, 416);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("SOSCONNECT");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblNewLabel.setBounds(87, 195, 393, 53);
		panel.add(lblNewLabel);
		
		textFieldUsuario = new JTextField();
		textFieldUsuario.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textFieldUsuario.setBounds(119, 258, 372, 26);
		panel.add(textFieldUsuario);
		textFieldUsuario.setColumns(10);
		
		JButton btnLogin = new JButton("Entrar");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Criptografia criptografia = new Criptografia(password.getText(), Criptografia.MD5);
				try {
					System.out.print(criptografia.criptografar());
				} catch (NoSuchAlgorithmException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				if (textFieldUsuario.getText()!=null && /*Serve para saber se tenho informações nesses campos ou seja se está todo preenchido e é um método que vai conversar como banco de dados*/ 
						!textFieldUsuario.getText().isEmpty() &&
						password.getText()!=null &&
						!password.getText().isEmpty()) { 
					try {
						if(criptografia.criptografar().equals("E10ADC3949BA59ABBE56E057F20F883E")) { /*Senha: 123456*/
						JOptionPane.showMessageDialog(btnLogin, "Informações Válidas");
						
						TelaPrincipal telaPrincipal = new TelaPrincipal(); /*Aqui é onde eu fiz a ligação das duas telas*/
						telaPrincipal.setVisible(true); /*Aqui é onde eu fiz a ligação das duas telas*/
						telaPrincipal.setLocationRelativeTo(telaPrincipal);
						dispose();/*Isso serve para fechar a tela ao entrar na outra*/
}else {
						JOptionPane.showMessageDialog(btnLogin, "Senha incorreta!", "Aviso", JOptionPane.WARNING_MESSAGE); /*Serve para se não forem preenchidos algum dos campos*/
}
					} catch (HeadlessException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (NoSuchAlgorithmException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
			}
		}});
		btnLogin.setBackground(new Color(33, 52, 143));
		btnLogin.setForeground(Color.WHITE);
		btnLogin.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnLogin.setBounds(204, 364, 170, 26);
		panel.add(btnLogin);
		
		ImageIcon imagem = new ImageIcon(getClass().getResource("logo1.png"));
		panel.setLayout(null);
		JLabel lblImagem = new JLabel(imagem);
		lblImagem.setBounds(181, 31, 193, 201);
		panel.add(lblImagem);
		
		password = new JPasswordField();
		password.setToolTipText("");
		password.setBounds(119, 305, 372, 26);
		panel.add(password);
		
		JLabel lblNewLabel_1 = new JLabel("Usuario:");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setBackground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblNewLabel_1.setBounds(45, 258, 78, 21);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Senha:");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setFont(new Font("Segoe UI", Font.BOLD, 15));
		lblNewLabel_2.setBounds(56, 301, 58, 26);
		panel.add(lblNewLabel_2);

		}
	}
