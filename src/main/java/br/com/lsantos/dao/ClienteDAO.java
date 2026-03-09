package br.com.lsantos.dao;

import br.com.lsantos.domain.Cliente;

import java.util.HashMap;
import java.util.Map;

public class ClienteDAO {

    private Map<Long, Cliente> banco = new HashMap<>();

    public Boolean cadastrar(Cliente cliente) {

        if (banco.containsKey(cliente.getCpf())) {
            return false;
        }

        banco.put(cliente.getCpf(), cliente);
        return true;
    }

    public Cliente buscar(Long cpf) {
        return banco.get(cpf);
    }

    public void excluir(Long cpf) {
        banco.remove(cpf);
    }

    public void atualizar(Cliente cliente) {
        banco.put(cliente.getCpf(), cliente);
    }
}