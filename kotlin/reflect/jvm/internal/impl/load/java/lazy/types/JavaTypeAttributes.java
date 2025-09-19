package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class JavaTypeAttributes {
   private final SimpleType defaultType;
   private final JavaTypeFlexibility flexibility;
   private final TypeUsage howThisTypeIsUsed;
   private final boolean isForAnnotationParameter;
   private final Set<TypeParameterDescriptor> visitedTypeParameters;

   public JavaTypeAttributes(TypeUsage var1, JavaTypeFlexibility var2, boolean var3, Set<? extends TypeParameterDescriptor> var4, SimpleType var5) {
      Intrinsics.checkNotNullParameter(var1, "howThisTypeIsUsed");
      Intrinsics.checkNotNullParameter(var2, "flexibility");
      super();
      this.howThisTypeIsUsed = var1;
      this.flexibility = var2;
      this.isForAnnotationParameter = var3;
      this.visitedTypeParameters = var4;
      this.defaultType = var5;
   }

   // $FF: synthetic method
   public JavaTypeAttributes(TypeUsage var1, JavaTypeFlexibility var2, boolean var3, Set var4, SimpleType var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 2) != 0) {
         var2 = JavaTypeFlexibility.INFLEXIBLE;
      }

      if ((var6 & 4) != 0) {
         var3 = false;
      }

      if ((var6 & 8) != 0) {
         var4 = null;
      }

      if ((var6 & 16) != 0) {
         var5 = null;
      }

      this(var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static JavaTypeAttributes copy$default(JavaTypeAttributes var0, TypeUsage var1, JavaTypeFlexibility var2, boolean var3, Set var4, SimpleType var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.howThisTypeIsUsed;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.flexibility;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.isForAnnotationParameter;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.visitedTypeParameters;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.defaultType;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   public final JavaTypeAttributes copy(TypeUsage var1, JavaTypeFlexibility var2, boolean var3, Set<? extends TypeParameterDescriptor> var4, SimpleType var5) {
      Intrinsics.checkNotNullParameter(var1, "howThisTypeIsUsed");
      Intrinsics.checkNotNullParameter(var2, "flexibility");
      return new JavaTypeAttributes(var1, var2, var3, var4, var5);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof JavaTypeAttributes)) {
         return false;
      } else {
         JavaTypeAttributes var2 = (JavaTypeAttributes)var1;
         if (this.howThisTypeIsUsed != var2.howThisTypeIsUsed) {
            return false;
         } else if (this.flexibility != var2.flexibility) {
            return false;
         } else if (this.isForAnnotationParameter != var2.isForAnnotationParameter) {
            return false;
         } else if (!Intrinsics.areEqual(this.visitedTypeParameters, var2.visitedTypeParameters)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.defaultType, var2.defaultType);
         }
      }
   }

   public final SimpleType getDefaultType() {
      return this.defaultType;
   }

   public final JavaTypeFlexibility getFlexibility() {
      return this.flexibility;
   }

   public final TypeUsage getHowThisTypeIsUsed() {
      return this.howThisTypeIsUsed;
   }

   public final Set<TypeParameterDescriptor> getVisitedTypeParameters() {
      return this.visitedTypeParameters;
   }

   public int hashCode() {
      int var4 = this.howThisTypeIsUsed.hashCode();
      int var5 = this.flexibility.hashCode();
      int var2 = this.isForAnnotationParameter;
      byte var1 = (byte)var2;
      if (var2 != 0) {
         var1 = 1;
      }

      Set var6 = this.visitedTypeParameters;
      int var3 = 0;
      if (var6 == null) {
         var2 = 0;
      } else {
         var2 = var6.hashCode();
      }

      SimpleType var7 = this.defaultType;
      if (var7 != null) {
         var3 = var7.hashCode();
      }

      return (((var4 * 31 + var5) * 31 + var1) * 31 + var2) * 31 + var3;
   }

   public final boolean isForAnnotationParameter() {
      return this.isForAnnotationParameter;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JavaTypeAttributes(howThisTypeIsUsed=");
      var1.append(this.howThisTypeIsUsed);
      var1.append(", flexibility=");
      var1.append(this.flexibility);
      var1.append(", isForAnnotationParameter=");
      var1.append(this.isForAnnotationParameter);
      var1.append(", visitedTypeParameters=");
      var1.append(this.visitedTypeParameters);
      var1.append(", defaultType=");
      var1.append(this.defaultType);
      var1.append(')');
      return var1.toString();
   }

   public final JavaTypeAttributes withDefaultType(SimpleType var1) {
      return copy$default(this, (TypeUsage)null, (JavaTypeFlexibility)null, false, (Set)null, var1, 15, (Object)null);
   }

   public final JavaTypeAttributes withFlexibility(JavaTypeFlexibility var1) {
      Intrinsics.checkNotNullParameter(var1, "flexibility");
      return copy$default(this, (TypeUsage)null, var1, false, (Set)null, (SimpleType)null, 29, (Object)null);
   }

   public final JavaTypeAttributes withNewVisitedTypeParameter(TypeParameterDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      Set var2 = this.visitedTypeParameters;
      Set var3;
      if (var2 != null) {
         var3 = SetsKt.plus(var2, var1);
      } else {
         var3 = SetsKt.setOf(var1);
      }

      return copy$default(this, (TypeUsage)null, (JavaTypeFlexibility)null, false, var3, (SimpleType)null, 23, (Object)null);
   }
}
