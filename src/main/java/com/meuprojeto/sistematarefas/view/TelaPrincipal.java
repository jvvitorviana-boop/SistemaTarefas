package com.meuprojeto.sistematarefas.view;

import com.meuprojeto.sistematarefas.controller.TarefaController;
import com.meuprojeto.sistematarefas.model.Tarefa;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class TelaPrincipal extends JFrame {

    private TarefaController controller = new TarefaController();
    private DefaultTableModel modelo;
    private JTable tabela;
    private JTextField campoDescricao;

    public TelaPrincipal() {
        setTitle("Sistema de GErenciamento de Tarefas");

        setSize(800, 500);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("GERENCIAMENTO DE TAREFAS", JLabel.CENTER);

        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        titulo.setForeground(Color.WHITE);
        titulo.setOpaque(true);
        titulo.setBackground(new Color(20, 45, 85));

        add(titulo, BorderLayout.NORTH);

        JPanel painelCentral = new JPanel(new BorderLayout());

        JPanel painelBotoes = new JPanel(new FlowLayout());

        JLabel labelDescricao = new JLabel("Descrição:");

        campoDescricao = new JTextField(25);

        JButton botaoCadastrar = new JButton("Cadastrar");
        JButton botaoEditar = new JButton("Editar");
        JButton botaoExcluir = new JButton("Excluir");
        JButton botaoConcluir = new JButton("Concluir");

        painelBotoes.add(labelDescricao);
        painelBotoes.add(campoDescricao);
        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoEditar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoConcluir);

        painelCentral.add(painelBotoes, BorderLayout.NORTH);

        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Descrição");
        modelo.addColumn("Status");

        tabela = new JTable(modelo);

        JScrollPane rolagem = new JScrollPane(tabela);

        painelCentral.add(rolagem, BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);

        botaoCadastrar.addActionListener(e -> {
            String descricao = campoDescricao.getText();

            if (descricao.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Digite uma descrição!");

            } else {
                controller.cadastrar(descricao);
                atualizarTabela();

                campoDescricao.setText("");

                JOptionPane.showMessageDialog(this, "Tarefa cadastrada com sucesso!");
            }
        });
        
        botaoConcluir.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione uma tarefa!");
                return;
            }
            int id = (int) modelo.getValueAt(linha, 0);
            
            controller.concluir(id);
            
            atualizarTabela();
            
            JOptionPane.showMessageDialog(this, "Tarefa concluída com sucesso!");
        });
        
        botaoExcluir.addActionListener(e ->{
            int linha = tabela.getSelectedRow();
            
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione uma tarefa!");
                return;
            }
            
            int id = (int) modelo.getValueAt(linha, 0);
            controller.excluir(id);
            atualizarTabela();
            
            JOptionPane.showMessageDialog(this, "Tarefa excluída com sucesso!");
        });
        
        botaoEditar.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione uma tarefa!");
                return;
            }
            int id = (int) modelo.getValueAt(linha, 0);
            
            String descricaoAtual = modelo.getValueAt(linha, 1).toString();
            
            String novaDescricao = JOptionPane.showInputDialog(this, "Digite a nova descrção:", descricaoAtual);
            
            if (novaDescricao == null || novaDescricao.trim().isEmpty()) {
                return;
            }
            controller.editar(id, novaDescricao);
            
            atualizarTabela();
            
            JOptionPane.showMessageDialog(this, "Tarefa editada com sucesso!");
        });
    }

    private void atualizarTabela() {

        modelo.setRowCount(0);

        for (Tarefa tarefa : controller.listar()) {

            modelo.addRow(new Object[]{
                tarefa.getId(),
                tarefa.getDescricao(),
                tarefa.getStatus()
            });
        }
    }
}
