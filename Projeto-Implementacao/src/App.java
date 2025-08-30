public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        // Padrão Singleton (Criacional)
        Singleton instancia1 = Singleton.getInstance();
        Singleton instancia2 = Singleton.getInstance();
        System.out.println("As instâncias são iguais? " + (instancia1 == instancia2));

        // Padrão Strategy (Comportamental)
        OperacaoStrategy soma = new Soma();
        OperacaoStrategy subtracao = new Subtracao();
        Calculadora calc = new Calculadora();
        calc.setStrategy(soma);
        System.out.println("Soma: " + calc.executarOperacao(5, 3));
        calc.setStrategy(subtracao);
        System.out.println("Subtração: " + calc.executarOperacao(5, 3));

        // Padrão Adapter (Estrutural)
        CalculadoraAdapter adapter = new CalculadoraAdapter(new CalculadoraSimples());
        System.out.println("Adapter Soma: " + adapter.somar(10, 7));
    }
}

// Implementação do padrão Singleton
class Singleton {
    private static Singleton instance;

    private Singleton() {
        // Construtor privado impede instanciamento externo
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}

// Padrão Strategy (Comportamental)
interface OperacaoStrategy {
    int operar(int a, int b);
}

class Soma implements OperacaoStrategy {
    public int operar(int a, int b) {
        return a + b;
    }
}

class Subtracao implements OperacaoStrategy {
    public int operar(int a, int b) {
        return a - b;
    }
}

class Calculadora {
    private OperacaoStrategy strategy;

    public void setStrategy(OperacaoStrategy strategy) {
        this.strategy = strategy;
    }

    public int executarOperacao(int a, int b) {
        return strategy.operar(a, b);
    }
}

// Padrão Adapter (Estrutural)
interface CalculadoraAlvo {
    int somar(int a, int b);
}

class CalculadoraSimples {
    public int somaSimples(int x, int y) {
        return x + y;
    }
}

class CalculadoraAdapter implements CalculadoraAlvo {
    private CalculadoraSimples calculadoraSimples;

    public CalculadoraAdapter(CalculadoraSimples calculadoraSimples) {
        this.calculadoraSimples = calculadoraSimples;
    }

    public int somar(int a, int b) {
        return calculadoraSimples.somaSimples(a, b);
    }
}
