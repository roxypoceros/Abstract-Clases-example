/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package ExampleAbstractClases;

/**
 *
 * @author rox_g
 */
// 10. Implementar la interfaz IFigure con la palabra reservada implements
public class Rectangle implements IFigure {
    //1. Agregar 2 atibutos privados, base and heigth
    private double base;
    private double heigth;
    
    //2. Constructor: asignar los parámetros a los atributos de la clase 
    Rectangle (double base, double heigth){
        this.base = base;
        this.heigth = heigth;
    }
    
    //11. Escribir las acciones que realizarán los métodos abstractos de IFigure. 
    @Override
    public void draw(){
        System.out.println("Printing a Rectangle");
    }
    
    @Override
    public double calculateArea(){
        return this.base * this.heigth;
    }    
    
    @Override
    public void printArea(){
        System.out.println("The area of the rectangle is: " + this.calculateArea());
    }
}
