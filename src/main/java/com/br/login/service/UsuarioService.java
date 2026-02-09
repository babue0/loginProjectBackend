package com.br.login.service;

import com.br.login.entity.Usuario;
import com.br.login.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

  private final UsuarioRepository repository;
  private final PasswordEncoder passwordEncoder;

  public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
    this.repository = repository;
    this.passwordEncoder = passwordEncoder;
  }

  public Usuario cadastrarUsuario (Usuario usuario) {
    //validar
    if (repository.findByUsername(usuario.getUsername()).isPresent()) {
      throw new RuntimeException("Erro: Este nome de usuario ja esta em uso");
    }

    //seguranca
    String senhaCriptografada = passwordEncoder.encode(usuario.getPassword());
    usuario.setPassword(senhaCriptografada);

    //salvar
    return repository.save(usuario);

  }


  public boolean Login(String username, String senhaPura) {
    var usuarioOptional = repository.findByUsername(username);

    if (usuarioOptional.isEmpty()){
      return false;
    }

    Usuario usuarioNoBanco = usuarioOptional.get();

    return passwordEncoder.matches(senhaPura, usuarioNoBanco.getPassword());
  }


}
