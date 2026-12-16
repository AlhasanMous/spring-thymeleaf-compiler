parser grammar CSSParser;

options {
    tokenVocab = CSSLexer;
}

@header {
package parser;
}

// ─── Entry Points ───

stylesheet
    : ws* ((styleRule | atRule) ws*)* EOF
    ;

inlineDeclarations
    : ws* declarationList? ws* EOF
    ;

// ─── Whitespace ───

ws
    : WS+
    ;

// ─── Style Rules ───

styleRule
    : selectorList ws* LBRACE
      ws* declarationList? ws*
      RBRACE
    ;

selectorList
    : selector (ws* COMMA ws* selector)*
    ;

selector
    : simpleSelectorSeq
      (
          ws* combinator ws* simpleSelectorSeq
        | ws+ simpleSelectorSeq
      )*
    ;

combinator
    : GT
    | PLUS
    | TILDE
    ;

simpleSelectorSeq
    : typeSelector selectorPart*
    | selectorPart+
    ;

typeSelector
    : (IDENT | STAR) (PIPE (IDENT | STAR))?
    ;

selectorPart
    : HASH IDENT
        # idSelector

    | DOT IDENT
        # classSelector

    | LBRACK ws* IDENT ws*
      (
          (EQUALS | TILDE_EQ | PIPE_EQ |
           CARET_EQ | DOLLAR_EQ | STAR_EQ)
          ws* (STRING | IDENT)
          (ws+ IDENT)?
      )?
      ws* RBRACK
        # attributeSelector

    | (COLON | DCOLON) FUNCTION
      pseudoArg? RPAREN
        # functionalPseudoSelector

    | (COLON | DCOLON) IDENT
        # pseudoSelector
    ;

pseudoArg
    : selectorList
    | selectorArg
    ;

selectorArg
    : (IDENT | NUMBER | DIMENSION |
       PLUS | MINUS | WS)+
    ;

// ─── Declarations ───

declarationList
    : declaration
      (ws* SEMI ws* declaration)*
      ws* SEMI?
    ;

declaration
    : property ws* COLON ws*
      value ws* IMPORTANT?
    ;

property
    : IDENT
    | CUSTOM_PROPERTY_NAME
    ;

// ─── Values ───

value
    : valuePart (ws* valuePart)*
    ;

valuePart
    : MINUS? (NUMBER | PERCENTAGE | DIMENSION)
    | STRING
    | IDENT
    | CUSTOM_PROPERTY_NAME
    | HASH (IDENT | NUMBER | DIMENSION)
    | URI
    | FUNCTION ws* value ws* RPAREN
    | COMMA
    | PLUS
    | MINUS
    | STAR
    | SLASH
    ;

// ─── At-Rules ───

atRule
    : IMPORT_SYM ws* (STRING | URI) ws* SEMI
        # importRule

    | CHARSET_SYM ws* STRING ws* SEMI
        # charsetRule

    | FONT_FACE_SYM ws* LBRACE
      ws* declarationList? ws*
      RBRACE
        # fontFaceRule

    | MEDIA_SYM ws* mediaQueryList ws*
      LBRACE ws* (styleRule | atRule)*
      ws* RBRACE
        # mediaRule

    | KEYFRAMES_SYM ws* IDENT ws*
      LBRACE ws* keyframeBlock*
      ws* RBRACE
        # keyframesRule

    | SUPPORTS_SYM ws* featureCondition ws*
      LBRACE ws* (styleRule | atRule)*
      ws* RBRACE
        # supportsRule

    | CONTAINER_SYM ws* IDENT? ws* featureCondition ws*
      LBRACE ws* (styleRule | atRule)*
      ws* RBRACE
        # containerRule

    | LAYER_SYM ws* layerNameList ws* SEMI
        # layerDeclaration

    | LAYER_SYM ws* IDENT? ws*
      LBRACE ws* (styleRule | atRule)*
      ws* RBRACE
        # layerBlock
    ;

// ─── Layers ───

layerNameList
    : IDENT (ws* COMMA ws* IDENT)*
    ;

// ─── Supports and Container Conditions ───

featureCondition
    : featureTerm (ws* featureTerm)*
    ;

featureTerm
    : LPAREN ws* property ws* COLON ws* value ws* RPAREN
    | LPAREN ws* featureCondition ws* RPAREN
    | IDENT
    ;

// ─── Media Queries ───

mediaQueryList
    : mediaQuery (ws* COMMA ws* mediaQuery)*
    ;

mediaQuery
    : mediaQueryPart (ws+ mediaQueryPart)*
    ;

mediaQueryPart
    : IDENT
    | mediaFeature
    ;

mediaFeature
    : LPAREN ws* IDENT ws* COLON ws* value ws* RPAREN
    ;

// ─── Keyframes ───

keyframeBlock
    : keyframeSelector ws* LBRACE
      ws* declarationList? ws*
      RBRACE
    ;

keyframeSelector
    : (IDENT | PERCENTAGE)
      (ws* COMMA ws* (IDENT | PERCENTAGE))*
    ;