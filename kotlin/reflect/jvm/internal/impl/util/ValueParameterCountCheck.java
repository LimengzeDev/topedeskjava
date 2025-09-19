package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

public abstract class ValueParameterCountCheck implements Check {
   private final String description;

   private ValueParameterCountCheck(String var1) {
      this.description = var1;
   }

   // $FF: synthetic method
   public ValueParameterCountCheck(String var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   public String getDescription() {
      return this.description;
   }

   public String invoke(FunctionDescriptor var1) {
      return Check.DefaultImpls.invoke(this, var1);
   }

   public static final class AtLeast extends ValueParameterCountCheck {
      private final int n;

      public AtLeast(int var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append("must have at least ");
         var3.append(var1);
         var3.append(" value parameter");
         String var2;
         if (var1 > 1) {
            var2 = "s";
         } else {
            var2 = "";
         }

         var3.append(var2);
         super(var3.toString(), (DefaultConstructorMarker)null);
         this.n = var1;
      }

      public boolean check(FunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
         boolean var2;
         if (var1.getValueParameters().size() >= this.n) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public static final class Equals extends ValueParameterCountCheck {
      private final int n;

      public Equals(int var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("must have exactly ");
         var2.append(var1);
         var2.append(" value parameters");
         super(var2.toString(), (DefaultConstructorMarker)null);
         this.n = var1;
      }

      public boolean check(FunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
         boolean var2;
         if (var1.getValueParameters().size() == this.n) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public static final class NoValueParameters extends ValueParameterCountCheck {
      public static final NoValueParameters INSTANCE = new NoValueParameters();

      private NoValueParameters() {
         super("must have no value parameters", (DefaultConstructorMarker)null);
      }

      public boolean check(FunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
         return var1.getValueParameters().isEmpty();
      }
   }

   public static final class SingleValueParameter extends ValueParameterCountCheck {
      public static final SingleValueParameter INSTANCE = new SingleValueParameter();

      private SingleValueParameter() {
         super("must have a single value parameter", (DefaultConstructorMarker)null);
      }

      public boolean check(FunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
         int var2 = var1.getValueParameters().size();
         boolean var3 = true;
         if (var2 != 1) {
            var3 = false;
         }

         return var3;
      }
   }
}
