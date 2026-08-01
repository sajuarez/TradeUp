package Servicios;
import java.time.LocalDate;
import java.util.*;
import Clases.Servicios;
import Clases.Usuario;
public class Entretenimiento extends Servicios{
    public static Vector<Entretenimiento> shows = new Vector<>();
    public static Vector<String> imagenes = new Vector<>();
    
    private String tipoShow;
    private String RequisitosShow;
    private String materialShow;

    public Entretenimiento(String tipoShow, String RequisitosShow, String materialShow, String nombreServicio, String descripcion, double precio, String tipo, String calleServicio, String ciudadServicio, String estadoServicio, String numeroServicio, String cpServicio, String coordenadas, String recomendaciones, String horario, String edad, Usuario user) {
        super(nombreServicio, descripcion, precio, tipo, calleServicio, ciudadServicio, estadoServicio, numeroServicio, cpServicio, coordenadas, recomendaciones, horario, edad, user);
        this.tipoShow = tipoShow;
        this.RequisitosShow = RequisitosShow;
        this.materialShow = materialShow;
    }
    
    public void modificacionShows(String nombreServicio, String descripcion, double precio, String tipo, String calleServicio, String ciudadServicio, String estadoServicio, String numeroServicio, String cpServicio, String coordenadas, String recomendaciones, String horario, String edad, String tipoShow, String RequisitosShow, String materialShow) {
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
        this.tipoShow = tipoShow;
        this.RequisitosShow = RequisitosShow;
        this.materialShow = materialShow;
    }
    
    public static void predeterminados() {
        Usuario user1 = Usuario.getnombreuser("AgateAura");
        Usuario user2 = Usuario.getnombreuser("LaFuria");
        Entretenimiento s1 =(new Entretenimiento("DJ", "Tener tomacorrientes en el lugar de servicio", "Tomacorrientes de 90v", "DJ para fiestas", "Disfruta de excelente musica en vivo por DJ", 150, "Entretenimiento", "Minerva", "Monclova", "Coahuila", "3928", "32523", "3463.43634.34534", "Tener en cuenta el gasto de luz de toda la decoracion e iluminacion", "Noche", "21-30", user1));
        Entretenimiento s2 =(new Entretenimiento("Payaso", "Recursos como globos y material didactico", "Bocina y microfonos", "Payaso para eventos", "Contrata un gracioso payaso para tus eventos infantiles", 80, "Entretenimiento", "Amapolas", "Reynosa", "Tamaulipas", "4252", "43522", "345.243532.2435", "Tener en cuenta que el show durara las horas que contrate", "Tarde", "1-10", user2));
        shows.add(s2);
        Servicios.generales.add(s2);
        shows.add(s1);
        Servicios.generales.add(s1);
        
        String i1 = "/Users/santi/Desktop/TradeUp/src/Imagenes/dj.jpg";
        String i2 = "/Users/santi/Desktop/TradeUp/src/Imagenes/payaso2.jpg";
        Entretenimiento.imagenes.add(i2);
        Entretenimiento.imagenes.add(i1);
        
        Servicios.imagenes.add(i2);
        Servicios.imagenes.add(i1);
        
        user1.publicar(s1);
        user1.aggimagenepub(i1);
        user2.publicar(s2);
        user2.aggimagenepub(i2);
    }

    public static Vector<Entretenimiento> getShows() {
        return shows;
    }

    public static void aggShows(Entretenimiento i) {
        shows.add(i);
    }

    public String getTipoShow() {
        return tipoShow;
    }

    public void setTipoShow(String tipoShow) {
        this.tipoShow = tipoShow;
    }

    public String getRequisitosShow() {
        return RequisitosShow;
    }

    public void setRequisitosShow(String RequisitosShow) {
        this.RequisitosShow = RequisitosShow;
    }

    public String getMaterialShow() {
        return materialShow;
    }

    public void setMaterialShow(String materialShow) {
        this.materialShow = materialShow;
    }
    
    public String InfoShows() {
        String cadena="";
        cadena+=InfoAll()
                + "\n==============================================================================================="
                + "\n                                   𝗜𝗡𝗙𝗢𝗥𝗠𝗔𝗖𝗜𝗢𝗡 𝗔𝗗𝗜𝗖𝗜𝗢𝗡𝗔𝗟"
                + "\n-----------------------------------------------------------------------------------------------"
                + "\n𝗦𝗘𝗥𝗩𝗜𝗖𝗜𝗢: "+getTipoShow()
                + "\n𝗥𝗘𝗤𝗨𝗜𝗦𝗜𝗧𝗢𝗦: "+getRequisitosShow()
                + "\n𝗠𝗔𝗧𝗘𝗥𝗜𝗔𝗟: "+getMaterialShow();
        return cadena;
    }
    
    public static String viewShows() {
        String cadena="";
        if (shows.isEmpty()) {
            cadena="No hay servicios registrados";
        } else {
            for (int i = 0; i < shows.size(); i++) {
            Entretenimiento service = shows.get(i);
            cadena+=(i+1)+"- "+service.getNombreServicio()+" $"+service.getPrecio()+"\n";
        }
            cadena+="===============================================================================================";
        }
        return cadena;
    }
}
