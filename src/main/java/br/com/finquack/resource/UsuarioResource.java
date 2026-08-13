package br.com.finquack.resource;

import br.com.finquack.entity.Usuario;
import br.com.finquack.service.UsuarioService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import javax.swing.*;
import java.util.List;
import java.util.Optional;

@Path("/usuario")
@ApplicationScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    @Inject
    UsuarioService usuarioService;

    @POST
    @Transactional
    public Response salvar(Usuario usuario) {
        if(usuarioService.getByEmail(usuario.email) != null){
            return Response.notModified().build();
        }else {
            Usuario usuarioSalvo = usuarioService.salvar(usuario);
            return Response.ok(usuarioSalvo).build();
        }

    }
    @GET
    public Response getAll(){
        List<Usuario> allList = usuarioService.getAllList();
        return Response.ok(allList).build();
    }

    @Path("/usuario/{id}")
    @GET
    public Response getUsuarioById(@QueryParam("id") Long id){
        Usuario byId = usuarioService.getById(id);
        return Response.ok(byId).build();
    }

    @GET
    @Path("/usuarios/{name}")
    public Response getByName(@QueryParam("name") String name){
        List<Usuario> byName = usuarioService.getByName(name);
        return Response.ok(byName).build();
    }

    @GET
    @Path("/usuarios/e{email}")
    public Response findByEmail(@QueryParam("email") String email){
        Usuario byEmail = usuarioService.getByEmail(email);
        return Response.ok(byEmail).build();
    }

    @PUT
    @Transactional
    @Path("/usuario/update/{email1}{email2}")
    public Response updateByEmail(@QueryParam("email1") String email1, @QueryParam("email2") String email2){
        Usuario byEmail1 = usuarioService.getByEmail(email1);
        Usuario newUsuario = usuarioService.updateUsuario(byEmail1,email2);
        return Response.ok(newUsuario).build();
    }

    @PUT
    @Transactional
    @Path("/usuario/novasenha{email}{novasenha}{oldpassword}")
    public Response updatePassword(@QueryParam("email") String email, @QueryParam("novasenha") String novaSenha,@QueryParam("oldpassword") String oldPassword){
        if(oldPassword.equals(usuarioService.getByEmail(email).senha)){
            Optional<Usuario> usuarioByEmail = usuarioService.updateSenha(email,novaSenha);
            return Response.ok(usuarioByEmail).build();
        }else{
            return Response.notModified("Wrong old password").build();
        }
    }

    @PUT
    @Transactional
    @Path("/usuario/recuperacao_senha{email}{senha}")
    public Response recuperacaoSenha(@QueryParam("email") String email,@QueryParam("senha") String senha ){
        Optional<Usuario> usuario = usuarioService.recuperacaoSenha(email, senha);
        return Response.ok(usuario).build();
    }

    @PUT
    @Transactional
    @Path("/usuario/change_name/{email}{newname}")
    public Response updateNameResource(@QueryParam("email") String email, @QueryParam("newname") String newName){
        Optional<Usuario> usuario = usuarioService.updateNameService(email, newName);
        return Response.ok(usuario).build();
    }









}
