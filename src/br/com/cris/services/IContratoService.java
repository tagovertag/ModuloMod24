package br.com.cris.services;

import java.util.Optional;

/**
 * @author rodrigo.pires
 */
public interface IContratoService {
    String salvar();
    
    Optional<String> buscar(long id);
    
    boolean excluir(long id);
    
    boolean atualizar(long id, String novaDescricao);
    //TODO
    //Fazer métodos de buscar, excluir e atualizar
}
