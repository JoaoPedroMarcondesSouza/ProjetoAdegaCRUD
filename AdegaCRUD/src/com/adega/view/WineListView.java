package com.adega.view;

import com.adega.controle.WineControl;
import com.adega.modelo.Wine;
import com.adega.modelo.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class WineListView extends JFrame {
    private static final long serialVersionUID = 1L;
    private User usuarioLogado;
    private JTable tableVinhos; 
    private DefaultTableModel tableModel;
    private WineControl vinhoControle; 

    public WineListView(User usuarioLogado) {
        super("Estoque de Vinhos");
        this.usuarioLogado = usuarioLogado;
        vinhoControle = new WineControl();
        initComponents();
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null);
        carregarVinhos();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

       
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nome", "Safra", "Preço/Garrafa", "Estoque (Garr.)", "Cadastrado Por"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };

        tableVinhos = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableVinhos);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));

        
        JButton btnNovoVinho = new JButton("Novo Vinho");
        JButton btnEditarVinho = new JButton("Editar Vinho");
        JButton btnExcluirVinho = new JButton("Excluir Vinho");

        panelBotoes.add(btnNovoVinho);
        panelBotoes.add(btnEditarVinho);
        panelBotoes.add(btnExcluirVinho);
        add(panelBotoes, BorderLayout.SOUTH);

        // Ação para criar um novo vinho
        btnNovoVinho.addActionListener(e -> new WineFormView(null, usuarioLogado, this).setVisible(true));

        // Ação para editar um vinho
        btnEditarVinho.addActionListener(e -> editarVinho());

        // Ação para excluir um vinho
        btnExcluirVinho.addActionListener(e -> excluirVinho());
    }

    // Método para editar o vinho selecionado
    private void editarVinho() {
        int selectedRow = tableVinhos.getSelectedRow();
        if (selectedRow >= 0) {
            int idVinho = (int) tableModel.getValueAt(selectedRow, 0);
            Wine vinhoParaEditar = vinhoControle.buscarVinhoPorId(idVinho);
            if (vinhoParaEditar != null) {
                new WineFormView(vinhoParaEditar, usuarioLogado, this).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Vinho não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um vinho para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Método para excluir o vinho selecionado
    private void excluirVinho() {
        int selectedRow = tableVinhos.getSelectedRow();
        if (selectedRow >= 0) {
            int idVinho = (int) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Tem certeza que deseja excluir o vinho com ID " + idVinho + "?",
                    "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String mensagem = vinhoControle.excluirVinho(idVinho);
                JOptionPane.showMessageDialog(this, mensagem);
                carregarVinhos();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um vinho para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Método para carregar os vinhos na tabela
    public void carregarVinhos() {
        tableModel.setRowCount(0); 
        List<Wine> vinhos = vinhoControle.listarVinhos(); 
        if (vinhos != null && !vinhos.isEmpty()) {
            for (Wine vinho : vinhos) { 
                tableModel.addRow(new Object[]{
                    vinho.getIdVinho(),
                    vinho.getNome(),
                    vinho.getSafra(),
                    String.format("R$ %.2f", vinho.getPrecoGarrafa()),
                    String.format("%.0f", vinho.getEstoqueGarrafas()),
                    vinho.getUsuarioCadastro() != null ? vinho.getUsuarioCadastro().getNome() : "N/A"
                });
            }
        } else {
            JOptionPane.showMessageDialog(this, "Nenhum vinho encontrado.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}

