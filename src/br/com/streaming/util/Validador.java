package br.com.streaming.util;

public class Validador {

    public static boolean emailValido(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public static boolean duracaoValida(int segundos) {
        return segundos > 0;
    }

    public static boolean intervaloValido(int valor, int min, int max) {
        return valor >= min && valor <= max;
    }
}
