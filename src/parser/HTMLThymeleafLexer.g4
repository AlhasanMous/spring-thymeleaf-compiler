
lexer grammar HTMLThymeleafLexer;

@header {
package parser;
}

/*
 * The default mode reads document content.
 * TAG mode reads tag names, attributes and tag endings.
 */

DOCTYPE
    : '<!' [dD][oO][cC][tT][yY][pP][eE] ~[>]* '>'
    ;

COMMENT
    : '<!--' .*? '-->'
    ;

TAG_CLOSE_OPEN
    : '</' -> pushMode(TAG)
    ;

TAG_OPEN
    : '<' -> pushMode(TAG)
    ;

TEXT
    : ~[<]+
    ;

mode TAG;

TAG_SLASH_CLOSE
    : '/>' -> popMode
    ;

TAG_END
    : '>' -> popMode
    ;

EQUALS
    : '='
    ;

TAG_WS
    : [ \t\r\n]+ -> skip
    ;

NAME
    : [a-zA-Z_:] [a-zA-Z0-9_:.-]*
    ;

DQ_VALUE
    : '"' ( '\\' . | ~["] )* '"'
    ;

SQ_VALUE
    : '\'' ( '\\' . | ~['] )* '\''
    ;

UNQUOTED_VALUE
    : ~[ \t\r\n"'`=<>]+
    ;

INVALID_TAG_CHAR
    : .
    ;
