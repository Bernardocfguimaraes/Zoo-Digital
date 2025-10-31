package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Voador;

public class Urubu extends Ave implements Voador{

    public Urubu(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está crocitando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo carniça ");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " saiu voando");
       
    }
    
    
}