grammar CheckGrammar;

prog: stmt* EOF;

stmt
    : 'check-expect' expr expr                  # checkExpect
    | 'check-member-of' expr expr+              # checkMemberOf
    | 'check-range' expr expr expr              # checkRange
    | 'check-effect' expr expr                  # checkEffect
    ;

expr
    : FLOAT                                      # floatExpr
    | INT                                        # intExpr
    | STRING                                     # stringExpr
    | ID                                         # idExpr
    | expr op=(MULT|DIV) expr                    # mulDiv
    | expr op=(PLUS|MINUS) expr                  # addSub
    | '(' expr ')'                               # parenExpr
    ;

PLUS: '+';
MINUS: '-';
MULT: '*';
DIV: '/';

FLOAT: '-'? [0-9]+ '.' [0-9]+;
INT: '-'? [0-9]+;
STRING:
    '"'  (~["\\] | '\\' .)*  '"'
  | '\'' (~['\\] | '\\' .)* '\'';

ID: [a-zA-Z_] [a-zA-Z_0-9]*;

WS: [ \t\r\n]+ -> skip;
