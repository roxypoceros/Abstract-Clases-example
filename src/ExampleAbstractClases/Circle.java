/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package ExampleAbstractClases;

/**
 *
 * @author rox_g
 */

//7. Implementar la interfaz IFigura con la palabra reservada implements 
public class Circle implements IFigure {
    //3. Atributo double static y constante que define el valor de PI
    private static final double PI = 3.1416;
    
    //4. Atributo del radio del círculo 
    private double ratio;
    
    //5. Constructor: Asignar el valor del parámetro ratio al del atributo 
    Circle(double ratio){
        this.ratio = ratio;
    }
    
    /**8. Describir en cada método las acciones que van a realizar 
           * al implementar los métodos abstractos de IFigure */
    @Override
    public void draw(){
        System.out.println("Printing a Circle");
    }
    
    // 9. Retornar la evaluación de la fórmula para el área del círculo.
    @Override
    public double calculateArea(){
        return PI * Math.pow(this.ratio, 2);
    }
    
    @Override
    public void printArea(){
        System.out.println("The area of the Circle is: " + this.calculateArea());    
    }
    
}
