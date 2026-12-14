package com.reto.servicio;

import com.reto.modelo.Usuario;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona el registro de usuarios y el control de la sesión activa en la aplicación.
 * <p>
 * Solo permite una sesión iniciada simultáneamente y almacena los datos en memoria.
 *
 * @author Equipo AEK (Unax Villaseca, Kerman Solana y Oihan Callao)
 * @version 1.0
 */
public class GestorUsuarios {

    /** Número máximo de usuarios que admite el sistema en memoria. */
    public static final int MAX_USUARIOS = 50;

    // TODO: sustituir el almacenamiento en lista en memoria por persistencia en base de datos
    private final List<Usuario> usuarios = new ArrayList<>();
    private Usuario usuarioActivo;

    /**
     * Crea un gestor de usuarios sin usuarios registrados ni sesión iniciada.
     */
    public GestorUsuarios() {
        // No hace falta inicializar nada más: la lista empieza vacía.
    }

    /**
     * Registra un nuevo usuario en el sistema si el nombre está disponible y no se ha
     * alcanzado el límite de capacidad. No inicia sesión automáticamente.
     * <p>
     * La comprobación de nombre duplicado no distingue entre mayúsculas y minúsculas.
     *
     * @param nombre     nombre de usuario deseado; no puede ser {@code null} ni estar en blanco
     * @param contrasena contraseña de acceso; debe tener al menos {@link Usuario#LONGITUD_MINIMA_CONTRASENA} caracteres
     * @return {@code true} si el usuario se ha registrado correctamente; {@code false} si ya existía
     *         un usuario con ese nombre o se alcanzó el máximo de {@value #MAX_USUARIOS} usuarios
     * @throws IllegalArgumentException si {@code nombre} es {@code null} o está en blanco,
     *                                  o si {@code contrasena} es {@code null} o tiene menos de {@link Usuario#LONGITUD_MINIMA_CONTRASENA} caracteres
     */
    public boolean registrarUsuario(String nombre, String contrasena) {
        if (buscarUsuario(nombre) != null) {
            return false;
        }
        if (usuarios.size() >= MAX_USUARIOS) {
            return false;
        }
        usuarios.add(new Usuario(nombre, contrasena));
        return true;
    }

    /**
     * Busca un usuario registrado por su nombre, ignorando mayúsculas, minúsculas
     * y espacios en los extremos.
     *
     * @param nombre nombre del usuario a buscar; puede ser {@code null}
     * @return el {@link Usuario} encontrado, o {@code null} si no existe o {@code nombre} es {@code null}
     */
    public Usuario buscarUsuario(String nombre) {
        for (Usuario u : usuarios) {
            if (u.tieneNombre(nombre)) {
                return u;
            }
        }
        return null;
    }

    /**
     * Inicia sesión con las credenciales proporcionadas. Si ya había una sesión activa
     * y los datos son válidos, la sustituye; si fallan, mantiene la sesión anterior.
     *
     * @param nombre     nombre de usuario, sin distinguir mayúsculas
     * @param contrasena contraseña del usuario, distinguiendo mayúsculas
     * @return {@code true} si las credenciales son correctas y se inicia sesión;
     *         {@code false} si el usuario no existe o la contraseña no coincide
     */
    public boolean iniciarSesion(String nombre, String contrasena) {
        Usuario u = buscarUsuario(nombre);
        if (u == null || !u.comprobarContrasena(contrasena)) {
            return false;
        }
        usuarioActivo = u;
        return true;
    }

    /**
     * Cierra la sesión del usuario actualmente autenticado, dejando el sistema sin sesión activa.
     */
    public void cerrarSesion() {
        usuarioActivo = null;
    }

    /**
     * Indica si existe actualmente algún usuario con la sesión iniciada.
     *
     * @return {@code true} si hay una sesión activa; {@code false} en caso contrario
     */
    public boolean haySesionIniciada() {
        return usuarioActivo != null;
    }

    /** {@return usuario con la sesión iniciada actualmente, o {@code null} si no hay sesión} */
    public Usuario getUsuarioActivo() {
        return usuarioActivo;
    }

    /** {@return número total de usuarios registrados actualmente en el sistema} */
    public int contarUsuarios() {
        return usuarios.size();
    }
}