package ast.html;

import ast.HTMLNode;

public class ThymeleafExpressionNode extends HTMLNode {
    private final String rawText;
    private final String expressionType;
    public ThymeleafExpressionNode(int lineNumber, String rawText, String expressionType) {
        super("ThymeleafExpressionNode", lineNumber);
        this.rawText = rawText;
        this.expressionType = expressionType;
    }

    public String getExpressionType() {
        return expressionType;
    }

    public String getRawText() {
        return rawText;
    }

    @Override
    public String getNodeType() {
        return "ThymeleafExpression";
    }
    @Override
    public String getDetails() {
        String text = rawText == null ? "" : rawText.trim().replaceAll("\\s+", " ");
        if (text.length() > 60) {
            text = text.substring(0, 57) + "...";
        }
        if (expressionType == null || expressionType.isBlank()) {
            return text.isEmpty() ? null : text;
        }
        return expressionType.trim() + ": " + text;
    }
}
