// Generated from src/parser/CSSParser.g4 by ANTLR 4.13.2

package parser;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CSSParser}.
 */
public interface CSSParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CSSParser#stylesheet}.
	 * @param ctx the parse tree
	 */
	void enterStylesheet(CSSParser.StylesheetContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#stylesheet}.
	 * @param ctx the parse tree
	 */
	void exitStylesheet(CSSParser.StylesheetContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#inlineDeclarations}.
	 * @param ctx the parse tree
	 */
	void enterInlineDeclarations(CSSParser.InlineDeclarationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#inlineDeclarations}.
	 * @param ctx the parse tree
	 */
	void exitInlineDeclarations(CSSParser.InlineDeclarationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#ws}.
	 * @param ctx the parse tree
	 */
	void enterWs(CSSParser.WsContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#ws}.
	 * @param ctx the parse tree
	 */
	void exitWs(CSSParser.WsContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#styleRule}.
	 * @param ctx the parse tree
	 */
	void enterStyleRule(CSSParser.StyleRuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#styleRule}.
	 * @param ctx the parse tree
	 */
	void exitStyleRule(CSSParser.StyleRuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#selectorList}.
	 * @param ctx the parse tree
	 */
	void enterSelectorList(CSSParser.SelectorListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#selectorList}.
	 * @param ctx the parse tree
	 */
	void exitSelectorList(CSSParser.SelectorListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(CSSParser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(CSSParser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#combinator}.
	 * @param ctx the parse tree
	 */
	void enterCombinator(CSSParser.CombinatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#combinator}.
	 * @param ctx the parse tree
	 */
	void exitCombinator(CSSParser.CombinatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#simpleSelectorSeq}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelectorSeq(CSSParser.SimpleSelectorSeqContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#simpleSelectorSeq}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelectorSeq(CSSParser.SimpleSelectorSeqContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#typeSelector}.
	 * @param ctx the parse tree
	 */
	void enterTypeSelector(CSSParser.TypeSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#typeSelector}.
	 * @param ctx the parse tree
	 */
	void exitTypeSelector(CSSParser.TypeSelectorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code idSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void enterIdSelector(CSSParser.IdSelectorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code idSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void exitIdSelector(CSSParser.IdSelectorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void enterClassSelector(CSSParser.ClassSelectorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void exitClassSelector(CSSParser.ClassSelectorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code attributeSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void enterAttributeSelector(CSSParser.AttributeSelectorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code attributeSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void exitAttributeSelector(CSSParser.AttributeSelectorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionalPseudoSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void enterFunctionalPseudoSelector(CSSParser.FunctionalPseudoSelectorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionalPseudoSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void exitFunctionalPseudoSelector(CSSParser.FunctionalPseudoSelectorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code pseudoSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void enterPseudoSelector(CSSParser.PseudoSelectorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code pseudoSelector}
	 * labeled alternative in {@link CSSParser#selectorPart}.
	 * @param ctx the parse tree
	 */
	void exitPseudoSelector(CSSParser.PseudoSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#pseudoArg}.
	 * @param ctx the parse tree
	 */
	void enterPseudoArg(CSSParser.PseudoArgContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#pseudoArg}.
	 * @param ctx the parse tree
	 */
	void exitPseudoArg(CSSParser.PseudoArgContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#selectorArg}.
	 * @param ctx the parse tree
	 */
	void enterSelectorArg(CSSParser.SelectorArgContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#selectorArg}.
	 * @param ctx the parse tree
	 */
	void exitSelectorArg(CSSParser.SelectorArgContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#declarationList}.
	 * @param ctx the parse tree
	 */
	void enterDeclarationList(CSSParser.DeclarationListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#declarationList}.
	 * @param ctx the parse tree
	 */
	void exitDeclarationList(CSSParser.DeclarationListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(CSSParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(CSSParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#property}.
	 * @param ctx the parse tree
	 */
	void enterProperty(CSSParser.PropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#property}.
	 * @param ctx the parse tree
	 */
	void exitProperty(CSSParser.PropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(CSSParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(CSSParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#valuePart}.
	 * @param ctx the parse tree
	 */
	void enterValuePart(CSSParser.ValuePartContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#valuePart}.
	 * @param ctx the parse tree
	 */
	void exitValuePart(CSSParser.ValuePartContext ctx);
	/**
	 * Enter a parse tree produced by the {@code importRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterImportRule(CSSParser.ImportRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code importRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitImportRule(CSSParser.ImportRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code charsetRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterCharsetRule(CSSParser.CharsetRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code charsetRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitCharsetRule(CSSParser.CharsetRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code fontFaceRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterFontFaceRule(CSSParser.FontFaceRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code fontFaceRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitFontFaceRule(CSSParser.FontFaceRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mediaRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterMediaRule(CSSParser.MediaRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mediaRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitMediaRule(CSSParser.MediaRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code keyframesRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterKeyframesRule(CSSParser.KeyframesRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code keyframesRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitKeyframesRule(CSSParser.KeyframesRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code supportsRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterSupportsRule(CSSParser.SupportsRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code supportsRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitSupportsRule(CSSParser.SupportsRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code containerRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterContainerRule(CSSParser.ContainerRuleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code containerRule}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitContainerRule(CSSParser.ContainerRuleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code layerDeclaration}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterLayerDeclaration(CSSParser.LayerDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by the {@code layerDeclaration}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitLayerDeclaration(CSSParser.LayerDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code layerBlock}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void enterLayerBlock(CSSParser.LayerBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code layerBlock}
	 * labeled alternative in {@link CSSParser#atRule}.
	 * @param ctx the parse tree
	 */
	void exitLayerBlock(CSSParser.LayerBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#layerNameList}.
	 * @param ctx the parse tree
	 */
	void enterLayerNameList(CSSParser.LayerNameListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#layerNameList}.
	 * @param ctx the parse tree
	 */
	void exitLayerNameList(CSSParser.LayerNameListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#featureCondition}.
	 * @param ctx the parse tree
	 */
	void enterFeatureCondition(CSSParser.FeatureConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#featureCondition}.
	 * @param ctx the parse tree
	 */
	void exitFeatureCondition(CSSParser.FeatureConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#featureTerm}.
	 * @param ctx the parse tree
	 */
	void enterFeatureTerm(CSSParser.FeatureTermContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#featureTerm}.
	 * @param ctx the parse tree
	 */
	void exitFeatureTerm(CSSParser.FeatureTermContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#mediaQueryList}.
	 * @param ctx the parse tree
	 */
	void enterMediaQueryList(CSSParser.MediaQueryListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#mediaQueryList}.
	 * @param ctx the parse tree
	 */
	void exitMediaQueryList(CSSParser.MediaQueryListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#mediaQuery}.
	 * @param ctx the parse tree
	 */
	void enterMediaQuery(CSSParser.MediaQueryContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#mediaQuery}.
	 * @param ctx the parse tree
	 */
	void exitMediaQuery(CSSParser.MediaQueryContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#mediaQueryPart}.
	 * @param ctx the parse tree
	 */
	void enterMediaQueryPart(CSSParser.MediaQueryPartContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#mediaQueryPart}.
	 * @param ctx the parse tree
	 */
	void exitMediaQueryPart(CSSParser.MediaQueryPartContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#mediaFeature}.
	 * @param ctx the parse tree
	 */
	void enterMediaFeature(CSSParser.MediaFeatureContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#mediaFeature}.
	 * @param ctx the parse tree
	 */
	void exitMediaFeature(CSSParser.MediaFeatureContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#keyframeBlock}.
	 * @param ctx the parse tree
	 */
	void enterKeyframeBlock(CSSParser.KeyframeBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#keyframeBlock}.
	 * @param ctx the parse tree
	 */
	void exitKeyframeBlock(CSSParser.KeyframeBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#keyframeSelector}.
	 * @param ctx the parse tree
	 */
	void enterKeyframeSelector(CSSParser.KeyframeSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#keyframeSelector}.
	 * @param ctx the parse tree
	 */
	void exitKeyframeSelector(CSSParser.KeyframeSelectorContext ctx);
}