/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula5;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Vendedor extends Pessoa {
    
    public Vendedor(String nome, int idade, String cargo) {
        super(nome, idade, cargo);
        //2.Inicialização do atributo especifico da subclasse
        this.cargo = cargo;
    }
    //Metodo Sobrescrito (Polimorfismo/Override)
    // O metodo emitirSom() do cachorro Subtitulo o do Animal
    public void tiraPedidos(){
        System.out.println("Faz pedidos de produtos!");
    }
    // metodo especifico da subclasse
    public void fazVendas(){
        System.out.println(this.getNome() + "Faz vendas de produtos.");
    }
    // Getter para o atributo especifico
    public String getVendedor(){
        return cargo;
    }
    
}
