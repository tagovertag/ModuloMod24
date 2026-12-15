package br.com.cris.mocks;


import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import br.com.cris.IContratoDao;

public class ContratoDaoMock implements IContratoDao {

private final Map<Long, String> contratos = new HashMap<>();

public ContratoDaoMock() {
}

public ContratoDaoMock(long id, String descricao) {
 contratos.put(id, descricao);
}

@Override
public void salvar() {
	
}

@Override
public Optional<String> buscar(long id) {
	 return Optional.ofNullable(contratos.get(id));
}

@Override
public boolean excluir(long id) {
    return contratos.remove(id) != null;

}

@Override
public boolean atualizar(long id, String novaDescricao) {
	
	return contratos.replace(id, novaDescricao) != null;
}

}