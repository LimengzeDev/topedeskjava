package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.DeprecationCausedByFunctionNInfo;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DescriptorBasedDeprecationInfoKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class SignatureEnhancement {
   private final JavaTypeEnhancement typeEnhancement;

   public SignatureEnhancement(JavaTypeEnhancement var1) {
      Intrinsics.checkNotNullParameter(var1, "typeEnhancement");
      super();
      this.typeEnhancement = var1;
   }

   private final boolean containsFunctionN(KotlinType var1) {
      return TypeUtils.contains(var1, (Function1)null.INSTANCE);
   }

   private final KotlinType enhance(CallableMemberDescriptor var1, Annotated var2, boolean var3, LazyJavaResolverContext var4, AnnotationQualifierApplicabilityType var5, TypeEnhancementInfo var6, boolean var7, Function1<? super CallableMemberDescriptor, ? extends KotlinType> var8) {
      SignatureParts var12 = new SignatureParts(var2, var3, var4, var5, false, 16, (DefaultConstructorMarker)null);
      KotlinType var11 = (KotlinType)var8.invoke(var1);
      Collection var10 = var1.getOverriddenDescriptors();
      Intrinsics.checkNotNullExpressionValue(var10, "overriddenDescriptors");
      Iterable var13 = (Iterable)var10;
      var10 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var13, 10)));
      Iterator var14 = var13.iterator();

      while(var14.hasNext()) {
         CallableMemberDescriptor var9 = (CallableMemberDescriptor)var14.next();
         Intrinsics.checkNotNullExpressionValue(var9, "it");
         var10.add((KotlinType)var8.invoke(var9));
      }

      return this.enhance(var12, var11, (List)var10, var6, var7);
   }

   private final KotlinType enhance(SignatureParts var1, KotlinType var2, List<? extends KotlinType> var3, TypeEnhancementInfo var4, boolean var5) {
      return this.typeEnhancement.enhance(var2, var1.computeIndexedQualifiers((KotlinTypeMarker)var2, (Iterable)var3, var4, var5), var1.getSkipRawTypeArguments());
   }

   // $FF: synthetic method
   static KotlinType enhance$default(SignatureEnhancement var0, CallableMemberDescriptor var1, Annotated var2, boolean var3, LazyJavaResolverContext var4, AnnotationQualifierApplicabilityType var5, TypeEnhancementInfo var6, boolean var7, Function1 var8, int var9, Object var10) {
      if ((var9 & 32) != 0) {
         var7 = false;
      }

      return var0.enhance(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   static KotlinType enhance$default(SignatureEnhancement var0, SignatureParts var1, KotlinType var2, List var3, TypeEnhancementInfo var4, boolean var5, int var6, Object var7) {
      if ((var6 & 4) != 0) {
         var4 = null;
      }

      if ((var6 & 8) != 0) {
         var5 = false;
      }

      return var0.enhance(var1, var2, var3, var4, var5);
   }

   private final <D extends CallableMemberDescriptor> D enhanceSignature(D var1, LazyJavaResolverContext var2) {
      if (!(var1 instanceof JavaCallableMemberDescriptor)) {
         return var1;
      } else {
         JavaCallableMemberDescriptor var10 = (JavaCallableMemberDescriptor)var1;
         CallableMemberDescriptor.Kind var6 = var10.getKind();
         CallableMemberDescriptor.Kind var7 = CallableMemberDescriptor.Kind.FAKE_OVERRIDE;
         boolean var4 = true;
         if (var6 == var7 && var10.getOriginal().getOverriddenDescriptors().size() == 1) {
            return var1;
         } else {
            boolean var3;
            LazyJavaResolverContext var11;
            CallableMemberDescriptor var30;
            label223: {
               var11 = ContextKt.copyWithNewDefaultTypeQualifiers(var2, this.getDefaultAnnotations(var1, var2));
               if (var1 instanceof JavaPropertyDescriptor) {
                  JavaPropertyDescriptor var28 = (JavaPropertyDescriptor)var1;
                  PropertyGetterDescriptorImpl var24 = var28.getGetter();
                  if (var24 != null && !var24.isDefault()) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (var3) {
                     var24 = var28.getGetter();
                     Intrinsics.checkNotNull(var24);
                     var30 = (CallableMemberDescriptor)var24;
                     break label223;
                  }
               }

               var30 = var1;
            }

            KotlinType var36;
            if (var10.getExtensionReceiverParameter() != null) {
               CallableMemberDescriptor var26;
               if (!(var30 instanceof FunctionDescriptor)) {
                  var26 = null;
               } else {
                  var26 = var30;
               }

               FunctionDescriptor var31 = (FunctionDescriptor)var26;
               ValueParameterDescriptor var32;
               if (var31 != null) {
                  var32 = (ValueParameterDescriptor)var31.getUserData(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER);
               } else {
                  var32 = null;
               }

               var36 = this.enhanceValueParameter(var1, var32, var11, (TypeEnhancementInfo)null, false, (Function1)null.INSTANCE);
            } else {
               var36 = null;
            }

            JavaMethodDescriptor var8;
            if (var1 instanceof JavaMethodDescriptor) {
               var8 = (JavaMethodDescriptor)var1;
            } else {
               var8 = null;
            }

            PredefinedFunctionEnhancementInfo var37;
            label212: {
               if (var8 != null) {
                  SignatureBuildingComponents var12 = SignatureBuildingComponents.INSTANCE;
                  DeclarationDescriptor var9 = var8.getContainingDeclaration();
                  Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                  String var33 = MethodSignatureBuildingUtilsKt.signature(var12, (ClassDescriptor)var9, MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)var8, false, false, 3, (Object)null));
                  if (var33 != null) {
                     var37 = (PredefinedFunctionEnhancementInfo)PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE().get(var33);
                     break label212;
                  }
               }

               var37 = null;
            }

            if (var37 != null) {
               var37.getParametersInfo().size();
               var10.getValueParameters().size();
            }

            boolean var5;
            if ((UtilsKt.isJspecifyEnabledInStrictMode(var2.getComponents().getJavaTypeEnhancementState()) || var11.getComponents().getSettings().getIgnoreNullabilityForErasedValueParameters()) && UtilsKt.hasErasedValueParameters(var1)) {
               var5 = true;
            } else {
               var5 = false;
            }

            List var16 = var30.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var16, "annotationOwnerForMember.valueParameters");
            Iterable var38 = (Iterable)var16;
            Collection var17 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var38, 10)));

            ValueParameterDescriptor var13;
            List var39;
            TypeEnhancementInfo var40;
            for(Iterator var50 = var38.iterator(); var50.hasNext(); var17.add(this.enhanceValueParameter(var1, var13, var11, var40, var5, (Function1)(new Function1<CallableMemberDescriptor, KotlinType>(var13) {
               final ValueParameterDescriptor $p;

               {
                  this.$p = var1;
               }

               public final KotlinType invoke(CallableMemberDescriptor var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  KotlinType var2 = ((ValueParameterDescriptor)var1.getValueParameters().get(this.$p.getIndex())).getType();
                  Intrinsics.checkNotNullExpressionValue(var2, "it.valueParameters[p.index].type");
                  return var2;
               }
            })))) {
               var13 = (ValueParameterDescriptor)var50.next();
               if (var37 != null) {
                  var39 = var37.getParametersInfo();
                  if (var39 != null) {
                     var40 = (TypeEnhancementInfo)CollectionsKt.getOrNull(var39, var13.getIndex());
                     continue;
                  }
               }

               var40 = null;
            }

            var39 = (List)var17;
            Annotated var51 = (Annotated)var30;
            CallableMemberDescriptor var18;
            if (!(var1 instanceof PropertyDescriptor)) {
               var18 = null;
            } else {
               var18 = var1;
            }

            PropertyDescriptor var20 = (PropertyDescriptor)var18;
            if (var20 != null && JavaDescriptorUtilKt.isJavaField(var20)) {
               var3 = true;
            } else {
               var3 = false;
            }

            AnnotationQualifierApplicabilityType var21;
            if (var3) {
               var21 = AnnotationQualifierApplicabilityType.FIELD;
            } else {
               var21 = AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE;
            }

            TypeEnhancementInfo var34;
            if (var37 != null) {
               var34 = var37.getReturnTypeInfo();
            } else {
               var34 = null;
            }

            KotlinType var41;
            KotlinType var43;
            label182: {
               var41 = enhance$default(this, var1, var51, true, var11, var21, var34, false, (Function1)null.INSTANCE, 32, (Object)null);
               KotlinType var22 = var10.getReturnType();
               Intrinsics.checkNotNull(var22);
               if (!this.containsFunctionN(var22)) {
                  label179: {
                     ReceiverParameterDescriptor var23 = var10.getExtensionReceiverParameter();
                     if (var23 != null) {
                        var22 = var23.getType();
                        if (var22 != null) {
                           var5 = this.containsFunctionN(var22);
                           break label179;
                        }
                     }

                     var5 = false;
                  }

                  if (!var5) {
                     label241: {
                        var16 = var10.getValueParameters();
                        Intrinsics.checkNotNullExpressionValue(var16, "valueParameters");
                        Iterable var25 = (Iterable)var16;
                        if (!(var25 instanceof Collection) || !((Collection)var25).isEmpty()) {
                           Iterator var27 = var25.iterator();

                           while(var27.hasNext()) {
                              var43 = ((ValueParameterDescriptor)var27.next()).getType();
                              Intrinsics.checkNotNullExpressionValue(var43, "it.type");
                              if (this.containsFunctionN(var43)) {
                                 var3 = true;
                                 break label241;
                              }
                           }
                        }

                        var3 = false;
                     }

                     if (!var3) {
                        var3 = false;
                        break label182;
                     }
                  }
               }

               var3 = true;
            }

            Pair var29;
            if (var3) {
               var29 = TuplesKt.to(DescriptorBasedDeprecationInfoKt.getDEPRECATED_FUNCTION_KEY(), new DeprecationCausedByFunctionNInfo((DeclarationDescriptor)var1));
            } else {
               var29 = null;
            }

            if (var36 == null && var41 == null) {
               label242: {
                  Iterable var44 = (Iterable)var39;
                  if (!(var44 instanceof Collection) || !((Collection)var44).isEmpty()) {
                     Iterator var46 = var44.iterator();

                     while(var46.hasNext()) {
                        if ((KotlinType)var46.next() != null) {
                           var3 = true;
                        } else {
                           var3 = false;
                        }

                        if (var3) {
                           var3 = var4;
                           break label242;
                        }
                     }
                  }

                  var3 = false;
               }

               if (!var3 && var29 == null) {
                  return var1;
               }
            }

            KotlinType var15;
            if (var36 == null) {
               ReceiverParameterDescriptor var14 = var10.getExtensionReceiverParameter();
               if (var14 != null) {
                  var15 = var14.getType();
               } else {
                  var15 = null;
               }
            } else {
               var15 = var36;
            }

            Iterable var42 = (Iterable)var39;
            Collection var47 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var42, 10)));
            Iterator var48 = var42.iterator();

            for(int var35 = 0; var48.hasNext(); ++var35) {
               Object var45 = var48.next();
               if (var35 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               var43 = (KotlinType)var45;
               var36 = var43;
               if (var43 == null) {
                  var36 = ((ValueParameterDescriptor)var10.getValueParameters().get(var35)).getType();
                  Intrinsics.checkNotNullExpressionValue(var36, "valueParameters[index].type");
               }

               var47.add(var36);
            }

            List var49 = (List)var47;
            var36 = var41;
            if (var41 == null) {
               var36 = var10.getReturnType();
               Intrinsics.checkNotNull(var36);
            }

            JavaCallableMemberDescriptor var19 = var10.enhance(var15, var49, var36, var29);
            Intrinsics.checkNotNull(var19, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
            return (CallableMemberDescriptor)var19;
         }
      }
   }

   private final KotlinType enhanceValueParameter(CallableMemberDescriptor var1, ValueParameterDescriptor var2, LazyJavaResolverContext var3, TypeEnhancementInfo var4, boolean var5, Function1<? super CallableMemberDescriptor, ? extends KotlinType> var6) {
      Annotated var7 = (Annotated)var2;
      LazyJavaResolverContext var8;
      if (var2 != null) {
         var8 = ContextKt.copyWithNewDefaultTypeQualifiers(var3, var2.getAnnotations());
         if (var8 != null) {
            return this.enhance(var1, var7, false, var8, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, var4, var5, var6);
         }
      }

      var8 = var3;
      return this.enhance(var1, var7, false, var8, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, var4, var5, var6);
   }

   private final <D extends CallableMemberDescriptor> Annotations getDefaultAnnotations(D var1, LazyJavaResolverContext var2) {
      ClassifierDescriptor var6 = DescriptorUtilKt.getTopLevelContainingClassifier((DeclarationDescriptor)var1);
      if (var6 == null) {
         return var1.getAnnotations();
      } else {
         boolean var4 = var6 instanceof LazyJavaClassDescriptor;
         List var5 = null;
         LazyJavaClassDescriptor var9;
         if (var4) {
            var9 = (LazyJavaClassDescriptor)var6;
         } else {
            var9 = null;
         }

         if (var9 != null) {
            var5 = var9.getModuleAnnotations();
         }

         Collection var10 = (Collection)var5;
         boolean var3;
         if (var10 != null && !var10.isEmpty()) {
            var3 = false;
         } else {
            var3 = true;
         }

         if (var3) {
            return var1.getAnnotations();
         } else {
            Iterable var11 = (Iterable)var5;
            Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
            Iterator var12 = var11.iterator();

            while(var12.hasNext()) {
               var8.add(new LazyJavaAnnotationDescriptor(var2, (JavaAnnotation)var12.next(), true));
            }

            List var7 = (List)var8;
            return Annotations.Companion.create(CollectionsKt.plus((Iterable)var1.getAnnotations(), (Iterable)var7));
         }
      }
   }

   public final <D extends CallableMemberDescriptor> Collection<D> enhanceSignatures(LazyJavaResolverContext var1, Collection<? extends D> var2) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "platformSignatures");
      Iterable var3 = (Iterable)var2;
      var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         var2.add(this.enhanceSignature((CallableMemberDescriptor)var4.next(), var1));
      }

      return (Collection)((List)var2);
   }

   public final KotlinType enhanceSuperType(KotlinType var1, LazyJavaResolverContext var2) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var2, "context");
      KotlinType var3 = enhance$default(this, new SignatureParts((Annotated)null, false, var2, AnnotationQualifierApplicabilityType.TYPE_USE, true), var1, CollectionsKt.emptyList(), (TypeEnhancementInfo)null, false, 12, (Object)null);
      if (var3 != null) {
         var1 = var3;
      }

      return var1;
   }

   public final List<KotlinType> enhanceTypeParameterBounds(TypeParameterDescriptor var1, List<? extends KotlinType> var2, LazyJavaResolverContext var3) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      Intrinsics.checkNotNullParameter(var2, "bounds");
      Intrinsics.checkNotNullParameter(var3, "context");
      Iterable var7 = (Iterable)var2;
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));

      KotlinType var8;
      for(Iterator var6 = var7.iterator(); var6.hasNext(); var5.add(var8)) {
         var8 = (KotlinType)var6.next();
         if (!TypeUtilsKt.contains(var8, (Function1)null.INSTANCE)) {
            KotlinType var4 = enhance$default(this, new SignatureParts((Annotated)var1, false, var3, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, (DefaultConstructorMarker)null), var8, CollectionsKt.emptyList(), (TypeEnhancementInfo)null, false, 12, (Object)null);
            if (var4 != null) {
               var8 = var4;
            }
         }
      }

      return (List)var5;
   }
}
