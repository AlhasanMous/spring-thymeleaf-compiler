lexer grammar JavaLexer;

@header {
    package parser;
}

// Keywords
PACKAGE       : 'package';
IMPORT        : 'import';
CLASS         : 'class';

PUBLIC        : 'public';
PRIVATE       : 'private';
PROTECTED     : 'protected';
STATIC        : 'static';
FINAL         : 'final';
ABSTRACT      : 'abstract';

EXTENDS       : 'extends';
IMPLEMENTS    : 'implements';

RETURN        : 'return';
NEW           : 'new';
THIS          : 'this';
SUPER         : 'super';
VOID          : 'void';

INT           : 'int';
DOUBLE        : 'double';
BOOLEAN       : 'boolean';
CHAR          : 'char';
BYTE          : 'byte';
LONG          : 'long';
FLOAT         : 'float';
SHORT         : 'short';

IF            : 'if';
ELSE          : 'else';
FOR           : 'for';
WHILE         : 'while';
DO            : 'do';
BREAK         : 'break';
CONTINUE      : 'continue';
INSTANCEOF    : 'instanceof';

TRUE          : 'true';
FALSE         : 'false';
NULL          : 'null';

// Literals
STRING_LITERAL
    : '"' ( '\\' . | ~["\\\r\n] )* '"'
    ;

CHAR_LITERAL
    : '\'' ( '\\' . | ~['\\\r\n] ) '\''
    ;

DECIMAL_LITERAL
    : DIGIT+ '.' DIGIT+ ([eE] [+-]? DIGIT+)? [fFdD]?
    | '.' DIGIT+ ([eE] [+-]? DIGIT+)? [fFdD]?
    | DIGIT+ [eE] [+-]? DIGIT+ [fFdD]?
    ;

INTEGER_LITERAL
    : '0' [xX] HEX_DIGIT+ [lL]?
    | '0' [bB] [01]+ [lL]?
    | DIGIT+ [lL]?
    ;
THROWS
    : 'throws'
    ;
// Identifiers
IDENTIFIER
    : [a-zA-Z_$] [a-zA-Z0-9_$]*
    ;

// Operators: longest tokens first
UNSIGNED_SHIFT_RIGHT_ASSIGN : '>>>=';
SHIFT_RIGHT_ASSIGN          : '>>=';
SHIFT_LEFT_ASSIGN           : '<<=';

PLUS_ASSIGN                 : '+=';
MINUS_ASSIGN                : '-=';
MULTIPLY_ASSIGN             : '*=';
DIVIDE_ASSIGN               : '/=';
MODULO_ASSIGN               : '%=';
AND_ASSIGN                  : '&=';
OR_ASSIGN                   : '|=';
XOR_ASSIGN                  : '^=';

UNSIGNED_SHIFT_RIGHT        : '>>>';
SHIFT_RIGHT                 : '>>';
SHIFT_LEFT                  : '<<';

EQUAL                       : '==';
NOT_EQUAL                   : '!=';
LESS_EQUAL                  : '<=';
GREATER_EQUAL               : '>=';

AND_AND                     : '&&';
OR_OR                       : '||';

INCREMENT                   : '++';
DECREMENT                   : '--';

ASSIGN                      : '=';
PLUS                        : '+';
MINUS                       : '-';
MULTIPLY                    : '*';
DIVIDE                      : '/';
MODULO                      : '%';

LESS                        : '<';
GREATER                     : '>';

AND                         : '&';
OR                          : '|';
XOR                         : '^';
NOT                         : '!';
BIT_NOT                     : '~';

// Separators
AT          : '@';
DOT         : '.';
COMMA       : ',';
SEMI        : ';';
COLON       : ':';

LPAREN      : '(';
RPAREN      : ')';
LBRACE      : '{';
RBRACE      : '}';
LBRACK      : '[';
RBRACK      : ']';

QUESTION    : '?';

// Comments
LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;

// Whitespace
WS
    : [ \t\r\n\f]+ -> skip
    ;

// Fragments
fragment DIGIT
    : [0-9]
    ;

fragment HEX_DIGIT
    : [0-9a-fA-F]
    ;