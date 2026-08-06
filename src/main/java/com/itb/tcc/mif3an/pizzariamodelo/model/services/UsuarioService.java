package com.itb.tcc.mif3an.pizzariamodelo.model.services;

import com.itb.tcc.mif3an.pizzariamodelo.exceptions.NotFound;
import com.itb.tcc.mif3an.pizzariamodelo.model.entity.Usuario;
import com.itb.tcc.mif3an.pizzariamodelo.model.repository.UsuarioRepository;
import org.springframework.stereotype.Service;


@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario findByEmail(String email) {
        try {
            return usuarioRepository.findByEmail(email).get();
        } catch (Exception e) {
            throw new NotFound("Usuário não encontrado com o email " + email);
        }
    }
}
