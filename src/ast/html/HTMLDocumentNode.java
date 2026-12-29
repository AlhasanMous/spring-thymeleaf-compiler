package ast.html;

import ast.HTMLNode;

public class HTMLDocumentNode extends HTMLNode {
    public HTMLDocumentNode(int lineNumber) {
        super("HTMLDocument", lineNumber);
    }

    @Override
    public String getNodeType() {
        return "HTMLDocument";
    }
    @Override
    public String getDetails() {
        return children.isEmpty() ? null : "children=" + children.size();
    }
}
