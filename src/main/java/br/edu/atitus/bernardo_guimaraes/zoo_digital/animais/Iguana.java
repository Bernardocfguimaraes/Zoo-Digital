package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Corredor;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Nadador;

public class Iguana extends Reptil implements Nadador, Corredor{

    public Iguana(String nome, int idade, boolean temEscama) {
        super(nome, idade, true);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está chiando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo frutinhas ");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo devagar ");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando proativamente ");
    }
    
}
