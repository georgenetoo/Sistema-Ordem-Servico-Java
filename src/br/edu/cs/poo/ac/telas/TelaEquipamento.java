package br.edu.cs.poo.ac.telas;

import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.ordem.mediators.EquipamentoMediator;
import br.edu.cs.poo.ac.ordem.mediators.ResultadoMediator;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.text.NumberFormatter;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.text.NumberFormat;
import java.util.Arrays;

public class TelaEquipamento extends JFrame {

    private EquipamentoMediator mediator = EquipamentoMediator.getInstancia();

    private JComboBox<String> comboTipoEquipamento = new JComboBox<>(new String[]{"Notebook", "Desktop"});
    private JTextField txtSerial = new JTextField(20);
    private JButton btnNovo = new JButton("Novo");
    private JButton btnBuscar = new JButton("Buscar");

    private JTextArea txtDescricao = new JTextArea(5, 30);
    private JRadioButton radioEhNovoNao = new JRadioButton("Não", true);
    private JRadioButton radioEhNovoSim = new JRadioButton("Sim");
    private JFormattedTextField txtValorEstimado;

    private JPanel panelCard = new JPanel(new CardLayout());
    private JPanel panelNotebook = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private JRadioButton radioDadosSensiveisNao = new JRadioButton("Não", true);
    private JRadioButton radioDadosSensiveisSim = new JRadioButton("Sim");

    private JPanel panelDesktop = new JPanel(new FlowLayout(FlowLayout.LEFT));
    private JRadioButton radioEhServidorNao = new JRadioButton("Não", true);
    private JRadioButton radioEhServidorSim = new JRadioButton("Sim");

    private JButton btnIncluirAlterar = new JButton("Incluir");
    private JButton btnExcluir = new JButton("Excluir");
    private JButton btnCancelar = new JButton("Cancelar");
    private JButton btnLimpar = new JButton("Limpar");

    public TelaEquipamento() {
        super("Cadastro de Equipamento");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 550);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(20, 40, 40));
        setLayout(new BorderLayout(10, 10));

        montarTela();
        configurarAcoes();
        limparEConfigurarEstado(true);
    }

    private void montarTela() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBackground(new Color(20, 40, 40));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelAcesso = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelAcesso.setBackground(new Color(20, 40, 40));
        JLabel lblTipo = new JLabel("Tipo:");
        panelAcesso.add(lblTipo);
        panelAcesso.add(comboTipoEquipamento);
        JLabel lblSerial = new JLabel("Serial:");
        panelAcesso.add(lblSerial);
        panelAcesso.add(txtSerial);
        panelAcesso.add(btnNovo);
        panelAcesso.add(btnBuscar);

        JPanel panelDadosContainer = new JPanel(new GridBagLayout());
        panelDadosContainer.setBackground(new Color(20, 40, 40));
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = 0; c.gridx = 0; c.fill = GridBagConstraints.HORIZONTAL; c.weightx = 1.0;
        c.insets = new Insets(0, 0, 10, 0);

        JPanel panelDados = new JPanel(new GridBagLayout());
        panelDados.setBackground(new Color(30, 60, 60));
        panelDados.setBorder(BorderFactory.createTitledBorder(""));
        GridBagConstraints cDados = new GridBagConstraints();
        cDados.insets = new Insets(10, 10, 10, 10);
        cDados.anchor = GridBagConstraints.WEST;

        JLabel lblDescricao = new JLabel("Descrição:");
        cDados.gridy = 0; cDados.gridx = 0; cDados.anchor = GridBagConstraints.NORTHWEST; panelDados.add(lblDescricao, cDados);
        cDados.anchor = GridBagConstraints.WEST;
        cDados.gridx = 1; cDados.gridwidth = 3; cDados.fill = GridBagConstraints.HORIZONTAL;
        panelDados.add(new JScrollPane(txtDescricao), cDados);
        cDados.gridwidth = 1; cDados.fill = GridBagConstraints.NONE;

        JLabel lblEhNovo = new JLabel("É novo?");
        cDados.gridy = 1; cDados.gridx = 0; panelDados.add(lblEhNovo, cDados);
        cDados.gridx = 1;
        JPanel panelEhNovo = new JPanel();
        panelEhNovo.setBackground(new Color(30, 60, 60));
        ButtonGroup groupEhNovo = new ButtonGroup();
        groupEhNovo.add(radioEhNovoNao);
        groupEhNovo.add(radioEhNovoSim);
        panelEhNovo.add(radioEhNovoNao);
        panelEhNovo.add(radioEhNovoSim);
        panelDados.add(panelEhNovo, cDados);

        JLabel lblValor = new JLabel("Valor Estimado:");
        cDados.gridx = 2; panelDados.add(lblValor, cDados);
        cDados.gridx = 3;

        NumberFormat format = NumberFormat.getNumberInstance();
        format.setGroupingUsed(false);
        NumberFormatter formatter = new NumberFormatter(format);
        formatter.setValueClass(Double.class);
        formatter.setAllowsInvalid(false);
        txtValorEstimado = new JFormattedTextField(formatter);
        txtValorEstimado.setColumns(10);
        panelDados.add(txtValorEstimado, cDados);

        panelDadosContainer.add(panelDados, c);

        panelCard.setBackground(new Color(30, 60, 60));

        panelNotebook.setBackground(new Color(30, 60, 60));
        ButtonGroup groupSensiveis = new ButtonGroup();
        groupSensiveis.add(radioDadosSensiveisNao);
        groupSensiveis.add(radioDadosSensiveisSim);
        JLabel lblSensiveis = new JLabel("Carrega dados sensíveis?");
        panelNotebook.add(lblSensiveis);
        panelNotebook.add(radioDadosSensiveisNao);
        panelNotebook.add(radioDadosSensiveisSim);

        panelDesktop.setBackground(new Color(30, 60, 60));
        ButtonGroup groupServidor = new ButtonGroup();
        groupServidor.add(radioEhServidorNao);
        groupServidor.add(radioEhServidorSim);
        JLabel lblServidor = new JLabel("É Servidor?");
        panelDesktop.add(lblServidor);
        panelDesktop.add(radioEhServidorNao);
        panelDesktop.add(radioEhServidorSim);

        estilizarLabel(lblTipo, lblSerial, lblDescricao, lblEhNovo, lblValor, lblSensiveis, lblServidor);

        panelCard.add(panelNotebook, "Notebook");
        panelCard.add(panelDesktop, "Desktop");

        c.gridy = 1;
        panelDadosContainer.add(panelCard, c);

        panelPrincipal.add(panelAcesso, BorderLayout.NORTH);
        panelPrincipal.add(panelDadosContainer, BorderLayout.CENTER);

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
        estilizarTextField(txtSerial, txtValorEstimado);
        txtDescricao.setBackground(new Color(40, 80, 80));
        txtDescricao.setForeground(new Color(220, 255, 255));
        txtDescricao.setCaretColor(new Color(0, 150, 136));
        txtDescricao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 120, 120), 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        estilizarRadioButton(radioEhNovoNao, radioEhNovoSim, radioDadosSensiveisNao, radioDadosSensiveisSim, radioEhServidorNao, radioEhServidorSim);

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

    private void estilizarRadioButton(JRadioButton... radioButtons) {
        for (JRadioButton radioButton : radioButtons) {
            radioButton.setBackground(new Color(30, 60, 60));
            radioButton.setForeground(new Color(220, 255, 255));
            radioButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        }
    }

    private void configurarAcoes() {
        comboTipoEquipamento.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                CardLayout cl = (CardLayout)(panelCard.getLayout());
                cl.show(panelCard, (String)e.getItem());
            }
        });
        btnNovo.addActionListener(e -> acaoNovo());
        btnBuscar.addActionListener(e -> acaoBuscar());
        btnIncluirAlterar.addActionListener(e -> acaoIncluirAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnCancelar.addActionListener(e -> limparEConfigurarEstado(true));
        btnLimpar.addActionListener(e -> limparEConfigurarEstado(false));
    }

    private void habilitarCamposDados(boolean habilitar) {
        txtDescricao.setEnabled(habilitar);
        radioEhNovoNao.setEnabled(habilitar);
        radioEhNovoSim.setEnabled(habilitar);
        txtValorEstimado.setEnabled(habilitar);
        radioDadosSensiveisNao.setEnabled(habilitar);
        radioDadosSensiveisSim.setEnabled(habilitar);
        radioEhServidorNao.setEnabled(habilitar);
        radioEhServidorSim.setEnabled(habilitar);
    }

    private void limparEConfigurarEstado(boolean limparAcesso) {
        if (limparAcesso) {
            comboTipoEquipamento.setSelectedIndex(0);
            txtSerial.setText("");
        }
        txtDescricao.setText("");
        radioEhNovoNao.setSelected(true);
        txtValorEstimado.setValue(0.0);
        radioDadosSensiveisNao.setSelected(true);
        radioEhServidorNao.setSelected(true);

        comboTipoEquipamento.setEnabled(true);
        txtSerial.setEnabled(true);
        btnNovo.setEnabled(true);
        btnBuscar.setEnabled(true);

        habilitarCamposDados(false);
        btnIncluirAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnCancelar.setEnabled(false);
        btnIncluirAlterar.setText("Incluir");
    }

    private String getIdTipoSerial() {
        String tipo = "Notebook".equals(comboTipoEquipamento.getSelectedItem()) ? "NO" : "DE";
        return tipo + txtSerial.getText();
    }

    private void configurarModoAlteracao() {
        habilitarCamposDados(true);
        btnIncluirAlterar.setText("Alterar");
        btnIncluirAlterar.setEnabled(true);
        btnExcluir.setEnabled(true);
        btnCancelar.setEnabled(true);

        btnNovo.setEnabled(false);
        btnBuscar.setEnabled(false);
        txtSerial.setEnabled(false);
        comboTipoEquipamento.setEnabled(false);
    }

    private void acaoNovo() {
        if (txtSerial.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Serial deve ser preenchido!", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object equipamento = "Notebook".equals(comboTipoEquipamento.getSelectedItem())
                ? mediator.buscarNotebook(getIdTipoSerial())
                : mediator.buscarDesktop(getIdTipoSerial());

        if (equipamento != null) {
            JOptionPane.showMessageDialog(this, "Equipamento já existente!", "Atenção", JOptionPane.WARNING_MESSAGE);
        } else {
            configurarModoAlteracao();
            btnExcluir.setEnabled(false);
            btnIncluirAlterar.setText("Incluir");
        }
    }

    private void acaoBuscar() {
        if (txtSerial.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Serial deve ser preenchido!", "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if ("Notebook".equals(comboTipoEquipamento.getSelectedItem())) {
            Notebook note = mediator.buscarNotebook(getIdTipoSerial());
            if (note == null) {
                JOptionPane.showMessageDialog(this, "Notebook não existente!", "Atenção", JOptionPane.WARNING_MESSAGE);
            } else {
                txtDescricao.setText(note.getDescricao());
                radioEhNovoSim.setSelected(note.isEhNovo());
                radioEhNovoNao.setSelected(!note.isEhNovo());
                txtValorEstimado.setValue(note.getValorEstimado());
                radioDadosSensiveisSim.setSelected(note.isCarregaDadosSensiveis());
                radioDadosSensiveisNao.setSelected(!note.isCarregaDadosSensiveis());
                configurarModoAlteracao();
            }
        } else {
            Desktop desk = mediator.buscarDesktop(getIdTipoSerial());
            if (desk == null) {
                JOptionPane.showMessageDialog(this, "Desktop não existente!", "Atenção", JOptionPane.WARNING_MESSAGE);
            } else {
                txtDescricao.setText(desk.getDescricao());
                radioEhNovoSim.setSelected(desk.isEhNovo());
                radioEhNovoNao.setSelected(!desk.isEhNovo());
                txtValorEstimado.setValue(desk.getValorEstimado());
                radioEhServidorSim.setSelected(desk.isEhServidor());
                radioEhServidorNao.setSelected(!desk.isEhServidor());
                configurarModoAlteracao();
            }
        }
    }

    private void acaoIncluirAlterar() {
        String serial = txtSerial.getText();
        String descricao = txtDescricao.getText();
        boolean ehNovo = radioEhNovoSim.isSelected();
        Object valor = txtValorEstimado.getValue();
        double valorEstimado = (valor instanceof Number) ? ((Number) valor).doubleValue() : 0.0;

        ResultadoMediator resultado;
        String msgSucesso;
        boolean isInclusao = btnIncluirAlterar.getText().equals("Incluir");

        if ("Notebook".equals(comboTipoEquipamento.getSelectedItem())) {
            boolean carregaDadosSensiveis = radioDadosSensiveisSim.isSelected();
            Notebook note = new Notebook(serial, descricao, ehNovo, valorEstimado, carregaDadosSensiveis);
            resultado = isInclusao ? mediator.incluirNotebook(note) : mediator.alterarNotebook(note);
        } else {
            boolean ehServidor = radioEhServidorSim.isSelected();
            Desktop desk = new Desktop(serial, descricao, ehNovo, valorEstimado, ehServidor);
            resultado = isInclusao ? mediator.incluirDesktop(desk) : mediator.alterarDesktop(desk);
        }

        msgSucesso = (isInclusao ? "Inclusão" : "Alteração") + " realizada com sucesso!";

        if (resultado.isOperacaoRealizada()) {
            JOptionPane.showMessageDialog(this, msgSucesso, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparEConfigurarEstado(true);
        } else {
            new TelaMensagensErro(this, Arrays.asList(resultado.getMensagensErro().listar())).setVisible(true);
        }
    }

    private void acaoExcluir() {
        int confirm = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este equipamento?", "Confirmação de Exclusão", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        ResultadoMediator resultado;
        if ("Notebook".equals(comboTipoEquipamento.getSelectedItem())) {
            resultado = mediator.excluirNotebook(getIdTipoSerial());
        } else {
            resultado = mediator.excluirDesktop(getIdTipoSerial());
        }

        if (resultado.isOperacaoRealizada()) {
            JOptionPane.showMessageDialog(this, "Exclusão realizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            limparEConfigurarEstado(true);
        } else {
            JOptionPane.showMessageDialog(this, "Exclusão não pôde ser realizada.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaEquipamento().setVisible(true));
    }
}