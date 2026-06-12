// Generated from Hello.g4 by ANTLR 4.4

package grammer;

import org.antlr.v4.runtime.misc.NotNull;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link HelloParser}.
 */
public interface HelloListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link HelloParser#whileLoop}.
	 * @param ctx the parse tree
	 */
	void enterWhileLoop(@NotNull HelloParser.WhileLoopContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#whileLoop}.
	 * @param ctx the parse tree
	 */
	void exitWhileLoop(@NotNull HelloParser.WhileLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#string}.
	 * @param ctx the parse tree
	 */
	void enterString(@NotNull HelloParser.StringContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#string}.
	 * @param ctx the parse tree
	 */
	void exitString(@NotNull HelloParser.StringContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#def}.
	 * @param ctx the parse tree
	 */
	void enterDef(@NotNull HelloParser.DefContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#def}.
	 * @param ctx the parse tree
	 */
	void exitDef(@NotNull HelloParser.DefContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#arrayDec}.
	 * @param ctx the parse tree
	 */
	void enterArrayDec(@NotNull HelloParser.ArrayDecContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#arrayDec}.
	 * @param ctx the parse tree
	 */
	void exitArrayDec(@NotNull HelloParser.ArrayDecContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#arrayAssign}.
	 * @param ctx the parse tree
	 */
	void enterArrayAssign(@NotNull HelloParser.ArrayAssignContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#arrayAssign}.
	 * @param ctx the parse tree
	 */
	void exitArrayAssign(@NotNull HelloParser.ArrayAssignContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#globals}.
	 * @param ctx the parse tree
	 */
	void enterGlobals(@NotNull HelloParser.GlobalsContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#globals}.
	 * @param ctx the parse tree
	 */
	void exitGlobals(@NotNull HelloParser.GlobalsContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#routeCaseroute}.
	 * @param ctx the parse tree
	 */
	void enterRouteCaseroute(@NotNull HelloParser.RouteCaserouteContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#routeCaseroute}.
	 * @param ctx the parse tree
	 */
	void exitRouteCaseroute(@NotNull HelloParser.RouteCaserouteContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#output}.
	 * @param ctx the parse tree
	 */
	void enterOutput(@NotNull HelloParser.OutputContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#output}.
	 * @param ctx the parse tree
	 */
	void exitOutput(@NotNull HelloParser.OutputContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#funcDeclare}.
	 * @param ctx the parse tree
	 */
	void enterFuncDeclare(@NotNull HelloParser.FuncDeclareContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#funcDeclare}.
	 * @param ctx the parse tree
	 */
	void exitFuncDeclare(@NotNull HelloParser.FuncDeclareContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#elseState}.
	 * @param ctx the parse tree
	 */
	void enterElseState(@NotNull HelloParser.ElseStateContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#elseState}.
	 * @param ctx the parse tree
	 */
	void exitElseState(@NotNull HelloParser.ElseStateContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#elseif}.
	 * @param ctx the parse tree
	 */
	void enterElseif(@NotNull HelloParser.ElseifContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#elseif}.
	 * @param ctx the parse tree
	 */
	void exitElseif(@NotNull HelloParser.ElseifContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(@NotNull HelloParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(@NotNull HelloParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(@NotNull HelloParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(@NotNull HelloParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#forLoop}.
	 * @param ctx the parse tree
	 */
	void enterForLoop(@NotNull HelloParser.ForLoopContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#forLoop}.
	 * @param ctx the parse tree
	 */
	void exitForLoop(@NotNull HelloParser.ForLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#comparison}.
	 * @param ctx the parse tree
	 */
	void enterComparison(@NotNull HelloParser.ComparisonContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#comparison}.
	 * @param ctx the parse tree
	 */
	void exitComparison(@NotNull HelloParser.ComparisonContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#rCase}.
	 * @param ctx the parse tree
	 */
	void enterRCase(@NotNull HelloParser.RCaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#rCase}.
	 * @param ctx the parse tree
	 */
	void exitRCase(@NotNull HelloParser.RCaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(@NotNull HelloParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(@NotNull HelloParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#rtn}.
	 * @param ctx the parse tree
	 */
	void enterRtn(@NotNull HelloParser.RtnContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#rtn}.
	 * @param ctx the parse tree
	 */
	void exitRtn(@NotNull HelloParser.RtnContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(@NotNull HelloParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(@NotNull HelloParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#ifState}.
	 * @param ctx the parse tree
	 */
	void enterIfState(@NotNull HelloParser.IfStateContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#ifState}.
	 * @param ctx the parse tree
	 */
	void exitIfState(@NotNull HelloParser.IfStateContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#input}.
	 * @param ctx the parse tree
	 */
	void enterInput(@NotNull HelloParser.InputContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#input}.
	 * @param ctx the parse tree
	 */
	void exitInput(@NotNull HelloParser.InputContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#doWhile}.
	 * @param ctx the parse tree
	 */
	void enterDoWhile(@NotNull HelloParser.DoWhileContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#doWhile}.
	 * @param ctx the parse tree
	 */
	void exitDoWhile(@NotNull HelloParser.DoWhileContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#funcCall}.
	 * @param ctx the parse tree
	 */
	void enterFuncCall(@NotNull HelloParser.FuncCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#funcCall}.
	 * @param ctx the parse tree
	 */
	void exitFuncCall(@NotNull HelloParser.FuncCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#varDec}.
	 * @param ctx the parse tree
	 */
	void enterVarDec(@NotNull HelloParser.VarDecContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#varDec}.
	 * @param ctx the parse tree
	 */
	void exitVarDec(@NotNull HelloParser.VarDecContext ctx);
	/**
	 * Enter a parse tree produced by {@link HelloParser#operation}.
	 * @param ctx the parse tree
	 */
	void enterOperation(@NotNull HelloParser.OperationContext ctx);
	/**
	 * Exit a parse tree produced by {@link HelloParser#operation}.
	 * @param ctx the parse tree
	 */
	void exitOperation(@NotNull HelloParser.OperationContext ctx);
}