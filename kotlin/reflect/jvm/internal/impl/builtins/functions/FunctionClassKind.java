package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

public enum FunctionClassKind {
   private static final FunctionClassKind[] $VALUES = $values();
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   Function(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, "Function", false, false),
   KFunction(StandardNames.KOTLIN_REFLECT_FQ_NAME, "KFunction", false, true),
   KSuspendFunction(StandardNames.KOTLIN_REFLECT_FQ_NAME, "KSuspendFunction", true, true),
   SuspendFunction(StandardNames.COROUTINES_PACKAGE_FQ_NAME, "SuspendFunction", true, false);

   private final String classNamePrefix;
   private final boolean isReflectType;
   private final boolean isSuspendType;
   private final FqName packageFqName;

   // $FF: synthetic method
   private static final FunctionClassKind[] $values() {
      return new FunctionClassKind[]{Function, SuspendFunction, KFunction, KSuspendFunction};
   }

   private FunctionClassKind(FqName var3, String var4, boolean var5, boolean var6) {
      this.packageFqName = var3;
      this.classNamePrefix = var4;
      this.isSuspendType = var5;
      this.isReflectType = var6;
   }

   public final String getClassNamePrefix() {
      return this.classNamePrefix;
   }

   public final FqName getPackageFqName() {
      return this.packageFqName;
   }

   public final Name numberedClassName(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.classNamePrefix);
      var2.append(var1);
      Name var3 = Name.identifier(var2.toString());
      Intrinsics.checkNotNullExpressionValue(var3, "identifier(\"$classNamePrefix$arity\")");
      return var3;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final Integer toInt(String var1) {
         boolean var2;
         if (((CharSequence)var1).length() == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            return null;
         } else {
            int var5 = var1.length();
            int var7 = 0;

            int var3;
            for(var3 = 0; var7 < var5; ++var7) {
               int var6 = var1.charAt(var7) - 48;
               boolean var4;
               if (var6 >= 0 && var6 < 10) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (!var4) {
                  return null;
               }

               var3 = var3 * 10 + var6;
            }

            return var3;
         }
      }

      public final FunctionClassKind byClassNamePrefix(FqName var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "packageFqName");
         Intrinsics.checkNotNullParameter(var2, "className");
         FunctionClassKind[] var7 = FunctionClassKind.values();
         int var5 = var7.length;
         int var3 = 0;

         FunctionClassKind var6;
         while(true) {
            var6 = null;
            if (var3 >= var5) {
               break;
            }

            var6 = var7[var3];
            boolean var4;
            if (Intrinsics.areEqual(var6.getPackageFqName(), var1) && StringsKt.startsWith$default(var2, var6.getClassNamePrefix(), false, 2, (Object)null)) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               break;
            }

            ++var3;
         }

         return var6;
      }

      @JvmStatic
      public final FunctionClassKind getFunctionalClassKind(String var1, FqName var2) {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var2, "packageFqName");
         KindWithArity var3 = this.parseClassName(var1, var2);
         FunctionClassKind var4;
         if (var3 != null) {
            var4 = var3.getKind();
         } else {
            var4 = null;
         }

         return var4;
      }

      public final KindWithArity parseClassName(String var1, FqName var2) {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var2, "packageFqName");
         FunctionClassKind var3 = this.byClassNamePrefix(var2, var1);
         var2 = null;
         if (var3 == null) {
            return null;
         } else {
            var1 = var1.substring(var3.getClassNamePrefix().length());
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
            Integer var4 = this.toInt(var1);
            KindWithArity var5 = var2;
            if (var4 != null) {
               var5 = new KindWithArity(var3, var4);
            }

            return var5;
         }
      }

      public static final class KindWithArity {
         private final int arity;
         private final FunctionClassKind kind;

         public KindWithArity(FunctionClassKind var1, int var2) {
            Intrinsics.checkNotNullParameter(var1, "kind");
            super();
            this.kind = var1;
            this.arity = var2;
         }

         public final FunctionClassKind component1() {
            return this.kind;
         }

         public final int component2() {
            return this.arity;
         }

         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof KindWithArity)) {
               return false;
            } else {
               KindWithArity var2 = (KindWithArity)var1;
               if (this.kind != var2.kind) {
                  return false;
               } else {
                  return this.arity == var2.arity;
               }
            }
         }

         public final FunctionClassKind getKind() {
            return this.kind;
         }

         public int hashCode() {
            return this.kind.hashCode() * 31 + this.arity;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("KindWithArity(kind=");
            var1.append(this.kind);
            var1.append(", arity=");
            var1.append(this.arity);
            var1.append(')');
            return var1.toString();
         }
      }
   }
}
