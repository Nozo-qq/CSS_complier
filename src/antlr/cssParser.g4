parser grammar cssParser;

options {
    tokenVocab = cssLexer;
}

file
    : rule*
    ;

rule
    : selectorList block
    ;

selectorList
    : selector (COMMA selector)*
    ;

selector
    : simpleSelector (simpleSelector)*
    ;

simpleSelector
    : IDENT
    | DOT IDENT
    | DOT IDENT COLON IDENT
    ;

block
    : L_BRACE declaration* R_BRACE
    ;


declaration
    : IDENT COLON value (COMMA? value)* SEMI
    ;

value
    : DIMENSION
    | NUMBER
    | HEX_COLOR
    | IDENT
    | STRING
    | function
    ;

function
    : IDENT L_PAREN (value (COMMA value)*)? R_PAREN
    ;
