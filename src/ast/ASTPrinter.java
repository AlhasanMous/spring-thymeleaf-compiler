package ast;

import java.util.List;

public class ASTPrinter {

    public void print(ASTNode root) {
        if (root == null) {
            System.out.println("<AST tree is Empty>");
            return;
        }
        System.out.println(formatNode(root));
        List<ASTNode> children = root.getChildren();
        if (children != null) {
            for (int i = 0; i < children.size(); i++) {
                printNode(children.get(i), "", i == children.size() - 1);
            }
        }
    }

    private void printNode(ASTNode node, String prefix, boolean isLast) {
        String connector = isLast ? "└── " : "├── ";
        System.out.println(prefix + connector + formatNode(node));

        List<ASTNode> children = node.getChildren();
        if (children == null || children.isEmpty()) {
            return;
        }

        String childPrefix = prefix + (isLast ? "    " : "│   ");
        for (int i = 0; i < children.size(); i++) {
            printNode(children.get(i), childPrefix, i == children.size() - 1);
        }
    }

    private String formatNode(ASTNode node) {
        String type = node.getNodeType();
        int line = node.getLineNumber();
        String details = getImportantValue(node);

        if (details != null && !details.isEmpty()) {
            return type + " (" + details + ") [line " + line + "]";
        }
        return type + " [line " + line + "]";
    }

    private String getImportantValue(ASTNode node) {
        String details = node.getDetails();
        if (details != null && !details.isBlank()) {
            return details.trim();
        }
        String name = node.getNodeName();
        String type = node.getNodeType();

        if (name == null || name.isBlank()) {
            return null;
        }
        if (name.equals(type) || name.equals(node.getClass().getSimpleName())) {
            return null;
        }
        return name.trim();
    }
}
