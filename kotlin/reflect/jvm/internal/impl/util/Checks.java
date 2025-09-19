package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.Regex;

public final class Checks {
   private final Function1<FunctionDescriptor, String> additionalCheck;
   private final Check[] checks;
   private final Name name;
   private final Collection<Name> nameList;
   private final Regex regex;

   public Checks(Collection<Name> var1, Check[] var2, Function1<? super FunctionDescriptor, String> var3) {
      Intrinsics.checkNotNullParameter(var1, "nameList");
      Intrinsics.checkNotNullParameter(var2, "checks");
      Intrinsics.checkNotNullParameter(var3, "additionalChecks");
      this((Name)null, (Regex)null, var1, var3, (Check[])Arrays.copyOf(var2, var2.length));
   }

   // $FF: synthetic method
   public Checks(Collection var1, Check[] var2, Function1 var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = (Function1)null.INSTANCE;
      }

      this(var1, var2, var3);
   }

   private Checks(Name var1, Regex var2, Collection<Name> var3, Function1<? super FunctionDescriptor, String> var4, Check... var5) {
      super();
      this.name = var1;
      this.regex = var2;
      this.nameList = var3;
      this.additionalCheck = var4;
      this.checks = var5;
   }

   public Checks(Name var1, Check[] var2, Function1<? super FunctionDescriptor, String> var3) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "checks");
      Intrinsics.checkNotNullParameter(var3, "additionalChecks");
      this(var1, (Regex)null, (Collection)null, var3, (Check[])Arrays.copyOf(var2, var2.length));
   }

   // $FF: synthetic method
   public Checks(Name var1, Check[] var2, Function1 var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = (Function1)null.INSTANCE;
      }

      this(var1, var2, var3);
   }

   public Checks(Regex var1, Check[] var2, Function1<? super FunctionDescriptor, String> var3) {
      Intrinsics.checkNotNullParameter(var1, "regex");
      Intrinsics.checkNotNullParameter(var2, "checks");
      Intrinsics.checkNotNullParameter(var3, "additionalChecks");
      this((Name)null, var1, (Collection)null, var3, (Check[])Arrays.copyOf(var2, var2.length));
   }

   // $FF: synthetic method
   public Checks(Regex var1, Check[] var2, Function1 var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = (Function1)null.INSTANCE;
      }

      this(var1, var2, var3);
   }

   public final CheckResult checkAll(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      Check[] var5 = this.checks;
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         String var4 = var5[var2].invoke(var1);
         if (var4 != null) {
            return (CheckResult)(new CheckResult.IllegalSignature(var4));
         }
      }

      String var6 = (String)this.additionalCheck.invoke(var1);
      if (var6 != null) {
         return (CheckResult)(new CheckResult.IllegalSignature(var6));
      } else {
         return (CheckResult)CheckResult.SuccessCheck.INSTANCE;
      }
   }

   public final boolean isApplicable(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      if (this.name != null && !Intrinsics.areEqual(var1.getName(), this.name)) {
         return false;
      } else {
         if (this.regex != null) {
            String var2 = var1.getName().asString();
            Intrinsics.checkNotNullExpressionValue(var2, "functionDescriptor.name.asString()");
            CharSequence var3 = (CharSequence)var2;
            if (!this.regex.matches(var3)) {
               return false;
            }
         }

         Collection var4 = this.nameList;
         return var4 == null || var4.contains(var1.getName());
      }
   }
}
