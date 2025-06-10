// Generated from CheckGrammar.g4 by ANTLR 4.13.1
package com.example.ecommerce.check.antlr4.gen;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CheckGrammarParser}.
 */
public interface CheckGrammarListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CheckGrammarParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(CheckGrammarParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link CheckGrammarParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(CheckGrammarParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by the {@code checkExpect}
	 * labeled alternative in {@link CheckGrammarParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterCheckExpect(CheckGrammarParser.CheckExpectContext ctx);
	/**
	 * Exit a parse tree produced by the {@code checkExpect}
	 * labeled alternative in {@link CheckGrammarParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitCheckExpect(CheckGrammarParser.CheckExpectContext ctx);
	/**
	 * Enter a parse tree produced by the {@code checkMemberOf}
	 * labeled alternative in {@link CheckGrammarParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterCheckMemberOf(CheckGrammarParser.CheckMemberOfContext ctx);
	/**
	 * Exit a parse tree produced by the {@code checkMemberOf}
	 * labeled alternative in {@link CheckGrammarParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitCheckMemberOf(CheckGrammarParser.CheckMemberOfContext ctx);
	/**
	 * Enter a parse tree produced by the {@code checkRange}
	 * labeled alternative in {@link CheckGrammarParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterCheckRange(CheckGrammarParser.CheckRangeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code checkRange}
	 * labeled alternative in {@link CheckGrammarParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitCheckRange(CheckGrammarParser.CheckRangeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code checkEffect}
	 * labeled alternative in {@link CheckGrammarParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterCheckEffect(CheckGrammarParser.CheckEffectContext ctx);
	/**
	 * Exit a parse tree produced by the {@code checkEffect}
	 * labeled alternative in {@link CheckGrammarParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitCheckEffect(CheckGrammarParser.CheckEffectContext ctx);
	/**
	 * Enter a parse tree produced by the {@code stringExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterStringExpr(CheckGrammarParser.StringExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stringExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitStringExpr(CheckGrammarParser.StringExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code floatExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterFloatExpr(CheckGrammarParser.FloatExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code floatExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitFloatExpr(CheckGrammarParser.FloatExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code intExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterIntExpr(CheckGrammarParser.IntExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code intExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitIntExpr(CheckGrammarParser.IntExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code addSub}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAddSub(CheckGrammarParser.AddSubContext ctx);
	/**
	 * Exit a parse tree produced by the {@code addSub}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAddSub(CheckGrammarParser.AddSubContext ctx);
	/**
	 * Enter a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterParenExpr(CheckGrammarParser.ParenExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code parenExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitParenExpr(CheckGrammarParser.ParenExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code mulDiv}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterMulDiv(CheckGrammarParser.MulDivContext ctx);
	/**
	 * Exit a parse tree produced by the {@code mulDiv}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitMulDiv(CheckGrammarParser.MulDivContext ctx);
	/**
	 * Enter a parse tree produced by the {@code idExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterIdExpr(CheckGrammarParser.IdExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code idExpr}
	 * labeled alternative in {@link CheckGrammarParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitIdExpr(CheckGrammarParser.IdExprContext ctx);
}