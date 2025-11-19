package br.edu.cs.poo.ac.ordem.daos;

import br.edu.cs.poo.ac.ordem.entidades.Desktop;
import br.edu.cs.poo.ac.utils.Registro;

public class DesktopDAO extends DAOGenerico {

    @Override
    public Class<?> getClasseEntidade() {
        return Desktop.class;
    }

    public Desktop buscar(String id) {
        return (Desktop) super.buscar(id);
    }

    public boolean incluir(Desktop desktop) {
        return super.incluir(desktop);
    }

    public boolean alterar(Desktop desktop) {
        return super.alterar(desktop);
    }

    public boolean excluir(String id) {
        return super.excluir(id);
    }

    public Desktop[] buscarTodos() {
        Registro[] rets = super.buscarTodos();
        Desktop[] desktops = new Desktop[rets.length];
        for (int i = 0; i < rets.length; i++) {
            desktops[i] = (Desktop) rets[i];
        }
        return desktops;
    }
}