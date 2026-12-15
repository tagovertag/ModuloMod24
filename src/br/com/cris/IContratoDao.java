package br.com.cris;

import java.util.Optional;

public interface IContratoDao {
    void salvar();
    
    Optional<String>buscar(long id);
    
    boolean excluir(long id);
    
    boolean atualizar(long id, String novaDescricao);    
      
   
}
