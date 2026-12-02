package me.dio.padroes;

import me.dio.padroes.facade.Facade;
import me.dio.padroes.singleton.SingletonEager;
import me.dio.padroes.singleton.SingletonLazy;
import me.dio.padroes.singleton.SingletonLazyHolder;
import me.dio.padroes.strategy.Comportamento;
import me.dio.padroes.strategy.ComportamentoAgressivo;
import me.dio.padroes.strategy.ComportamentoDefensivo;
import me.dio.padroes.strategy.ComportamentoNormal;
import me.dio.padroes.strategy.Robo;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Singleton ===");
        SingletonLazy lazy = SingletonLazy.getInstancia();
        System.out.println("Lazy:        " + lazy);
        lazy = SingletonLazy.getInstancia();
        System.out.println("Lazy:        " + lazy);

        SingletonEager eager = SingletonEager.getInstancia();
        System.out.println("Eager:       " + eager);
        eager = SingletonEager.getInstancia();
        System.out.println("Eager:       " + eager);

        SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println("LazyHolder:  " + lazyHolder);
        lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println("LazyHolder:  " + lazyHolder);

        System.out.println();
        System.out.println("=== Strategy ===");
        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento normal = new ComportamentoNormal();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setComportamento(normal);
        robo.mover();
        robo.mover();
        robo.setComportamento(defensivo);
        robo.mover();
        robo.setComportamento(agressivo);
        robo.mover();
        robo.mover();

        System.out.println();
        System.out.println("=== Facade ===");
        Facade facade = new Facade();
        facade.migrarCliente("Maria", "14801788");
    }
}
