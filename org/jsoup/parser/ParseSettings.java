package org.jsoup.parser;

import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attributes;

public class ParseSettings {
   public static final ParseSettings htmlDefault = new ParseSettings(false, false);
   public static final ParseSettings preserveCase = new ParseSettings(true, true);
   private final boolean preserveAttributeCase;
   private final boolean preserveTagCase;

   public ParseSettings(boolean var1, boolean var2) {
      this.preserveTagCase = var1;
      this.preserveAttributeCase = var2;
   }

   String normalizeAttribute(String var1) {
      String var2 = var1.trim();
      var1 = var2;
      if (!this.preserveAttributeCase) {
         var1 = Normalizer.lowerCase(var2);
      }

      return var1;
   }

   Attributes normalizeAttributes(Attributes var1) {
      if (!this.preserveAttributeCase) {
         var1.normalize();
      }

      return var1;
   }

   String normalizeTag(String var1) {
      String var2 = var1.trim();
      var1 = var2;
      if (!this.preserveTagCase) {
         var1 = Normalizer.lowerCase(var2);
      }

      return var1;
   }
}
