package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class CallableId {
   private static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @Deprecated
   private static final Name LOCAL_NAME;
   @Deprecated
   private static final FqName PACKAGE_FQ_NAME_FOR_LOCAL;
   private final Name callableName;
   private final FqName className;
   private final FqName packageName;
   private final FqName pathToLocal;

   static {
      Name var0 = SpecialNames.LOCAL;
      LOCAL_NAME = var0;
      FqName var1 = FqName.topLevel(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "topLevel(LOCAL_NAME)");
      PACKAGE_FQ_NAME_FOR_LOCAL = var1;
   }

   public CallableId(FqName var1, FqName var2, Name var3, FqName var4) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var3, "callableName");
      super();
      this.packageName = var1;
      this.className = var2;
      this.callableName = var3;
      this.pathToLocal = var4;
   }

   // $FF: synthetic method
   public CallableId(FqName var1, FqName var2, Name var3, FqName var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   public CallableId(FqName var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "callableName");
      this(var1, (FqName)null, var2, (FqName)null, 8, (DefaultConstructorMarker)null);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CallableId)) {
         return false;
      } else {
         CallableId var2 = (CallableId)var1;
         if (!Intrinsics.areEqual(this.packageName, var2.packageName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.className, var2.className)) {
            return false;
         } else if (!Intrinsics.areEqual(this.callableName, var2.callableName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.pathToLocal, var2.pathToLocal);
         }
      }
   }

   public int hashCode() {
      int var3 = this.packageName.hashCode();
      FqName var5 = this.className;
      int var2 = 0;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      int var4 = this.callableName.hashCode();
      var5 = this.pathToLocal;
      if (var5 != null) {
         var2 = var5.hashCode();
      }

      return ((var3 * 31 + var1) * 31 + var4) * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      String var2 = this.packageName.asString();
      Intrinsics.checkNotNullExpressionValue(var2, "packageName.asString()");
      var1.append(StringsKt.replace$default(var2, '.', '/', false, 4, (Object)null));
      var1.append("/");
      FqName var4 = this.className;
      if (var4 != null) {
         var1.append(var4);
         var1.append(".");
      }

      var1.append(this.callableName);
      String var3 = var1.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   private static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
