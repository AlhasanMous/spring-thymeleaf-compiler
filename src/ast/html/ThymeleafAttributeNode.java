package ast.html;

import ast.HTMLNode;

public class ThymeleafAttributeNode extends HTMLNode {
    private final String name;
    private final String rawValue;

    public ThymeleafAttributeNode(int lineNumber, String name, String rawValue) {
        super("ThymeleafAttributeNode", lineNumber);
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
        return "ThymeleafAttribute";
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