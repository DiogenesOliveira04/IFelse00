/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ifelse00;

/**
 * IFelse00 - Aplicação Java Swing demonstrando estruturas de decisão IF/ELSE.
 * Autor: Diogenes
 * Data: 13/08/2025
 */

import javax.swing.*;
import java.awt.*;

public class IFelse00 extends JFrame {
    
    // Campos de texto para entrada dos valores
    private final JTextField txtValor1;
    private final JTextField txtValor2;
    
    // Rótulo para exibir o resultado da comparação
    private final JLabel lblResultado;
    
    // Construtor da classe - configura a janela e adiciona os componentes
    public IFelse00() {
        // Define título, tamanho e comportamento de fechamento da janela
        setTitle("IFelse00 - Estruturas de Decisão");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Define layout em grade: 7 linhas, 2 colunas, espaçamento horizontal e vertical de 15px
        setLayout(new GridLayout(7, 2, 15, 15));
        
        // Adiciona uma borda interna (padding) para afastar os componentes das bordas da janela
        JPanel contentPane = (JPanel) getContentPane();
        contentPane.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Criação dos campos de texto para entrada de valores
        txtValor1 = new JTextField();
        txtValor2 = new JTextField();
        
        // Rótulos de identificação dos campos
        JLabel lblValor1 = new JLabel("Primeiro valor:");
        JLabel lblValor2 = new JLabel("Segundo valor:");
        
        // Rótulo para exibir o resultado formatado
        lblResultado = new JLabel("Escolha uma operação...", SwingConstants.CENTER);
        lblResultado.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 128)));
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Criação dos botões para cada operação de comparação
        JButton btnIgual = criarBotao("Igual (=)", "=");
        JButton btnDiferente = criarBotao("Diferente (<>)", "<>");
        JButton btnMaior = criarBotao("Maior (>)", ">");
        JButton btnMenor = criarBotao("Menor (<)", "<");
        JButton btnMaiorIgual = criarBotao("Maior ou Igual (>=)", ">=");
        JButton btnMenorIgual = criarBotao("Menor ou Igual (<=)", "<=");
        
        // Adiciona todos os componentes à janela
        add(lblValor1);
        add(txtValor1);
        add(lblValor2);
        add(txtValor2);
        add(btnIgual);
        add(btnDiferente);
        add(btnMaior);
        add(btnMenor);
        add(btnMaiorIgual);
        add(btnMenorIgual);
        add(new JLabel("Resultado:"));
        add(lblResultado);
        
        // Centraliza a janela na tela
        setLocationRelativeTo(null);
    }
    
    /**
     * Método auxiliar para criar botões de operação.
     * @param texto Texto exibido no botão
     * @param operador Operador lógico usado na comparação
     * @return JButton configurado
     */
    private JButton criarBotao(String texto, String operador) {
        JButton botao = new JButton(texto);
        
        // Define a ação que o botão executa ao ser clicado
        botao.addActionListener(e -> compararValores(operador));
        
        // Ajuste visual do botão
        botao.setBackground(new Color(230, 230, 250));
        botao.setFocusPainted(false);
        return botao;
    }
    
    /**
     * Método responsável por comparar os valores digitados usando o operador escolhido.
     * @param operador Operador lógico de comparação
     */
    private void compararValores(String operador) {
        try {
            // Converte os textos dos campos para números
            double valor1 = Double.parseDouble(txtValor1.getText());
            double valor2 = Double.parseDouble(txtValor2.getText());
            boolean resultado;
            
            // Estrutura de decisão IF/ELSE para realizar a comparação
            if ("=".equals(operador)) {
                resultado = (valor1 == valor2);
            } else if ("<>".equals(operador)) {
                resultado = (valor1 != valor2);
            } else if (">".equals(operador)) {
                resultado = (valor1 > valor2);
            } else if ("<".equals(operador)) {
                resultado = (valor1 < valor2);
            } else if (">=".equals(operador)) {
                resultado = (valor1 >= valor2);
            } else {
                resultado = (valor1 <= valor2);
            }
            
            // Ajusta o símbolo de desigualdade para exibição
            String simbolo = operador.equals("<>") ? "≠" : operador;
            
            // Monta a string do resultado formatado
            String texto = String.format("%.2f %s %.2f → %s", 
                    valor1, simbolo, valor2, resultado ? "VERDADEIRO" : "FALSO");
            
            // Atualiza o rótulo com o resultado
            lblResultado.setText(texto);
            lblResultado.setForeground(resultado ? new Color(0, 100, 0) : Color.RED);
            
        } catch (NumberFormatException ex) {
            // Caso o usuário digite algo que não seja número
            lblResultado.setText("Erro: Valores inválidos!");
            lblResultado.setForeground(Color.RED);
        }
    }
    
    /**
     * Método principal: inicia a aplicação.
     */
    public static void main(String[] args) {
        // Garante que a interface seja criada na thread correta do Swing
        SwingUtilities.invokeLater(() -> {
            IFelse00 app = new IFelse00();
            app.setVisible(true);
        });
    }
}


    

