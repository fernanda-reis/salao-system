package com.fernandasr.salao_backend.service;

import com.fernandasr.salao_backend.dto.UsuarioDTO;
import com.fernandasr.salao_backend.domain.Usuario;
import com.fernandasr.salao_backend.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario criarUsuario(UsuarioDTO usuario) {
        if(!usuarioExiste(usuario.login)) {
            String pwd = passwordEncoder.encode(usuario.senha);
            Usuario novoUsuario = new Usuario();
            novoUsuario.setLogin(usuario.login);
            novoUsuario.setSenha(pwd);
            novoUsuario.setNome(usuario.nome);
            novoUsuario.setPapel(usuario.papel);
            return usuarioRepository.save(novoUsuario);
        } else throw new IllegalArgumentException("Usuário já cadastrado");
    }

    public boolean usuarioExiste(String login){
        return usuarioRepository.existsByLogin(login);
    }
}
