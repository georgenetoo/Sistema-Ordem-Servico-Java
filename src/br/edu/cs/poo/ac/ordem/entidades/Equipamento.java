package br.edu.cs.poo.ac.ordem.entidades;

import br.edu.cs.poo.ac.utils.Registro;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
public abstract class Equipamento implements Registro, Serializable {

    private String serial;
    private String descricao;
    private boolean ehNovo;
    private double valorEstimado;

    public abstract String getIdTipo();

    @Override
    public String getId() {
        return getIdTipo() + this.serial;
    }
}