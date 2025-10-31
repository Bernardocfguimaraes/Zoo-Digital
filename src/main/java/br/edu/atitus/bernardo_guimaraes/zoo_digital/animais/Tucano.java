package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Predador;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Voador;

public class Tucano extends Ave implements Voador, Predador{

    public Tucano(String nome, int idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está gorjeando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo plantinhas do lago");
    }

    @Override
    public void voar() {
        System.out.println(getNome() + " saiu voando");
       
    }
    
    @Override
    public void cacar() {
        System.out.println(getNome() + " caçou a comida");
    }

    
}
