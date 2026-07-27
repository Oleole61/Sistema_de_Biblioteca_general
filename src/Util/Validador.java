package Util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validador {

    // Valida que el correo tenga formato correcto
    public static boolean validarEmail(String email) {
        if (email == null) return false;
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    // Valida que el teléfono tenga solo números (por ejemplo, 9 dígitos)
    public static boolean validarTelefono(String telefono) {
        if (telefono == null) return false;
        System.out.println("Texto a validar: '" + telefono + "' | Longitud: " + telefono.length());
        return telefono.trim().matches("\\d{9}");
    }

    // Pone la primera letra en mayúscula de cada palabra (útil para nombres de libros o autores)
    public static String capitalizarTexto(String texto) {
        if (texto == null || texto.isEmpty()) return texto;
        StringBuilder resultado = new StringBuilder();
        boolean siguienteMayuscula = true;

        for (char c : texto.toCharArray()) {
            if (Character.isSpaceChar(c)) {
                siguienteMayuscula = true;
                resultado.append(c);
            } else if (siguienteMayuscula) {
                resultado.append(Character.toUpperCase(c));
                siguienteMayuscula = false;
            } else {
                resultado.append(Character.toLowerCase(c));
            }
        }
        return resultado.toString();
    }
}