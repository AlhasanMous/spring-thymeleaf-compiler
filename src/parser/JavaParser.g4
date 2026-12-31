parser grammar JavaParser;

options {
    tokenVocab = JavaLexer;
}

@header {
    package parser;
}

// ==================================================
// Compilation Unit
// ==================================================

compilationUnit
    : packageDeclaration?
      importDeclaration*
      typeDeclaration*
      EOF
    ;

typeDeclaration
    : classDeclaration
    | SEMI
    ;

// ==================================================
// Package and Imports
// ==================================================

packageDeclaration
    : PACKAGE qualifiedName SEMI
    ;

importDeclaration
    : IMPORT STATIC? qualifiedName (DOT MULTIPLY)? SEMI
    ;

qualifiedName
    : IDENTIFIER (DOT IDENTIFIER)*
    ;

// ==================================================
// Classes
// ==================================================

classDeclaration
    : annotation*
      modifier*
      CLASS IDENTIFIER
      typeParameters?
      (EXTENDS typeType)?
      (IMPLEMENTS typeList)?
      classBody
    ;

classBody
    : LBRACE classMember* RBRACE
    ;

classMember
    : fieldDeclaration
    | constructorDeclaration
    | methodDeclaration
    ;

// ==================================================
// Fields and Variables
// ==================================================

fieldDeclaration
    : annotation*
      modifier*
      typeType
      variableDeclarators
      SEMI
    ;

variableDeclarators
    : variableDeclarator (COMMA variableDeclarator)*
    ;

variableDeclarator
    : IDENTIFIER dimensions? (ASSIGN variableInitializer)?
    ;

variableInitializer
    : expression
    | arrayInitializer
    ;

localVariableDeclaration
    : annotation*
      typeType
      variableDeclarators
      SEMI
    ;

arrayInitializer
    : LBRACE
      (variableInitializer (COMMA variableInitializer)* COMMA?)?
      RBRACE
    ;

// ==================================================
// Constructors
// ==================================================

constructorDeclaration
    : annotation*
      modifier*
      IDENTIFIER
      LPAREN parameterList? RPAREN
      methodBody
    ;

// ==================================================
// Methods
// ==================================================

methodDeclaration
    : annotation*
      modifier*
      typeTypeOrVoid
      IDENTIFIER
      LPAREN parameterList? RPAREN
      (throwsClause)?
      methodBody
    ;

methodBody
    : block
    | SEMI
    ;

throwsClause
    : THROWS IDENTIFIER (COMMA IDENTIFIER)*
    ;
parameterList
    : parameter (COMMA parameter)*
    ;

parameter
    : annotation*
      typeType
      IDENTIFIER
      dimensions?
    ;

// ==================================================
// Types and Generics
// ==================================================

typeTypeOrVoid
    : VOID
    | typeType
    ;

typeType
    : primitiveType dimensions?
    | qualifiedName typeArguments? dimensions?
    ;

primitiveType
    : INT
    | DOUBLE
    | BOOLEAN
    | CHAR
    | BYTE
    | LONG
    | FLOAT
    | SHORT
    ;

dimensions
    : (LBRACK RBRACK)+
    ;

typeParameters
    : LESS typeParameter (COMMA typeParameter)* GREATER
    ;

typeParameter
    : IDENTIFIER (EXTENDS typeType (AND typeType)*)?
    ;

typeArguments
    : LESS (typeArgument (COMMA typeArgument)*)? GREATER
    ;

typeArgument
    : QUESTION ((EXTENDS | SUPER) typeType)?
    | typeType
    ;

typeList
    : typeType (COMMA typeType)*
    ;

// ==================================================
// Modifiers
// ==================================================

modifier
    : PUBLIC
    | PRIVATE
    | PROTECTED
    | STATIC
    | FINAL
    | ABSTRACT
    ;

// ==================================================
// Annotations
// ==================================================

annotation
    : AT qualifiedName
      (LPAREN annotationArguments? RPAREN)?
    ;

annotationArguments
    : annotationArgument (COMMA annotationArgument)*
    ;

annotationArgument
    : IDENTIFIER ASSIGN annotationValue
    | annotationValue
    ;
    annotationValue
        : expression
        | annotation
        | arrayInitializer
        ;

    // ==================================================
    // Blocks and Statements
    // ==================================================

    block
        : LBRACE statement* RBRACE
        ;

    statement
        : block
        | localVariableDeclaration
        | ifStatement
        | whileStatement
        | doWhileStatement
        | forStatement
        | returnStatement
        | breakStatement
        | continueStatement
        | expressionStatement
        | SEMI
        ;

    ifStatement
        : IF LPAREN expression RPAREN statement
          (ELSE statement)?
        ;

    whileStatement
        : WHILE LPAREN expression RPAREN statement
        ;

    doWhileStatement
        : DO statement WHILE LPAREN expression RPAREN SEMI
        ;

    forStatement
        : FOR LPAREN forControl RPAREN statement
        ;

    forControl
        : enhancedForControl
        | forInit? SEMI expression? SEMI expressionList?
        ;

    enhancedForControl
        : annotation* typeType IDENTIFIER COLON expression
        ;

    forInit
        : localVariableDeclarationFor
        | expressionList
        ;

    localVariableDeclarationFor
        : annotation* typeType variableDeclarators
        ;

    expressionList
        : expression (COMMA expression)*
        ;

    returnStatement
        : RETURN expression? SEMI
        ;

    breakStatement
        : BREAK SEMI
        ;

    continueStatement
        : CONTINUE SEMI
        ;

    expressionStatement
        : expression SEMI
        ;

    // ==================================================
    // Expressions
    // Precedence from lowest to highest
    // ==================================================

    expression
        : assignmentExpression
        ;

    assignmentExpression
        : conditionalExpression
          (assignmentOperator assignmentExpression)?
        ;

    assignmentOperator
        : ASSIGN
        | PLUS_ASSIGN
        | MINUS_ASSIGN
        | MULTIPLY_ASSIGN
        | DIVIDE_ASSIGN
        | MODULO_ASSIGN
        | AND_ASSIGN
        | OR_ASSIGN
        | XOR_ASSIGN
        | SHIFT_LEFT_ASSIGN
        | SHIFT_RIGHT_ASSIGN
        | UNSIGNED_SHIFT_RIGHT_ASSIGN
        ;

    conditionalExpression
        : logicalOrExpression
          (QUESTION expression COLON conditionalExpression)?
        ;

    logicalOrExpression
        : logicalAndExpression (OR_OR logicalAndExpression)*
        ;

    logicalAndExpression
        : bitwiseOrExpression (AND_AND bitwiseOrExpression)*
        ;

    bitwiseOrExpression
        : bitwiseXorExpression (OR bitwiseXorExpression)*
        ;

    bitwiseXorExpression
        : bitwiseAndExpression (XOR bitwiseAndExpression)*
        ;

    bitwiseAndExpression
        : equalityExpression (AND equalityExpression)*
        ;

    equalityExpression
        : relationalExpression
          ((EQUAL | NOT_EQUAL) relationalExpression)*
        ;

    relationalExpression
        : shiftExpression
          ((LESS | GREATER | LESS_EQUAL | GREATER_EQUAL) shiftExpression
          | INSTANCEOF typeType)*
        ;

    shiftExpression
        : additiveExpression
          ((SHIFT_LEFT | SHIFT_RIGHT | UNSIGNED_SHIFT_RIGHT) additiveExpression)*
        ;

    additiveExpression
        : multiplicativeExpression
          ((PLUS | MINUS) multiplicativeExpression)*
        ;

    multiplicativeExpression
        : unaryExpression
          ((MULTIPLY | DIVIDE | MODULO) unaryExpression)*
        ;

    unaryExpression
        : (PLUS | MINUS | NOT | BIT_NOT | INCREMENT | DECREMENT) unaryExpression
        | castExpression
        | postfixExpression
        ;

    castExpression
        : LPAREN typeType RPAREN unaryExpression
        ;

    // ==================================================
    // Postfix Expressions and Method Calls
    // ==================================================

    postfixExpression
        : primary postfixPart* (INCREMENT | DECREMENT)?
        ;

    postfixPart
        : DOT IDENTIFIER arguments?
        | LBRACK expression RBRACK
        ;

    primary
        : literal
        | THIS
        | SUPER
        | IDENTIFIER arguments?
        | LPAREN expression RPAREN
        | NEW creator
        ;

    arguments
        : LPAREN argumentList? RPAREN
        ;

    argumentList
        : expression (COMMA expression)*
        ;

    // ==================================================
    // Object and Array Creation
    // ==================================================

    creator
        : typeType arguments
        | createdArrayType arrayCreatorRest
        ;
        createdArrayType
            : primitiveType
            | qualifiedName typeArguments?
            ;

        arrayCreatorRest
            : (LBRACK expression? RBRACK)+ arrayInitializer?
            ;

        // ==================================================
        // Literals
        // ==================================================

        literal
            : STRING_LITERAL
            | CHAR_LITERAL
            | INTEGER_LITERAL
            | DECIMAL_LITERAL
            | TRUE
            | FALSE
            | NULL
            ;