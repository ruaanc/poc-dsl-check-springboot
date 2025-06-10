package com.example.ecommerce.check.antlr4;

import com.example.ecommerce.check.antlr4.gen.CheckGrammarLexer;
import com.example.ecommerce.check.antlr4.gen.CheckGrammarParser;
import com.example.ecommerce.check.exception.SyntaxErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.lang.reflect.Method;

public class DSLRunner {

    private DSLRunner() {}

    public static void execute(String input, Method method, Object instance) {

        CheckGrammarLexer lexer = new CheckGrammarLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        CheckGrammarParser parser = new CheckGrammarParser(tokens);

        parser.removeErrorListeners();
        parser.addErrorListener(new SyntaxErrorListener());

        ParseTree tree = parser.prog();
        ExecutionContext executionContext = new ExecutionContext(method, instance);
        Interpreter interpreter = new Interpreter(executionContext);
        interpreter.visit(tree);

    }
}
