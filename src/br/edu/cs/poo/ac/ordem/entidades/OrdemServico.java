package br.edu.cs.poo.ac.ordem.entidades;

import br.edu.cs.poo.ac.utils.Registro;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class OrdemServico implements Registro, Serializable {

    private Cliente cliente;
    private PrecoBase precoBase;
    private Notebook notebook;
    private Desktop desktop;
    private LocalDateTime dataHoraAbertura;
    private int prazoEmDias;
    private double valor;

    public LocalDate getDataEstimadaEntrega() {
        return this.dataHoraAbertura.toLocalDate().plusDays(this.prazoEmDias);
    }

    public String getNumero() {
        String idTipo = "";
        if (this.notebook != null) {
            idTipo = this.notebook.getIdTipo();
        } else if (this.desktop != null) {
            idTipo = this.desktop.getIdTipo();
        }

        String ano = String.valueOf(dataHoraAbertura.getYear());
        String mes = String.format("%02d", dataHoraAbertura.getMonthValue());
        String dia = String.format("%02d", dataHoraAbertura.getDayOfMonth());
        String hora = String.format("%02d", dataHoraAbertura.getHour());
        String minuto = String.format("%02d", dataHoraAbertura.getMinute());
        String docCliente = this.cliente.getCpfCnpj();

        String prefixo = idTipo + ano + mes + dia + hora + minuto;

        if (docCliente != null && docCliente.length() > 11) { // CNPJ
            return prefixo + docCliente;
        } else { // CPF
            return prefixo + "000" + docCliente;
        }
    }

    @Override
    public String getId() {
        return getNumero();
    }
}