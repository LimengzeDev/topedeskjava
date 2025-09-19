package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class AnnotationDescriptorImpl implements AnnotationDescriptor {
   private final KotlinType annotationType;
   private final SourceElement source;
   private final Map<Name, ConstantValue<?>> valueArguments;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 3 && var0 != 4 && var0 != 5) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 3 && var0 != 4 && var0 != 5) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3 && var0 != 4 && var0 != 5) {
               var3[0] = "annotationType";
            } else {
               var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
            }
         } else {
            var3[0] = "source";
         }
      } else {
         var3[0] = "valueArguments";
      }

      if (var0 != 3) {
         if (var0 != 4) {
            if (var0 != 5) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
            } else {
               var3[1] = "getSource";
            }
         } else {
            var3[1] = "getAllValueArguments";
         }
      } else {
         var3[1] = "getType";
      }

      if (var0 != 3 && var0 != 4 && var0 != 5) {
         var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 3 && var0 != 4 && var0 != 5) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public AnnotationDescriptorImpl(KotlinType var1, Map<Name, ConstantValue<?>> var2, SourceElement var3) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      super();
      this.annotationType = var1;
      this.valueArguments = var2;
      this.source = var3;
   }

   public Map<Name, ConstantValue<?>> getAllValueArguments() {
      Map var1 = this.valueArguments;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public FqName getFqName() {
      return AnnotationDescriptor.DefaultImpls.getFqName(this);
   }

   public SourceElement getSource() {
      SourceElement var1 = this.source;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public KotlinType getType() {
      KotlinType var1 = this.annotationType;
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return var1;
   }

   public String toString() {
      return DescriptorRenderer.FQ_NAMES_IN_TYPES.renderAnnotation(this, (AnnotationUseSiteTarget)null);
   }
}
