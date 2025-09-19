package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface DescriptorRendererOptions {
   AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy();

   boolean getDebugMode();

   boolean getEnhancedTypes();

   Set<FqName> getExcludedTypeAnnotationClasses();

   void setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy var1);

   void setClassifierNamePolicy(ClassifierNamePolicy var1);

   void setDebugMode(boolean var1);

   void setExcludedTypeAnnotationClasses(Set<FqName> var1);

   void setModifiers(Set<? extends DescriptorRendererModifier> var1);

   void setParameterNameRenderingPolicy(ParameterNameRenderingPolicy var1);

   void setReceiverAfterName(boolean var1);

   void setRenderCompanionObjectName(boolean var1);

   void setStartFromName(boolean var1);

   void setTextFormat(RenderingFormat var1);

   void setVerbose(boolean var1);

   void setWithDefinedIn(boolean var1);

   void setWithoutSuperTypes(boolean var1);

   void setWithoutTypeParameters(boolean var1);

   public static final class DefaultImpls {
      public static boolean getIncludeAnnotationArguments(DescriptorRendererOptions var0) {
         return var0.getAnnotationArgumentsRenderingPolicy().getIncludeAnnotationArguments();
      }

      public static boolean getIncludeEmptyAnnotationArguments(DescriptorRendererOptions var0) {
         return var0.getAnnotationArgumentsRenderingPolicy().getIncludeEmptyAnnotationArguments();
      }
   }
}
