package it.andrea.affitti.model;

import jakarta.persistence.*;

@Entity
public class Unita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoUnita tipo;

    @ManyToOne
    @JoinColumn(name = "immobile_id")
    private Immobile immobile;

    protected Unita(){

    }

    public Unita (String nome, TipoUnita tipo, Immobile immobile) {
        this.nome = nome;
        this.tipo = tipo;
        this.immobile = immobile;
    }

    public Long getId(){
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setTipo(TipoUnita tipo) {
        this.tipo = tipo;
    }

    public TipoUnita getTipo() {
        return tipo;
    }

    public void setImmobile(Immobile immobile) {
        this.immobile = immobile;
    }

    public Immobile getImmobile() {
        return immobile;
    }
}
