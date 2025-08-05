package dio.web.api.repository;

import dio.web.api.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepository {

    public void save(Usuario usuario) {
        if(usuario.getId()==null) {
            System.out.println("SAVE - recebendo o usuario na camada do repository");
        } else {
            System.out.println("UPDATE - recebendo o usuario na camada do repository ");
        }
    }
    public void deleteById(Integer id) {
        System.out.println("DELETE - recebendo o " + id + " para deletar no repository");
    }

    public List<Usuario> findAll(){
        System.out.println("LISTANDO TODOS USUARIOS NO SISTEMA!");
        List<Usuario> usuarios = new ArrayList<>();
        usuarios.add(new Usuario("bernardo", "senha123"));
        usuarios.add(new Usuario("angela", "A0429a"));
        return usuarios;
    }

    public Usuario findById(Integer id) {
        System.out.println("LISTANDO USUARIO POR ID");
        return new Usuario("bernardo","senha123");
    }
    public Usuario findByUsername(String username) {
        System.out.println("LISTANDO USUARIO POR USERNAME");
        return new Usuario("bernardo","senha123");
    }


}
