package ast.css;

import ast.CSSNode;

public class CSSAtRuleNode extends CSSNode {
    private final String atRuleName;
    private final String ruleData;

    public CSSAtRuleNode(String atRuleName, String ruleData, int lineNumber) {
        super("CSSAtRule", lineNumber);
        this.atRuleName = atRuleName;
        this.ruleData = ruleData;
    }

    public String getAtRuleName() {
        return atRuleName;
    }

    public String getRuleData() {
        return ruleData;
    }

    @Override
    public String getNodeType() {
        return "CSSAtRule";
    }
    @Override
    public String getDetails() {
        String name = atRuleName == null ? "" : atRuleName.trim();
        String data = ruleData == null ? "" : ruleData.trim().replaceAll("\\s+", " ");
        if (data.length() > 60) {
            data = data.substring(0, 57) + "...";
        }
        if (name.isEmpty()) return data.isEmpty() ? null : data;
        return data.isEmpty() ? name : name + " -> " + data;
    }
}
