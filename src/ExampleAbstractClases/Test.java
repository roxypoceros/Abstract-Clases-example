/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package ExampleAbstractClases;

/**
 *
 * @author rox_g
 */
//12. Se creó esta nueva clase Test para iniciar con la ejecución del programa
public class Test {
    //13. pevm
    public static void main(String[] args) {
        //14. Definir una instancia de rectángulo
        // Pasar parámetros definidos en el constructor (base, heigth)
        Rectangle rectangle = new Rectangle(10.3, 20.0);
        //15. Para el rectángulo llamar al método printArea() de la clase con la implementación de IFigure
        rectangle.printArea();
        
        //16. Definir una instancia de círculo
        // Pasar como parámetro el área del círculo.
        Circle circle = new Circle(9.5);
        circle.printArea();
        
        /**
         *      Sample of output
         * 
         *      The area of the rectangle is: 206.0
                  The area of the Circle is: 283.5294
         */
        
        
    }
}
