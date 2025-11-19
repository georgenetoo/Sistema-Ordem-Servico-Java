package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Notebook;
import br.edu.cs.poo.ac.utils.Registro;

public class NotebookDAO extends DAOGenerico {

    @Override
    public Class<?> getClasseEntidade() {
        return Notebook.class;
    }

    public Notebook buscar(String id) {
        return (Notebook) super.buscar(id);
    }

    public boolean incluir(Notebook notebook) {
        return super.incluir(notebook);
    }

    public boolean alterar(Notebook notebook) {
        return super.alterar(notebook);
    }

    public boolean excluir(String id) {
        return super.excluir(id);
    }

    public Notebook[] buscarTodos() {
        Registro[] rets = super.buscarTodos();
        Notebook[] notebooks = new Notebook[rets.length];
        for (int i = 0; i < rets.length; i++) {
            notebooks[i] = (Notebook) rets[i];
        }
        return notebooks;
    }
}