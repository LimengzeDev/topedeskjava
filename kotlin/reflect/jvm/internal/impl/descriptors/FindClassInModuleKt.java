package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.sequences.SequencesKt;

public final class FindClassInModuleKt {
   public static final ClassDescriptor findClassAcrossModuleDependencies(ModuleDescriptor var0, ClassId var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      ClassifierDescriptor var2 = findClassifierAcrossModuleDependencies(var0, var1);
      ClassDescriptor var3;
      if (var2 instanceof ClassDescriptor) {
         var3 = (ClassDescriptor)var2;
      } else {
         var3 = null;
      }

      return var3;
   }

   public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(ModuleDescriptor var0, ClassId var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      ModuleDescriptor var3 = ResolutionAnchorProviderKt.getResolutionAnchorIfAny(var0);
      Object var4 = null;
      FqName var2;
      List var6;
      ClassifierDescriptor var7;
      MemberScope var8;
      Name var9;
      ClassifierDescriptor var10;
      PackageViewDescriptor var11;
      ClassDescriptor var12;
      Object var13;
      Iterator var14;
      if (var3 == null) {
         var2 = var1.getPackageFqName();
         Intrinsics.checkNotNullExpressionValue(var2, "classId.packageFqName");
         var11 = var0.getPackage(var2);
         var6 = var1.getRelativeClassName().pathSegments();
         Intrinsics.checkNotNullExpressionValue(var6, "classId.relativeClassName.pathSegments()");
         var8 = var11.getMemberScope();
         var13 = CollectionsKt.first(var6);
         Intrinsics.checkNotNullExpressionValue(var13, "segments.first()");
         var10 = var8.getContributedClassifier((Name)var13, (LookupLocation)NoLookupLocation.FROM_DESERIALIZATION);
         if (var10 == null) {
            var7 = (ClassifierDescriptor)var4;
         } else {
            var14 = var6.subList(1, var6.size()).iterator();

            while(true) {
               var7 = var10;
               if (!var14.hasNext()) {
                  break;
               }

               var9 = (Name)var14.next();
               if (!(var10 instanceof ClassDescriptor)) {
                  var7 = (ClassifierDescriptor)var4;
                  break;
               }

               var8 = ((ClassDescriptor)var10).getUnsubstitutedInnerClassesScope();
               Intrinsics.checkNotNullExpressionValue(var9, "name");
               var7 = var8.getContributedClassifier(var9, (LookupLocation)NoLookupLocation.FROM_DESERIALIZATION);
               if (var7 instanceof ClassDescriptor) {
                  var12 = (ClassDescriptor)var7;
               } else {
                  var12 = null;
               }

               var7 = (ClassifierDescriptor)var4;
               if (var12 == null) {
                  break;
               }

               var10 = (ClassifierDescriptor)var12;
            }
         }
      } else {
         ClassifierDescriptor var16;
         label69: {
            var2 = var1.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(var2, "classId.packageFqName");
            var11 = var3.getPackage(var2);
            List var15 = var1.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(var15, "classId.relativeClassName.pathSegments()");
            MemberScope var5 = var11.getMemberScope();
            var13 = CollectionsKt.first(var15);
            Intrinsics.checkNotNullExpressionValue(var13, "segments.first()");
            ClassifierDescriptor var18 = var5.getContributedClassifier((Name)var13, (LookupLocation)NoLookupLocation.FROM_DESERIALIZATION);
            if (var18 != null) {
               Iterator var20 = var15.subList(1, var15.size()).iterator();

               while(true) {
                  var16 = var18;
                  if (!var20.hasNext()) {
                     break label69;
                  }

                  Name var17 = (Name)var20.next();
                  if (!(var18 instanceof ClassDescriptor)) {
                     break;
                  }

                  MemberScope var19 = ((ClassDescriptor)var18).getUnsubstitutedInnerClassesScope();
                  Intrinsics.checkNotNullExpressionValue(var17, "name");
                  var18 = var19.getContributedClassifier(var17, (LookupLocation)NoLookupLocation.FROM_DESERIALIZATION);
                  ClassDescriptor var21;
                  if (var18 instanceof ClassDescriptor) {
                     var21 = (ClassDescriptor)var18;
                  } else {
                     var21 = null;
                  }

                  if (var21 == null) {
                     break;
                  }

                  var18 = (ClassifierDescriptor)var21;
               }
            }

            var16 = null;
         }

         if (var16 == null) {
            var2 = var1.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(var2, "classId.packageFqName");
            var11 = var0.getPackage(var2);
            var6 = var1.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(var6, "classId.relativeClassName.pathSegments()");
            var8 = var11.getMemberScope();
            var13 = CollectionsKt.first(var6);
            Intrinsics.checkNotNullExpressionValue(var13, "segments.first()");
            var10 = var8.getContributedClassifier((Name)var13, (LookupLocation)NoLookupLocation.FROM_DESERIALIZATION);
            if (var10 == null) {
               var7 = (ClassifierDescriptor)var4;
            } else {
               var14 = var6.subList(1, var6.size()).iterator();

               while(true) {
                  var7 = var10;
                  if (!var14.hasNext()) {
                     break;
                  }

                  var9 = (Name)var14.next();
                  if (!(var10 instanceof ClassDescriptor)) {
                     var7 = (ClassifierDescriptor)var4;
                     break;
                  }

                  var8 = ((ClassDescriptor)var10).getUnsubstitutedInnerClassesScope();
                  Intrinsics.checkNotNullExpressionValue(var9, "name");
                  var7 = var8.getContributedClassifier(var9, (LookupLocation)NoLookupLocation.FROM_DESERIALIZATION);
                  if (var7 instanceof ClassDescriptor) {
                     var12 = (ClassDescriptor)var7;
                  } else {
                     var12 = null;
                  }

                  var7 = (ClassifierDescriptor)var4;
                  if (var12 == null) {
                     break;
                  }

                  var10 = (ClassifierDescriptor)var12;
               }
            }
         } else {
            var7 = var16;
         }
      }

      return var7;
   }

   public static final ClassDescriptor findNonGenericClassAcrossDependencies(ModuleDescriptor var0, ClassId var1, NotFoundClasses var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      ClassDescriptor var3 = findClassAcrossModuleDependencies(var0, var1);
      return var3 != null ? var3 : var2.getClass(var1, SequencesKt.toList(SequencesKt.map(SequencesKt.generateSequence(var1, (Function1)null.INSTANCE), (Function1)null.INSTANCE)));
   }

   public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(ModuleDescriptor var0, ClassId var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      ClassifierDescriptor var2 = findClassifierAcrossModuleDependencies(var0, var1);
      TypeAliasDescriptor var3;
      if (var2 instanceof TypeAliasDescriptor) {
         var3 = (TypeAliasDescriptor)var2;
      } else {
         var3 = null;
      }

      return var3;
   }
}
