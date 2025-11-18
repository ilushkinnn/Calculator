package lab;

public class Tokenizer {
    private final String text;
    private int pos = 0;
    private Token current;

    public Tokenizer(String text) {
        this.text = text.replaceAll("\\s+", "");
        next();
    }

    public Token current() {
        return current;
    }

    public void next() {
        if (pos >= text.length()) {
            current = new Token(TokenType.EOF, "");
            return;
        }

        char c = text.charAt(pos);

        if (Character.isDigit(c) || c == '.') {
            int start = pos;
            while (pos < text.length() && (Character.isDigit(text.charAt(pos)) || text.charAt(pos) == '.')) pos++;
            current = new Token(TokenType.NUMBER, text.substring(start, pos));
            return;
        }

        if (Character.isLetter(c)) {
            int start = pos;
            while (pos < text.length() && Character.isLetterOrDigit(text.charAt(pos))) pos++;
            current = new Token(TokenType.IDENT, text.substring(start, pos));
            return;
        }

        pos++;
        switch (c) {
            case '+': current = new Token(TokenType.PLUS, "+"); return;
            case '-': current = new Token(TokenType.MINUS, "-"); return;
            case '*': current = new Token(TokenType.MUL, "*"); return;
            case '/': current = new Token(TokenType.DIV, "/"); return;
            case '(': current = new Token(TokenType.LPAREN, "("); return;
            case ')': current = new Token(TokenType.RPAREN, ")"); return;
        }

        throw new RuntimeException("Недопустимый символ: " + c);
    }
}
