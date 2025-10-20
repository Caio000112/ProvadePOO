package TRABALHO.TRABALHO1.Controller;

import TRABALHO.TRABALHO1.Entity.LivroEntity;
import TRABALHO.TRABALHO1.LivroService.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Livro")
public class LivroController {

    @Autowired
    private LivroService service;

    @PostMapping
    public ResponseEntity create(@RequestBody LivroEntity livro){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(livro));

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<LivroEntity> getId(@PathVariable Long id){
        return ResponseEntity.ok().body(service.getId(id));
    }

    @GetMapping
    public ResponseEntity<List<LivroEntity>> getAll(){
        return ResponseEntity.ok().body(service.getAll());
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<LivroEntity> update (@PathVariable Long id, @RequestBody LivroEntity livro){
        livro.setId(id);
        return ResponseEntity.ok().body(service.update(livro));
    }

}