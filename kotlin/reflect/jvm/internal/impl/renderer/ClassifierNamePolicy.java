package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

public interface ClassifierNamePolicy {
   String renderClassifier(ClassifierDescriptor var1, DescriptorRenderer var2);

   public static final class FULLY_QUALIFIED implements ClassifierNamePolicy {
      public static final FULLY_QUALIFIED INSTANCE = new FULLY_QUALIFIED();

      private FULLY_QUALIFIED() {
      }

      public String renderClassifier(ClassifierDescriptor var1, DescriptorRenderer var2) {
         Intrinsics.checkNotNullParameter(var1, "classifier");
         Intrinsics.checkNotNullParameter(var2, "renderer");
         if (var1 instanceof TypeParameterDescriptor) {
            Name var4 = ((TypeParameterDescriptor)var1).getName();
            Intrinsics.checkNotNullExpressionValue(var4, "classifier.name");
            return var2.renderName(var4, false);
         } else {
            FqNameUnsafe var3 = DescriptorUtils.getFqName((DeclarationDescriptor)var1);
            Intrinsics.checkNotNullExpressionValue(var3, "getFqName(classifier)");
            return var2.renderFqName(var3);
         }
      }
   }

   public static final class SHORT implements ClassifierNamePolicy {
      public static final SHORT INSTANCE = new SHORT();

      private SHORT() {
      }

      public String renderClassifier(ClassifierDescriptor var1, DescriptorRenderer var2) {
         Intrinsics.checkNotNullParameter(var1, "classifier");
         Intrinsics.checkNotNullParameter(var2, "renderer");
         if (var1 instanceof TypeParameterDescriptor) {
            Name var5 = ((TypeParameterDescriptor)var1).getName();
            Intrinsics.checkNotNullExpressionValue(var5, "classifier.name");
            return var2.renderName(var5, false);
         } else {
            ArrayList var3 = new ArrayList();
            DeclarationDescriptor var4 = (DeclarationDescriptor)var1;

            DeclarationDescriptor var6;
            do {
               var3.add(var4.getName());
               var6 = var4.getContainingDeclaration();
               var4 = var6;
            } while(var6 instanceof ClassDescriptor);

            return RenderingUtilsKt.renderFqName(CollectionsKt.asReversedMutable((List)var3));
         }
      }
   }

   public static final class SOURCE_CODE_QUALIFIED implements ClassifierNamePolicy {
      public static final SOURCE_CODE_QUALIFIED INSTANCE = new SOURCE_CODE_QUALIFIED();

      private SOURCE_CODE_QUALIFIED() {
      }

      private final String qualifiedNameForSourceCode(ClassifierDescriptor var1) {
         Name var2 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var2, "descriptor.name");
         String var6 = RenderingUtilsKt.render(var2);
         if (var1 instanceof TypeParameterDescriptor) {
            return var6;
         } else {
            DeclarationDescriptor var4 = var1.getContainingDeclaration();
            Intrinsics.checkNotNullExpressionValue(var4, "descriptor.containingDeclaration");
            String var3 = this.qualifierName(var4);
            String var5 = var6;
            if (var3 != null) {
               var5 = var6;
               if (!Intrinsics.areEqual(var3, "")) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var3);
                  var7.append('.');
                  var7.append(var6);
                  var5 = var7.toString();
               }
            }

            return var5;
         }
      }

      private final String qualifierName(DeclarationDescriptor var1) {
         String var2;
         if (var1 instanceof ClassDescriptor) {
            var2 = this.qualifiedNameForSourceCode((ClassifierDescriptor)var1);
         } else if (var1 instanceof PackageFragmentDescriptor) {
            FqNameUnsafe var3 = ((PackageFragmentDescriptor)var1).getFqName().toUnsafe();
            Intrinsics.checkNotNullExpressionValue(var3, "descriptor.fqName.toUnsafe()");
            var2 = RenderingUtilsKt.render(var3);
         } else {
            var2 = null;
         }

         return var2;
      }

      public String renderClassifier(ClassifierDescriptor var1, DescriptorRenderer var2) {
         Intrinsics.checkNotNullParameter(var1, "classifier");
         Intrinsics.checkNotNullParameter(var2, "renderer");
         return this.qualifiedNameForSourceCode(var1);
      }
   }
}
