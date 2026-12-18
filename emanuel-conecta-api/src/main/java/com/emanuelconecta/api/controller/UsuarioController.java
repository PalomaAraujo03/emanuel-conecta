package com.emanuelconecta.api.controller;

import java.util.List;

import com.emanuelconecta.api.model.Usuario;
import com.emanuelconecta.api.service.UsuarioService;

import org.springframework.web.bind.annotation.*;

import com.emanuelconecta.api.dto.UsuarioCadastroDTO;
import com.emanuelconecta.api.dto.UsuarioRespostaDTO;
import com.emanuelconecta.api.dto.UsuarioAtualizacaoDTO;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

 
@PostMapping
public UsuarioRespostaDTO criar(@RequestBody UsuarioCadastroDTO dados) {

    Usuario usuario = new Usuario();

    usuario.setNome(dados.getNome());
    usuario.setEmail(dados.getEmail());
    usuario.setSenha(dados.getSenha());
    usuario.setTelefone(dados.getTelefone());
    usuario.setDataNascimento(dados.getDataNascimento());
    usuario.setPerfil(dados.getPerfil());

    Usuario usuarioSalvo = usuarioService.salvar(usuario);

    UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

    resposta.setIdUsuario(usuarioSalvo.getIdUsuario());
    resposta.setNome(usuarioSalvo.getNome());
    resposta.setEmail(usuarioSalvo.getEmail());
    resposta.setTelefone(usuarioSalvo.getTelefone());
    resposta.setDataNascimento(usuarioSalvo.getDataNascimento());
    resposta.setPerfil(usuarioSalvo.getPerfil());
    resposta.setStatusCadastro(usuarioSalvo.getStatusCadastro());
    resposta.setAtivo(usuarioSalvo.getAtivo());
    resposta.setDataCadastro(usuarioSalvo.getDataCadastro());

    return resposta;
}


@PutMapping("/{id}/aprovar")
public UsuarioRespostaDTO aprovar(@PathVariable Long id) {

    Usuario usuario = usuarioService.aprovar(id);

    if (usuario == null) {
        return null;
    }

    UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

    resposta.setIdUsuario(usuario.getIdUsuario());
    resposta.setNome(usuario.getNome());
    resposta.setEmail(usuario.getEmail());
    resposta.setTelefone(usuario.getTelefone());
    resposta.setDataNascimento(usuario.getDataNascimento());
    resposta.setPerfil(usuario.getPerfil());
    resposta.setStatusCadastro(usuario.getStatusCadastro());
    resposta.setAtivo(usuario.getAtivo());
    resposta.setDataCadastro(usuario.getDataCadastro());

    return resposta;
}

@PutMapping("/{id}/rejeitar")
public UsuarioRespostaDTO rejeitar(@PathVariable Long id) {

    Usuario usuario = usuarioService.rejeitar(id);

    if (usuario == null) {
        return null;
    }

    UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

    resposta.setIdUsuario(usuario.getIdUsuario());
    resposta.setNome(usuario.getNome());
    resposta.setEmail(usuario.getEmail());
    resposta.setTelefone(usuario.getTelefone());
    resposta.setDataNascimento(usuario.getDataNascimento());
    resposta.setPerfil(usuario.getPerfil());
    resposta.setStatusCadastro(usuario.getStatusCadastro());
    resposta.setAtivo(usuario.getAtivo());
    resposta.setDataCadastro(usuario.getDataCadastro());

    return resposta;
}

  @GetMapping
public List<UsuarioRespostaDTO> listarTodos() {

    List<Usuario> usuarios = usuarioService.listarTodos();

    return usuarios.stream().map(usuario -> {

        UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

        resposta.setIdUsuario(usuario.getIdUsuario());
        resposta.setNome(usuario.getNome());
        resposta.setEmail(usuario.getEmail());
        resposta.setTelefone(usuario.getTelefone());
        resposta.setDataNascimento(usuario.getDataNascimento());
        resposta.setPerfil(usuario.getPerfil());
        resposta.setStatusCadastro(usuario.getStatusCadastro());
        resposta.setAtivo(usuario.getAtivo());
        resposta.setDataCadastro(usuario.getDataCadastro());

        return resposta;

    }).toList();
}

  @GetMapping("/{id}")
public UsuarioRespostaDTO buscarPorId(@PathVariable Long id) {

    Usuario usuario = usuarioService.buscarPorId(id);

    if (usuario == null) {
        return null;
    }

    UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

    resposta.setIdUsuario(usuario.getIdUsuario());
    resposta.setNome(usuario.getNome());
    resposta.setEmail(usuario.getEmail());
    resposta.setTelefone(usuario.getTelefone());
    resposta.setDataNascimento(usuario.getDataNascimento());
    resposta.setPerfil(usuario.getPerfil());
    resposta.setStatusCadastro(usuario.getStatusCadastro());
    resposta.setAtivo(usuario.getAtivo());
    resposta.setDataCadastro(usuario.getDataCadastro());

    return resposta;
}

@PutMapping("/{id}")
public UsuarioRespostaDTO atualizar(
        @PathVariable Long id,
        @RequestBody UsuarioAtualizacaoDTO dados) {

    Usuario usuario = new Usuario();

    usuario.setNome(dados.getNome());
    usuario.setEmail(dados.getEmail());
    usuario.setSenha(dados.getSenha());
    usuario.setTelefone(dados.getTelefone());
    usuario.setDataNascimento(dados.getDataNascimento());
    usuario.setPerfil(dados.getPerfil());

    Usuario usuarioAtualizado = usuarioService.atualizar(id, usuario);

    if (usuarioAtualizado == null) {
        return null;
    }

    UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();

    resposta.setIdUsuario(usuarioAtualizado.getIdUsuario());
    resposta.setNome(usuarioAtualizado.getNome());
    resposta.setEmail(usuarioAtualizado.getEmail());
    resposta.setTelefone(usuarioAtualizado.getTelefone());
    resposta.setDataNascimento(usuarioAtualizado.getDataNascimento());
    resposta.setPerfil(usuarioAtualizado.getPerfil());
    resposta.setStatusCadastro(usuarioAtualizado.getStatusCadastro());
    resposta.setAtivo(usuarioAtualizado.getAtivo());
    resposta.setDataCadastro(usuarioAtualizado.getDataCadastro());

    return resposta;
}

@DeleteMapping("/{id}")
public void excluir(@PathVariable Long id) {
    usuarioService.excluir(id);
}

}