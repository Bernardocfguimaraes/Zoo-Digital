package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;

import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Corredor;
import br.edu.atitus.bernardo_guimaraes.zoo_digital.comportamento.Predador;

public class Camaleao extends Reptil implements Corredor, Predador{

    public Camaleao(String nome, int idade, boolean temEscama) {
        super(nome, idade, true);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + " está grunhindo");
    }

    @Override
    public void comer() {
        System.out.println(getNome() + " está comendo uma joaninha ");
    }

    @Override
    public void correr() {
        System.out.println(getNome() + " está correndo enquanto troca de cor ");
    }

    @Override
    public void cacar() {
        System.out.println(getNome() + " está predando um inseto pequeno ");
    }
    
}