package ast.css;

import ast.CSSNode;

public class CSSCombinatorNode extends CSSNode {
    private final String combinatorType;
    public CSSCombinatorNode(int lineNumber, String combinatorType) {
        super("CSSCombinator", lineNumber);
        this.combinatorType = combinatorType;
    }

    @Override
    public String getNodeType() {
        return "CSSCombinator";
    }

    public String getCombinatorType() {
        return combinatorType;
    }
    @Override
    public String getDetails() {
        return (combinatorType == null || combinatorType.isBlank())
            ? null
            : combinatorType.trim();
    }
}
