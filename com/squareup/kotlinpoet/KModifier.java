package com.squareup.kotlinpoet;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b$\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001/B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u00060"},
   d2 = {"Lcom/squareup/kotlinpoet/KModifier;", "", "keyword", "", "targets", "", "Lcom/squareup/kotlinpoet/KModifier$Target;", "(Ljava/lang/String;ILjava/lang/String;[Lcom/squareup/kotlinpoet/KModifier$Target;)V", "getKeyword$kotlinpoet", "()Ljava/lang/String;", "[Lcom/squareup/kotlinpoet/KModifier$Target;", "checkTarget", "", "target", "checkTarget$kotlinpoet", "PUBLIC", "PROTECTED", "PRIVATE", "INTERNAL", "EXPECT", "ACTUAL", "FINAL", "OPEN", "ABSTRACT", "SEALED", "CONST", "EXTERNAL", "OVERRIDE", "LATEINIT", "TAILREC", "VARARG", "SUSPEND", "INNER", "ENUM", "ANNOTATION", "VALUE", "FUN", "COMPANION", "INLINE", "NOINLINE", "CROSSINLINE", "REIFIED", "INFIX", "OPERATOR", "DATA", "IN", "OUT", "Target", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public enum KModifier {
   private static final KModifier[] $VALUES = $values();
   ABSTRACT("abstract", new Target[]{KModifier.Target.CLASS, KModifier.Target.FUNCTION, KModifier.Target.PROPERTY}),
   ACTUAL("actual", new Target[]{KModifier.Target.CLASS, KModifier.Target.FUNCTION, KModifier.Target.PROPERTY}),
   ANNOTATION("annotation", new Target[]{KModifier.Target.CLASS}),
   COMPANION("companion", new Target[]{KModifier.Target.CLASS}),
   CONST("const", new Target[]{KModifier.Target.PROPERTY}),
   CROSSINLINE("crossinline", new Target[]{KModifier.Target.PARAMETER}),
   DATA("data", new Target[]{KModifier.Target.CLASS}),
   ENUM("enum", new Target[]{KModifier.Target.CLASS}),
   EXPECT("expect", new Target[]{KModifier.Target.CLASS, KModifier.Target.FUNCTION, KModifier.Target.PROPERTY}),
   EXTERNAL("external", new Target[]{KModifier.Target.CLASS, KModifier.Target.FUNCTION, KModifier.Target.PROPERTY}),
   FINAL("final", new Target[]{KModifier.Target.CLASS, KModifier.Target.FUNCTION, KModifier.Target.PROPERTY}),
   FUN("fun", new Target[]{KModifier.Target.INTERFACE}),
   IN("in", new Target[]{KModifier.Target.VARIANCE_ANNOTATION}),
   INFIX("infix", new Target[]{KModifier.Target.FUNCTION}),
   INLINE("inline", new Target[]{KModifier.Target.FUNCTION}),
   INNER("inner", new Target[]{KModifier.Target.CLASS}),
   INTERNAL("internal", new Target[]{KModifier.Target.PROPERTY}),
   LATEINIT("lateinit", new Target[]{KModifier.Target.PROPERTY}),
   NOINLINE("noinline", new Target[]{KModifier.Target.PARAMETER}),
   OPEN("open", new Target[]{KModifier.Target.CLASS, KModifier.Target.FUNCTION, KModifier.Target.PROPERTY}),
   OPERATOR("operator", new Target[]{KModifier.Target.FUNCTION}),
   OUT("out", new Target[]{KModifier.Target.VARIANCE_ANNOTATION}),
   OVERRIDE("override", new Target[]{KModifier.Target.FUNCTION, KModifier.Target.PROPERTY}),
   PRIVATE("private", new Target[]{KModifier.Target.PROPERTY}),
   PROTECTED("protected", new Target[]{KModifier.Target.PROPERTY}),
   PUBLIC("public", new Target[]{KModifier.Target.PROPERTY}),
   REIFIED("reified", new Target[]{KModifier.Target.TYPE_PARAMETER}),
   SEALED("sealed", new Target[]{KModifier.Target.CLASS}),
   SUSPEND("suspend", new Target[]{KModifier.Target.FUNCTION}),
   TAILREC("tailrec", new Target[]{KModifier.Target.FUNCTION}),
   VALUE("value", new Target[]{KModifier.Target.CLASS}),
   VARARG("vararg", new Target[]{KModifier.Target.PARAMETER});

   private final String keyword;
   private final Target[] targets;

   // $FF: synthetic method
   private static final KModifier[] $values() {
      return new KModifier[]{PUBLIC, PROTECTED, PRIVATE, INTERNAL, EXPECT, ACTUAL, FINAL, OPEN, ABSTRACT, SEALED, CONST, EXTERNAL, OVERRIDE, LATEINIT, TAILREC, VARARG, SUSPEND, INNER, ENUM, ANNOTATION, VALUE, FUN, COMPANION, INLINE, NOINLINE, CROSSINLINE, REIFIED, INFIX, OPERATOR, DATA, IN, OUT};
   }

   private KModifier(String var3, Target... var4) {
      this.keyword = var3;
      this.targets = var4;
   }

   public final void checkTarget$kotlinpoet(Target var1) {
      Intrinsics.checkNotNullParameter(var1, "target");
      if (!ArraysKt.contains(this.targets, var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("unexpected modifier ");
         var2.append(this);
         var2.append(" for ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString().toString());
      }
   }

   public final String getKeyword$kotlinpoet() {
      return this.keyword;
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"},
      d2 = {"Lcom/squareup/kotlinpoet/KModifier$Target;", "", "(Ljava/lang/String;I)V", "CLASS", "VARIANCE_ANNOTATION", "PARAMETER", "TYPE_PARAMETER", "FUNCTION", "PROPERTY", "INTERFACE", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static enum Target {
      private static final Target[] $VALUES = $values();
      CLASS,
      FUNCTION,
      INTERFACE,
      PARAMETER,
      PROPERTY,
      TYPE_PARAMETER,
      VARIANCE_ANNOTATION;

      // $FF: synthetic method
      private static final Target[] $values() {
         return new Target[]{CLASS, VARIANCE_ANNOTATION, PARAMETER, TYPE_PARAMETER, FUNCTION, PROPERTY, INTERFACE};
      }
   }
}
