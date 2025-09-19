package org.jsoup.nodes;

public class BooleanAttribute extends Attribute {
   public BooleanAttribute(String var1) {
      super(var1, (String)null);
   }

   protected boolean isBooleanAttribute() {
      return true;
   }
}
