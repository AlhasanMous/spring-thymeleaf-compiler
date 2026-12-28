package ast.css;

import ast.CSSNode;

public class CSSStylesheetNode extends CSSNode {
    public CSSStylesheetNode(String nodeName, int lineNumber) {
        super(nodeName, lineNumber);
    }

    @Override
    public String getNodeType() {
        return "CSSStylesheet";
    }
    @Override
    public String getDetails() {
        return children.isEmpty() ? null : "rules=" + children.size();
    }
}
