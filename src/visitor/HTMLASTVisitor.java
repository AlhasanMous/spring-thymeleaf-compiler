package visitor;

import ast.ASTNode;
import ast.html.*;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import parser.HTMLThymeleafParser;
import parser.HTMLThymeleafParserBaseVisitor;

public class HTMLASTVisitor extends HTMLThymeleafParserBaseVisitor<ASTNode> {

    @Override
    public ASTNode visitDocument(HTMLThymeleafParser.DocumentContext ctx) {
        int line = startLine(ctx.getStart());
        HTMLDocumentNode docNode = new HTMLDocumentNode(line);

        if (ctx.children != null) {
            for (ParseTree child : ctx.children) {
                if (child instanceof HTMLThymeleafParser.DoctypeDeclContext) {
                    ASTNode doctype = visitDoctypeDecl((HTMLThymeleafParser.DoctypeDeclContext) child);
                    if (doctype != null) docNode.addChild(doctype);
                } else if (child instanceof HTMLThymeleafParser.CommentContext) {
                    docNode.addChild(visitComment((HTMLThymeleafParser.CommentContext) child));
                } else if (child instanceof HTMLThymeleafParser.ElementContext) {
                    docNode.addChild(visit(child));
                } else if (child instanceof HTMLThymeleafParser.TextNodeContext) {
                    ASTNode text = visitTextNode((HTMLThymeleafParser.TextNodeContext) child);
                    if (text != null) docNode.addChild(text);
                }
            }
        }
        return docNode;
    }

    @Override
    public ASTNode visitDoctypeDecl(HTMLThymeleafParser.DoctypeDeclContext ctx) {
        return new HTMLCommentNode(ctx.getText().trim(), startLine(ctx.getStart()));
    }

    @Override
    public ASTNode visitElement(HTMLThymeleafParser.ElementContext ctx) {
        if (ctx.selfClosingElement() != null) {
            return visit(ctx.selfClosingElement());
        }
        if (ctx.normalElement() != null) {
            return visit(ctx.normalElement());
        }
        return null;
    }

    @Override
    public ASTNode visitSelfClosingElement(HTMLThymeleafParser.SelfClosingElementContext ctx) {
        int line = startLine(ctx.name);
        String tagName = ctx.name.getText();
        HTMLElementNode elementNode = new HTMLElementNode(line, true, tagName);

        addAttributes(elementNode, ctx.attribute());
        return elementNode;
    }

    @Override
    public ASTNode visitNormalElement(HTMLThymeleafParser.NormalElementContext ctx) {
        int line = startLine(ctx.openingName);
        String tagName = ctx.openingName.getText();
        boolean isVoid = ctx.content() == null;
        HTMLElementNode elementNode = new HTMLElementNode(line, isVoid, tagName);

        addAttributes(elementNode, ctx.attribute());

        if (ctx.content() != null && ctx.content().children != null) {
            for (ParseTree child : ctx.content().children) {
                if (child instanceof HTMLThymeleafParser.ElementContext) {
                    ASTNode childEl = visit(child);
                    if (childEl != null) elementNode.addChild(childEl);
                } else if (child instanceof HTMLThymeleafParser.CommentContext) {
                    elementNode.addChild(visitComment((HTMLThymeleafParser.CommentContext) child));
                } else if (child instanceof HTMLThymeleafParser.TextNodeContext) {
                    ASTNode text = visitTextNode((HTMLThymeleafParser.TextNodeContext) child);
                    if (text != null) elementNode.addChild(text);
                }
            }
        }
        return elementNode;
    }

    private void addAttributes(HTMLElementNode elementNode,
                               java.util.List<HTMLThymeleafParser.AttributeContext> attrs) {
        if (attrs == null) return;
        for (HTMLThymeleafParser.AttributeContext attrCtx : attrs) {
            ASTNode attrNode = visitAttribute(attrCtx);
            if (attrNode != null) {
                elementNode.addChild(attrNode);
            }
        }
    }

    @Override
    public ASTNode visitAttribute(HTMLThymeleafParser.AttributeContext ctx) {
        String name = ctx.name.getText();
        int line = startLine(ctx.name);
        String rawValue = ctx.attributeValue() != null ? ctx.attributeValue().getText() : "";
        String value = unquote(rawValue);

        if ("th:each".equals(name)) {
            return createEachNode(value, line);
        }
        if (name.startsWith("th:")) {
            ThymeleafAttributeNode thAttr = new ThymeleafAttributeNode(line, name, value );
            if (containsThymeleafExpression(value)) {
                thAttr.addChild(new ThymeleafExpressionNode(line, value, detectExprType(value)));
            }
            return thAttr;
        }
        return new HTMLAttributeNode(line, name, value );
    }

    private ASTNode createEachNode(String expr, int line) {
        String varName = expr;
        String collection = "";
        int colonIdx = expr.indexOf(':');
        if (colonIdx != -1) {
            varName = expr.substring(0, colonIdx).trim();
            collection = expr.substring(colonIdx + 1).trim();
        }
        return new ThymeleafEachNode(line, varName, collection);
    }

    @Override
    public ASTNode visitComment(HTMLThymeleafParser.CommentContext ctx) {
        return new HTMLCommentNode(ctx.getText().trim(), startLine(ctx.getStart()));
    }

    @Override
    public ASTNode visitTextNode(HTMLThymeleafParser.TextNodeContext ctx) {
        String text = ctx.getText();
        if (text == null || text.isBlank()) {
            return null;
        }
        int line = startLine(ctx.getStart());
        String trimmed = text.trim();

        if (containsThymeleafExpression(trimmed)) {
            return new ThymeleafExpressionNode(line, trimmed,detectExprType(trimmed));
        }
        return new HTMLTextNode(trimmed, line);
    }

    private int startLine(Token token) {
        return token != null ? token.getLine() : -1;
    }

    private String unquote(String value) {
        if (value == null || value.length() < 2) return value;
        char first = value.charAt(0);
        char last = value.charAt(value.length() - 1);
        if ((first == '"' && last == '"') || (first == '\'' && last == '\'')) {
            return value.substring(1, value.length() - 1);
        }
        return value;
    }

    private boolean containsThymeleafExpression(String value) {
        return value != null && (
                value.contains("${") ||
                        value.contains("@{") ||
                        value.contains("*{") ||
                        value.contains("#{") ||
                        value.contains("~{")
        );
    }
    private String detectExprType(String expr) {
        if (expr == null) return "UNKNOWN";
        if (expr.contains("${")) return "VARIABLE";
        if (expr.contains("@{")) return "LINK";
        if (expr.contains("*{")) return "SELECTION";
        if (expr.contains("#{")) return "MESSAGE";
        if (expr.contains("~{")) return "FRAGMENT";
        return "TEXT";
    }
}
