package Clases;
import Paneles.Login;
import java.util.*;
import java.time.LocalDateTime;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
public class CarritoC {
    private Vector<Citas> carrito = new Vector<>();
    private Vector<String> imagenes = new Vector<>();
    
    private double total;

    public CarritoC() {
    }

    public Vector<Citas> getCarrito() {
        return carrito;
    }

    public void setCarrito(Vector<Citas> carrito) {
        this.carrito = carrito;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
    
    public double Total() {
        double total = 0;
        for (Citas cita : carrito) {
            total += cita.getSubtotal();
        }
        return total;
    }

    
    public void aggcita(Citas cita) {
        carrito.add(cita);
        total+=cita.getSubtotal();
    }

    public Vector<String> getImagenes() {
        return imagenes;
    }

    public void setImagenes(Vector<String> imagenes) {
        this.imagenes = imagenes;
    }
    
    public void aggimagen(String img) {
        imagenes.add(img);
    }
    
    public String viewcarrito() {
        String cadena="";
        if (carrito.isEmpty()) {
            cadena="                                   ¡EL CARRITO ESTA VACIO!";
        } else {
            total=0;
            for (int i = 0; i < carrito.size(); i++) {
                Citas cita = carrito.get(i);
                cadena+=(i+1)+"- "+cita.InfoCarrito()+"\n";
                total+=cita.getSubtotal();
            }
            cadena+=total;
        }
        return cadena;
    }
    
    public void vaciarcarrito() {
        carrito.clear();
        total=0;
    } 
    
    public void pagarcarrito(Usuario user) {
        double totalfinal = 0;
        for (int i = 0; i < carrito.size(); i++) {
            Citas cita = carrito.get(i);
            String ruta = "";
            if (i < this.getImagenes().size()) { 
                ruta = this.getImagenes().get(i);
            }
            totalfinal += cita.getServicio().getPrecio() * cita.getHoras();
            user.getComprados().add(cita);
            user.getImgcomp().add(ruta);
        }
        user.setSaldo(user.getSaldo() - totalfinal);
        user.movimientos(totalfinal);
        vaciarcarrito();
    }
}
