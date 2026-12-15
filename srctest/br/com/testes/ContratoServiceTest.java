package br.com.testes;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Optional;

import org.junit.Before;
import org.junit.Test;

import br.com.cris.mocks.ContratoDaoMock;
import br.com.cris.services.ContratoService;
import br.com.cris.services.IContratoService;

public class ContratoServiceTest {
	private static final long ID_EXISTENTE = 1L;
	private static final long ID_INEXISTENTE = 99L;
	private static final String DESCRICAO_ORIGINAL = "Contrato de suporte";
	
	private IContratoService service;
	
	@Before
	public void preparar() {
		ContratoDaoMock dao = new ContratoDaoMock(ID_EXISTENTE, DESCRICAO_ORIGINAL);
		service = new ContratoService(dao);
	}
	
	
	
	@Test
	public void deveBuscarContratoExistente() {
	    assertEquals(Optional.of(DESCRICAO_ORIGINAL), service.buscar(ID_EXISTENTE));
	}
	
	
	@Test
	public void deveRetornarVazioAoBuscarContratoInexistente() {
	    assertEquals(Optional.empty(), service.buscar(ID_INEXISTENTE));
	}
	
	
	
	@Test
	public void deveExcluirContratoExixtente() {
		assertTrue(service.excluir(ID_EXISTENTE));
		assertEquals(Optional.empty(), service.buscar(ID_EXISTENTE));
	}
	
	
	
	
	@Test
	public void deveRetornarFalseaoExcluirContratoInexistente() {
		assertFalse(service.excluir(ID_INEXISTENTE));
	}
	
	
	
	@Test
	public void deveAtualizarDescricaoDoContratoExistente() {
		String novaDescricao = "Contrato de manutenção";	
		assertTrue(service.atualizar(ID_EXISTENTE, novaDescricao));
		assertEquals(Optional.of(novaDescricao), service.buscar(ID_EXISTENTE));
	}
	
	
	
	@Test
	public void deveRetornarFalseAoAtualizarContratoInexistente() {
	    assertFalse(service.atualizar(ID_INEXISTENTE, "Nova descrição"));
	    assertEquals(Optional.empty(), service.buscar(ID_INEXISTENTE));
	}
	
}
