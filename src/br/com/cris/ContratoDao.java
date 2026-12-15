package br.com.cris;

import java.util.Optional;


public class ContratoDao implements IContratoDao {

    @Override
    public void salvar() {
        throw new UnsupportedOperationException("Não funciona com o banco");
    }

	@Override
	public Optional<String> buscar(long id) {
		throw new UnsupportedOperationException("Banco de dados não configurado");
	}

	@Override
	public boolean excluir(long id) {
		throw new UnsupportedOperationException("Banco de dados não configurado");
	}

	@Override
	public boolean atualizar(long id, String novaDescricao) {
		 throw new UnsupportedOperationException("Banco de dados não configurado");
	}
}
