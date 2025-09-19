package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.DefaultConstructorMarker;

public enum AnnotationArgumentsRenderingPolicy {
   private static final AnnotationArgumentsRenderingPolicy[] $VALUES = $values();
   ALWAYS_PARENTHESIZED(true, true),
   NO_ARGUMENTS(false, false, 3, (DefaultConstructorMarker)null),
   UNLESS_EMPTY(true, false, 2, (DefaultConstructorMarker)null);

   private final boolean includeAnnotationArguments;
   private final boolean includeEmptyAnnotationArguments;

   // $FF: synthetic method
   private static final AnnotationArgumentsRenderingPolicy[] $values() {
      return new AnnotationArgumentsRenderingPolicy[]{NO_ARGUMENTS, UNLESS_EMPTY, ALWAYS_PARENTHESIZED};
   }

   private AnnotationArgumentsRenderingPolicy(boolean var3, boolean var4) {
      this.includeAnnotationArguments = var3;
      this.includeEmptyAnnotationArguments = var4;
   }

   // $FF: synthetic method
   AnnotationArgumentsRenderingPolicy(boolean var3, boolean var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var3 = false;
      }

      if ((var5 & 2) != 0) {
         var4 = false;
      }

      this(var3, var4);
   }

   public final boolean getIncludeAnnotationArguments() {
      return this.includeAnnotationArguments;
   }

   public final boolean getIncludeEmptyAnnotationArguments() {
      return this.includeEmptyAnnotationArguments;
   }
}
