/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package retangulo;

/**
 *
 * @author Gabriel
 */
public class Retangulo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        
    }
    public double comprimento;
    public double largura;

    public double calcularArea() 
    {
        double resultadoArea = comprimento * largura; 
        return resultadoArea;
    }

    public double calcularPerimetro() {
     
        double resultadoPerimetro = 2 * (comprimento + largura); 
        return resultadoPerimetro; // TODO code application logic here
    }
    
}
