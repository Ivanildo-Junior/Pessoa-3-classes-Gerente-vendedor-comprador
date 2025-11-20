/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula5;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Pessoa {
    // 1. Atributos da Superclasse
    public String nome;
    public int idade;
    public String cargo;
    
    
    // 2. Construtor da Superclasse
    public Pessoa(String nome, int idade, String cargo){
        this.nome = nome;
        this.idade = idade;
        this.cargo = cargo;
    }
    //3. Método comum
    public void vendeProdutos(){
        System.out.println("A empresa vende produtos");
    }
    //4. Getters para acessar atributos privados (Encapsulamento)
    public String getNome(){
        return nome;
    }
    public int getIdade(){
        return idade;
        
    }
    public String getCargo(){
        return cargo;
        
    }
}
