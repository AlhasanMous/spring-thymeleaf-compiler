package ast.html;

import ast.HTMLNode;

public class HTMLElementNode extends HTMLNode {
    private final boolean closing;
    private final String tagName;

    public HTMLElementNode(int lineNumber, boolean closing, String tagName) {
        super("HTMLElementNode", lineNumber);
        this.closing = closing;
        this.tagName = tagName;
    }

    public boolean isClosing() {
        return closing;
    }

    public String getTagName() {
        return tagName;
    }

    @Override
    public String getNodeType() {
        return "HTMLElement";
    }

    @Override
    public String getDetails() {
        if (tagName == null || tagName.isBlank()) {
            return null;
        }
        return closing ? tagName.trim() + " /" : tagName.trim();
    }
}