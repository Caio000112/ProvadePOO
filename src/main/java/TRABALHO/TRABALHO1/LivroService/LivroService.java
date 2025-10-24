package TRABALHO.TRABALHO1.LivroService;

import TRABALHO.TRABALHO1.Entity.LivroEntity;
import TRABALHO.TRABALHO1.Repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    @Autowired
    private LivroRepository repository;

    public LivroEntity create (LivroEntity livro){
        repository.saveAndFlush(livro);
        return livro;
    }

    public LivroEntity getId(Long id){
        return repository.findById(id)
                .orElseThrow(() ->new RuntimeException("Livro não encontrado!!"));
    }

    public List<LivroEntity> getAll(){
        return repository.findAll();
    }

    public LivroEntity update(LivroEntity livro){
        Optional<LivroEntity> novoLivro = repository.findById(livro.getId());
        updateLivro(novoLivro, livro);
        return repository.save(novoLivro.get());
    }

    private void updateLivro (Optional<LivroEntity> novoLivro, LivroEntity livro){
        novoLivro.get().setAutor(livro.getAutor());
        novoLivro.get().setNome(livro.getNome());
        novoLivro.get().setEditora(livro.getEditora());
    }

}
