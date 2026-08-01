package Servicios;
import java.time.LocalDate;
import java.util.*;
import Clases.Servicios;
import Clases.Usuario;
public class Educativo extends Servicios {
    public static Vector<Educativo> educativos = new Vector<>();
    public static Vector<String> imagenes = new Vector<>();
    
    private String materia;
    private String nivelEducativo;
    private String modalidad;
    private String materialEducativo;
    private String nivelAcademico;

    public Educativo(String materia, String nivelEducativo, String modalidad, String materialEducativo, String nivelAcademico, String nombreServicio, String descripcion, double precio, String tipo, String calleServicio, String ciudadServicio, String estadoServicio, String numeroServicio, String cpServicio, String coordenadas, String recomendaciones, String horario, String edad, Usuario user) {
        super(nombreServicio, descripcion, precio, tipo, calleServicio, ciudadServicio, estadoServicio, numeroServicio, cpServicio, coordenadas, recomendaciones, horario, edad, user);
        this.materia = materia;
        this.nivelEducativo = nivelEducativo;
        this.modalidad = modalidad;
        this.materialEducativo = materialEducativo;
        this.nivelAcademico = nivelAcademico;
    }
    
    public void modificacionEducativo(String nombreServicio, String descripcion, double precio, String tipo, String calleServicio, String ciudadServicio, String estadoServicio, String numeroServicio, String cpServicio, String coordenadas, String recomendaciones, String horario, String edad, String materia, String nivelEducativo, String modalidad, String materialEducativo, String nivelAcademico) {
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
        this.materia = materia;
        this.nivelEducativo = nivelEducativo;
        this.modalidad = modalidad;
        this.materialEducativo = materialEducativo;
        this.nivelAcademico = nivelAcademico;
    }
    
    public static void predeterminados() {
        Usuario user1 = Usuario.getnombreuser("metalgex");
        Usuario user2 = Usuario.getnombreuser("anaas");
        Educativo s1 = (new Educativo("Programacion", "Intermedio", "Presencial", "Computador propio y disco duro", "Preparatoria", "Clases de programacion", "Unete a las clases de programacion con java", 100, "Educativo", "Saturnino", "Frontera", "Coahuila", "9883", "48389", "4352.35634.342543", "Favor de estar puntual a las clases iniciamos sin esperar a nadie", "Tarde", "21-30", user1));
        Educativo s2 = (new Educativo("Calculo diferencial", "Avanzado", "Presencial", "Imprimir el formulario", "Pregrado", "Clases de calculo diferencial", "Unete a las clases de calculo diferencial", 80, "Educativo", "Amapolas", "Monclova", "Coahuila", "38992", "34632", "2345.547.453.235", "Tener en cuenta que debes tener bases de precalculo", "Mañana", "11-20", user2));
        Educativo s3 = (new Educativo("Ingles", "Avanzado", "Presencial", "Comprar el libro", "Pregrado", "Clases de ingles avanzado", "Unete a las clases de ingles", 80, "Educativo", "Amapolas", "Monclova", "Coahuila", "38992", "34632", "2345.547.453.235", "Tener en cuenta que debes tener bases de precalculo", "Mañana", "11-20", user2));
        educativos.add(s2);
        educativos.add(s1);
        educativos.add(s3);
        String imagen1 = "/Users/santi/Desktop/TradeUp/src/Imagenes/programacionn.jpg";
        String imagen2 = "/Users/santi/Desktop/TradeUp/src/Imagenes/calculo.jpg";
        String imagen3 = "/Users/santi/Desktop/TradeUp/src/Imagenes/ingelss.jpg";
        Educativo.imagenes.add(imagen2);
        Educativo.imagenes.add(imagen1);
        Educativo.imagenes.add(imagen3);
        Servicios.generales.add(s2);
        Servicios.generales.add(s1);
        Servicios.generales.add(s3);
        Servicios.imagenes.add(imagen2);
        Servicios.imagenes.add(imagen1);
        Servicios.imagenes.add(imagen3);
        user2.publicar(s3);
        user1.publicar(s1);
        user2.publicar(s2);
        
        user2.aggimagenepub(imagen3);
        user1.aggimagenepub(imagen1);
        user2.aggimagenepub(imagen2);
    }

    public static Vector<String> getImagenes() {
        return imagenes;
    }

    public static void setImagenes(Vector<String> imagenes) {
        Educativo.imagenes = imagenes;
    }
    
    

    public static Vector<Educativo> getEducativos() {
        return educativos;
    }

    public static void aggEducativos(Educativo i) {
        educativos.add(i);
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(String nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public String getMaterialEducativo() {
        return materialEducativo;
    }

    public void setMaterialEducativo(String materialEducativo) {
        this.materialEducativo = materialEducativo;
    }

    public String getNivelAcademico() {
        return nivelAcademico;
    }

    public void setNivelAcademico(String nivelAcademico) {
        this.nivelAcademico = nivelAcademico;
    }
    
    public String InfoEducacion() {
        String cadena="";
        cadena+=InfoAll()
                + "\n==============================================================================================="
                + "\n                                   𝗜𝗡𝗙𝗢𝗥𝗠𝗔𝗖𝗜𝗢𝗡 𝗔𝗗𝗜𝗖𝗜𝗢𝗡𝗔𝗟"
                + "\n-----------------------------------------------------------------------------------------------"
                + "\n𝗠𝗔𝗧𝗘𝗥𝗜𝗔: "+getMateria()
                + "\n𝗗𝗜𝗙𝗜𝗖𝗨𝗟𝗧𝗔𝗗: "+getNivelEducativo()
                + "\n𝗠𝗔𝗧𝗘𝗥𝗜𝗔𝗟: "+getMaterialEducativo()
                + "\n𝗡𝗜𝗩𝗘𝗟 𝗔𝗖𝗔𝗗𝗘𝗠𝗜𝗖𝗢: "+getNivelAcademico()
                + "\n𝗠𝗢𝗗𝗔𝗟𝗜𝗗𝗔𝗗: "+getModalidad();
        return cadena;
    }
    
    public static String viewEducativo() {
        String cadena="";
        if (educativos.isEmpty()) {
            cadena="No hay servicios registrados";
        } else {
            for (int i = 0; i < educativos.size(); i++) {
            Educativo service = educativos.get(i);
            cadena+=(i+1)+"- "+service.getNombreServicio()+" $"+service.getPrecio()+"\n";
        }
            cadena+="===============================================================================================";
        }
        return cadena;
    }
}
