package br.com.laeciodev.produtos_api.controller;

import br.com.laeciodev.produtos_api.model.Produto;
import br.com.laeciodev.produtos_api.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    //Instanciar a interface
    private final ProdutoRepository produtoRepository;

    //Injeção de dependência via construtor
    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto produto){
        System.out.println("Produto recebido " + produto);
        //Gerar codigo antes de salvar
        var id = UUID.randomUUID().toString(); //gerar codigo do id da entidade, codigo unico
        produto.setId(id); //setar o id

        produtoRepository.save(produto);
        return produto;
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable("id") String id){
//        Optional<Produto> produto = produtoRepository.findById(id);
//       return produto.isPresent() ? produto.get() : null;
        return produtoRepository.findById(id).orElse(null);
    }

    @GetMapping("/buscarTodos")
    public List<Produto> buscarTodosProdutos(){
        return produtoRepository.findAll();
    }

    @DeleteMapping("/excluir/{id}")
    public void excluirPorId(@PathVariable("id") String id){
        produtoRepository.deleteById(id);
    }

    @PutMapping("/atualizar/{id}")
    public void atualizar(@PathVariable("id") String id,
                          @RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping("/buscar")
    public List<Produto> buscar(@RequestParam("nome") String nome){
        return produtoRepository.findByNome(nome);
    }

}
