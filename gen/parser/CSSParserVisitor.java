// Generated from src/parser/CSSParser.g4 by ANTLR 4.13.2

package parser;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CSSParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CSSParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CSSParser#stylesheet}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStylesheet(CSSParser.StylesheetContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#inlineDeclarations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInlineDeclarations(CSSParser.InlineDeclarationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#ws}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWs(CSSParser.WsContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#styleRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleRule(CSSParser.StyleRuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#selectorList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorList(CSSParser.SelectorListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelector(CSSParser.SelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#combinator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCombinator(CSSParser.CombinatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#simpleSelectorSeq}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelectorSeq(CSSParser.SimpleSelectorSeqContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#typeSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeSelector(CSSParser.TypeSelectorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code idSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdSelector(CSSParser.IdSelectorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassSelector(CSSParser.ClassSelectorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code attributeSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeSelector(CSSParser.AttributeSelectorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionalPseudoSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionalPseudoSelector(CSSParser.FunctionalPseudoSelectorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code pseudoSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPseudoSelector(CSSParser.PseudoSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#pseudoArg}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPseudoArg(CSSParser.PseudoArgContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#selectorArg}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorArg(CSSParser.SelectorArgContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#declarationList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarationList(CSSParser.DeclarationListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(CSSParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProperty(CSSParser.PropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(CSSParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#valuePart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValuePart(CSSParser.ValuePartContext ctx);
	/**
	 * Visit a parse tree produced by the {@code importRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportRule(CSSParser.ImportRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code charsetRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCharsetRule(CSSParser.CharsetRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code fontFaceRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFontFaceRule(CSSParser.FontFaceRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code mediaRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMediaRule(CSSParser.MediaRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code keyframesRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyframesRule(CSSParser.KeyframesRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code supportsRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSupportsRule(CSSParser.SupportsRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code containerRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContainerRule(CSSParser.ContainerRuleContext ctx);
	/**
	 * Visit a parse tree produced by the {@code layerDeclaration}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLayerDeclaration(CSSParser.LayerDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code layerBlock}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLayerBlock(CSSParser.LayerBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#layerNameList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLayerNameList(CSSParser.LayerNameListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#featureCondition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFeatureCondition(CSSParser.FeatureConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#featureTerm}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFeatureTerm(CSSParser.FeatureTermContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#mediaQueryList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMediaQueryList(CSSParser.MediaQueryListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#mediaQuery}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMediaQuery(CSSParser.MediaQueryContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#mediaQueryPart}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMediaQueryPart(CSSParser.MediaQueryPartContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#mediaFeature}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMediaFeature(CSSParser.MediaFeatureContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#keyframeBlock}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyframeBlock(CSSParser.KeyframeBlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link CSSParser#keyframeSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyframeSelector(CSSParser.KeyframeSelectorContext ctx);
}