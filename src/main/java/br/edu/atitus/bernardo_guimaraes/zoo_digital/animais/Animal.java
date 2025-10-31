package br.edu.atitus.bernardo_guimaraes.zoo_digital.animais;
public abstract class Animal {
    private static int contador=0;
    public static int getTotalAnimais() {
        return Animal.contador;
    }

    private String nome;
    private String especie;
    private int idade;

    public Animal(String nome, String especie, int idade) {
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
        Animal.contador++;
    }

    public static int getContador(){
        return contador;
    }

    public abstract void emitirSom();
    public abstract void comer();

    public final String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    
    @Override
    public String toString() {
    	return "Nome: " + this.nome + ", Idade: " + this.idade + ", Espécie: " + this.especie;
    }
    
}