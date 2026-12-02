package me.dio.padroes.singleton;

/**
 * Singleton "apressado" (eager): a instância é criada logo no carregamento da classe.
 */
public class SingletonEager {

    private static final SingletonEager INSTANCIA = new SingletonEager();

    private SingletonEager() {
        super();
    }

    public static SingletonEager getInstancia() {
        return INSTANCIA;
    }
}
