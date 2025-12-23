// Generated from D:/Nozo/Projects/Java/cssFirsrtTry/src/antlr/cssParser.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link cssParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface cssParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link cssParser#file}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFile(cssParser.FileContext ctx);
	/**
	 * Visit a parse tree produced by {@link cssParser#rule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRule(cssParser.RuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link cssParser#selectorList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorList(cssParser.SelectorListContext ctx);
	/**
	 * Visit a parse tree produced by {@link cssParser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelector(cssParser.SelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link cssParser#simpleSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleSelector(cssParser.SimpleSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link cssParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(cssParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link cssParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(cssParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link cssParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(cssParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link cssParser#function}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunction(cssParser.FunctionContext ctx);
}