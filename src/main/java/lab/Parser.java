package lab;

public class Parser {
    private final Tokenizer tz;
    private final VariableProvider variables;

    public Parser(Tokenizer tz, VariableProvider vp) {
        this.tz = tz;
        this.variables = vp;
    }

    public double parseExpression() {
        double v = parseTerm();
        while (tz.current().type() == TokenType.PLUS || tz.current().type() == TokenType.MINUS) {
            Token op = tz.current();
            tz.next();
            double rhs = parseTerm();
            if (op.type() == TokenType.PLUS) v += rhs;
            else v -= rhs;
        }
        return v;
    }

    private double parseTerm() {
        double v = parseFactor();
        while (tz.current().type() == TokenType.MUL || tz.current().type() == TokenType.DIV) {
            Token op = tz.current();
            tz.next();
            double rhs = parseFactor();
            if (op.type() == TokenType.MUL) v *= rhs;
            else v /= rhs;
        }
        return v;
    }

    private double parseFactor() {
        Token t = tz.current();

        // униарный минус
        if (t.type() == TokenType.MINUS) {
            tz.next();
            return -parseFactor();
        }

        if (t.type() == TokenType.NUMBER) {
            tz.next();
            return Double.parseDouble(t.text());
        }

        if (t.type() == TokenType.IDENT) {
            String name = t.text();
            tz.next();

            // функция: f(x)
            if (tz.current().type() == TokenType.LPAREN) {
                tz.next();
                double arg = parseExpression();

                if (tz.current().type() != TokenType.RPAREN)
                    throw new RuntimeException("Ожидалась закрывающая скобка");
                tz.next();

                return evalFunction(name, arg);
            }

            // переменная
            return variables.get(name);
        }

        if (t.type() == TokenType.LPAREN) {
            tz.next();
            double v = parseExpression();
            if (tz.current().type() != TokenType.RPAREN)
                throw new RuntimeException("Ожидалась закрывающая скобка");
            tz.next();
            return v;
        }

        throw new RuntimeException("Неожиданный токен: " + t.text());
    }

    private double evalFunction(String name, double x) {
        switch (name) {
            case "sin": return Math.sin(x);
            case "cos": return Math.cos(x);
            case "tan": return Math.tan(x);
            case "sqrt": return Math.sqrt(x);
            case "log": return Math.log(x);
            case "abs": return Math.abs(x);
            case "exp": return Math.exp(x);
            default: throw new RuntimeException("Неизвестная функция: " + name);
        }
    }
}
