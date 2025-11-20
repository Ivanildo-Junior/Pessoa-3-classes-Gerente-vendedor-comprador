/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula5;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Cachorro extends Animal {
    //Atributo especifico de subclasse
    private String raca;
    //1. Chamada obrigatoria ao construtos da Subclasse
    // (necessario para inicializar nome e idade)
    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade);
        
        //2.Inicialização do atributo especifico da subclasse
        this.raca = raca;
    }
    //Metodo Sobrescrito (Polimorfismo/Override)
    // O metodo emitirSom() do cachorro Subtitulo o do Animal
    @Override
    public void emitirSom(){
        System.out.println("O Cachorro late: Au Au!");
    }
    // metodo especifico da subclasse
    public void abanarRabo(){
        System.out.println(this.getNome() + "Esta abanando o rabo.");
    }
    // Getter para o atributo especifico
    public String getRaca(){
        return raca;
        
    }
    
    
}
