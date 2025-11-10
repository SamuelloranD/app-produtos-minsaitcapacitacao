package br.com.fabreum.AppProdutos.service;

import br.com.fabreum.AppProdutos.model.Produtos;
import br.com.fabreum.AppProdutos.repository.ProdutosRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutosService {

    private final ProdutosRepository produtosRepository;
    private static final Logger log = LoggerFactory.getLogger(ProdutosService.class);

    public ProdutosService(ProdutosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    public Produtos criarProduto(Produtos produtos) {
        return this.produtosRepository.save(produtos);
    }

    public List<Produtos> listarProdutos() {
        return this.produtosRepository.findAll();
    }

    public Optional<Produtos> listarProdutoPorId(Long id) {
        return produtosRepository.findById(id);
    }

    public Produtos atualizarProduto(Produtos produtos) {
        return produtosRepository.save(produtos);
    }


    public Optional<Produtos> atualizaProduto(Produtos produto) {
        log.info("Atualizando produto: {}", produto);
        return Optional.empty(); // exemplo
    }


    public void deletar(Long id) {
        Optional<Produtos> produtos = produtosRepository.findById(id);
        if (produtos.isPresent()) {
            produtosRepository.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}
