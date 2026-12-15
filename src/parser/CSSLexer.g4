lexer grammar CSSLexer;

@header {
package parser;
}

// ─── At-Rules ───

IMPORT_SYM      : '@import';
MEDIA_SYM       : '@media';
CHARSET_SYM     : '@charset';
FONT_FACE_SYM   : '@font-face';
KEYFRAMES_SYM   : '@keyframes' | '@-webkit-keyframes';
SUPPORTS_SYM    : '@supports';
CONTAINER_SYM   : '@container';
LAYER_SYM       : '@layer';

// ─── Multi-character Operators ───

DCOLON          : '::';
TILDE_EQ        : '~=';
PIPE_EQ         : '|=';
CARET_EQ        : '^=';
DOLLAR_EQ       : '$=';
STAR_EQ         : '*=';

// ─── Symbols ───

LBRACE          : '{';
RBRACE          : '}';
LPAREN          : '(';
RPAREN          : ')';
LBRACK          : '[';
RBRACK          : ']';

SEMI            : ';';
COLON           : ':';
COMMA           : ',';

DOT             : '.';
HASH            : '#';

GT              : '>';
PLUS            : '+';
MINUS           : '-';
TILDE           : '~';
STAR            : '*';
SLASH           : '/';
PIPE            : '|';
EQUALS          : '=';

// ─── Important ───

IMPORTANT
    : '!' WS_CHARS* 'important'
    ;

// ─── Numeric Values ───

PERCENTAGE
    : NUMBER_BODY '%'
    ;

DIMENSION
    : NUMBER_BODY IDENT_CHARS+
    ;

NUMBER
    : NUMBER_BODY
    ;

UNICODE_RANGE
    : 'U+' [0-9a-fA-F?]+ ('-' [0-9a-fA-F]+)?
    ;

// ─── Strings ───

STRING
    : '"' ( '\\' . | ~["\\] )* '"'
    | '\'' ( '\\' . | ~['\\] )* '\''
    ;

// ─── URLs ───

URI
    : 'url(' WS_CHARS*
      (STRING | ~[)'"]+)
      WS_CHARS* ')'
    ;

// ─── Functions ───

FUNCTION
    : IDENT_CHARS+ '('
    ;

// ─── Custom Properties ───

CUSTOM_PROPERTY_NAME
    : '--' IDENT_CHARS+
    ;

// ─── Identifiers ───

IDENT
    : '-'? IDENT_START IDENT_CHARS*
    ;

// ─── Whitespace and Comments ───

WS
    : WS_CHARS+
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;

// ─── Fragments ───

fragment NUMBER_BODY
    : [0-9]+ ('.' [0-9]+)?
    | '.' [0-9]+
    ;

fragment IDENT_START
    : [a-zA-Z_\u0080-\uFFFF]
    ;

fragment IDENT_CHARS
    : [a-zA-Z0-9_\-\u0080-\uFFFF]
    ;

fragment WS_CHARS
    : [ \t\r\n\f]
    ;