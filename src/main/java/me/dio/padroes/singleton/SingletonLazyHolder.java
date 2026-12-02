package me.dio.padroes.singleton;

/**
 * Singleton "lazy holder": preguiçoso e seguro para múltiplas threads,
 * sem precisar de synchronized (a JVM garante a inicialização da classe interna).
 */
public class SingletonLazyHolder {

    private static class InstanceHolder {
        public static SingletonLazyHolder instancia = new SingletonLazyHolder();
    }

    private SingletonLazyHolder() {
        super();
    }

    public static SingletonLazyHolder getInstancia() {
        return InstanceHolder.instancia;
    }
}
