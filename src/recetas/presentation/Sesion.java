package recetas.presentation;
import recetas.logic.Usuario;
public class Sesion {
    private static Usuario usuario;

    public static Usuario getUsuario() {return usuario;}
    public static void setUsuario(Usuario u) {Sesion.usuario = u;}
    public static void logout(){Sesion.usuario = null;}
    public static boolean isLoggedIn(){return usuario != null;}

}
