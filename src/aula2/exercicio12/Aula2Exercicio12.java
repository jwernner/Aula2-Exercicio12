/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula2.exercicio12;

import javax.swing.JOptionPane;

/**
 *
 * @author jwern
 */
public class Aula2Exercicio12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    int a,b;
    a = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de a:"));
    b = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de b:"));

    if(a > b){
        JOptionPane.showMessageDialog(null,"O número maior é: " + a);
    }else{
        if(a == b){
            JOptionPane.showMessageDialog(null,"Os números são iguais ");
        }else{
            JOptionPane.showMessageDialog(null,"O número maior é: " + b);
}
}
    }
    
}
