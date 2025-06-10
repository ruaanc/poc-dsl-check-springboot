package com.example.ecommerce.check.exception;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SyntaxErrorListener extends BaseErrorListener {

    private static final Logger logger = LogManager.getLogger(SyntaxErrorListener.class);

    @Override
    public void syntaxError(
            Recognizer<?, ?> recognizer,
            Object offendingSymbol,
            int line,
            int charPositionInLine,
            String msg,
            RecognitionException e) {

        logger.error("Syntax error in line {}:{}, message: {}", line, charPositionInLine, msg);
        throw new IllegalArgumentException("Syntax error! Please correct your input and try again.");
    }
}
