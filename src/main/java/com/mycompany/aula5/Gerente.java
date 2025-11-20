/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula5;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Gerente extends Pessoa {
    
    public Gerente(String nome, int idade, String cargo) {
        super(nome, idade, cargo);
        //2.Inicialização do atributo especifico da subclasse
        this.cargo = cargo;
    }
    //Metodo Sobrescrito (Polimorfismo/Override)
    // O metodo emitirSom() do cachorro Subtitulo o do Animal
    @Override
    public void vendeProdutos(){
        System.out.println("Faz vendas de produtos!");
    }
    // metodo especifico da subclasse
    public void fazGestao(){
        System.out.println(this.getNome() + " Faz a Gestao a empresa.");
    }
    // Getter para o atributo especifico
    public String getGerente(){
        return cargo;
        
    }
    }
    
    

