package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class ReturnsCheck implements Check {
   private final String description;
   private final String name;
   private final Function1<KotlinBuiltIns, KotlinType> type;

   private ReturnsCheck(String var1, Function1<? super KotlinBuiltIns, ? extends KotlinType> var2) {
      this.name = var1;
      this.type = var2;
      StringBuilder var3 = new StringBuilder();
      var3.append("must return ");
      var3.append(var1);
      this.description = var3.toString();
   }

   // $FF: synthetic method
   public ReturnsCheck(String var1, Function1 var2, DefaultConstructorMarker var3) {
      this(var1, var2);
   }

   public boolean check(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      return Intrinsics.areEqual(var1.getReturnType(), this.type.invoke(DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)var1)));
   }

   public String getDescription() {
      return this.description;
   }

   public String invoke(FunctionDescriptor var1) {
      return Check.DefaultImpls.invoke(this, var1);
   }

   public static final class ReturnsBoolean extends ReturnsCheck {
      public static final ReturnsBoolean INSTANCE = new ReturnsBoolean();

      private ReturnsBoolean() {
         super("Boolean", (Function1)null.INSTANCE, (DefaultConstructorMarker)null);
      }
   }

   public static final class ReturnsInt extends ReturnsCheck {
      public static final ReturnsInt INSTANCE = new ReturnsInt();

      private ReturnsInt() {
         super("Int", (Function1)null.INSTANCE, (DefaultConstructorMarker)null);
      }
   }

   public static final class ReturnsUnit extends ReturnsCheck {
      public static final ReturnsUnit INSTANCE = new ReturnsUnit();

      private ReturnsUnit() {
         super("Unit", (Function1)null.INSTANCE, (DefaultConstructorMarker)null);
      }
   }
}
