package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaArrayAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaArrayAnnotationArgument {
   private final Object[] values;

   public ReflectJavaArrayAnnotationArgument(Name var1, Object[] var2) {
      Intrinsics.checkNotNullParameter(var2, "values");
      super(var1, (DefaultConstructorMarker)null);
      this.values = var2;
   }

   public List<ReflectJavaAnnotationArgument> getElements() {
      Object[] var4 = this.values;
      Collection var5 = (Collection)(new ArrayList(var4.length));
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Object var3 = var4[var1];
         ReflectJavaAnnotationArgument.Factory var6 = ReflectJavaAnnotationArgument.Factory;
         Intrinsics.checkNotNull(var3);
         var5.add(var6.create(var3, (Name)null));
      }

      return (List)var5;
   }
}
