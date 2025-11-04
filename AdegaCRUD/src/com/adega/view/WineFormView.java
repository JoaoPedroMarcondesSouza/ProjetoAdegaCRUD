package com.adega.view;

import com.adega.controle.WineControl;
import com.adega.modelo.Wine;
import com.adega.modelo.User;

import javax.swing.*;
import java.awt.*;

public class WineFormView extends JFrame {

    private static final long serialVersionUID = 1L;
    private User usuario;
    private Wine vinho;

    private JTextField tfNome;
    private JTextField tfSafra;
    private JTextField tfPreco;
    private JTextField tfEstoque;

    private WineControl vinhoControle;
    private MainMenuView mainMenuView;  

    // Construtor para criar um novo vinho ou editar um existente
    public WineFormView(Wine vinho, User usuario, MainMenuView mainMenuView) {
        super(vinho == null ? "Adicionar Vinho" : "Editar Vinho");
        this.usuario = usuario;
        this.vinho = vinho;
        this.mainMenuView = mainMenuView;  
        this.vinhoControle = new WineControl();
        initComponents();
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Se estiver editando, preenche os campos com os dados existentes
        if (vinho != null) {
            tfNome.setText(vinho.getNome());
            tfSafra.setText(vinho.getSafra());
            tfPreco.setText(String.valueOf(vinho.getPrecoGarrafa()));
            tfEstoque.setText(String.valueOf(vinho.getEstoqueGarrafas()));
        }
    }

    public WineFormView(Wine vinhoParaEditar, User usuarioLogado, WineListView vinhoListView) {
		
	}

	private void initComponents() {
        Container container = getContentPane();
        container.setLayout(new GridLayout(5, 2));

       
        container.add(new JLabel("Nome:"));
        tfNome = new JTextField();
        container.add(tfNome);

        container.add(new JLabel("Safra:"));
        tfSafra = new JTextField();
        container.add(tfSafra);

        container.add(new JLabel("Preço por Garrafa:"));
        tfPreco = new JTextField();
        container.add(tfPreco);

        container.add(new JLabel("Estoque (em garrafas):"));
        tfEstoque = new JTextField();
        container.add(tfEstoque);

       
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvarVinho());
        container.add(btnSalvar);
    }

    // Método para salvar ou atualizar o vinho
    private void salvarVinho() {
        String nome = tfNome.getText();
        String safra = tfSafra.getText();
        double preco = 0;
        double estoque = 0;

        // Validando os campos de preço e estoque
        try {
            preco = Double.parseDouble(tfPreco.getText());
            estoque = Double.parseDouble(tfEstoque.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço e estoque devem ser números válidos.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validando os campos obrigatórios
        if (nome.isEmpty() || safra.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nome e Safra são campos obrigatórios.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (vinho == null) {
          
            vinho = new Wine();
            vinho.setNome(nome);
            vinho.setSafra(safra);
            vinho.setPrecoGarrafa(preco);
            vinho.setEstoqueGarrafas(estoque);
            vinho.setUsuarioCadastro(usuario);
           
            String mensagem = vinhoControle.salvar(vinho);
            JOptionPane.showMessageDialog(this, mensagem);
        } else {
          
            vinho.setNome(nome);
            vinho.setSafra(safra);
            vinho.setPrecoGarrafa(preco);
            vinho.setEstoqueGarrafas(estoque);
          
            String mensagem = vinhoControle.salvar(vinho);
            JOptionPane.showMessageDialog(this, mensagem);
        }

      
        this.dispose();
        mainMenuView.carregarVinhos();  
    }
}

