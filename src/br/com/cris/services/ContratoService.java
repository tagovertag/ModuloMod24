package br.com.cris.services;

import java.util.Optional;

import br.com.cris.IContratoDao;



/**
 * @author rodrigo.pires
 */
public class ContratoService implements IContratoService {

    private br.com.cris.IContratoDao contratoDao;

    public ContratoService(IContratoDao dao) {
        this.contratoDao = dao;
    }

    @Override
    public String salvar() {
        contratoDao.salvar();
        return "Sucesso";
    }
    
   
    @Override
    public Optional<String>buscar(long id){
    	return contratoDao.buscar(id);
    }
    
    
    @Override
    public boolean excluir(long id) {
    	return contratoDao.excluir(id);
    }

	@Override
	public boolean atualizar(long id, String novaDescricao) {
		  return contratoDao.atualizar(id, novaDescricao);
	}
}
