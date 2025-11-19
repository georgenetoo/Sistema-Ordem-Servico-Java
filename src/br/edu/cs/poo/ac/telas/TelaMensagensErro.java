package br.edu.cs.poo.ac.telas;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class TelaMensagensErro extends JDialog {

    public TelaMensagensErro(Frame owner, List<String> mensagens) {
        super(owner, "Erros de Validação", true);

        Color corFundo = new Color(20, 40, 40);
        Color corTexto = new Color(220, 255, 255);
        Color corBotao = new Color(90, 140, 140);
        Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 14);

        String textoMensagens = mensagens.stream()
                .map(msg -> "• " + msg)
                .collect(Collectors.joining("\n"));

        JTextArea textArea = new JTextArea(textoMensagens);
        textArea.setBackground(new Color(40, 80, 80));
        textArea.setForeground(corTexto);
        textArea.setFont(fontePadrao);
        textArea.setEditable(false);
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        textArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(null);

        JButton btnOk = new JButton("OK");
        btnOk.setBackground(corBotao);
        btnOk.setForeground(Color.WHITE);
        btnOk.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnOk.setFocusPainted(false);
        btnOk.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btnOk.addActionListener(e -> dispose());

        JPanel panelBotao = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        panelBotao.setBackground(corFundo);
        panelBotao.add(btnOk);

        getContentPane().setBackground(corFundo);
        getContentPane().setLayout(new BorderLayout(0, 10));
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        getContentPane().add(panelBotao, BorderLayout.SOUTH);

        setSize(450, 250);
        setLocationRelativeTo(owner);
    }
}