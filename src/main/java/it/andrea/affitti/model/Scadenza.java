package it.andrea.affitti.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Scadenza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contratto_id")
    private Contratto contratto;

    private LocalDate mese;

    private BigDecimal importoCanone;

    private BigDecimal importoCondominio;

    private LocalDate dataPagamento;

    protected Scadenza(){

    }

    public Scadenza(Contratto contratto, LocalDate mese, BigDecimal importoCanone, BigDecimal importoCondominio){
        this.contratto = contratto;
        this.mese = mese;
        this.importoCanone = importoCanone;
        this.importoCondominio = importoCondominio;
    }

    public Long getId() {
        return id;
    }

    public Contratto getContratto(){
        return contratto;
    }

    public LocalDate getMese(){
        return mese;
    }

    public BigDecimal getImportoCanone(){
        return importoCanone;
    }

    public BigDecimal getImportoCondominio() {
        return importoCondominio;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public LocalDate getDataPagamento(){
        return dataPagamento;
    }

    public boolean isPagata(){
        return dataPagamento != null;
    }

    public BigDecimal getTotale(){
        return importoCanone.add(importoCondominio);
    }

    public LocalDate getDataScadenza(){
        return mese.withDayOfMonth(contratto.getGiornoPagamento());
    }

    public boolean isInRitardo(LocalDate oggi) {
        return !isPagata() && oggi.isAfter(getDataScadenza());
    }
}
