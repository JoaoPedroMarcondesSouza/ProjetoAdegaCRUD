package com.adega.view;

import com.adega.controle.LoginControl;
import com.adega.modelo.User;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField txtLogin;
    private JPasswordField txtSenha;
    private JButton btnLogin;
    private JLabel lblMensagem;
    private LoginControl loginControle;

    public LoginView() {
        super("Login - Adega CRUD");
        loginControle = new LoginControl();
        initComponents();
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        Container container = getContentPane();
        container.setLayout(new GridLayout(4, 2, 10, 10));

        txtLogin = new JTextField();
        txtSenha = new JPasswordField();
        btnLogin = new JButton("Entrar");
        lblMensagem = new JLabel("");
        lblMensagem.setForeground(Color.RED);

        JButton btnCadastrarNovo = new JButton("Cadastrar Novo Usuário");

        container.add(new JLabel("Login:"));
        container.add(txtLogin);

        container.add(new JLabel("Senha:"));
        container.add(txtSenha);

        container.add(btnLogin);
        container.add(lblMensagem);

        container.add(new JPanel());
        container.add(btnCadastrarNovo);

        // Evento de login
        btnLogin.addActionListener(e -> {
            String login = txtLogin.getText();
            String senha = new String(txtSenha.getPassword());

            User usuarioLogado = loginControle.autenticar(login, senha);

            if (usuarioLogado != null) {
                lblMensagem.setForeground(Color.BLUE);
                lblMensagem.setText("Bem-vindo!");
                dispose(); 
                
                new MainMenuView(usuarioLogado).setVisible(true);
            } else {
                lblMensagem.setForeground(Color.RED);
                lblMensagem.setText("Login ou senha inválidos.");
            }
        });

        
        btnCadastrarNovo.addActionListener(e -> {
            String novoLogin = JOptionPane.showInputDialog(this, "Novo Login:");
            if (novoLogin == null || novoLogin.trim().isEmpty()) return;

            String novaSenha = JOptionPane.showInputDialog(this, "Nova Senha:");
            if (novaSenha == null || novaSenha.trim().isEmpty()) return;

            String novoNome = JOptionPane.showInputDialog(this, "Nome Completo:");
            if (novoNome == null || novoNome.trim().isEmpty()) novoNome = novoLogin;

            User novoUsuario = new User(0, novoLogin, novaSenha, novoNome);
            String resultado = loginControle.cadastrarUsuario(novoUsuario);
            JOptionPane.showMessageDialog(this, resultado);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
