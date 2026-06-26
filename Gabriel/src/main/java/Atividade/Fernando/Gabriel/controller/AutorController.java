package Atividade.Fernando.Gabriel.controller;

import Atividade.Fernando.Gabriel.model.Autor;
import Atividade.Fernando.Gabriel.services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @GetMapping
    public List<Autor> listar() {
        return autorService.listarTodos();
    }

    @PostMapping
    public Autor cadastrar(@RequestBody Autor autor) {
        return autorService.cadastrar(autor);
    }
}
