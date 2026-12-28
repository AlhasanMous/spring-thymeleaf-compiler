package ast.html;

import ast.HTMLNode;

public class HTMLCommentNode extends HTMLNode {

    private final String comment ;
    public HTMLCommentNode(String comment, int lineNumber) {
        super("HTMLComment", lineNumber);
        this.comment = comment;
    }

    public String getComment() {
        return comment;
    }

    @Override
    public String getNodeType() {
        return "HTMLComment";
    }
    @Override
    public String getDetails() {
        if (comment == null || comment.isBlank()) {
            return null;
        }
        String clean = comment.trim().replaceAll("\\s+", " ");
        return clean.length() > 60 ? clean.substring(0, 57) + "..." : clean;
    }
}
