package br.com.finquack.service;

import br.com.finquack.entity.Usuario;
import br.com.finquack.repository.UsuarioReporitory;
import io.vertx.core.eventbus.Message;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class UsuarioService {

    @Inject
    UsuarioReporitory usuarioReporitory;

    public Usuario salvar(Usuario usuario) {

        usuarioReporitory.persist(usuario);
        return usuario;
    }
    public List<Usuario> getAllList(){
        List<Usuario> usuarios = usuarioReporitory.listAll();
        return usuarios;
    }
    public Usuario getById(Long id){
        Usuario byId = usuarioReporitory.findById(id);
        return byId;
    }
    public List<Usuario> getByName(String name){
return usuarioReporitory.findByName(name);
    }
    public Usuario getByEmail(String email){
        return usuarioReporitory.findByEmail(email);
    }
    public Usuario updateUsuario(Usuario user, String email){
        user.email = email;
        return user;
    }
    public Optional<Usuario> updateSenha(String email, String newPassword){

            Usuario byEmail = usuarioReporitory.findByEmail(email);
            if(!byEmail.senha.equals(newPassword)){
                byEmail.senha = newPassword;
                return Optional.of(byEmail);
            }
        return Optional.empty();
    }

    public Optional<Usuario> updateNameService(String email, String newName){

            Usuario byEmail = usuarioReporitory.findByEmail(email);
            if(!newName.equals(byEmail.nome)){
                byEmail.nome = newName;
                return Optional.of(byEmail);
            }
            return Optional.empty();
        }

    public Optional<Usuario> recuperacaoSenha(String email, String senha) {
        if(!senha.equals(usuarioReporitory.findByEmail(email).senha)){
            Usuario byEmail = usuarioReporitory.findByEmail(email);
            byEmail.senha = senha;
            return Optional.of(byEmail);
        }else{
            return Optional.empty();
        }
    }
}
