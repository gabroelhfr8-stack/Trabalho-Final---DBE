package Atividade.Fernando.Gabriel.controller;

import Atividade.Fernando.Gabriel.model.Membro;
import Atividade.Fernando.Gabriel.services.MembroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/membros")
public class MembroController {

    @Autowired
    private MembroService membroService;

    @GetMapping("/{id}")
    public Membro buscarPorId(@PathVariable Long id) {
        return membroService.buscarPorId(id);
    }

    @PostMapping
    public Membro cadastrar(@RequestBody Membro membro) {
        return membroService.cadastrar(membro);
    }
}
