package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Corredor;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Nadador;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Predador;

public class Crocodilo extends Reptil implements Nadador, Corredor, Predador{

    public Crocodilo(String nome, int idade, boolean temEscama) {
        super(nome, idade, true);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está bramando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está enchendo a barriga de carne ");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo de volta para água ");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando atrás de uma presa ");
    }
    
    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando uma Zebra na selva ");
    }
    
}