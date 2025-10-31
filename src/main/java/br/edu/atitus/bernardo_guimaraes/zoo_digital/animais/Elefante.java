package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Corredor;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Nadador;

public class Elefante extends Mamifero implements Nadador,Corredor{

	public Elefante(String nome, int idade, boolean temPelo) {
        super(nome, idade, true);
    }

    
    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está bramindo");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo arbustos");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo ");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando com usa tromba");
    }
    
}