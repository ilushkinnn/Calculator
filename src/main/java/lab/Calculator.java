package lab;

public class Calculator {
    private final VariableProvider variableProvider;

    public Calculator(VariableProvider provider) {
        this.variableProvider = provider;
    }

    public double evaluate(String expr) {
        Tokenizer tokenizer = new Tokenizer(expr);
        Parser parser = new Parser(tokenizer, variableProvider);
        return parser.parseExpression();
    }
}

