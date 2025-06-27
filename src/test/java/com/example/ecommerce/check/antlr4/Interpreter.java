package com.example.ecommerce.check.antlr4;

import com.example.ecommerce.check.antlr4.gen.CheckGrammarBaseVisitor;
import com.example.ecommerce.check.antlr4.gen.CheckGrammarParser;
import com.example.ecommerce.check.utils.CheckHelper;
import com.example.ecommerce.check.utils.ConverterUtil;

import java.lang.reflect.Field;
import java.util.List;

public class Interpreter extends CheckGrammarBaseVisitor<Object> {

    private final ExecutionContext executionContext;

    public Interpreter(ExecutionContext executionContext) {
        this.executionContext = executionContext;
    }

    @Override
    public Object visitCheckExpect(CheckGrammarParser.CheckExpectContext ctx) {

        Object actual = visit(ctx.expr(0));
        Object expected = visit(ctx.expr(1));
        executeCheckExpect(actual, expected);

        return actual;
    }

    @Override
    public Object visitCheckMemberOf(CheckGrammarParser.CheckMemberOfContext ctx) {

        Object actual = visit(ctx.expr(0));
        List<Object> expectedValues = ctx.expr().subList(1, ctx.expr().size()).stream()
                .map(this::visit)
                .toList();
        CheckHelper.checkMemberOf(actual, expectedValues);

        return actual;
    }

    @Override
    public Object visitCheckRange(CheckGrammarParser.CheckRangeContext ctx) {

        double actual = (double) visit(ctx.expr(0));
        double min = (double) visit(ctx.expr(1));
        double max = (double) visit(ctx.expr(2));
        CheckHelper.checkRange(actual, min, max);

        return actual;
    }

    @Override
    public Object visitCheckEffect(CheckGrammarParser.CheckEffectContext ctx) {
        Object attributeName = visit(ctx.expr(0));
        String expected = String.valueOf(visit(ctx.expr(1)));
        try {
            Field field = executionContext.methodClass.getDeclaredField((String) attributeName);
            field.setAccessible(true);
            Object value = field.get(executionContext.instance);
            executeCheckExpect(value, ConverterUtil.convertToSameType(expected, value));
        }catch (NoSuchFieldException | IllegalAccessException exception) {
            throw new RuntimeException(exception);
        }
        return null;
    }

    @Override
    public Object visitAddSub(CheckGrammarParser.AddSubContext ctx) {
        double left = (double) visit(ctx.expr(0));
        double right = (double) visit(ctx.expr(1));
        return ctx.op.getType() == CheckGrammarParser.PLUS ? left + right : left - right;
    }

    @Override
    public Object visitMulDiv(CheckGrammarParser.MulDivContext ctx) {
        double left = (double) visit(ctx.expr(0));
        double right = (double) visit(ctx.expr(1));
        return ctx.op.getType() == CheckGrammarParser.MULT ? left * right : left / right;
    }

    @Override
    public Object visitIntExpr(CheckGrammarParser.IntExprContext ctx) {
        return Integer.valueOf(ctx.INT().getText());
    }

    @Override
    public Object visitFloatExpr(CheckGrammarParser.FloatExprContext ctx) {
        return Double.valueOf(ctx.FLOAT().getText());
    }

    @Override
    public Object visitStringExpr(CheckGrammarParser.StringExprContext ctx) {
        String raw = ctx.STRING().getText();
        if ((raw.startsWith("\"") && raw.endsWith("\"")) || (raw.startsWith("'") && raw.endsWith("'"))) {
            return raw.substring(1, raw.length() - 1);
        }
        return raw;
    }

    @Override
    public Object visitParenExpr(CheckGrammarParser.ParenExprContext ctx) {
        return visit(ctx.expr());
    }

    @Override
    public Object visitIdExpr(CheckGrammarParser.IdExprContext ctx) {
        return ctx.ID().getText();
    }

    private void executeCheckExpect(Object actual, Object expected) {
        CheckHelper.checkExpect(
                actual,
                expected,
                """
                Test to method %s failed
                Actual: %s
                Expected: %s
                Path: %s
                """.formatted(executionContext.methodName,
                        actual,
                        expected,
                        executionContext.methodPath)
        );
    }

}