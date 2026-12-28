package ast.css;

import ast.CSSNode;

public class CSSSelectorPartNode extends CSSNode {
    private final String selectorType;
    private final String value;
    public CSSSelectorPartNode(int lineNumber, String selectorType, String value) {
        super("CSSSelectorPart", lineNumber);
        this.selectorType = selectorType;
        this.value = value;
    }

    @Override
    public String getNodeType() {
        return "CSSSelectorPart";
    }

    public String getSelectorType() {
        return selectorType;
    }

    public String getValue() {
        return value;
    }
    @Override
    public String getDetails() {
        if (value == null || value.isBlank()) return null;
        return (selectorType != null && !selectorType.isBlank())
            ? selectorType.trim() + ": " + value.trim()
            : value.trim();
    }
}
