package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Nadador;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Predador;

public class Golfinho extends Mamifero implements Nadador, Predador{

    public Golfinho(String nome, int idade, boolean temPelo) {
        super(nome, idade, false);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() +  " está assoviando");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo peixinhos");
    }

    @Override
    public void nadar() {
        System.out.println(getNome() + " está nadando em mar aberto");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está caçando comida na água");
    }

    
    
    
}
