package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Nadador;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Predador;

public class CobraCoral extends Reptil implements Nadador, Predador{

    public CobraCoral(String nome, int idade, boolean temEscamaa) {
        super(nome, idade, true);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está sibilando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo um sapo ");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando perfeitamente ");
    }
    
    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando outra cobra ");
    }
    
}