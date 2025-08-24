grammar CheckGrammar;

prog: stmt* EOF;

stmt
    : 'check-expect' expr expr                  # checkExpect
    | 'check-effect' expr expr                  # checkEffect
    ;

expr
    : FLOAT                                      # floatExpr
    | INT                                        # intExpr
    | STRING                                     # stringExpr
    | ID                                         # idExpr
    ;

FLOAT: '-'? [0-9]+ '.' [0-9]+;
INT: '-'? [0-9]+;
STRING:
    '"'  (~["\\] | '\\' .)*  '"'
  | '\'' (~['\\] | '\\' .)* '\'';

ID: [a-zA-Z_] [a-zA-Z_0-9]*;

WS: [ \t\r\n]+ -> skip;
