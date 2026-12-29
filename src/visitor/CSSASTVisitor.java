package visitor;

import ast.ASTNode;
import ast.css.*;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import parser.CSSParser;
import parser.CSSParserBaseVisitor;

public class CSSASTVisitor extends CSSParserBaseVisitor<ASTNode> {
    // 1. المحدّد الكامل (مثل: div.card > #title:hover أو .card p)
    @Override
    public ASTNode visitSelector(CSSParser.SelectorContext ctx) {
        int line = ctx.getStart().getLine();
        CSSSelectorNode selectorNode = new CSSSelectorNode(line);

        boolean hasFirstSeq = false;
        boolean sawCombinator = false;

        for (ParseTree child : ctx.children) {
            if (child instanceof CSSParser.SimpleSelectorSeqContext) {
                // إذا اجت مسافة بين محددين بدون combinator صريح (> أو + أو ~)
                if (hasFirstSeq && !sawCombinator) {
                    int wsLine = ((CSSParser.SimpleSelectorSeqContext) child).getStart().getLine();
                    selectorNode.addChild(new CSSCombinatorNode(wsLine, "DESCENDANT"));
                }
                // نسحب كل أجزاء الـ simpleSelectorSeq ونضيفها مباشرة
                addSimpleSelectorParts((CSSParser.SimpleSelectorSeqContext) child, selectorNode);
                hasFirstSeq = true;
                sawCombinator = false;
            } else if (child instanceof CSSParser.CombinatorContext) {
                selectorNode.addChild(visit(child));
                sawCombinator = true;
            }
        }
        return selectorNode;
    }

    // دالة مساعدة تفرّغ typeSelector و selectorPart جوا CSSSelectorNode
    private void addSimpleSelectorParts(CSSParser.SimpleSelectorSeqContext seqCtx, CSSSelectorNode selectorNode) {
        if (seqCtx.typeSelector() != null) {
            selectorNode.addChild(visit(seqCtx.typeSelector()));
        }
        for (CSSParser.SelectorPartContext partCtx : seqCtx.selectorPart()) {
            selectorNode.addChild(visit(partCtx));
        }
    }

    // 2. اسم العنصر أو النجمة (div أو *)
    @Override
    public ASTNode visitTypeSelector(CSSParser.TypeSelectorContext ctx) {
        int line = ctx.getStart().getLine();
        String text = ctx.getText();
        String type = "*".equals(text) ? "UNIVERSAL" : "TYPE";
        return new CSSSelectorPartNode(line, type, type);
    }

    // 3. الروابط الصريحة (> و + و ~)
    @Override
    public ASTNode visitCombinator(CSSParser.CombinatorContext ctx) {
        int line = ctx.getStart().getLine();
        String symbol = ctx.getText();
        String type;
        switch (symbol) {
            case ">":
                type = "CHILD";
                break;
            case "+":
                type = "ADJACENT_SIBLING";
                break;
            case "~":
                type = "GENERAL_SIBLING";
                break;
            default:
                type = symbol;
        }
        return new CSSCombinatorNode(line, type);
    }

    // 4. الـ Labels الخمسة تبعات selectorPart
    @Override
    public ASTNode visitIdSelector(CSSParser.IdSelectorContext ctx) {
        return new CSSSelectorPartNode(ctx.getStart().getLine(), "ID", "#" + ctx.IDENT().getText());
    }

    @Override
    public ASTNode visitClassSelector(CSSParser.ClassSelectorContext ctx) {
        return new CSSSelectorPartNode(ctx.getStart().getLine(), "CLASS", "." + ctx.IDENT().getText());
    }

    @Override
    public ASTNode visitAttributeSelector(CSSParser.AttributeSelectorContext ctx) {
        return new CSSSelectorPartNode(ctx.getStart().getLine(), "ATTRIBUTE", ctx.getText());
    }

    @Override
    public ASTNode visitFunctionalPseudoSelector(CSSParser.FunctionalPseudoSelectorContext ctx) {
        return new CSSSelectorPartNode(ctx.getStart().getLine(), "FUNCTIONAL_PSEUDO", ctx.getText());
    }

    @Override
    public ASTNode visitPseudoSelector(CSSParser.PseudoSelectorContext ctx) {
        return new CSSSelectorPartNode(ctx.getStart().getLine(), "PSEUDO", ctx.getText());
    }

    @Override
    public ASTNode visitStylesheet(CSSParser.StylesheetContext ctx) {
        int line = ctx.getStart().getLine();
        CSSStylesheetNode styleNode = new CSSStylesheetNode("CSSStylesheetNode", line);

        for (CSSParser.StyleRuleContext rule : ctx.styleRule()) {
            styleNode.addChild(visit(rule));
        }
        for (CSSParser.AtRuleContext rule : ctx.atRule()) {
            styleNode.addChild(visit(rule));
        }

        return styleNode;
    }

    @Override
    public ASTNode visitStyleRule(CSSParser.StyleRuleContext ctx) {
        int line = ctx.getStart().getLine();
        CSSStyleRuleNode styleRule = new CSSStyleRuleNode(line);

        if (ctx.selectorList() != null) {
            for (CSSParser.SelectorContext rule : ctx.selectorList().selector()) {
                styleRule.addChild(visit(rule));
            }
        }
        if (ctx.declarationList() != null) {
            for (CSSParser.DeclarationContext rule : ctx.declarationList().declaration()) {
                styleRule.addChild(visit(rule));
            }
        }
        return styleRule;
    }
    @Override
    public ASTNode visitDeclaration(CSSParser.DeclarationContext ctx) {
        int line = ctx.getStart().getLine();
        String property = ctx.property() != null ? ctx.property().getText() : "";
        String value = ctx.value() != null ? ctx.value().getText().trim() : "";
        boolean important = ctx.IMPORTANT() != null;

        return new CSSDeclarationNode(property, value, important, line, property);
    }
    private ASTNode createAtRuleNode(ParserRuleContext ctx, String ruleName) {
        int line = ctx.getStart().getLine();
        String ruleData = ctx.getText();
        return new CSSAtRuleNode(ruleName, ruleData, line);
    }

    @Override
    public ASTNode visitImportRule(CSSParser.ImportRuleContext ctx) {
        return createAtRuleNode(ctx, "@import");
    }

    @Override
    public ASTNode visitCharsetRule(CSSParser.CharsetRuleContext ctx) {
        return createAtRuleNode(ctx, "@charset");
    }

    @Override
    public ASTNode visitFontFaceRule(CSSParser.FontFaceRuleContext ctx) {
        return createAtRuleNode(ctx, "@font-face");
    }

    @Override
    public ASTNode visitMediaRule(CSSParser.MediaRuleContext ctx) {
        return createAtRuleNode(ctx, "@media");
    }

    @Override
    public ASTNode visitKeyframesRule(CSSParser.KeyframesRuleContext ctx) {
        return createAtRuleNode(ctx, "@keyframes");
    }

    @Override
    public ASTNode visitSupportsRule(CSSParser.SupportsRuleContext ctx) {
        return createAtRuleNode(ctx, "@supports");
    }

    @Override
    public ASTNode visitContainerRule(CSSParser.ContainerRuleContext ctx) {
        return createAtRuleNode(ctx, "@container");
    }

    @Override
    public ASTNode visitLayerDeclaration(CSSParser.LayerDeclarationContext ctx) {
        return createAtRuleNode(ctx, "@layer");
    }

    @Override
    public ASTNode visitLayerBlock(CSSParser.LayerBlockContext ctx) {
        return createAtRuleNode(ctx, "@layer");
    }
}
