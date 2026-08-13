package br.com.finquack.repository;


import br.com.finquack.entity.Usuario;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class UsuarioReporitory implements PanacheRepository<Usuario>{

    public List<Usuario> findByName(String name){
return find("nome", name).list();
    }
    public Usuario findByEmail(String email){
        return find("email", email).firstResult();
    }
    public Usuario updateUsuario(String email){
        return find("email", email).firstResult();
    }










}
