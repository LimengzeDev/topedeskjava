package org.jsoup.select;

import org.jsoup.nodes.Node;

public interface NodeFilter {
   FilterResult head(Node var1, int var2);

   FilterResult tail(Node var1, int var2);

   public static enum FilterResult {
      private static final FilterResult[] $VALUES;
      CONTINUE,
      REMOVE,
      SKIP_CHILDREN,
      SKIP_ENTIRELY,
      STOP;

      static {
         FilterResult var2 = new FilterResult("CONTINUE", 0);
         CONTINUE = var2;
         FilterResult var3 = new FilterResult("SKIP_CHILDREN", 1);
         SKIP_CHILDREN = var3;
         FilterResult var4 = new FilterResult("SKIP_ENTIRELY", 2);
         SKIP_ENTIRELY = var4;
         FilterResult var1 = new FilterResult("REMOVE", 3);
         REMOVE = var1;
         FilterResult var0 = new FilterResult("STOP", 4);
         STOP = var0;
         $VALUES = new FilterResult[]{var2, var3, var4, var1, var0};
      }
   }
}
