package br.edu.cs.poo.ac.telas;

import br.edu.cs.poo.ac.ordem.entidades.Cliente;
import br.edu.cs.poo.ac.ordem.entidades.Contato;
import br.edu.cs.poo.ac.ordem.mediators.ClienteMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;

public class TelaCliente extends JFrame {

    private ClienteMediator mediator = ClienteMediator.getInstancia();

    private JTextField txtCpfCnpj = new JTextField(20);
    private JButton btnNovo = new JButton("Novo");
    private JButton btnBuscar = new JButton("Buscar");

    private JTextField txtNome = new JTextField(30);
    private JTextField txtEmail = new JTextField(20);
    private JTextField txtCelular = new JTextField(15);
    private JCheckBox chkEhZap = new JCheckBox("É WhatsApp?");
    private JFormattedTextField txtDataCadastro;

    private JButton btnIncluirAlterar = new JButton("Incluir");
    private JButton btnExcluir = new JButton("Excluir");
    private JButton btnCancelar = new JButton("Cancelar");
    private JButton btnLimpar = new JButton("Limpar");

    public TelaCliente() {
        super("Cadastro de Cliente");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(20, 40, 40));
        setLayout(new BorderLayout(10, 10));

        montarTela();
        configurarAcoes();
        limparEConfigurarEstado(true);
    }

    private void montarTela() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 15));
        panelPrincipal.setBackground(new Color(20, 40, 40));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panelAcesso = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelAcesso.setBackground(new Color(20, 40, 40));
        JLabel lblCpf = new JLabel("CPF/CNPJ:");
        panelAcesso.add(lblCpf);
        panelAcesso.add(txtCpfCnpj);
        panelAcesso.add(btnNovo);
        panelAcesso.add(btnBuscar);

        JPanel panelDados = new JPanel(new GridBagLayout());
        panelDados.setBackground(new Color(30, 60, 60));
        panelDados.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 120, 120)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        GridBagConstraints cDados = new GridBagConstraints();
        cDados.insets = new Insets(10, 10, 10, 10);
        cDados.anchor = GridBagConstraints.WEST;
        cDados.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblNome = new JLabel("Nome:");
        cDados.gridy = 0; cDados.gridx = 0; panelDados.add(lblNome, cDados);
        cDados.gridx = 1; cDados.gridwidth = 3; cDados.weightx = 1.0; panelDados.add(txtNome, cDados);

        JLabel lblEmail = new JLabel("E-mail:");
        cDados.gridy = 1; cDados.gridx = 0; cDados.gridwidth = 1; cDados.weightx = 0.0; panelDados.add(lblEmail, cDados);
        cDados.gridx = 1; cDados.weightx = 0.5; panelDados.add(txtEmail, cDados);

        JLabel lblCelular = new JLabel("Celular:");
        cDados.gridx = 2; cDados.weightx = 0.0; panelDados.add(lblCelular, cDados);
        cDados.gridx = 3; cDados.weightx = 0.5; panelDados.add(txtCelular, cDados);

        try {
            txtDataCadastro = new JFormattedTextField(new MaskFormatter("##/##/####"));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        JLabel lblData = new JLabel("Data Cadastro:");
        cDados.gridy = 2; cDados.gridx = 0; cDados.weightx = 0.0; panelDados.add(lblData, cDados);
        cDados.gridx = 1; cDados.weightx = 0.5; panelDados.add(txtDataCadastro, cDados);
        cDados.gridx = 2; cDados.gridwidth = 2; cDados.anchor = GridBagConstraints.EAST; cDados.fill = GridBagConstraints.NONE; panelDados.add(chkEhZap, cDados);

        estilizarLabel(lblCpf, lblNome, lblEmail, lblCelular, lblData);

        panelPrincipal.add(panelAcesso, BorderLayout.NORTH);
        panelPrincipal.add(panelDados, BorderLayout.CENTER);

        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelBotoes.setBackground(new Color(20, 40, 40));
        panelBotoes.add(btnIncluirAlterar);
        panelBotoes.add(btnExcluir);
        panelBotoes.add(btnCancelar);
        panelBotoes.add(btnLimpar);

        add(panelPrincipal, BorderLayout.CENTER);
        add(panelBotoes, BorderLayout.SOUTH);

        estilizarComponentes();
    }

    private void estilizarComponentes() {
        estilizarTextField(txtCpfCnpj, txtNome, txtEmail, txtCelular, txtDataCadastro);
        estilizarCheckBox(chkEhZap);

        estilizarBotao(btnNovo, new Color(0, 150, 136));
        estilizarBotao(btnBuscar, new Color(90, 140, 140));
        estilizarBotao(btnIncluirAlterar, new Color(0, 180, 150));
        estilizarBotao(btnExcluir, new Color(200, 80, 80));
        estilizarBotao(btnCancelar, new Color(90, 140, 140));
        estilizarBotao(btnLimpar, new Color(90, 140, 140));
    }

    private void estilizarBotao(JButton button, Color corFundo) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(corFundo);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
    }

    private void estilizarTextField(JComponent... fields) {
        Border borda = BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 120, 120), 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10));

        for (JComponent field : fields) {
            field.setBackground(new Color(40, 80, 80));
            field.setForeground(new Color(220, 255, 255));
            field.setBorder(borda);
            field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            if (field instanceof JTextField) {
                ((JTextField) field).setCaretColor(new Color(0, 150, 136));
            }
        }
    }

    private void estilizarLabel(JLabel... labels) {
        for (JLabel label : labels) {
            label.setForeground(new Color(220, 255, 255));
            label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        }
    }

    private void estilizarCheckBox(JCheckBox... checkBoxes) {
        for (JCheckBox checkBox : checkBoxes) {
            checkBox.setBackground(new Color(30, 60, 60));
            checkBox.setForeground(new Color(220, 255, 255));
            checkBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        }
    }

    private void configurarAcoes() {
        btnNovo.addActionListener(e -> acaoNovo());
        btnBuscar.addActionListener(e -> acaoBuscar());
        btnIncluirAlterar.addActionListener(e -> acaoIncluirAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnCancelar.addActionListener(e -> limparEConfigurarEstado(true));
        btnLimpar.addActionListener(e -> limparEConfigurarEstado(false));

        txtCpfCnpj.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                formatarCpfCnpj();
            }
        });
    }

    private void formatarCpfCnpj() {
        String texto = txtCpfCnpj.getText().replaceAll("[^0-9]", "");
        try {
            MaskFormatter mascara;
            if (texto.length() == 11) {
                mascara = new MaskFormatter("###.###.###-##");
            } else if (texto.length() == 14) {
                mascara = new MaskFormatter("##.###.###/####-##");
            } else {
                return;
            }
            JFormattedTextField tempField = new JFormattedTextField(mascara);
            tempField.setText(texto);
            txtCpfCnpj.setText(tempField.getText());
        } catch (ParseException ex) {
            txtCpfCnpj.setText(texto);
        }
    }

    private void habilitarCamposDados(boolean habilitar) {
        txtNome.setEnabled(habilitar);
        txtEmail.setEnabled(habilitar);
        txtCelular.setEnabled(habilitar);
        chkEhZap.setEnabled(habilitar);
        txtDataCadastro.setEnabled(habilitar);
    }

    private void limparEConfigurarEstado(boolean limparAcesso) {
        if (limparAcesso) {
            txtCpfCnpj.setText("");
        }
        txtNome.setText("");
        txtEmail.setText("");
        txtCelular.setText("");
        chkEhZap.setSelected(false);
        txtDataCadastro.setText("");

        txtCpfCnpj.setEnabled(true);
        btnNovo.setEnabled(true);
        btnBuscar.setEnabled(true);

        habilitarCamposDados(false);
        btnIncluirAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnCancelar.setEnabled(false);
        btnIncluirAlterar.setText("Incluir");
    }

    private void acaoNovo() {
        String cpfCnpj = txtCpfCnpj.getText().replaceAll("[^0-9]", "");
        if (cpfCnpj.isEmpty()) {
            JOptionPane.showMessageDialog(this, "CPF/CNPJ deve ser preenchido!", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente cliente = mediator.buscar(cpfCnpj);
        if (cliente != null) {
            JOptionPane.showMessageDialog(this, "Cliente já existente!", "Atenção", JOptionPane.WARNING_MESSAGE);
        } else {
            habilitarCamposDados(true);
            btnIncluirAlterar.setEnabled(true);
            btnCancelar.setEnabled(true);

            btnNovo.setEnabled(false);
            btnBuscar.setEnabled(false);
            txtCpfCnpj.setEnabled(false);
        }
    }

    private void acaoBuscar() {
        String cpfCnpj = txtCpfCnpj.getText().replaceAll("[^0-9]", "");
        if (cpfCnpj.isEmpty()) {
            JOptionPane.showMessageDialog(this, "CPF/CNPJ deve ser preenchido!", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente cliente = mediator.buscar(cpfCnpj);
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "Cliente não existente!", "Atenção", JOptionPane.WARNING_MESSAGE);
        } else {
            txtNome.setText(cliente.getNome());
            txtEmail.setText(cliente.getContato().getEmail());
            txtCelular.setText(cliente.getContato().getCelular());
            chkEhZap.setSelected(cliente.getContato().isEhZap());
            txtDataCadastro.setText(cliente.getDataCadastro().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

            habilitarCamposDados(true);
            btnIncluirAlterar.setText("Alterar");
            btnIncluirAlterar.setEnabled(true);
            btnExcluir.setEnabled(true);
            btnCancelar.setEnabled(true);

            btnNovo.setEnabled(false);
            btnBuscar.setEnabled(false);
            txtCpfCnpj.setEnabled(false);
        }
    }

    private void acaoIncluirAlterar() {
        String cpfCnpj = txtCpfCnpj.getText().replaceAll("[^0-9]", "");
        Contato contato = new Contato(txtEmail.getText(), txtCelular.getText(), chkEhZap.isSelected());
        LocalDate dataCadastro = null;
        try {
            dataCadastro = LocalDate.parse(txtDataCadastro.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Formato de data inválido. Use dd/MM/yyyy.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Cliente cliente = new Cliente(cpfCnpj, txtNome.getText(), contato, dataCadastro);

        ResultadoMediator resultado;
        String msgSucesso;
        boolean isInclusao = btnIncluirAlterar.getText().equals("Incluir");

        if (isInclusao) {
            resultado = mediator.incluir(cliente);
            msgSucesso = "Inclusão realizada com sucesso!";
        } else {
            resultado = mediator.alterar(cliente);
            msgSucesso = "Alteração realizada com sucesso!";
        }

        if (resultado.isOperacaoRealizada()) {
            JOptionPane.showMessageDialog(this, msgSucesso, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparEConfigurarEstado(true);
        } else {
            new TelaMensagensErro(this, Arrays.asList(resultado.getMensagensErro().listar())).setVisible(true);
        }
    }

    private void acaoExcluir() {
        int confirm = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este cliente?", "Confirmação de Exclusão", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String cpfCnpj = txtCpfCnpj.getText().replaceAll("[^0-9]", "");
        ResultadoMediator resultado = mediator.excluir(cpfCnpj);

        if (resultado.isOperacaoRealizada()) {
            JOptionPane.showMessageDialog(this, "Exclusão realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparEConfigurarEstado(true);
        } else {
            JOptionPane.showMessageDialog(this, "Exclusão não pôde ser realizada.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaCliente().setVisible(true));
    }
}