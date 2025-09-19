package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;

public final class ReflectJavaRecordComponent extends ReflectJavaMember implements JavaRecordComponent {
   private final Object recordComponent;

   public ReflectJavaRecordComponent(Object var1) {
      Intrinsics.checkNotNullParameter(var1, "recordComponent");
      super();
      this.recordComponent = var1;
   }

   public Member getMember() {
      Method var1 = Java16RecordComponentsLoader.INSTANCE.loadGetAccessor(this.recordComponent);
      if (var1 != null) {
         return (Member)var1;
      } else {
         throw new NoSuchMethodError("Can't find `getAccessor` method");
      }
   }

   public JavaType getType() {
      Class var1 = Java16RecordComponentsLoader.INSTANCE.loadGetType(this.recordComponent);
      if (var1 != null) {
         return (JavaType)(new ReflectJavaClassifierType((Type)var1));
      } else {
         throw new NoSuchMethodError("Can't find `getType` method");
      }
   }

   public boolean isVararg() {
      return false;
   }
}
