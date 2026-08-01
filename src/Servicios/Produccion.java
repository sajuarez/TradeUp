package Servicios;
import java.util.*;
import Clases.Servicios;
import Clases.Usuario;
public class Produccion extends Servicios {
    public static Vector<Produccion> producciones = new Vector<>();
    public static Vector<String> imagenes = new Vector<>();
    
    private String Proyecto;
    private String formato;
    private String requisitosProdu;
    private String usocomercial;
    private String Copyright;

    public Produccion(String Proyecto, String formato, String requisitosProdu, String usocomercial, String Copyright, String nombreServicio, String descripcion, double precio, String tipo, String calleServicio, String ciudadServicio, String estadoServicio, String numeroServicio, String cpServicio, String coordenadas, String recomendaciones, String horario, String edad, Usuario user) {
        super(nombreServicio, descripcion, precio, tipo, calleServicio, ciudadServicio, estadoServicio, numeroServicio, cpServicio, coordenadas, recomendaciones, horario, edad, user);
        this.Proyecto = Proyecto;
        this.formato = formato;
        this.requisitosProdu = requisitosProdu;
        this.usocomercial = usocomercial;
        this.Copyright = Copyright;
    }
    
    public void modificacionProdu(String nombreServicio, String descripcion, double precio, String tipo, String calleServicio, String ciudadServicio, String estadoServicio, String numeroServicio, String cpServicio, String coordenadas, String recomendaciones, String horario, String edad, String Proyecto, String formato, String requisitosProdu, String usocomercial, String Copyright) {
        this.setNombreServicio(nombreServicio);
        this.setDescripcion(descripcion);
        this.setPrecio(precio);
        this.setTipo(tipo);
        this.setCalleServicio(calleServicio);
        this.setCiudadServicio(ciudadServicio);
        this.setEstadoServicio(estadoServicio);
        this.setNumeroServicio(numeroServicio);
        this.setCpServicio(cpServicio);
        this.setCoordenadas(coordenadas);
        this.setRecomendaciones(recomendaciones);
        this.setHorario(horario);
        this.setEdad(edad);
        this.Proyecto = Proyecto;
        this.formato = formato;
        this.requisitosProdu = requisitosProdu;
        this.usocomercial = usocomercial;
        this.Copyright = Copyright;
    }
    
    public static void Predeterminados() {
        Usuario user1 = Usuario.getnombreuser("anaas");
        Usuario user2 = Usuario.getnombreuser("metalgex");
        Produccion s1 = new Produccion("Diseño grafico", "Jpg, Png, PDF", "Referencias y paleta de colores", "No", "Crative commons", "Diseño de logos", "¿Necesitas un logo para tu negocio o empresa?", 80, "Produccion y creativos", "Lomas", "Frontera", "Coahuila", "4353", "23523", "5435.5643.356", "Tener en cuenta que la duracion puede variar", "Mañana", "21-30", user1);
        Produccion s2 = new Produccion("Diseño de marca", "Jpg, Png, PDF", "Referencias y colores", "Si", "Creative commons", "Diseño de marca", "Hacemos diseño de marcas a empresas o negocios personalizadas", 100, "Produccion y creativos", "Roma", "Monclova", "Coahuila", "45643", "54753", "8977.657.5463", "Tener en cuenta que la duracion puede variar", "Mañana", "31-40", user2);
        producciones.add(s2);
        Servicios.generales.add(s2);
        producciones.add(s1);
        Servicios.generales.add(s1);
        
        String i1 = "/Users/santi/Desktop/TradeUp/src/Imagenes/logo.jpg";
        String i2 = "/Users/santi/Desktop/TradeUp/src/Imagenes/marca.jpg";
        Produccion.imagenes.add(i2);
        Produccion.imagenes.add(i1);
        
        Servicios.imagenes.add(i2);
        Servicios.imagenes.add(i1);
        
        user1.publicar(s1);
        user1.aggimagenepub(i1);
        user2.publicar(s2);
        user2.aggimagenepub(i2);
    }

    public static Vector<Produccion> getProducciones() {
        return producciones;
    }

    public static void aggProducciones(Produccion i) {
        producciones.add(i);
    }

    public String getProyecto() {
        return Proyecto;
    }

    public void setProyecto(String Proyecto) {
        this.Proyecto = Proyecto;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getRequisitosProdu() {
        return requisitosProdu;
    }

    public void setRequisitosProdu(String requisitosProdu) {
        this.requisitosProdu = requisitosProdu;
    }

    public String getUsocomercial() {
        return usocomercial;
    }

    public void setUsocomercial(String usocomercial) {
        this.usocomercial = usocomercial;
    }

    public String getCopyright() {
        return Copyright;
    }

    public void setCopyright(String Copyright) {
        this.Copyright = Copyright;
    }
    
    public String InfoProduccion() {
        String cadena="";
        cadena+=InfoAll()
                + "\n==============================================================================================="
                + "\n                                   𝗜𝗡𝗙𝗢𝗥𝗠𝗔𝗖𝗜𝗢𝗡 𝗔𝗗𝗜𝗖𝗜𝗢𝗡𝗔𝗟"
                + "\n-----------------------------------------------------------------------------------------------"
                + "\n𝗦𝗘𝗥𝗩𝗜𝗖𝗜𝗢: "+getProyecto()
                + "\n𝗙𝗢𝗥𝗠𝗔𝗧𝗢 𝗗𝗘 𝗘𝗡𝗧𝗥𝗘𝗚𝗔: "+getFormato()
                + "\n𝗥𝗘𝗤𝗨𝗜𝗦𝗜𝗧𝗢𝗦: "+getRequisitosProdu()
                + "\n𝗨𝗦𝗢 𝗖𝗢𝗠𝗘𝗥𝗖𝗜𝗔𝗟: "+getUsocomercial()
                + "\n𝗗𝗘𝗥𝗘𝗖𝗛𝗢𝗦 𝗗𝗘 𝗔𝗨𝗧𝗢𝗥: "+getCopyright();
        return cadena;
    }
    
    public static String viewProdu() {
        String cadena="";
        if (producciones.isEmpty()) {
            cadena="No hay servicios registrados";
        } else {
            for (int i = 0; i < producciones.size(); i++) {
            Produccion service = producciones.get(i);
            cadena+=(i+1)+"- "+service.getNombreServicio()+" $"+service.getPrecio()+"\n";
        }
            cadena+="===============================================================================================";
        }
        return cadena;
    }
}
