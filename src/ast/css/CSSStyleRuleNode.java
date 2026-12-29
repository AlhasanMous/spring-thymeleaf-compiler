package ast.css;

import ast.ASTNode;
import ast.CSSNode;

public class CSSStyleRuleNode extends CSSNode {
    public CSSStyleRuleNode(int lineNumber) {
        super("CSSStyleRule", lineNumber);
    }
    @Override
    public String getNodeType() {
        return "CSSStyleRule";
    }
    @Override
    public String getDetails() {
        int selectors = 0;
        int declarations = 0;
        for (ASTNode child : children) {
            if (child instanceof CSSSelectorNode) selectors++;
            else if (child instanceof CSSDeclarationNode) declarations++;
        }
        if (selectors == 0 && declarations == 0) return null;
        return "selectors=" + selectors + ", decls=" + declarations;
    }
}
