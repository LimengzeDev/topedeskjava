package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ExpandedTypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.text.StringsKt;

public final class DescriptorBasedTypeSignatureMappingKt {
   public static final String computeInternalName(ClassDescriptor var0, TypeMappingConfiguration<?> var1) {
      Intrinsics.checkNotNullParameter(var0, "klass");
      Intrinsics.checkNotNullParameter(var1, "typeMappingConfiguration");
      String var2 = var1.getPredefinedFullInternalNameForClass(var0);
      if (var2 != null) {
         return var2;
      } else {
         DeclarationDescriptor var4 = var0.getContainingDeclaration();
         Intrinsics.checkNotNullExpressionValue(var4, "klass.containingDeclaration");
         String var3 = SpecialNames.safeIdentifier(var0.getName()).getIdentifier();
         Intrinsics.checkNotNullExpressionValue(var3, "safeIdentifier(klass.name).identifier");
         String var5;
         if (var4 instanceof PackageFragmentDescriptor) {
            FqName var8 = ((PackageFragmentDescriptor)var4).getFqName();
            if (var8.isRoot()) {
               var5 = var3;
            } else {
               StringBuilder var7 = new StringBuilder();
               String var9 = var8.asString();
               Intrinsics.checkNotNullExpressionValue(var9, "fqName.asString()");
               var7.append(StringsKt.replace$default(var9, '.', '/', false, 4, (Object)null));
               var7.append('/');
               var7.append(var3);
               var5 = var7.toString();
            }

            return var5;
         } else {
            ClassDescriptor var10;
            if (var4 instanceof ClassDescriptor) {
               var10 = (ClassDescriptor)var4;
            } else {
               var10 = null;
            }

            StringBuilder var6;
            if (var10 != null) {
               String var11 = var1.getPredefinedInternalNameForClass(var10);
               var5 = var11;
               if (var11 == null) {
                  var5 = computeInternalName(var10, var1);
               }

               var6 = new StringBuilder();
               var6.append(var5);
               var6.append('$');
               var6.append(var3);
               return var6.toString();
            } else {
               var6 = new StringBuilder();
               var6.append("Unexpected container: ");
               var6.append(var4);
               var6.append(" for ");
               var6.append(var0);
               throw new IllegalArgumentException(var6.toString());
            }
         }
      }
   }

   // $FF: synthetic method
   public static String computeInternalName$default(ClassDescriptor var0, TypeMappingConfiguration var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = (TypeMappingConfiguration)TypeMappingConfigurationImpl.INSTANCE;
      }

      return computeInternalName(var0, var1);
   }

   public static final boolean hasVoidReturnType(CallableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "descriptor");
      boolean var2 = var0 instanceof ConstructorDescriptor;
      boolean var1 = true;
      if (var2) {
         return true;
      } else {
         KotlinType var3 = var0.getReturnType();
         Intrinsics.checkNotNull(var3);
         if (KotlinBuiltIns.isUnit(var3)) {
            var3 = var0.getReturnType();
            Intrinsics.checkNotNull(var3);
            if (!TypeUtils.isNullableType(var3) && !(var0 instanceof PropertyGetterDescriptor)) {
               return var1;
            }
         }

         var1 = false;
         return var1;
      }
   }

   public static final <T> T mapType(KotlinType var0, JvmTypeFactory<T> var1, TypeMappingMode var2, TypeMappingConfiguration<? extends T> var3, JvmDescriptorTypeWriter<T> var4, Function3<? super KotlinType, ? super T, ? super TypeMappingMode, Unit> var5) {
      Intrinsics.checkNotNullParameter(var0, "kotlinType");
      Intrinsics.checkNotNullParameter(var1, "factory");
      Intrinsics.checkNotNullParameter(var2, "mode");
      Intrinsics.checkNotNullParameter(var3, "typeMappingConfiguration");
      Intrinsics.checkNotNullParameter(var5, "writeGenericType");
      KotlinType var7 = var3.preprocessType(var0);
      if (var7 != null) {
         return mapType(var7, var1, var2, var3, var4, var5);
      } else if (FunctionTypesKt.isSuspendFunctionType(var0)) {
         return mapType((KotlinType)SuspendFunctionTypesKt.transformSuspendFunctionToRuntimeFunctionType(var0), var1, var2, var3, var4, var5);
      } else {
         TypeSystemCommonBackendContext var8 = (TypeSystemCommonBackendContext)SimpleClassicTypeSystemContext.INSTANCE;
         KotlinTypeMarker var22 = (KotlinTypeMarker)var0;
         Object var23 = TypeSignatureMappingKt.mapBuiltInType(var8, var22, var1, var2);
         Object var15;
         if (var23 != null) {
            var15 = TypeSignatureMappingKt.boxTypeIfNeeded(var1, var23, var2.getNeedPrimitiveBoxing());
            var5.invoke(var0, var15, var2);
            return var15;
         } else {
            TypeConstructor var25 = var0.getConstructor();
            if (var25 instanceof IntersectionTypeConstructor) {
               IntersectionTypeConstructor var29 = (IntersectionTypeConstructor)var25;
               var7 = var29.getAlternativeType();
               var0 = var7;
               if (var7 == null) {
                  var0 = var3.commonSupertype(var29.getSupertypes());
               }

               return mapType(TypeUtilsKt.replaceArgumentsWithStarProjections(var0), var1, var2, var3, var4, var5);
            } else {
               ClassifierDescriptor var27 = var25.getDeclarationDescriptor();
               StringBuilder var13;
               if (var27 == null) {
                  var13 = new StringBuilder();
                  var13.append("no descriptor for type constructor of ");
                  var13.append(var0);
                  throw new UnsupportedOperationException(var13.toString());
               } else {
                  DeclarationDescriptor var9 = (DeclarationDescriptor)var27;
                  if (ErrorUtils.isError(var9)) {
                     var15 = var1.createObjectType("error/NonExistentClass");
                     var3.processErrorType(var0, (ClassDescriptor)var27);
                     if (var4 != null) {
                        var4.writeClass(var15);
                     }

                     return var15;
                  } else {
                     boolean var6 = var27 instanceof ClassDescriptor;
                     Object var12;
                     if (var6 && KotlinBuiltIns.isArray(var0)) {
                        if (var0.getArguments().size() == 1) {
                           TypeProjection var26 = (TypeProjection)var0.getArguments().get(0);
                           var0 = var26.getType();
                           Intrinsics.checkNotNullExpressionValue(var0, "memberProjection.type");
                           Object var16;
                           if (var26.getProjectionKind() == Variance.IN_VARIANCE) {
                              var16 = var1.createObjectType("java/lang/Object");
                              var12 = var16;
                              if (var4 != null) {
                                 var4.writeArrayType();
                                 var4.writeClass(var16);
                                 var4.writeArrayEnd();
                                 var12 = var16;
                              }
                           } else {
                              if (var4 != null) {
                                 var4.writeArrayType();
                              }

                              Variance var28 = var26.getProjectionKind();
                              Intrinsics.checkNotNullExpressionValue(var28, "memberProjection.projectionKind");
                              var16 = mapType(var0, var1, var2.toGenericArgumentMode(var28, true), var3, var4, var5);
                              var12 = var16;
                              if (var4 != null) {
                                 var4.writeArrayEnd();
                                 var12 = var16;
                              }
                           }

                           StringBuilder var17 = new StringBuilder();
                           var17.append('[');
                           var17.append(var1.toString(var12));
                           return var1.createFromString(var17.toString());
                        } else {
                           throw new UnsupportedOperationException("arrays must have one type argument");
                        }
                     } else if (var6) {
                        if (InlineClassesUtilsKt.isInlineClass(var9) && !var2.getNeedInlineClassWrapping()) {
                           var7 = (KotlinType)ExpandedTypeUtilsKt.computeExpandedTypeForInlineClass((TypeSystemCommonBackendContext)SimpleClassicTypeSystemContext.INSTANCE, var22);
                           if (var7 != null) {
                              return mapType(var7, var1, var2.wrapInlineClassesMode(), var3, var4, var5);
                           }
                        }

                        if (var2.isForAnnotationParameter() && KotlinBuiltIns.isKClass((ClassDescriptor)var27)) {
                           var15 = var1.getJavaLangClassType();
                        } else {
                           ClassDescriptor var24 = (ClassDescriptor)var27;
                           ClassDescriptor var18 = var24.getOriginal();
                           Intrinsics.checkNotNullExpressionValue(var18, "descriptor.original");
                           Object var19 = var3.getPredefinedTypeForClass(var18);
                           if (var19 == null) {
                              var18 = var24;
                              if (var24.getKind() == ClassKind.ENUM_ENTRY) {
                                 DeclarationDescriptor var21 = var24.getContainingDeclaration();
                                 Intrinsics.checkNotNull(var21, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                                 var18 = (ClassDescriptor)var21;
                              }

                              var18 = var18.getOriginal();
                              Intrinsics.checkNotNullExpressionValue(var18, "enumClassIfEnumEntry.original");
                              var15 = var1.createObjectType(computeInternalName(var18, var3));
                           } else {
                              var15 = var19;
                           }
                        }

                        var5.invoke(var0, var15, var2);
                        return var15;
                     } else if (var27 instanceof TypeParameterDescriptor) {
                        var7 = TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor)var27);
                        KotlinType var20 = var7;
                        if (var0.isMarkedNullable()) {
                           var20 = TypeUtilsKt.makeNullable(var7);
                        }

                        var12 = mapType(var20, var1, var2, var3, (JvmDescriptorTypeWriter)null, FunctionsKt.getDO_NOTHING_3());
                        if (var4 != null) {
                           Name var14 = var27.getName();
                           Intrinsics.checkNotNullExpressionValue(var14, "descriptor.getName()");
                           var4.writeTypeVariable(var14, var12);
                        }

                        return var12;
                     } else if (var27 instanceof TypeAliasDescriptor && var2.getMapTypeAliases()) {
                        var0 = (KotlinType)((TypeAliasDescriptor)var27).getExpandedType();

                        try {
                           var12 = mapType(var0, var1, var2, var3, var4, var5);
                           return var12;
                        } finally {
                           ;
                        }
                     } else {
                        var13 = new StringBuilder();
                        var13.append("Unknown type ");
                        var13.append(var0);
                        throw new UnsupportedOperationException(var13.toString());
                     }
                  }
               }
            }
         }
      }
   }

   // $FF: synthetic method
   public static Object mapType$default(KotlinType var0, JvmTypeFactory var1, TypeMappingMode var2, TypeMappingConfiguration var3, JvmDescriptorTypeWriter var4, Function3 var5, int var6, Object var7) {
      if ((var6 & 32) != 0) {
         var5 = FunctionsKt.getDO_NOTHING_3();
      }

      return mapType(var0, var1, var2, var3, var4, var5);
   }
}
