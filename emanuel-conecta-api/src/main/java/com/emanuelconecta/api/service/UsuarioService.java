package com.emanuelconecta.api.service;

import java.util.List;

import com.emanuelconecta.api.model.Usuario;
import com.emanuelconecta.api.repository.UsuarioRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuario salvar(Usuario usuario) {

        String senhaHash = passwordEncoder.encode(usuario.getSenha());

        usuario.setSenha(senhaHash);
        usuario.setStatusCadastro("PENDENTE");
        usuario.setAtivo(true);

        return usuarioRepository.save(usuario);
    }

    public Usuario aprovar(Long id) {

        Usuario usuario = usuarioRepository.findById(id).orElse(null);

        if (usuario == null) {
            return null;
        }

        usuario.setStatusCadastro("APROVADO");

        return usuarioRepository.save(usuario);
    }

    public Usuario rejeitar(Long id) {

        Usuario usuario = usuarioRepository.findById(id).orElse(null);

        if (usuario == null) {
            return null;
        }

        usuario.setStatusCadastro("REJEITADO");

        return usuarioRepository.save(usuario);
    }

    public Usuario atualizar(Long id, Usuario dadosAtualizados) {

        Usuario usuario = usuarioRepository.findById(id).orElse(null);

        if (usuario == null) {
            return null;
        }

        usuario.setNome(dadosAtualizados.getNome());
        usuario.setEmail(dadosAtualizados.getEmail());
       if (dadosAtualizados.getSenha() != null
        && !dadosAtualizados.getSenha().isBlank()) {

    String senhaHash = passwordEncoder.encode(dadosAtualizados.getSenha());

    usuario.setSenha(senhaHash);
}
        usuario.setTelefone(dadosAtualizados.getTelefone());
        usuario.setDataNascimento(dadosAtualizados.getDataNascimento());
        usuario.setPerfil(dadosAtualizados.getPerfil());

        return usuarioRepository.save(usuario);
    }

    public void excluir(Long id) {

        usuarioRepository.deleteById(id);
    }

    public List<Usuario> listarTodos() {

        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {

        return usuarioRepository.findById(id).orElse(null);
    }
}