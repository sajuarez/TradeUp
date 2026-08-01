package Servicios;
import java.util.*;
import Clases.Servicios;
import Clases.Usuario;
public class Salud extends Servicios{
    public static Vector<Salud> salud = new Vector<>();
    public static Vector<String> imagenes = new Vector<>();
    
    private String tipoSalud;
    private String requisitosSalud;
    private String ubicacionSalud;

    public Salud(String tipoSalud, String requisitosSalud, String ubicacionSalud, String nombreServicio, String descripcion, double precio, String tipo, String calleServicio, String ciudadServicio, String estadoServicio, String numeroServicio, String cpServicio, String coordenadas, String recomendaciones, String horario, String edad, Usuario user) {
        super(nombreServicio, descripcion, precio, tipo, calleServicio, ciudadServicio, estadoServicio, numeroServicio, cpServicio, coordenadas, recomendaciones, horario, edad, user);
        this.tipoSalud = tipoSalud;
        this.requisitosSalud = requisitosSalud;
        this.ubicacionSalud = ubicacionSalud;
    }
    
    public void modificacionSalud(String nombreServicio, String descripcion, double precio, String tipo, String calleServicio, String ciudadServicio, String estadoServicio, String numeroServicio, String cpServicio, String coordenadas, String recomendaciones, String horario, String edad, String tipoSalud, String requisitosSalud, String ubicacionSalud) {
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
        this.tipoSalud = tipoSalud;
        this.requisitosSalud = requisitosSalud;
        this.ubicacionSalud = ubicacionSalud;
    }
    
    public static void Predeterminados() {
        Usuario user1 = Usuario.getnombreuser("AgateAura");
        Usuario user2 = Usuario.getnombreuser("LaFuria");
        Salud s1 = new Salud("Enfermeria", "Expediente del paciente", "Domicilio", "Enfermera de cuidados", "Tienes pacientes en casa pero no puedes cuidarlos", 70, "Salud y bienestar", "Juarez", "Reynosa", "Tamaulipas", "8248", "4298", "3453.234.678", "Tener el material previamente organizado para evitar accidentes", "Mañana", "71-80", user1);
        Salud s2 = new Salud("Consulta medica", "Expediente del paciente", "Domicilio", "Consulta medica a domicilio", "Ofrezco servicio de consulta medica a domicilio", 100, "Salud y bienestar", "Durango", "Monclova", "Coahuila", "91390", "490223", "019312.328919.32", "Tener en cuenta que la consulta durara lo que usted contrate", "Tarde", "31-40", user2);
        salud.add(s2);
        salud.add(s1);
        Servicios.generales.add(s2);
        Servicios.generales.add(s1);
        
        String i1 = "/Users/santi/Desktop/TradeUp/src/Imagenes/enfermera.jpg";
        String i2 = "/Users/santi/Desktop/TradeUp/src/Imagenes/doctor.jpg";
        Salud.imagenes.add(i1);
        Salud.imagenes.add(i2);
        
        Servicios.imagenes.add(i1);
        Servicios.imagenes.add(i2);
        
        user1.publicar(s1);
        user1.aggimagenepub(i1);
        user2.publicar(s2);
        user2.aggimagenepub(i2);
    }

    public static Vector<Salud> getSalud() {
        return salud;
    }

    public static void aggSalud(Salud i) {
        salud.add(i);
    }

    public String getTipoSalud() {
        return tipoSalud;
    }

    public void setTipoSalud(String tipoSalud) {
        this.tipoSalud = tipoSalud;
    }

    public String getRequisitosSalud() {
        return requisitosSalud;
    }

    public void setRequisitosSalud(String requisitosSalud) {
        this.requisitosSalud = requisitosSalud;
    }

    public String getUbicacionSalud() {
        return ubicacionSalud;
    }

    public void setUbicacionSalud(String ubicacionSalud) {
        this.ubicacionSalud = ubicacionSalud;
    }
    
    public String InfoSalud() {
        String cadena="";
        cadena+=InfoAll()
                + "\n==============================================================================================="
                + "\n                                   𝗜𝗡𝗙𝗢𝗥𝗠𝗔𝗖𝗜𝗢𝗡 𝗔𝗗𝗜𝗖𝗜𝗢𝗡𝗔𝗟"
                + "\n-----------------------------------------------------------------------------------------------"
                + "\n𝗦𝗘𝗥𝗩𝗜𝗖𝗜𝗢: "+getTipoSalud()
                + "\n𝗥𝗘𝗤𝗨𝗜𝗦𝗜𝗧𝗢𝗦: "+getRequisitosSalud()
                + "\n𝗟𝗢𝗖𝗔𝗖𝗜𝗢𝗡: "+getUbicacionSalud();
        return cadena;
    }
    
    public static String viewSalud() {
        String cadena="";
        if (salud.isEmpty()) {
            cadena="No hay servicios registrados";
        } else {
            for (int i = 0; i < salud.size(); i++) {
            Salud service = salud.get(i);
            cadena+=(i+1)+"- "+service.getNombreServicio()+" $"+service.getPrecio()+"\n";
        }
            cadena+="===============================================================================================";
        }
        return cadena;
    }
}
