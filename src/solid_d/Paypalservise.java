/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_d;

/**
 *
 * @author jepeh
 */
public class Paypalservise implements IProcesarpago {
    @Override
    public void pagar(double monto) {
        System.out.println("Procesando pago de $" + monto + " via PayPal API...");
    }
    
}
