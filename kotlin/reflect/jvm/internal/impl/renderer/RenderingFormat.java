package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public enum RenderingFormat {
   private static final RenderingFormat[] $VALUES = $values();
   HTML,
   PLAIN;

   // $FF: synthetic method
   private static final RenderingFormat[] $values() {
      return new RenderingFormat[]{PLAIN, HTML};
   }

   private RenderingFormat() {
   }

   // $FF: synthetic method
   public RenderingFormat(DefaultConstructorMarker var3) {
      this();
   }

   public abstract String escape(String var1);

   static final class HTML extends RenderingFormat {
      HTML(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String escape(String var1) {
         Intrinsics.checkNotNullParameter(var1, "string");
         return StringsKt.replace$default(StringsKt.replace$default(var1, "<", "&lt;", false, 4, (Object)null), ">", "&gt;", false, 4, (Object)null);
      }
   }

   static final class PLAIN extends RenderingFormat {
      PLAIN(String var1, int var2) {
         super((DefaultConstructorMarker)null);
      }

      public String escape(String var1) {
         Intrinsics.checkNotNullParameter(var1, "string");
         return var1;
      }
   }
}
