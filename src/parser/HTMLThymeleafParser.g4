
parser grammar HTMLThymeleafParser;

options {
    tokenVocab = HTMLThymeleafLexer;
}

@header {
package parser;
}

@members {
    private static final java.util.Set<String> VOID_ELEMENTS =
        new java.util.HashSet<>(java.util.Arrays.asList(
            "area", "base", "br", "col", "embed", "hr",
            "img", "input", "link", "meta", "param",
            "source", "track", "wbr"
        ));

    private boolean isVoidTag(String name) {
        return VOID_ELEMENTS.contains(name.toLowerCase());
    }

    private void checkMatchingTag(
        org.antlr.v4.runtime.Token opening,
        org.antlr.v4.runtime.Token closing
    ) {
        if (!opening.getText().equalsIgnoreCase(closing.getText())) {
            notifyErrorListeners(
                closing,
                "Mismatched closing tag: expected </"
                + opening.getText()
                + "> but found </"
                + closing.getText()
                + ">",
                null
            );
        }
    }

    private void validateEachValue(
        org.antlr.v4.runtime.Token value
    ) {
        if (value == null) return;

        String raw = value.getText();

        if (raw.length() >= 2 &&
            ((raw.startsWith("\"") && raw.endsWith("\"")) ||
             (raw.startsWith("'") && raw.endsWith("'")))) {
            raw = raw.substring(1, raw.length() - 1);
        }

        if (!raw.matches(
            "(?s)[A-Za-z_$][A-Za-z0-9_$]*\\s*:\\s*.+"
        )) {
            notifyErrorListeners(
                value,
                "Invalid th:each value; expected variable : expression",
                null
            );
        }
    }
}

document
    : (doctypeDecl | comment | element | textNode)* EOF
    ;

doctypeDecl
    : DOCTYPE
    ;

comment
    : COMMENT
    ;

textNode
    : TEXT
    ;

element
    : selfClosingElement
    | normalElement
    ;

selfClosingElement
    : TAG_OPEN name=NAME attribute* TAG_SLASH_CLOSE
    ;

normalElement
    : openingTag
      (
          {isVoidTag($openingTag.name.text)}?
        | content closingTag
          {
              checkMatchingTag(
                  $openingTag.name,
                  $closingTag.name
              );
          }
      )
    ;

openingTag
    : TAG_OPEN name=NAME attribute* TAG_END
    ;

closingTag
    : TAG_CLOSE_OPEN name=NAME TAG_END
    ;

content
    : (element | comment | textNode)*
    ;

attribute
    : name=NAME
      (
          EQUALS value=attributeValue
          {
              if ($name.text.equals("th:each")) {
                  validateEachValue($value.start);
              }
          }
      )?
    ;

attributeValue
    : DQ_VALUE
    | SQ_VALUE
    | UNQUOTED_VALUE
    | NAME
    ;
