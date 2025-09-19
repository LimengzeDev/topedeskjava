package com.squareup.kotlinpoet;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""},
   d2 = {"Lcom/squareup/kotlinpoet/KOperator;", "", "operator", "", "functionName", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getFunctionName$kotlinpoet", "()Ljava/lang/String;", "getOperator$kotlinpoet", "UNARY_PLUS", "PLUS", "UNARY_MINUS", "MINUS", "TIMES", "DIV", "REM", "PLUS_ASSIGN", "MINUS_ASSIGN", "TIMES_ASSIGN", "DIV_ASSIGN", "REM_ASSIGN", "INC", "DEC", "EQUALS", "NOT_EQUALS", "NOT", "RANGE_TO", "CONTAINS", "NOT_CONTAINS", "GT", "LT", "GE", "LE", "ITERATOR", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public enum KOperator {
   private static final KOperator[] $VALUES = $values();
   CONTAINS("in", "contains"),
   DEC("--", "dec"),
   DIV("/", "div"),
   DIV_ASSIGN("/=", "divAssign"),
   EQUALS("==", "equals"),
   GE(">=", "compareTo"),
   GT(">", "compareTo"),
   INC("++", "inc"),
   ITERATOR("in", "iterator"),
   LE("<=", "compareTo"),
   LT("<", "compareTo"),
   MINUS("-", "minus"),
   MINUS_ASSIGN("-=", "minusAssign"),
   NOT("!", "not"),
   NOT_CONTAINS("!in", "contains"),
   NOT_EQUALS("!=", "equals"),
   PLUS("+", "plus"),
   PLUS_ASSIGN("+=", "plusAssign"),
   RANGE_TO("..", "rangeTo"),
   REM("%", "rem"),
   REM_ASSIGN("%=", "remAssign"),
   TIMES("*", "times"),
   TIMES_ASSIGN("*=", "timesAssign"),
   UNARY_MINUS("-", "unaryMinus"),
   UNARY_PLUS("+", "unaryPlus");

   private final String functionName;
   private final String operator;

   // $FF: synthetic method
   private static final KOperator[] $values() {
      return new KOperator[]{UNARY_PLUS, PLUS, UNARY_MINUS, MINUS, TIMES, DIV, REM, PLUS_ASSIGN, MINUS_ASSIGN, TIMES_ASSIGN, DIV_ASSIGN, REM_ASSIGN, INC, DEC, EQUALS, NOT_EQUALS, NOT, RANGE_TO, CONTAINS, NOT_CONTAINS, GT, LT, GE, LE, ITERATOR};
   }

   private KOperator(String var3, String var4) {
      this.operator = var3;
      this.functionName = var4;
   }

   public final String getFunctionName$kotlinpoet() {
      return this.functionName;
   }

   public final String getOperator$kotlinpoet() {
      return this.operator;
   }
}
