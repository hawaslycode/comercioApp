package com.example.ComercioAPP.servicios;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.ComercioAPP.modelos.Usuario;
import com.example.ComercioAPP.repositorios.IUsuarioRepositorio;

@Service
public class UsuarioServicio {

    @Autowired // Iyectar la dependencia quien al repositorio
    private IUsuarioRepositorio repositorio;

    // activar mediante funciones las consultas que quiero ofrecer en mi tabla
    // Usuario
    public Usuario guardarUsuario(Usuario datosUsuario) {
        Usuario resultadoTransaccion = repositorio.save(datosUsuario);
        return resultadoTransaccion;

    }
    // Guardar/Registar/Ingresar/Llevar (POST)

    // Buscar todos los Usuarios
    public List<Usuario> listarUsuarios() {
        List<Usuario> resultadoTransaccion = repositorio.findAll();
        return resultadoTransaccion;
    }

    // Buscar 1 Usuario por ID
    public Usuario buscarUsuarioPorId(UUID id) {
        Optional<Usuario> usuarioQueEstoyBuscandoTransaccion = repositorio.findById(id);
        if (usuarioQueEstoyBuscandoTransaccion.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El Usuario que buscas no existe en la BD");
        }
        return usuarioQueEstoyBuscandoTransaccion.get();
    }

    // Traer/Leer/Buscar/ontener (GET)

    // Modificar/Actualizar/Cambiar (PUT)

    public Usuario modificarUsuario(UUID id, Usuario datosUsuarioNuevos) {
        Optional<Usuario> UsuarioQueEstoyBuscandoTransaccion = repositorio.findById(id);
        if (UsuarioQueEstoyBuscandoTransaccion.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El Usuario que quiere modificar no existe en BD");

        }
        Usuario usuarioEncontradoEnBd = UsuarioQueEstoyBuscandoTransaccion.get();
        usuarioEncontradoEnBd.setNombres(datosUsuarioNuevos.getNombres());
        usuarioEncontradoEnBd.setContarseña(datosUsuarioNuevos.getContarseña());
        return repositorio.save(usuarioEncontradoEnBd);
    }

    // Eliminar/Borrar/Remover (DELETE)
    public boolean eliminarUsuario(UUID id) {
        Optional<Usuario> UsuarioQueEstoyBuscandoTransaccion = repositorio.findById(id);
        if (UsuarioQueEstoyBuscandoTransaccion.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El Usuario que buscas no existe en la BD");

        }
        repositorio.deleteById(id);
        return true;

    }

}
