lexer grammar cssLexer;

COMMENT
    : '/*' .*? '*/' -> skip
    ;

WS
    : [ \t\r\n]+ -> skip
    ;

L_PAREN : '(';
R_PAREN : ')';
L_BRACE : '{';
R_BRACE : '}';
COMMA   : ',';
SEMI    : ';';
COLON   : ':';
DOT     : '.';

HEX_COLOR
    : '#' [0-9a-fA-F]{3,6}
    ;

DIMENSION
    : '-'? [0-9]+ ('.' [0-9]+)? ('px' | '%' | 'rem' | 'em')
    ;

NUMBER
    : '-'? [0-9]+ ('.' [0-9]+)?
    ;

STRING
    : '"' (~["\r\n])* '"'
    | '\'' (~['\r\n])* '\''
    ;

IDENT
    : [a-zA-Z_-] [a-zA-Z0-9_-]*
    ;

