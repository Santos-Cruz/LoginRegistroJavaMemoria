package com.example.loginregistro;

public class UserMemory {
    public static String nome = "";
    public static String email = "";
    public static String senha = "";

    public static boolean usuarioRegistrado() {
        return email != null && !email.isEmpty() && senha != null && !senha.isEmpty();
    }
}
