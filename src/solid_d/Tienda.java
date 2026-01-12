/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_d;

/**
 *
 * @author jepeh
 */
public class Tienda {
    private IProcesarpago metodoPago;

    
    public Tienda(IProcesarpago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public void realizarCompra(double total) {
        
        metodoPago.pagar(total);
    }
}
