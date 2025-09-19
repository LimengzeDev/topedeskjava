package org.mp4parser.aspectj.lang.reflect;

public enum AdviceKind {
   private static final AdviceKind[] $VALUES;
   AFTER,
   AFTER_RETURNING,
   AFTER_THROWING,
   AROUND,
   BEFORE;

   static {
      AdviceKind var1 = new AdviceKind("BEFORE", 0);
      BEFORE = var1;
      AdviceKind var0 = new AdviceKind("AFTER", 1);
      AFTER = var0;
      AdviceKind var2 = new AdviceKind("AFTER_RETURNING", 2);
      AFTER_RETURNING = var2;
      AdviceKind var3 = new AdviceKind("AFTER_THROWING", 3);
      AFTER_THROWING = var3;
      AdviceKind var4 = new AdviceKind("AROUND", 4);
      AROUND = var4;
      $VALUES = new AdviceKind[]{var1, var0, var2, var3, var4};
   }
}
