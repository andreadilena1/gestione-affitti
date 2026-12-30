package it.andrea.affitti.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Contratto{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "unita_id")
    private Unita unita;

    @ManyToOne
    @JoinColumn(name = "inquilino_id")
    private Inquilino inquilino;

    private LocalDate dataInizio;

    private LocalDate dataFine;

    private BigDecimal canoneMensile;

    private BigDecimal quotaCondominio;

    private Short giornoPagamento = 5;

    private BigDecimal cauzioneImporto;

    private LocalDate cauzioneDataVersamento;

    @Enumerated(EnumType.STRING)
    private StatoCauzione cauzioneStato;

    private LocalDate cauzioneDataRestituzione;

    private BigDecimal cauzioneImportoRestituito;

    protected Contratto(){

    }

    public Contratto(Unita unita, Inquilino inquilino, LocalDate dataInizio, LocalDate dataFine, BigDecimal canoneMensile, BigDecimal quotaCondominio){
        this.unita = unita;
        this.inquilino = inquilino;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
        this.canoneMensile = canoneMensile;
        this.quotaCondominio = quotaCondominio;
    }

    public Long getId(){
        return id;
    }

    public void setUnita(Unita unita){
        this.unita = unita;
    }

    public Unita getUnita(){
        return unita;
    }

    public void setInquilino(Inquilino inquilino){
        this.inquilino = inquilino;
    }

    public Inquilino getInquilino(){
        return inquilino;
    }

    public void setDataInizio(LocalDate dataInizio){
        this.dataInizio = dataInizio;
    }

    public LocalDate getDataInizio(){
        return dataInizio;
    }

    public void setDataFine(LocalDate dataFine){
        this.dataFine = dataFine;
    }

    public LocalDate getDataFine(){
        return dataFine;
    }

    public void setCanoneMensile(BigDecimal canoneMensile){
        this.canoneMensile = canoneMensile;
    }

    public BigDecimal getCanoneMensile(){
        return canoneMensile;
    }

    public void setQuotaCondominio(BigDecimal quotaCondominio){
        this.quotaCondominio = quotaCondominio;
    }

    public BigDecimal getQuotaCondominio(){
        return quotaCondominio;
    }

    public Short getGiornoPagamento() {
        return giornoPagamento;
    }

    public void setGiornoPagamento(Short giornoPagamento) {
        this.giornoPagamento = giornoPagamento;
    }

    public BigDecimal getCauzioneImporto() {
        return cauzioneImporto;
    }

    public void setCauzioneImporto(BigDecimal cauzioneImporto) {
        this.cauzioneImporto = cauzioneImporto;
    }

    public LocalDate getCauzioneDataVersamento() {
        return cauzioneDataVersamento;
    }

    public void setCauzioneDataVersamento(LocalDate cauzioneDataVersamento) {
        this.cauzioneDataVersamento = cauzioneDataVersamento;
    }

    public StatoCauzione getCauzioneStato() {
        return cauzioneStato;
    }

    public void setCauzioneStato(StatoCauzione cauzioneStato) {
        this.cauzioneStato = cauzioneStato;
    }

    public LocalDate getCauzioneDataRestituzione() {
        return cauzioneDataRestituzione;
    }

    public void setCauzioneDataRestituzione(LocalDate cauzioneDataRestituzione) {
        this.cauzioneDataRestituzione = cauzioneDataRestituzione;
    }

    public BigDecimal getCauzioneImportoRestituito() {
        return cauzioneImportoRestituito;
    }

    public void setCauzioneImportoRestituito(BigDecimal cauzioneImportoRestituito) {
        this.cauzioneImportoRestituito = cauzioneImportoRestituito;
    }
}
