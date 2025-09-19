package com.squareup.kotlinpoet;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0017\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bB\u001f\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\fB\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fB\u0017\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u0010B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u0011J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J?\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0015\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&J\u0013\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\u0006\u0010+\u001a\u00020,J\b\u0010-\u001a\u00020\u0003H\u0016R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006/"},
   d2 = {"Lcom/squareup/kotlinpoet/MemberName;", "", "packageName", "", "simpleName", "(Ljava/lang/String;Ljava/lang/String;)V", "isExtension", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "enclosingClassName", "Lcom/squareup/kotlinpoet/ClassName;", "(Lcom/squareup/kotlinpoet/ClassName;Ljava/lang/String;)V", "(Lcom/squareup/kotlinpoet/ClassName;Ljava/lang/String;Z)V", "operator", "Lcom/squareup/kotlinpoet/KOperator;", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/KOperator;)V", "(Lcom/squareup/kotlinpoet/ClassName;Lcom/squareup/kotlinpoet/KOperator;)V", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/ClassName;Ljava/lang/String;Lcom/squareup/kotlinpoet/KOperator;Z)V", "canonicalName", "getCanonicalName", "()Ljava/lang/String;", "getEnclosingClassName", "()Lcom/squareup/kotlinpoet/ClassName;", "()Z", "getOperator", "()Lcom/squareup/kotlinpoet/KOperator;", "getPackageName", "getSimpleName", "component1", "component2", "component3", "component4", "component5", "copy", "emit", "", "out", "Lcom/squareup/kotlinpoet/CodeWriter;", "emit$kotlinpoet", "equals", "other", "hashCode", "", "reference", "Lcom/squareup/kotlinpoet/CodeBlock;", "toString", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class MemberName {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final String canonicalName;
   private final ClassName enclosingClassName;
   private final boolean isExtension;
   private final KOperator operator;
   private final String packageName;
   private final String simpleName;

   public MemberName(ClassName var1, KOperator var2) {
      Intrinsics.checkNotNullParameter(var1, "enclosingClassName");
      Intrinsics.checkNotNullParameter(var2, "operator");
      this(var1.getPackageName(), var1, var2.getFunctionName$kotlinpoet(), var2, false, 16, (DefaultConstructorMarker)null);
   }

   public MemberName(ClassName var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "enclosingClassName");
      Intrinsics.checkNotNullParameter(var2, "simpleName");
      this(var1.getPackageName(), var1, var2, (KOperator)null, false, 24, (DefaultConstructorMarker)null);
   }

   public MemberName(ClassName var1, String var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "enclosingClassName");
      Intrinsics.checkNotNullParameter(var2, "simpleName");
      this(var1.getPackageName(), var1, var2, (KOperator)null, var3);
   }

   public MemberName(String var1, ClassName var2, String var3, KOperator var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var3, "simpleName");
      super();
      this.packageName = var1;
      this.enclosingClassName = var2;
      this.simpleName = var3;
      this.operator = var4;
      this.isExtension = var5;
      StringBuilder var6 = new StringBuilder();
      if (var2 != null) {
         var6.append(var2.getCanonicalName());
         var6.append('.');
      } else if (StringsKt.isBlank((CharSequence)var1) ^ true) {
         var6.append(var1);
         var6.append('.');
      }

      var6.append(var3);
      var1 = var6.toString();
      Intrinsics.checkNotNullExpressionValue(var1, "StringBuilder().apply(builderAction).toString()");
      this.canonicalName = var1;
   }

   // $FF: synthetic method
   public MemberName(String var1, ClassName var2, String var3, KOperator var4, boolean var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = false;
      }

      this(var1, var2, var3, var4, var5);
   }

   public MemberName(String var1, KOperator var2) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "operator");
      this(var1, (ClassName)null, var2.getFunctionName$kotlinpoet(), var2, false, 16, (DefaultConstructorMarker)null);
   }

   public MemberName(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "simpleName");
      this(var1, (ClassName)null, var2, (KOperator)null, false, 24, (DefaultConstructorMarker)null);
   }

   public MemberName(String var1, String var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "simpleName");
      this(var1, (ClassName)null, var2, (KOperator)null, var3);
   }

   // $FF: synthetic method
   public static MemberName copy$default(MemberName var0, String var1, ClassName var2, String var3, KOperator var4, boolean var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.packageName;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.enclosingClassName;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.simpleName;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.operator;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.isExtension;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @JvmStatic
   public static final MemberName get(Class<?> var0, String var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final MemberName get(KClass<?> var0, String var1) {
      return Companion.get(var0, var1);
   }

   // $FF: synthetic method
   @JvmStatic
   public static final MemberName member(ClassName var0, String var1) {
      return Companion.member(var0, var1);
   }

   public final String component1() {
      return this.packageName;
   }

   public final ClassName component2() {
      return this.enclosingClassName;
   }

   public final String component3() {
      return this.simpleName;
   }

   public final KOperator component4() {
      return this.operator;
   }

   public final boolean component5() {
      return this.isExtension;
   }

   public final MemberName copy(String var1, ClassName var2, String var3, KOperator var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var3, "simpleName");
      return new MemberName(var1, var2, var3, var4, var5);
   }

   public final void emit$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "out");
      if (this.operator == null) {
         CodeWriter.emit$default(var1, UtilKt.escapeSegmentsIfNecessary$default(var1.lookupName(this), '\u0000', 1, (Object)null), false, 2, (Object)null);
      } else {
         var1.lookupName(this);
         CodeWriter.emit$default(var1, this.operator.getOperator$kotlinpoet(), false, 2, (Object)null);
      }

   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MemberName)) {
         return false;
      } else {
         MemberName var2 = (MemberName)var1;
         if (!Intrinsics.areEqual(this.packageName, var2.packageName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.enclosingClassName, var2.enclosingClassName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.simpleName, var2.simpleName)) {
            return false;
         } else if (this.operator != var2.operator) {
            return false;
         } else {
            return this.isExtension == var2.isExtension;
         }
      }
   }

   public final String getCanonicalName() {
      return this.canonicalName;
   }

   public final ClassName getEnclosingClassName() {
      return this.enclosingClassName;
   }

   public final KOperator getOperator() {
      return this.operator;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final String getSimpleName() {
      return this.simpleName;
   }

   public int hashCode() {
      int var5 = this.packageName.hashCode();
      ClassName var7 = this.enclosingClassName;
      int var2 = 0;
      int var1;
      if (var7 == null) {
         var1 = 0;
      } else {
         var1 = var7.hashCode();
      }

      int var6 = this.simpleName.hashCode();
      KOperator var8 = this.operator;
      if (var8 != null) {
         var2 = var8.hashCode();
      }

      byte var4 = this.isExtension;
      byte var3 = var4;
      if (var4 != 0) {
         var3 = 1;
      }

      return (((var5 * 31 + var1) * 31 + var6) * 31 + var2) * 31 + var3;
   }

   public final boolean isExtension() {
      return this.isExtension;
   }

   public final CodeBlock reference() {
      CodeBlock var1;
      if (this.enclosingClassName == null) {
         var1 = CodeBlock.Companion.of("::%M", this);
      } else {
         var1 = CodeBlock.Companion.of("%T::%N", this.enclosingClassName, this.simpleName);
      }

      return var1;
   }

   public String toString() {
      return this.canonicalName;
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0087\bJ\u001d\u0010\u0003\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\tJ\u001d\u0010\u0003\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\t¨\u0006\u000b"},
      d2 = {"Lcom/squareup/kotlinpoet/MemberName$Companion;", "", "()V", "member", "Lcom/squareup/kotlinpoet/MemberName;", "Lcom/squareup/kotlinpoet/ClassName;", "simpleName", "", "Ljava/lang/Class;", "get", "Lkotlin/reflect/KClass;", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final MemberName get(Class<?> var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "simpleName");
         return new MemberName(ClassNames.get(var1), var2);
      }

      @JvmStatic
      public final MemberName get(KClass<?> var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "simpleName");
         return new MemberName(ClassNames.get(var1), var2);
      }

      // $FF: synthetic method
      @JvmStatic
      public final MemberName member(ClassName var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "simpleName");
         return new MemberName(var1, var2);
      }
   }
}
