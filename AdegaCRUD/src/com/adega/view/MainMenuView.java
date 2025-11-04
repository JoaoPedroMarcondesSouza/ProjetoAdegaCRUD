package com.adega.view;

import com.adega.controle.WineControl;
import com.adega.modelo.Wine;
import com.adega.modelo.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainMenuView extends JFrame {

    private static final long serialVersionUID = 1L;

    private User usuario;
    private WineControl vinhoControle; 
    private DefaultTableModel tableModel;
    private JTable tableVinhos;

   
    public MainMenuView(User usuario) {
        super("Menu Principal - Adega CRUD");
        this.usuario = usuario;
        this.vinhoControle = new WineControl();  
        initComponents();
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        // Exibe mensagem de boas-vindas com o nome do usuário
        JLabel lblBemVindo = new JLabel("Bem-vindo, " + usuario.getNome() + "!", SwingConstants.CENTER);
        lblBemVindo.setFont(new Font("Arial", Font.BOLD, 16));
        container.add(lblBemVindo, BorderLayout.NORTH);

        // Adicionando a tabela para exibir os vinhos
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nome", "Safra", "Preço", "Estoque"}, 0);
        tableVinhos = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableVinhos);
        container.add(scrollPane, BorderLayout.CENTER);

        // Botões de ações
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));

        JButton btnAdicionarVinho = new JButton("Adicionar Vinho");
        btnAdicionarVinho.addActionListener(e -> adicionarVinho());

        JButton btnRemoverVinho = new JButton("Remover Vinho");
        btnRemoverVinho.addActionListener(e -> removerVinho());

        panelBotoes.add(btnAdicionarVinho);
        panelBotoes.add(btnRemoverVinho);
        container.add(panelBotoes, BorderLayout.SOUTH);

        // Carregar vinhos ao iniciar
        carregarVinhos();
    }

    // Método para carregar os vinhos disponíveis
    public void carregarVinhos() {
        tableModel.setRowCount(0);  
        List<Wine> vinhos = vinhoControle.listarVinhos();  
        for (Wine vinho : vinhos) {
            tableModel.addRow(new Object[]{
                    vinho.getIdVinho(),
                    vinho.getNome(),
                    vinho.getSafra(),
                    String.format("R$ %.2f", vinho.getPrecoGarrafa()),
                    String.format("%.0f", vinho.getEstoqueGarrafas())
            });
        }
    }

    // Método para adicionar um novo vinho
    private void adicionarVinho() {
        // Abre o formulário para adicionar um vinho
        new WineFormView(null, usuario, this).setVisible(true);
    }

    // Método para remover um vinho selecionado
    private void removerVinho() {
        int selectedRow = tableVinhos.getSelectedRow();
        if (selectedRow >= 0) {
            int idVinho = (int) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Tem certeza que deseja excluir o vinho com ID " + idVinho + "?",
                    "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                // Chama o método do controle para remover o vinho
                String mensagem = vinhoControle.excluirVinho(idVinho);
                JOptionPane.showMessageDialog(this, mensagem);
                carregarVinhos(); // Atualiza a tabela após a exclusão
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um vinho para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenuView(new User(1, "admin", "12345", "Administrador")).setVisible(true));
    }
}
