package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Corredor;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Nadador;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Predador;

public class Ornitorrinco extends Mamifero implements Nadador,Corredor, Predador{

    public Ornitorrinco(String nome, int idade, boolean temPelo) {
        super(nome, idade, true);
    }

    
    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está ronronando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo insetos");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo pela selva");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando ");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando insetos");
    }
    
}
