package dio.web.api.controller;

import dio.web.api.model.Usuario;
import dio.web.api.repository.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @Operation(summary = "Lista todos os usuários")
    @GetMapping()
    public List<Usuario> getUsers() {
        return repository.findAll();
    }
    @Operation(summary = "Busca um usuário pelo username")
    @GetMapping("/{username}")
    public Usuario getOne(@Parameter(description = "Username do usuário") @PathVariable("username") String username) {
        return repository.findByUsername(username);
    }

    @Operation(summary = "Remove um usuário pelo ID")
    @DeleteMapping("/{id}")
    public void delete(@Parameter(description = "ID do usuário") @PathVariable("id") Integer id) {
        repository.deleteById(id);
    }

    @Operation(summary = "Cria um novo usuário")
    @PostMapping()
    public void postUser(@Parameter(description = "Objeto do usuário a ser criado") @RequestBody Usuario usuario) {
        repository.save(usuario);
    }

}
