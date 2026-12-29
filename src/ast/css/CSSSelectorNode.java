package ast.css;

import ast.ASTNode;
import ast.CSSNode;

public class CSSSelectorNode extends CSSNode {
    public CSSSelectorNode(int lineNumber) {
        super("CSSSelector", lineNumber);
    }

    @Override
    public String getNodeType() {
        return "CSSSelector";
    }
    @Override
    public String getDetails() {
        if (children.isEmpty()) return null;
        StringBuilder sb = new StringBuilder();
        for (ASTNode child : children) {
            String d = child.getDetails();
            if (d != null && !d.isBlank()) {
                if (sb.length() > 0) sb.append(' ');
                sb.append(d.trim());
            }
        }
        return sb.length() == 0 ? null : sb.toString();
    }
}
