package org.jsoup.select;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.parser.TokenQueue;

public class QueryParser {
   private static final String[] AttributeEvals = new String[]{"=", "!=", "^=", "$=", "*=", "~="};
   private static final Pattern NTH_AB = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
   private static final Pattern NTH_B = Pattern.compile("([+-])?(\\d+)");
   private static final String[] combinators = new String[]{",", ">", "+", "~", " "};
   private List<Evaluator> evals = new ArrayList();
   private String query;
   private TokenQueue tq;

   private QueryParser(String var1) {
      this.query = var1;
      this.tq = new TokenQueue(var1);
   }

   private void allElements() {
      this.evals.add(new Evaluator.AllElements());
   }

   private void byAttribute() {
      TokenQueue var2 = new TokenQueue(this.tq.chompBalanced('[', ']'));
      String var1 = var2.consumeToAny(AttributeEvals);
      Validate.notEmpty(var1);
      var2.consumeWhitespace();
      if (var2.isEmpty()) {
         if (var1.startsWith("^")) {
            this.evals.add(new Evaluator.AttributeStarting(var1.substring(1)));
         } else {
            this.evals.add(new Evaluator.Attribute(var1));
         }
      } else if (var2.matchChomp("=")) {
         this.evals.add(new Evaluator.AttributeWithValue(var1, var2.remainder()));
      } else if (var2.matchChomp("!=")) {
         this.evals.add(new Evaluator.AttributeWithValueNot(var1, var2.remainder()));
      } else if (var2.matchChomp("^=")) {
         this.evals.add(new Evaluator.AttributeWithValueStarting(var1, var2.remainder()));
      } else if (var2.matchChomp("$=")) {
         this.evals.add(new Evaluator.AttributeWithValueEnding(var1, var2.remainder()));
      } else if (var2.matchChomp("*=")) {
         this.evals.add(new Evaluator.AttributeWithValueContaining(var1, var2.remainder()));
      } else {
         if (!var2.matchChomp("~=")) {
            throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", new Object[]{this.query, var2.remainder()});
         }

         this.evals.add(new Evaluator.AttributeWithValueMatching(var1, Pattern.compile(var2.remainder())));
      }

   }

   private void byClass() {
      String var1 = this.tq.consumeCssIdentifier();
      Validate.notEmpty(var1);
      this.evals.add(new Evaluator.Class(var1.trim()));
   }

   private void byId() {
      String var1 = this.tq.consumeCssIdentifier();
      Validate.notEmpty(var1);
      this.evals.add(new Evaluator.Id(var1));
   }

   private void byTag() {
      String var2 = this.tq.consumeElementSelector();
      Validate.notEmpty(var2);
      if (var2.startsWith("*|")) {
         this.evals.add(new CombiningEvaluator.Or(new Evaluator[]{new Evaluator.Tag(Normalizer.normalize(var2)), new Evaluator.TagEndsWith(Normalizer.normalize(var2.replace("*|", ":")))}));
      } else {
         String var1 = var2;
         if (var2.contains("|")) {
            var1 = var2.replace("|", ":");
         }

         this.evals.add(new Evaluator.Tag(var1.trim()));
      }

   }

   private void combinator(char var1) {
      boolean var2;
      Object var3;
      Object var4;
      Evaluator var6;
      label40: {
         this.tq.consumeWhitespace();
         var6 = parse(this.consumeSubQuery());
         if (this.evals.size() == 1) {
            var4 = (Evaluator)this.evals.get(0);
            var3 = var4;
            if (var4 instanceof CombiningEvaluator.Or) {
               var3 = var4;
               if (var1 != ',') {
                  var3 = ((CombiningEvaluator.Or)var4).rightMostEvaluator();
                  var2 = true;
                  break label40;
               }
            }
         } else {
            var3 = new CombiningEvaluator.And(this.evals);
         }

         var4 = var3;
         var2 = false;
      }

      this.evals.clear();
      if (var1 == '>') {
         var3 = new CombiningEvaluator.And(new Evaluator[]{var6, new StructuralEvaluator.ImmediateParent((Evaluator)var3)});
      } else if (var1 == ' ') {
         var3 = new CombiningEvaluator.And(new Evaluator[]{var6, new StructuralEvaluator.Parent((Evaluator)var3)});
      } else if (var1 == '+') {
         var3 = new CombiningEvaluator.And(new Evaluator[]{var6, new StructuralEvaluator.ImmediatePreviousSibling((Evaluator)var3)});
      } else if (var1 == '~') {
         var3 = new CombiningEvaluator.And(new Evaluator[]{var6, new StructuralEvaluator.PreviousSibling((Evaluator)var3)});
      } else {
         if (var1 != ',') {
            StringBuilder var7 = new StringBuilder();
            var7.append("Unknown combinator: ");
            var7.append(var1);
            throw new Selector.SelectorParseException(var7.toString(), new Object[0]);
         }

         if (var3 instanceof CombiningEvaluator.Or) {
            var3 = (CombiningEvaluator.Or)var3;
            ((CombiningEvaluator.Or)var3).add(var6);
         } else {
            CombiningEvaluator.Or var5 = new CombiningEvaluator.Or();
            var5.add((Evaluator)var3);
            var5.add(var6);
            var3 = var5;
         }
      }

      if (var2) {
         ((CombiningEvaluator.Or)var4).replaceRightMostEvaluator((Evaluator)var3);
         var3 = var4;
      }

      this.evals.add(var3);
   }

   private int consumeIndex() {
      String var1 = this.tq.chompTo(")").trim();
      Validate.isTrue(StringUtil.isNumeric(var1), "Index must be numeric");
      return Integer.parseInt(var1);
   }

   private String consumeSubQuery() {
      StringBuilder var1 = new StringBuilder();

      while(!this.tq.isEmpty()) {
         if (this.tq.matches("(")) {
            var1.append("(");
            var1.append(this.tq.chompBalanced('(', ')'));
            var1.append(")");
         } else if (this.tq.matches("[")) {
            var1.append("[");
            var1.append(this.tq.chompBalanced('[', ']'));
            var1.append("]");
         } else {
            if (this.tq.matchesAny(combinators)) {
               break;
            }

            var1.append(this.tq.consume());
         }
      }

      return var1.toString();
   }

   private void contains(boolean var1) {
      TokenQueue var3 = this.tq;
      String var2;
      if (var1) {
         var2 = ":containsOwn";
      } else {
         var2 = ":contains";
      }

      var3.consume(var2);
      var2 = TokenQueue.unescape(this.tq.chompBalanced('(', ')'));
      Validate.notEmpty(var2, ":contains(text) query must not be empty");
      if (var1) {
         this.evals.add(new Evaluator.ContainsOwnText(var2));
      } else {
         this.evals.add(new Evaluator.ContainsText(var2));
      }

   }

   private void containsData() {
      this.tq.consume(":containsData");
      String var1 = TokenQueue.unescape(this.tq.chompBalanced('(', ')'));
      Validate.notEmpty(var1, ":containsData(text) query must not be empty");
      this.evals.add(new Evaluator.ContainsData(var1));
   }

   private void cssNthChild(boolean var1, boolean var2) {
      String var7 = Normalizer.normalize(this.tq.chompTo(")"));
      Matcher var8 = NTH_AB.matcher(var7);
      Matcher var9 = NTH_B.matcher(var7);
      boolean var6 = "odd".equals(var7);
      int var4 = 2;
      byte var5 = 0;
      int var3 = 0;
      if (var6) {
         var3 = 1;
      } else if ("even".equals(var7)) {
         var3 = var5;
      } else if (var8.matches()) {
         if (var8.group(3) != null) {
            var4 = Integer.parseInt(var8.group(1).replaceFirst("^\\+", ""));
         } else {
            var4 = 1;
         }

         if (var8.group(4) != null) {
            var3 = Integer.parseInt(var8.group(4).replaceFirst("^\\+", ""));
         }
      } else {
         if (!var9.matches()) {
            throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", new Object[]{var7});
         }

         var3 = Integer.parseInt(var9.group().replaceFirst("^\\+", ""));
         var4 = 0;
      }

      if (var2) {
         if (var1) {
            this.evals.add(new Evaluator.IsNthLastOfType(var4, var3));
         } else {
            this.evals.add(new Evaluator.IsNthOfType(var4, var3));
         }
      } else if (var1) {
         this.evals.add(new Evaluator.IsNthLastChild(var4, var3));
      } else {
         this.evals.add(new Evaluator.IsNthChild(var4, var3));
      }

   }

   private void findElements() {
      if (this.tq.matchChomp("#")) {
         this.byId();
      } else if (this.tq.matchChomp(".")) {
         this.byClass();
      } else if (!this.tq.matchesWord() && !this.tq.matches("*|")) {
         if (this.tq.matches("[")) {
            this.byAttribute();
         } else if (this.tq.matchChomp("*")) {
            this.allElements();
         } else if (this.tq.matchChomp(":lt(")) {
            this.indexLessThan();
         } else if (this.tq.matchChomp(":gt(")) {
            this.indexGreaterThan();
         } else if (this.tq.matchChomp(":eq(")) {
            this.indexEquals();
         } else if (this.tq.matches(":has(")) {
            this.has();
         } else if (this.tq.matches(":contains(")) {
            this.contains(false);
         } else if (this.tq.matches(":containsOwn(")) {
            this.contains(true);
         } else if (this.tq.matches(":containsData(")) {
            this.containsData();
         } else if (this.tq.matches(":matches(")) {
            this.matches(false);
         } else if (this.tq.matches(":matchesOwn(")) {
            this.matches(true);
         } else if (this.tq.matches(":not(")) {
            this.not();
         } else if (this.tq.matchChomp(":nth-child(")) {
            this.cssNthChild(false, false);
         } else if (this.tq.matchChomp(":nth-last-child(")) {
            this.cssNthChild(true, false);
         } else if (this.tq.matchChomp(":nth-of-type(")) {
            this.cssNthChild(false, true);
         } else if (this.tq.matchChomp(":nth-last-of-type(")) {
            this.cssNthChild(true, true);
         } else if (this.tq.matchChomp(":first-child")) {
            this.evals.add(new Evaluator.IsFirstChild());
         } else if (this.tq.matchChomp(":last-child")) {
            this.evals.add(new Evaluator.IsLastChild());
         } else if (this.tq.matchChomp(":first-of-type")) {
            this.evals.add(new Evaluator.IsFirstOfType());
         } else if (this.tq.matchChomp(":last-of-type")) {
            this.evals.add(new Evaluator.IsLastOfType());
         } else if (this.tq.matchChomp(":only-child")) {
            this.evals.add(new Evaluator.IsOnlyChild());
         } else if (this.tq.matchChomp(":only-of-type")) {
            this.evals.add(new Evaluator.IsOnlyOfType());
         } else if (this.tq.matchChomp(":empty")) {
            this.evals.add(new Evaluator.IsEmpty());
         } else if (this.tq.matchChomp(":root")) {
            this.evals.add(new Evaluator.IsRoot());
         } else {
            if (!this.tq.matchChomp(":matchText")) {
               throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", new Object[]{this.query, this.tq.remainder()});
            }

            this.evals.add(new Evaluator.MatchText());
         }
      } else {
         this.byTag();
      }

   }

   private void has() {
      this.tq.consume(":has");
      String var1 = this.tq.chompBalanced('(', ')');
      Validate.notEmpty(var1, ":has(el) subselect must not be empty");
      this.evals.add(new StructuralEvaluator.Has(parse(var1)));
   }

   private void indexEquals() {
      this.evals.add(new Evaluator.IndexEquals(this.consumeIndex()));
   }

   private void indexGreaterThan() {
      this.evals.add(new Evaluator.IndexGreaterThan(this.consumeIndex()));
   }

   private void indexLessThan() {
      this.evals.add(new Evaluator.IndexLessThan(this.consumeIndex()));
   }

   private void matches(boolean var1) {
      TokenQueue var3 = this.tq;
      String var2;
      if (var1) {
         var2 = ":matchesOwn";
      } else {
         var2 = ":matches";
      }

      var3.consume(var2);
      var2 = this.tq.chompBalanced('(', ')');
      Validate.notEmpty(var2, ":matches(regex) query must not be empty");
      if (var1) {
         this.evals.add(new Evaluator.MatchesOwn(Pattern.compile(var2)));
      } else {
         this.evals.add(new Evaluator.Matches(Pattern.compile(var2)));
      }

   }

   private void not() {
      this.tq.consume(":not");
      String var1 = this.tq.chompBalanced('(', ')');
      Validate.notEmpty(var1, ":not(selector) subselect must not be empty");
      this.evals.add(new StructuralEvaluator.Not(parse(var1)));
   }

   public static Evaluator parse(String var0) {
      try {
         QueryParser var1 = new QueryParser(var0);
         Evaluator var3 = var1.parse();
         return var3;
      } catch (IllegalArgumentException var2) {
         throw new Selector.SelectorParseException(var2.getMessage(), new Object[0]);
      }
   }

   Evaluator parse() {
      this.tq.consumeWhitespace();
      if (this.tq.matchesAny(combinators)) {
         this.evals.add(new StructuralEvaluator.Root());
         this.combinator(this.tq.consume());
      } else {
         this.findElements();
      }

      while(!this.tq.isEmpty()) {
         boolean var1 = this.tq.consumeWhitespace();
         if (this.tq.matchesAny(combinators)) {
            this.combinator(this.tq.consume());
         } else if (var1) {
            this.combinator(' ');
         } else {
            this.findElements();
         }
      }

      if (this.evals.size() == 1) {
         return (Evaluator)this.evals.get(0);
      } else {
         return new CombiningEvaluator.And(this.evals);
      }
   }
}
