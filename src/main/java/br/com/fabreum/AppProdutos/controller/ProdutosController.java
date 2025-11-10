package br.com.fabreum.AppProdutos.controller;

import br.com.fabreum.AppProdutos.model.Produtos;
import br.com.fabreum.AppProdutos.repository.ProdutosRepository;
import br.com.fabreum.AppProdutos.service.ProdutosService;
import br.com.fabreum.AppProdutos.service.dto.ProdutoCreateDTO;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("v1/produtos")
public class ProdutosController {

    private final ProdutosService produtosService;

    @PostMapping("produto")
    public ResponseEntity<Produtos> criarProduto(@RequestBody ProdutoCreateDTO dto) {
        Produtos produto = new Produtos();
        produto.setCodigoBarras(dto.codigoBarras());
        produto.setNome(dto.nome());
        produto.setPreco(dto.preco());

        Produtos saved = produtosService.criarProduto(produto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("produtos")
    public ResponseEntity<List<Produtos>> listarProdutos() {
        List<Produtos> produtos = produtosService.listarProdutos();
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produtos> listarProdutoPorId(@PathVariable Long id) {
        Optional<Produtos> produto = produtosService.listarProdutoPorId(id);
        return produto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("atualiza")
    public ResponseEntity<Produtos> atualizaProduto(@RequestBody Produtos produto) {
        Produtos existente = produtosService.listarProdutoPorId(produto.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));

        existente.setCodigoBarras(produto.getCodigoBarras());
        existente.setNome(produto.getNome());
        existente.setPreco(produto.getPreco());

        Produtos atualizado = produtosService.atualizarProduto(existente);
        return ResponseEntity.ok(atualizado);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        produtosService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
