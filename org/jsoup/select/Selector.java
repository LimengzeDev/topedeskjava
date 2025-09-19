package org.jsoup.select;

import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Element;

public class Selector {
   private Selector() {
   }

   static Elements filterOut(Collection<Element> var0, Collection<Element> var1) {
      Elements var4 = new Elements();
      Iterator var5 = var0.iterator();

      while(var5.hasNext()) {
         Element var7 = (Element)var5.next();
         boolean var3 = false;
         Iterator var6 = var1.iterator();

         boolean var2;
         while(true) {
            var2 = var3;
            if (!var6.hasNext()) {
               break;
            }

            if (var7.equals((Element)var6.next())) {
               var2 = true;
               break;
            }
         }

         if (!var2) {
            var4.add(var7);
         }
      }

      return var4;
   }

   public static Elements select(String var0, Iterable<Element> var1) {
      Validate.notEmpty(var0);
      Validate.notNull(var1);
      Evaluator var6 = QueryParser.parse(var0);
      ArrayList var2 = new ArrayList();
      IdentityHashMap var3 = new IdentityHashMap();
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         Iterator var7 = select(var6, (Element)var4.next()).iterator();

         while(var7.hasNext()) {
            Element var5 = (Element)var7.next();
            if (!var3.containsKey(var5)) {
               var2.add(var5);
               var3.put(var5, Boolean.TRUE);
            }
         }
      }

      return new Elements(var2);
   }

   public static Elements select(String var0, Element var1) {
      Validate.notEmpty(var0);
      return select(QueryParser.parse(var0), var1);
   }

   public static Elements select(Evaluator var0, Element var1) {
      Validate.notNull(var0);
      Validate.notNull(var1);
      return Collector.collect(var0, var1);
   }

   public static Element selectFirst(String var0, Element var1) {
      Validate.notEmpty(var0);
      return Collector.findFirst(QueryParser.parse(var0), var1);
   }

   public static class SelectorParseException extends IllegalStateException {
      public SelectorParseException(String var1, Object... var2) {
         super(String.format(var1, var2));
      }
   }
}
