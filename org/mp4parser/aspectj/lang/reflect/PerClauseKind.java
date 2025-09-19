package org.mp4parser.aspectj.lang.reflect;

public enum PerClauseKind {
   private static final PerClauseKind[] $VALUES;
   PERCFLOW,
   PERCFLOWBELOW,
   PERTARGET,
   PERTHIS,
   PERTYPEWITHIN,
   SINGLETON;

   static {
      PerClauseKind var0 = new PerClauseKind("SINGLETON", 0);
      SINGLETON = var0;
      PerClauseKind var2 = new PerClauseKind("PERTHIS", 1);
      PERTHIS = var2;
      PerClauseKind var5 = new PerClauseKind("PERTARGET", 2);
      PERTARGET = var5;
      PerClauseKind var4 = new PerClauseKind("PERCFLOW", 3);
      PERCFLOW = var4;
      PerClauseKind var1 = new PerClauseKind("PERCFLOWBELOW", 4);
      PERCFLOWBELOW = var1;
      PerClauseKind var3 = new PerClauseKind("PERTYPEWITHIN", 5);
      PERTYPEWITHIN = var3;
      $VALUES = new PerClauseKind[]{var0, var2, var5, var4, var1, var3};
   }
}
