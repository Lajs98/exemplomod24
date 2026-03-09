package br.com.lsantos;

import br.com.lsantos.dao.ClienteDAO;
import br.com.lsantos.domain.Cliente;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ClienteTest {

    private ClienteDAO clienteDAO;

    @Before
    public void init() {
        clienteDAO = new ClienteDAO();
    }

    @Test
    public void cadastrarClienteTest() {

        Cliente cliente = new Cliente();
        cliente.setNome("Levi");
        cliente.setCpf(1L);

        Boolean retorno = clienteDAO.cadastrar(cliente);

        Assert.assertTrue(retorno);
    }

    @Test
    public void buscarClienteTest() {

        Cliente cliente = new Cliente();
        cliente.setCpf(1L);
        cliente.setNome("Levi");

        clienteDAO.cadastrar(cliente);

        Cliente encontrado = clienteDAO.buscar(1L);

        Assert.assertNotNull(encontrado);
    }

    @Test
    public void excluirClienteTest() {

        Cliente cliente = new Cliente();
        cliente.setCpf(1L);

        clienteDAO.cadastrar(cliente);

        clienteDAO.excluir(1L);

        Cliente resultado = clienteDAO.buscar(1L);

        Assert.assertNull(resultado);
    }

    @Test
    public void atualizarClienteTest() {

        Cliente cliente = new Cliente();
        cliente.setCpf(1L);
        cliente.setNome("Levi");

        clienteDAO.cadastrar(cliente);

        cliente.setNome("Levi Santos");

        clienteDAO.atualizar(cliente);

        Cliente atualizado = clienteDAO.buscar(1L);

        Assert.assertEquals("Levi Santos", atualizado.getNome());
    }
}