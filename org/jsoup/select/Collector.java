package org.jsoup.select;

import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

public class Collector {
   private Collector() {
   }

   public static Elements collect(Evaluator var0, Element var1) {
      Elements var2 = new Elements();
      NodeTraversor.traverse(new Accumulator(var1, var2, var0), (Node)var1);
      return var2;
   }

   public static Element findFirst(Evaluator var0, Element var1) {
      FirstFinder var2 = new FirstFinder(var1, var0);
      NodeTraversor.filter(var2, (Node)var1);
      return var2.match;
   }

   private static class Accumulator implements NodeVisitor {
      private final Elements elements;
      private final Evaluator eval;
      private final Element root;

      Accumulator(Element var1, Elements var2, Evaluator var3) {
         this.root = var1;
         this.elements = var2;
         this.eval = var3;
      }

      public void head(Node var1, int var2) {
         if (var1 instanceof Element) {
            Element var3 = (Element)var1;
            if (this.eval.matches(this.root, var3)) {
               this.elements.add(var3);
            }
         }

      }

      public void tail(Node var1, int var2) {
      }
   }

   private static class FirstFinder implements NodeFilter {
      private final Evaluator eval;
      private Element match = null;
      private final Element root;

      FirstFinder(Element var1, Evaluator var2) {
         this.root = var1;
         this.eval = var2;
      }

      public NodeFilter.FilterResult head(Node var1, int var2) {
         if (var1 instanceof Element) {
            Element var3 = (Element)var1;
            if (this.eval.matches(this.root, var3)) {
               this.match = var3;
               return NodeFilter.FilterResult.STOP;
            }
         }

         return NodeFilter.FilterResult.CONTINUE;
      }

      public NodeFilter.FilterResult tail(Node var1, int var2) {
         return NodeFilter.FilterResult.CONTINUE;
      }
   }
}
