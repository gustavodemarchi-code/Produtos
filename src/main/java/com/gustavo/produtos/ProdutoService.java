package com.gustavo.produtos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Optional<Produto> cadastrar(Produto produto) {
        if (produto.getCodigo() == null || repository.existsById(produto.getCodigo())) {
            return Optional.empty();
        }
        return Optional.of(repository.save(produto));
    }

    @Transactional(readOnly = true)
    public List<Produto> listar() {
        return repository.findAll(Sort.by("codigo"));
    }

    @Transactional(readOnly = true)
    public Optional<Produto> buscar(Long codigo) {
        return repository.findById(codigo);
    }

    public Optional<Produto> alterar(Long codigo, Produto dados) {
        if (dados.getCodigo() != null && !dados.getCodigo().equals(codigo)) {
            return Optional.empty();
        }
        return repository.findById(codigo).map(produto -> {
            produto.setNome(dados.getNome());
            produto.setPreco(dados.getPreco());
            produto.setMarca(dados.getMarca());
            return produto;
        });
    }

    public boolean excluir(Long codigo) {
        if (!repository.existsById(codigo)) {
            return false;
        }
        repository.deleteById(codigo);
        return true;
    }
}
