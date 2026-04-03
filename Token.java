public class Token {
    private TokenType type;
    private String value;
    private int line;
    private int column;

    public Token(TokenType type, String value, int line, int column) {
        this.type = type;
        this.value = value;
        this.line = line;
        this.column = column;
    }

    public TokenType getType() { return type; }
    public String getValue() { return value; }
    public int getLine() { return line; }
    public int getColumn() { return column; }

    public enum TokenType {
        IF, ELIF, ELSE,
        SWITCH, CASE, DEFAULT, BREAK,
        WHILE, DO, FOR, IN,

        IDENTIFIER, INTEGER, FLOAT, STRING, BOOLEAN,

        PLUS, MINUS, MULTIPLY, DIVIDE, MODULO,
        ASSIGN, PLUS_ASSIGN, MINUS_ASSIGN,

        EQUAL, NOT_EQUAL,
        LESS, GREATER, LESS_EQUAL, GREATER_EQUAL,

        AND, OR, NOT,

        LPAREN, RPAREN,
        LBRACE, RBRACE,
        LBRACKET, RBRACKET,
        COMMA, COLON, SEMICOLON, DOT,

        NEWLINE, COMMENT, ERROR, EOF
    }
}
