package OrientadoAObjetos.navidad;
/**
 *Clase principal que simula la llegada de los Reyes Magos
 * @author Pablo Guisasola Ruiz
 * @version 1.0
 * @since 16/04/2026
 */
public class ProgramaReyesMagos {
    private static String nombreEvento = "Cabalgata 2026";
    private static int anioEvento = 2026;
    /**
     * Punto de entrada principal
     * @param args Argumentos de la linea de comandos
     */
    public static void main (String[] args){
        imprimirCabecera();

        Navidad melchor = new Navidad("Melchor", true, "Azul");
        melchor.setRegalo("Oro");
        melchor.presentarse();

        Navidad gaspar = new Navidad("Gaspar", false, "Verde");
        gaspar.setRegalo("Incienso");
        gaspar.presentarse();

        Navidad baltasar = new Navidad("Baltasar", false, "Rojo");
        baltasar.setRegalo("Mirra");
        baltasar.presentarse();
    }

    /**
     * Metodo auxiliar para imprimir una cabecera
     */
    public static void imprimirCabecera(){
        System.out.println("--- Nombre del evento: " + nombreEvento + " año del evento: " + anioEvento + " ---");
    }
}