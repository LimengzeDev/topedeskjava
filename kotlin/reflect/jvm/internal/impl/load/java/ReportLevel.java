package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.DefaultConstructorMarker;

public enum ReportLevel {
   private static final ReportLevel[] $VALUES = $values();
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   IGNORE("ignore"),
   STRICT("strict"),
   WARN("warn");

   private final String description;

   // $FF: synthetic method
   private static final ReportLevel[] $values() {
      return new ReportLevel[]{IGNORE, WARN, STRICT};
   }

   private ReportLevel(String var3) {
      this.description = var3;
   }

   public final String getDescription() {
      return this.description;
   }

   public final boolean isIgnore() {
      boolean var1;
      if (this == IGNORE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isWarning() {
      boolean var1;
      if (this == WARN) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
