/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.aula5;

/**
 *
 * @author IVANILDODESANTANAJUN
 */
public class Administrar {
    public static void main(String[] args) {
// Criando un objeto da subclasse Cachorro
Gerente GerenteDaEmpresa = new Gerente ("Paulo", 45, "Getente de vendas");
System.out.println("--- Detalhes do Objeto--");
// Acessa atributos herdados através de Getters
System.out.println("Nome:" + GerenteDaEmpresa.getNome());
// Herdado de Animal
System.out.println("Idade: " + GerenteDaEmpresa.getIdade());
// Herdado de Animal
// Acessa atributo especifico
System.out.println("cargo: " + GerenteDaEmpresa.getCargo());
// Especifico do Gerente
System.out.println("\n--- Comportamentos ---");
// Executa o método sobrescrito (vende!)
GerenteDaEmpresa.vendeProdutos();
// Executa o método especifico
GerenteDaEmpresa.fazGestao();
    }
}
