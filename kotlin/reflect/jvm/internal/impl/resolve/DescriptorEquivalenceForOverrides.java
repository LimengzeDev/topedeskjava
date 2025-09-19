package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class DescriptorEquivalenceForOverrides {
   public static final DescriptorEquivalenceForOverrides INSTANCE = new DescriptorEquivalenceForOverrides();

   private DescriptorEquivalenceForOverrides() {
   }

   // $FF: synthetic method
   public static boolean areCallableDescriptorsEquivalent$default(DescriptorEquivalenceForOverrides var0, CallableDescriptor var1, CallableDescriptor var2, boolean var3, boolean var4, boolean var5, KotlinTypeRefiner var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = true;
      }

      if ((var7 & 16) != 0) {
         var5 = false;
      }

      return var0.areCallableDescriptorsEquivalent(var1, var2, var3, var4, var5, var6);
   }

   private final boolean areClassesEquivalent(ClassDescriptor var1, ClassDescriptor var2) {
      return Intrinsics.areEqual(var1.getTypeConstructor(), var2.getTypeConstructor());
   }

   // $FF: synthetic method
   public static boolean areEquivalent$default(DescriptorEquivalenceForOverrides var0, DeclarationDescriptor var1, DeclarationDescriptor var2, boolean var3, boolean var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = true;
      }

      return var0.areEquivalent(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static boolean areTypeParametersEquivalent$default(DescriptorEquivalenceForOverrides var0, TypeParameterDescriptor var1, TypeParameterDescriptor var2, boolean var3, Function2 var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = (Function2)null.INSTANCE;
      }

      return var0.areTypeParametersEquivalent(var1, var2, var3, var4);
   }

   private final boolean ownersEquivalent(DeclarationDescriptor var1, DeclarationDescriptor var2, Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> var3, boolean var4) {
      var1 = var1.getContainingDeclaration();
      var2 = var2.getContainingDeclaration();
      if (!(var1 instanceof CallableMemberDescriptor) && !(var2 instanceof CallableMemberDescriptor)) {
         var4 = areEquivalent$default(this, var1, var2, var4, false, 8, (Object)null);
      } else {
         var4 = (Boolean)var3.invoke(var1, var2);
      }

      return var4;
   }

   private final SourceElement singleSource(CallableDescriptor var1) {
      while(true) {
         if (var1 instanceof CallableMemberDescriptor) {
            CallableMemberDescriptor var2 = (CallableMemberDescriptor)var1;
            if (var2.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
               Collection var3 = var2.getOverriddenDescriptors();
               Intrinsics.checkNotNullExpressionValue(var3, "overriddenDescriptors");
               CallableMemberDescriptor var4 = (CallableMemberDescriptor)CollectionsKt.singleOrNull((Iterable)var3);
               if (var4 != null) {
                  var1 = (CallableDescriptor)var4;
                  continue;
               }

               return null;
            }
         }

         return var1.getSource();
      }
   }

   public final boolean areCallableDescriptorsEquivalent(CallableDescriptor var1, CallableDescriptor var2, boolean var3, boolean var4, boolean var5, KotlinTypeRefiner var6) {
      Intrinsics.checkNotNullParameter(var1, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      Intrinsics.checkNotNullParameter(var6, "kotlinTypeRefiner");
      boolean var8 = Intrinsics.areEqual(var1, var2);
      boolean var7 = true;
      if (var8) {
         return true;
      } else if (!Intrinsics.areEqual(var1.getName(), var2.getName())) {
         return false;
      } else if (var4 && var1 instanceof MemberDescriptor && var2 instanceof MemberDescriptor && ((MemberDescriptor)var1).isExpect() != ((MemberDescriptor)var2).isExpect()) {
         return false;
      } else {
         if (Intrinsics.areEqual(var1.getContainingDeclaration(), var2.getContainingDeclaration())) {
            if (!var3) {
               return false;
            }

            if (!Intrinsics.areEqual(this.singleSource(var1), this.singleSource(var2))) {
               return false;
            }
         }

         DeclarationDescriptor var10 = (DeclarationDescriptor)var1;
         if (!DescriptorUtils.isLocal(var10)) {
            DeclarationDescriptor var9 = (DeclarationDescriptor)var2;
            if (!DescriptorUtils.isLocal(var9)) {
               if (!this.ownersEquivalent(var10, var9, (Function2)null.INSTANCE, var3)) {
                  return false;
               }

               OverridingUtil var11 = OverridingUtil.create(var6, (KotlinTypeChecker.TypeConstructorEquality)(new KotlinTypeChecker.TypeConstructorEquality(var3, var1, var2) {
                  final CallableDescriptor $a;
                  final boolean $allowCopiesFromTheSameDeclaration;
                  final CallableDescriptor $b;

                  {
                     this.$allowCopiesFromTheSameDeclaration = var1;
                     this.$a = var2;
                     this.$b = var3;
                  }

                  public final boolean equals(TypeConstructor var1, TypeConstructor var2) {
                     Intrinsics.checkNotNullParameter(var1, "c1");
                     Intrinsics.checkNotNullParameter(var2, "c2");
                     if (Intrinsics.areEqual(var1, var2)) {
                        return true;
                     } else {
                        ClassifierDescriptor var3 = var1.getDeclarationDescriptor();
                        ClassifierDescriptor var4 = var2.getDeclarationDescriptor();
                        return var3 instanceof TypeParameterDescriptor && var4 instanceof TypeParameterDescriptor ? DescriptorEquivalenceForOverrides.INSTANCE.areTypeParametersEquivalent((TypeParameterDescriptor)var3, (TypeParameterDescriptor)var4, this.$allowCopiesFromTheSameDeclaration, (Function2)(new Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean>(this.$a, this.$b) {
                           final CallableDescriptor $a;
                           final CallableDescriptor $b;

                           {
                              this.$a = var1;
                              this.$b = var2;
                           }

                           public final Boolean invoke(DeclarationDescriptor var1, DeclarationDescriptor var2) {
                              boolean var3;
                              if (Intrinsics.areEqual(var1, this.$a) && Intrinsics.areEqual(var2, this.$b)) {
                                 var3 = true;
                              } else {
                                 var3 = false;
                              }

                              return var3;
                           }
                        })) : false;
                     }
                  }
               }));
               Intrinsics.checkNotNullExpressionValue(var11, "a: CallableDescriptor,\n …= a && y == b }\n        }");
               if (var11.isOverridableBy(var1, var2, (ClassDescriptor)null, var5 ^ true).getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && var11.isOverridableBy(var2, var1, (ClassDescriptor)null, var5 ^ true).getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                  var3 = var7;
               } else {
                  var3 = false;
               }

               return var3;
            }
         }

         return false;
      }
   }

   public final boolean areEquivalent(DeclarationDescriptor var1, DeclarationDescriptor var2, boolean var3, boolean var4) {
      if (var1 instanceof ClassDescriptor && var2 instanceof ClassDescriptor) {
         var3 = this.areClassesEquivalent((ClassDescriptor)var1, (ClassDescriptor)var2);
      } else if (var1 instanceof TypeParameterDescriptor && var2 instanceof TypeParameterDescriptor) {
         var3 = areTypeParametersEquivalent$default(this, (TypeParameterDescriptor)var1, (TypeParameterDescriptor)var2, var3, (Function2)null, 8, (Object)null);
      } else if (var1 instanceof CallableDescriptor && var2 instanceof CallableDescriptor) {
         var3 = areCallableDescriptorsEquivalent$default(this, (CallableDescriptor)var1, (CallableDescriptor)var2, var3, var4, false, (KotlinTypeRefiner)KotlinTypeRefiner.Default.INSTANCE, 16, (Object)null);
      } else if (var1 instanceof PackageFragmentDescriptor && var2 instanceof PackageFragmentDescriptor) {
         var3 = Intrinsics.areEqual(((PackageFragmentDescriptor)var1).getFqName(), ((PackageFragmentDescriptor)var2).getFqName());
      } else {
         var3 = Intrinsics.areEqual(var1, var2);
      }

      return var3;
   }

   public final boolean areTypeParametersEquivalent(TypeParameterDescriptor var1, TypeParameterDescriptor var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      return areTypeParametersEquivalent$default(this, var1, var2, var3, (Function2)null, 8, (Object)null);
   }

   public final boolean areTypeParametersEquivalent(TypeParameterDescriptor var1, TypeParameterDescriptor var2, boolean var3, Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> var4) {
      Intrinsics.checkNotNullParameter(var1, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      Intrinsics.checkNotNullParameter(var4, "equivalentCallables");
      boolean var6 = Intrinsics.areEqual(var1, var2);
      boolean var5 = true;
      if (var6) {
         return true;
      } else if (Intrinsics.areEqual(var1.getContainingDeclaration(), var2.getContainingDeclaration())) {
         return false;
      } else if (!this.ownersEquivalent((DeclarationDescriptor)var1, (DeclarationDescriptor)var2, var4, var3)) {
         return false;
      } else {
         if (var1.getIndex() == var2.getIndex()) {
            var3 = var5;
         } else {
            var3 = false;
         }

         return var3;
      }
   }
}
