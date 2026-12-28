package ast.html;

import ast.HTMLNode;

public class HTMLTextNode extends HTMLNode {

    private final String text ;
    public HTMLTextNode(String text, int lineNumber) {
        super("HTMLText", lineNumber);
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public String getNodeType() {
        return "HTMLText";
    }
    @Override
    public String getDetails() {
        if (text == null || text.isBlank()) {
            return null;
        }
        String clean = text.trim().replaceAll("\\s+", " ");
        return clean.length() > 60 ? clean.substring(0, 57) + "..." : clean;
    }
}
