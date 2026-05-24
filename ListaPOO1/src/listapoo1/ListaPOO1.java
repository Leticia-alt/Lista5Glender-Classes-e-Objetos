/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listapoo1;
import java.util.Scanner;

/**
 *
 * @author Pc0w0
 */
public class ListaPOO1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Digite seu nome? ");
        String nome = entrada.nextLine();
        
        System.out.println("Digite seu sobrenome? ");
        String sobrenome = entrada.nextLine();
        
         System.out.print("Digite a idade: ");
        int idade = entrada.nextInt();

        System.out.print("Digite a altura: ");
        double altura = entrada.nextDouble();

        System.out.print("Digite o peso: ");
        double peso = entrada.nextDouble();
        
         Pessoa pessoa = new Pessoa(nome, sobrenome, idade, altura, peso);
        
        pessoa.Calculaimc();
        
        System.out.println("\n////Resultados///");
        System.out.println("nome " + pessoa.getNome()+ " " + pessoa.getSobrenome());
        System.out.println("Imc: " + pessoa.getImc());
        System.out.println("Classificação: " + pessoa.InformaObesidade());
        

    }
    
}
