package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public class ImplicitClassReceiver implements ImplicitReceiver, ThisClassReceiver {
   private final ClassDescriptor classDescriptor;
   private final ClassDescriptor declarationDescriptor;
   private final ImplicitClassReceiver original;

   public ImplicitClassReceiver(ClassDescriptor var1, ImplicitClassReceiver var2) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      super();
      this.classDescriptor = var1;
      ImplicitClassReceiver var3 = var2;
      if (var2 == null) {
         var3 = this;
      }

      this.original = var3;
      this.declarationDescriptor = var1;
   }

   public boolean equals(Object var1) {
      ClassDescriptor var4 = this.classDescriptor;
      boolean var2 = var1 instanceof ImplicitClassReceiver;
      ClassDescriptor var3 = null;
      ImplicitClassReceiver var5;
      if (var2) {
         var5 = (ImplicitClassReceiver)var1;
      } else {
         var5 = null;
      }

      if (var5 != null) {
         var3 = var5.classDescriptor;
      }

      return Intrinsics.areEqual(var4, var3);
   }

   public final ClassDescriptor getClassDescriptor() {
      return this.classDescriptor;
   }

   public SimpleType getType() {
      SimpleType var1 = this.classDescriptor.getDefaultType();
      Intrinsics.checkNotNullExpressionValue(var1, "classDescriptor.defaultType");
      return var1;
   }

   public int hashCode() {
      return this.classDescriptor.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Class{");
      var1.append(this.getType());
      var1.append('}');
      return var1.toString();
   }
}
