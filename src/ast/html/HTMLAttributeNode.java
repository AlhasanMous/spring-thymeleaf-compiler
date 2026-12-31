package ast.html;

import ast.HTMLNode;

public class HTMLAttributeNode extends HTMLNode {
    private final String name;
    private final String rawValue;

    public HTMLAttributeNode(int lineNumber, String name, String rawValue) {
        super("HTMLAttributeNode", lineNumber);
        this.name = name;
        this.rawValue = rawValue;
    }

    public String getName() {
        return name;
    }

    public String getRawValue() {
        return rawValue;
    }

    @Override
    public String getNodeType() {
        return "HTMLAttribute";
    }

    @Override
    public String getDetails() {
        if (name == null || name.isBlank()) {
            return null;
        }
        if (rawValue == null || rawValue.isBlank()) {
            return name.trim();
        }
        return name.trim() + "=\"" + rawValue.trim() + "\"";
    }
}