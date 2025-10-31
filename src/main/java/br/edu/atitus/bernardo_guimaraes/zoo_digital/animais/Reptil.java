package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;
public abstract class Reptil extends Animal {
    private boolean temEscama;

    public Reptil(String nome, int idade, boolean temEscama) {
        super(nome, "Réptil", idade);
        this.temEscama = temEscama;
    }

    public boolean isTemEscama() {
        return temEscama;
    }

    public void setTemEscama(boolean temEscama) {
        this.temEscama = temEscama;
    }

    public void botarOvo(){
        System.out.println(this.getNome() + " está colocando ovinhos.");
    }
    
}
