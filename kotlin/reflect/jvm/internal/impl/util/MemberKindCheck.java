package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

public abstract class MemberKindCheck implements Check {
   private final String description;

   private MemberKindCheck(String var1) {
      this.description = var1;
   }

   // $FF: synthetic method
   public MemberKindCheck(String var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   public String getDescription() {
      return this.description;
   }

   public String invoke(FunctionDescriptor var1) {
      return Check.DefaultImpls.invoke(this, var1);
   }

   public static final class Member extends MemberKindCheck {
      public static final Member INSTANCE = new Member();

      private Member() {
         super("must be a member function", (DefaultConstructorMarker)null);
      }

      public boolean check(FunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
         boolean var2;
         if (var1.getDispatchReceiverParameter() != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public static final class MemberOrExtension extends MemberKindCheck {
      public static final MemberOrExtension INSTANCE = new MemberOrExtension();

      private MemberOrExtension() {
         super("must be a member or an extension function", (DefaultConstructorMarker)null);
      }

      public boolean check(FunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
         boolean var2;
         if (var1.getDispatchReceiverParameter() == null && var1.getExtensionReceiverParameter() == null) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   }
}
