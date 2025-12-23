// Generated from D:/Nozo/Projects/Java/cssFirsrtTry/src/antlr/cssParser.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link cssParser}.
 */
public interface cssParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link cssParser#file}.
	 * @param ctx the parse tree
	 */
	void enterFile(cssParser.FileContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#file}.
	 * @param ctx the parse tree
	 */
	void exitFile(cssParser.FileContext ctx);
	/**
	 * Enter a parse tree produced by {@link cssParser#rule}.
	 * @param ctx the parse tree
	 */
	void enterRule(cssParser.RuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#rule}.
	 * @param ctx the parse tree
	 */
	void exitRule(cssParser.RuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link cssParser#selectorList}.
	 * @param ctx the parse tree
	 */
	void enterSelectorList(cssParser.SelectorListContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#selectorList}.
	 * @param ctx the parse tree
	 */
	void exitSelectorList(cssParser.SelectorListContext ctx);
	/**
	 * Enter a parse tree produced by {@link cssParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(cssParser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(cssParser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link cssParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelector(cssParser.SimpleSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelector(cssParser.SimpleSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link cssParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(cssParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(cssParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link cssParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(cssParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(cssParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link cssParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(cssParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(cssParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link cssParser#function}.
	 * @param ctx the parse tree
	 */
	void enterFunction(cssParser.FunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link cssParser#function}.
	 * @param ctx the parse tree
	 */
	void exitFunction(cssParser.FunctionContext ctx);
}