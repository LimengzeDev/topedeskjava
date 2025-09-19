package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;

public final class ReflectJavaField extends ReflectJavaMember implements JavaField {
   private final Field member;

   public ReflectJavaField(Field var1) {
      Intrinsics.checkNotNullParameter(var1, "member");
      super();
      this.member = var1;
   }

   public boolean getHasConstantNotNullInitializer() {
      return false;
   }

   public Field getMember() {
      return this.member;
   }

   public ReflectJavaType getType() {
      ReflectJavaType.Factory var1 = ReflectJavaType.Factory;
      Type var2 = this.getMember().getGenericType();
      Intrinsics.checkNotNullExpressionValue(var2, "member.genericType");
      return var1.create(var2);
   }

   public boolean isEnumEntry() {
      return this.getMember().isEnumConstant();
   }
}
