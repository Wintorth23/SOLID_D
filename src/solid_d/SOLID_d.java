/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solid_d;

/**
 *
 * @author jepeh
 */
public class SOLID_d {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Tienda compra1 = new Tienda(new Paypalservise());
        compra1.realizarCompra(100.0);

        
        Tienda compra2 = new Tienda(new Service());
        compra2.realizarCompra(250.0);
    }
    
}
