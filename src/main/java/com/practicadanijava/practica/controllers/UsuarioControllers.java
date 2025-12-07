package com.practicadanijava.practica.controllers;

import com.practicadanijava.practica.models.Usuario;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioControllers {

    @RequestMapping("/{id}")
    public Usuario getUsuario(@PathVariable Long id){
        Usuario usuario = new Usuario();

        usuario.setId(id);
        usuario.setNombre("Lucas");
        usuario.setApellido("Moy");
        usuario.setTelefono("123546");
        return usuario;
    }

    @RequestMapping("/editar")
    public Usuario editar(){
        Usuario usuario = new Usuario();
        usuario.setNombre("Lucas");
        usuario.setApellido("Moy");
        usuario.setTelefono("123546");
        return usuario;
    }

    @RequestMapping("/eliminar")
    public Usuario eliminar(){
        Usuario usuario = new Usuario();
        usuario.setNombre("Lucas");
        usuario.setApellido("Moy");
        usuario.setTelefono("123546");
        return usuario;
    }

    @RequestMapping("/buscar")
    public Usuario buscar(){
        Usuario usuario = new Usuario();
        usuario.setNombre("Lucas");
        usuario.setApellido("Moy");
        usuario.setTelefono("123546");
        return usuario;
    }

    @RequestMapping("/")
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();

        Usuario usuario1 = new Usuario();
        usuario1.setId(155L);
        usuario1.setNombre("Lucas");
        usuario1.setApellido("Moy");
        usuario1.setTelefono("123546");

        Usuario usuario2 = new Usuario();
        usuario2.setId(22L);
        usuario2.setNombre("fsdf");
        usuario2.setApellido("Moydd");
        usuario2.setTelefono("123546");

        Usuario usuario3 = new Usuario();
        usuario3.setId(357L);
        usuario3.setNombre("fds");
        usuario3.setApellido("Moyff");
        usuario3.setTelefono("123546");

        usuarios.add(usuario1);
        usuarios.add(usuario2);
        usuarios.add(usuario3);

        return usuarios;
    }
}
