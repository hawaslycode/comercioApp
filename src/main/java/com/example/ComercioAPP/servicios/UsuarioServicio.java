package com.example.ComercioAPP.servicios;

import org.springframework.stereotype.Service;

import com.example.ComercioAPP.modelos.Usuario;
import com.example.ComercioAPP.repositorios.IUsuarioRepositorio;

@Service
public class UsuarioServicio {

    @autowired //Iyectar la depenfecja quien al repositorio
    private IUsuarioRepositorio repositorio;

    //activar mediante funciones las consultas que quiero ofrecer en mi tabla Usuario
    public Usuario guardarUsuario(Usuario datosUsuario) {
        return null;
    }
    //Guardar/Registar/Ingresar/Llevar (POST)

    //Traer/Leer/Buscar/ontener (GET)

    //Modificar/Actualizar/Cambiar (PUT)

    //Eliminar/Borrar/Remover (DELETE)


}
