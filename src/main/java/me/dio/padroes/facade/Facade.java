package me.dio.padroes.facade;

/**
 * Facade: esconde a complexidade dos subsistemas (CepApi e CrmService)
 * atrás de um único método simples.
 */
public class Facade {

    public void migrarCliente(String nome, String cep) {
        String cidade = CepApi.getInstancia().recuperarCidade(cep);
        String estado = CepApi.getInstancia().recuperarEstado(cep);

        CrmService.gravarCliente(nome, cep, cidade, estado);
    }
}
