package OrientadoAObjetos.navidad;
/**
 *Clase que representa a un Rey Mago y hace funcionalidades propias de un rey
 * @author Pablo Guisasola Ruiz
 * @version 1.0
 * @since 16/04/2026
 */

public class Navidad {

    private String nombre;
    private boolean canoso;
    private String colorTunica;
    private String regalo;
    private boolean vaEnCamello;

    /**
     * Constructor para crear un nuevo personaje de navidad
     * @param nombreIni Nombre del personaje
     * @param canosoIni Si tiene canas o no
     * @param colorTunicaIni El color de la tunica
     */
    public Navidad(String nombreIni, boolean canosoIni, String colorTunicaIni){
        nombre = nombreIni;
        canoso = canosoIni;
        colorTunica = colorTunicaIni;
    }
    /**Obtener el poder magico de cada rey mago segun el color de su tunica
     *o en el nombre de su regalo
     * @return Un string que representa el elemento magico (Naturaleza, fuego, agua)
     * o si no tiene un poder si no cumple con ninguna de las condiciones
     */

    public String obtenerPoderMagico(){
        if (colorTunica.equalsIgnoreCase("verde")){
            return "Naturaleza";
        } else if (colorTunica.equalsIgnoreCase("rojo")) {
            return "fuego";
        }else{
            if (regalo.contains("o")){
                return "Agua";
            }
        }
        return "(no tiene poder)";
    }

    /**
     * Muestra por consola la informacion del personaje de la navidad, y comprueba si va en camello o no, o si trae regalo o no
     */
    public void presentarse(){
        System.out.println("***********");
        System.out.println("Hola, soy "  + nombre);
        System.out.println("Mi tunica es de color: " + colorTunica);
        if(regalo != null){
            System.out.println("Y traigo el regalo: " + regalo);
        }
        if (vaEnCamello){
            System.out.println("Voy en camello");
        }else {
            System.out.println("No voy en camello");
        }
        System.out.println("El poder que tengo es: " + obtenerPoderMagico());
        System.out.println("***********");
        System.out.println();
    }

    /**
     * se obtiene el nombre del rey mago
     * @return nombre del rey mago
     */
    public String getNombre(){
        return nombre;
    }

    /**Metodo invalido, para que se presente el rey mago
     * @deprecated se utiliza el metodo presentarse en su lugar
     */
    public void presentarseInvalido(){
        System.out.println("Soy " + nombre);
    }
    /**
     * Establece el regalo que lleva el personaje
     * @param regalo el regalo que lleva
     * @throws IllegalArgumentException lanza una excepcion si el regalo es nulo
     */
    public void setRegalo(String regalo) throws IllegalArgumentException{
        if (regalo==null) throw new IllegalArgumentException ("El regalo no puede ser nulo");
        this.regalo = regalo;
    }


}
