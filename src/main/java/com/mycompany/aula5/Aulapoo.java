/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula5;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Aulapoo {
    
     public static void main(String[] args) {
// Criando un objeto da subclasse Cachorro
Cachorro meuCachorro = new Cachorro ("Rex", 3, "Pastor Alemão");
System.out.println("--- Detalhes do Objeto--");
// Acessa atributos herdados através de Getters
System.out.println("Nome:" + meuCachorro.getNome());
// Herdado de Animal
System.out.println("Idade: " + meuCachorro.getIdade());
// Herdado de Animal
// Acessa atributo especifico
System.out.println("Raça: " + meuCachorro.getRaca());
// Especifico de Cachorro
System.out.println("\n--- Comportamentos ---");
// Executa o método sobrescrito (Late!)
meuCachorro.emitirSom();
// Executa o método especifico
meuCachorro.abanarRabo();
    }
        
}
    

