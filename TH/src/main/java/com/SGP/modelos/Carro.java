package com.sgp.modelos;  // Declaração do pacote

public class Carro {
    
    private String marca;  // Atributo privado, acessível somente dentro da classe Pessoa
    private int ano;  // Atributo privado, acessível somente dentro da classe Pessoa
    private int modelo;  // Atributo privado, acessível somente dentro da classe Pessoa


    // Construtor que recebe nome e idade como parâmetros
    public Carro(String marca, int modelo, int ano){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    // Construtor sobrecarregado que recebe apenas o nome
    // Inicializa com valores padrão: nome="Carlos" e idade=20
    public Carro() {
        this.marca = "Ferrari";
        this.ano = 20;
        this.modelo = "LaFerrari";
    }

    // Método que exibe uma mensagem de saudação com o nome e idade da pessoa
    public void saudacao() {
        System.out.println("Olá, " + nome + "!" + " Você tem " + idade + " anos.");
    }

    // Métodos Getters e Setters para acesso controlado aos atributos privados
    
    // Retorna a marca do carro
    public String getNome() {
        return marca
    }

    // Retorna o modelo do carro
    public int getIdade() {
        return modelo
    }

    // Define um novo nome para a pessoa
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Define uma nova idade para a pessoa
    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Sobrescrita do método toString para uma representação textual do objeto
    @Override
    public String toString() {
        return "Pessoa [nome=" + nome + ", idade=" + idade + "]";
    }
}