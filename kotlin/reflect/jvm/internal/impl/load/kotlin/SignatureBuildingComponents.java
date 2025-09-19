package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class SignatureBuildingComponents {
   public static final SignatureBuildingComponents INSTANCE = new SignatureBuildingComponents();

   private SignatureBuildingComponents() {
   }

   private final String escapeClassName(String var1) {
      String var2 = var1;
      if (var1.length() > 1) {
         StringBuilder var3 = new StringBuilder();
         var3.append('L');
         var3.append(var1);
         var3.append(';');
         var2 = var3.toString();
      }

      return var2;
   }

   public final String[] constructors(String... var1) {
      Intrinsics.checkNotNullParameter(var1, "signatures");
      Collection var5 = (Collection)(new ArrayList(var1.length));
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         String var4 = var1[var2];
         StringBuilder var6 = new StringBuilder();
         var6.append("<init>(");
         var6.append(var4);
         var6.append(")V");
         var5.add(var6.toString());
      }

      Object[] var7 = ((Collection)((List)var5)).toArray(new String[0]);
      Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      return (String[])var7;
   }

   public final Set<String> inClass(String var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "internalName");
      Intrinsics.checkNotNullParameter(var2, "signatures");
      Collection var6 = (Collection)(new LinkedHashSet());
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         String var7 = var2[var3];
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append('.');
         var5.append(var7);
         var6.add(var5.toString());
      }

      return (Set)var6;
   }

   public final Set<String> inJavaLang(String var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "signatures");
      return this.inClass(this.javaLang(var1), (String[])Arrays.copyOf(var2, var2.length));
   }

   public final Set<String> inJavaUtil(String var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "signatures");
      return this.inClass(this.javaUtil(var1), (String[])Arrays.copyOf(var2, var2.length));
   }

   public final String javaFunction(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      StringBuilder var2 = new StringBuilder();
      var2.append("java/util/function/");
      var2.append(var1);
      return var2.toString();
   }

   public final String javaLang(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      StringBuilder var2 = new StringBuilder();
      var2.append("java/lang/");
      var2.append(var1);
      return var2.toString();
   }

   public final String javaUtil(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      StringBuilder var2 = new StringBuilder();
      var2.append("java/util/");
      var2.append(var1);
      return var2.toString();
   }

   public final String jvmDescriptor(String var1, List<String> var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "parameters");
      Intrinsics.checkNotNullParameter(var3, "ret");
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append('(');
      var4.append(CollectionsKt.joinToString$default((Iterable)var2, (CharSequence)"", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 30, (Object)null));
      var4.append(')');
      var4.append(this.escapeClassName(var3));
      return var4.toString();
   }

   public final String signature(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "internalName");
      Intrinsics.checkNotNullParameter(var2, "jvmDescriptor");
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append('.');
      var3.append(var2);
      return var3.toString();
   }
}
