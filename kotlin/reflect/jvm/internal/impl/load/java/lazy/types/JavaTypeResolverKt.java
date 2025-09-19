package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImplKt;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;

public final class JavaTypeResolverKt {
   private static final FqName JAVA_LANG_CLASS_FQ_NAME = new FqName("java.lang.Class");

   // $FF: synthetic method
   public static final FqName access$getJAVA_LANG_CLASS_FQ_NAME$p() {
      return JAVA_LANG_CLASS_FQ_NAME;
   }

   public static final TypeProjection makeStarProjection(TypeParameterDescriptor var0, JavaTypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var0, "typeParameter");
      Intrinsics.checkNotNullParameter(var1, "attr");
      TypeProjection var2;
      if (var1.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE) {
         var2 = (TypeProjection)(new TypeProjectionImpl(StarProjectionImplKt.starProjectionType(var0)));
      } else {
         var2 = (TypeProjection)(new StarProjectionImpl(var0));
      }

      return var2;
   }

   public static final JavaTypeAttributes toAttributes(TypeUsage var0, boolean var1, TypeParameterDescriptor var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Set var3;
      if (var2 != null) {
         var3 = SetsKt.setOf(var2);
      } else {
         var3 = null;
      }

      return new JavaTypeAttributes(var0, (JavaTypeFlexibility)null, var1, var3, (SimpleType)null, 18, (DefaultConstructorMarker)null);
   }

   // $FF: synthetic method
   public static JavaTypeAttributes toAttributes$default(TypeUsage var0, boolean var1, TypeParameterDescriptor var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = false;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      return toAttributes(var0, var1, var2);
   }
}
