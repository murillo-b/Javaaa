package me.dio.padroes.strategy;

/**
 * Contexto do Strategy: usa um Comportamento sem saber qual é a implementação concreta.
 */
public class Robo {

    private Comportamento comportamento;

    public void setComportamento(Comportamento comportamento) {
        this.comportamento = comportamento;
    }

    public void mover() {
        comportamento.mover();
    }
}
