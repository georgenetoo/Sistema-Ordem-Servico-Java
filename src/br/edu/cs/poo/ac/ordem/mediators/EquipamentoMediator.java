package br.edu.cs.poo.ac.ordem.mediators;

import br.edu.cs.poo.ac.ordem.daos.DesktopDAO;
import br.edu.cs.poo.ac.ordem.daos.NotebookDAO;
import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.utils.StringUtils;

public class EquipamentoMediator {

    private static EquipamentoMediator instance;
    private NotebookDAO notebookDAO;
    private DesktopDAO desktopDAO;

    private EquipamentoMediator() {
        notebookDAO = new NotebookDAO();
        desktopDAO = new DesktopDAO();
    }

    public static EquipamentoMediator getInstancia() {
        if (instance == null) {
            instance = new EquipamentoMediator();
        }
        return instance;
    }

    public ResultadoMediator validar(DadosEquipamento equip) {
        ResultadoMediator resultado = new ResultadoMediator();
        if (equip == null) {
            resultado.incluirErro("DadosEquipamento", "Dados básicos do equipamento não informados");
            return resultado;
        }
        if (StringUtils.estaVazia(equip.getDescricao())) {
            resultado.incluirErro("Descricao", "Descrição não informada");
        } else {
            if (StringUtils.tamanhoMenor(equip.getDescricao(), 10)) {
                resultado.incluirErro("Descricao", "Descrição tem menos de 10 caracteres");
            }
            if (StringUtils.tamanhoExcedido(equip.getDescricao(), 150)) {
                resultado.incluirErro("Descricao", "Descrição tem mais de 150 caracteres");
            }
        }
        if (StringUtils.estaVazia(equip.getSerial())) {
            resultado.incluirErro("Serial", "Serial não informado");
        }
        if (equip.getValorEstimado() <= 0) {
            resultado.incluirErro("ValorEstimado", "Valor estimado menor ou igual a zero");
        }
        return resultado;
    }

    public ResultadoMediator validarNotebook(Notebook note) {
        if (note == null) {
            ResultadoMediator res = new ResultadoMediator();
            res.incluirErro("Notebook", "Notebook não informado");
            return res;
        }
        DadosEquipamento dados = new DadosEquipamento(note.getSerial(), note.getDescricao(), note.isEhNovo(), note.getValorEstimado());
        return validar(dados);
    }

    public ResultadoMediator validarDesktop(Desktop desk) {
        if (desk == null) {
            ResultadoMediator res = new ResultadoMediator();
            res.incluirErro("Desktop", "Desktop não informado");
            return res;
        }
        DadosEquipamento dados = new DadosEquipamento(desk.getSerial(), desk.getDescricao(), desk.isEhNovo(), desk.getValorEstimado());
        return validar(dados);
    }

    public ResultadoMediator incluirNotebook(Notebook note) {
        ResultadoMediator resultado = validarNotebook(note);
        if (!resultado.temErros()) {
            if (notebookDAO.buscar(note.getId()) != null) {
                resultado.getMensagensErro().adicionar("Serial do notebook já existente");
            } else {
                if (notebookDAO.incluir(note)) {
                    resultado.setOperacaoRealizada(true);
                }
            }
        }
        return resultado;
    }

    public ResultadoMediator alterarNotebook(Notebook note) {
        ResultadoMediator resultado = validarNotebook(note);
        if (!resultado.temErros()) {
            if (notebookDAO.buscar(note.getId()) == null) {
                resultado.getMensagensErro().adicionar("Serial do notebook não existente");
            } else {
                if (notebookDAO.alterar(note)) {
                    resultado.setOperacaoRealizada(true);
                }
            }
        }
        return resultado;
    }

    public ResultadoMediator incluirDesktop(Desktop desk) {
        ResultadoMediator resultado = validarDesktop(desk);
        if (!resultado.temErros()) {
            if (desktopDAO.buscar(desk.getId()) != null) {
                resultado.getMensagensErro().adicionar("Serial do desktop já existente");
            } else {
                if (desktopDAO.incluir(desk)) {
                    resultado.setOperacaoRealizada(true);
                }
            }
        }
        return resultado;
    }

    public ResultadoMediator alterarDesktop(Desktop desk) {
        ResultadoMediator resultado = validarDesktop(desk);
        if (!resultado.temErros()) {
            if (desktopDAO.buscar(desk.getId()) == null) {
                resultado.getMensagensErro().adicionar("Serial do desktop não existente");
            } else {
                if (desktopDAO.alterar(desk)) {
                    resultado.setOperacaoRealizada(true);
                }
            }
        }
        return resultado;
    }

    public ResultadoMediator excluirNotebook(String idTipoSerial) {
        ResultadoMediator res = new ResultadoMediator();
        if (StringUtils.estaVazia(idTipoSerial)) {
            res.incluirErro("Notebook", "Id do tipo + serial do notebook não informado");
            return res;
        }
        if (notebookDAO.buscar(idTipoSerial) == null) {
            res.getMensagensErro().adicionar("Serial do notebook não existente");
        } else {
            if (notebookDAO.excluir(idTipoSerial)) {
                res.setOperacaoRealizada(true);
            }
        }
        return res;
    }

    public ResultadoMediator excluirDesktop(String idTipoSerial) {
        ResultadoMediator res = new ResultadoMediator();
        if (StringUtils.estaVazia(idTipoSerial)) {
            res.incluirErro("Desktop", "Id do tipo + serial do desktop não informado");
            return res;
        }
        if (desktopDAO.buscar(idTipoSerial) == null) {
            res.getMensagensErro().adicionar("Serial do desktop não existente");
        } else {
            if (desktopDAO.excluir(idTipoSerial)) {
                res.setOperacaoRealizada(true);
            }
        }
        return res;
    }

    public Notebook buscarNotebook(String idTipoSerial) {
        if (StringUtils.estaVazia(idTipoSerial)) {
            return null;
        }
        return notebookDAO.buscar(idTipoSerial);
    }

    public Desktop buscarDesktop(String idTipoSerial) {
        if (StringUtils.estaVazia(idTipoSerial)) {
            return null;
        }
        return desktopDAO.buscar(idTipoSerial);
    }
}