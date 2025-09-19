package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.calls.InternalUnderlyingValOfInlineClass;
import kotlin.reflect.jvm.internal.calls.ThrowingCaller;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

@Metadata(
   d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\t\u001a\u00020\b*\u00020\nH\u0002\"\"\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000b"},
   d2 = {"boundReceiver", "", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "getBoundReceiver", "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;)Ljava/lang/Object;", "computeCallerForAccessor", "Lkotlin/reflect/jvm/internal/calls/Caller;", "isGetter", "", "isJvmFieldPropertyInCompanionObject", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KPropertyImplKt {
   // $FF: synthetic method
   public static final Caller access$computeCallerForAccessor(KPropertyImpl.Accessor var0, boolean var1) {
      return computeCallerForAccessor(var0, var1);
   }

   private static final Caller<?> computeCallerForAccessor(KPropertyImpl.Accessor<?, ?> var0, boolean var1) {
      if (KDeclarationContainerImpl.Companion.getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection().matches((CharSequence)var0.getProperty().getSignature())) {
         return (Caller)ThrowingCaller.INSTANCE;
      } else {
         JvmPropertySignature var2 = RuntimeTypeMapper.INSTANCE.mapPropertySignature(var0.getProperty().getDescriptor());
         Method var9;
         CallerImpl.Method var10;
         Caller var11;
         StringBuilder var13;
         if (!(var2 instanceof JvmPropertySignature.KotlinProperty)) {
            if (var2 instanceof JvmPropertySignature.JavaField) {
               var11 = (Caller)computeCallerForAccessor$computeFieldCaller(var0, var1, ((JvmPropertySignature.JavaField)var2).getField());
            } else {
               if (!(var2 instanceof JvmPropertySignature.JavaMethodProperty)) {
                  if (var2 instanceof JvmPropertySignature.MappedKotlinProperty) {
                     JvmFunctionSignature.KotlinFunction var16;
                     if (var1) {
                        var16 = ((JvmPropertySignature.MappedKotlinProperty)var2).getGetterSignature();
                     } else {
                        var16 = ((JvmPropertySignature.MappedKotlinProperty)var2).getSetterSignature();
                        if (var16 == null) {
                           var13 = new StringBuilder();
                           var13.append("No setter found for property ");
                           var13.append(var0.getProperty());
                           throw new KotlinReflectionInternalError(var13.toString());
                        }
                     }

                     var9 = var0.getProperty().getContainer().findMethodBySignature(var16.getMethodName(), var16.getMethodDesc());
                     if (var9 != null) {
                        Modifier.isStatic(var9.getModifiers());
                        Caller var5;
                        if (var0.isBound()) {
                           var5 = (Caller)(new CallerImpl.Method.BoundInstance(var9, getBoundReceiver(var0)));
                        } else {
                           var5 = (Caller)(new CallerImpl.Method.Instance(var9));
                        }

                        return var5;
                     }

                     var13 = new StringBuilder();
                     var13.append("No accessor found for property ");
                     var13.append(var0.getProperty());
                     throw new KotlinReflectionInternalError(var13.toString());
                  }

                  throw new NoWhenBranchMatchedException();
               }

               if (var1) {
                  var9 = ((JvmPropertySignature.JavaMethodProperty)var2).getGetterMethod();
               } else {
                  JvmPropertySignature.JavaMethodProperty var8 = (JvmPropertySignature.JavaMethodProperty)var2;
                  var9 = var8.getSetterMethod();
                  if (var9 == null) {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("No source found for setter of Java method property: ");
                     var4.append(var8.getGetterMethod());
                     throw new KotlinReflectionInternalError(var4.toString());
                  }
               }

               if (var0.isBound()) {
                  var10 = (CallerImpl.Method)(new CallerImpl.Method.BoundInstance(var9, getBoundReceiver(var0)));
               } else {
                  var10 = (CallerImpl.Method)(new CallerImpl.Method.Instance(var9));
               }

               var11 = (Caller)var10;
            }
         } else {
            JvmPropertySignature.KotlinProperty var3;
            JvmProtoBuf.JvmMethodSignature var7;
            label114: {
               var3 = (JvmPropertySignature.KotlinProperty)var2;
               JvmProtoBuf.JvmPropertySignature var6 = var3.getSignature();
               if (var1) {
                  if (var6.hasGetter()) {
                     var7 = var6.getGetter();
                     break label114;
                  }
               } else if (var6.hasSetter()) {
                  var7 = var6.getSetter();
                  break label114;
               }

               var7 = null;
            }

            if (var7 != null) {
               var9 = var0.getProperty().getContainer().findMethodBySignature(var3.getNameResolver().getString(var7.getName()), var3.getNameResolver().getString(var7.getDesc()));
            } else {
               var9 = null;
            }

            if (var9 == null) {
               if (InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass((VariableDescriptor)var0.getProperty().getDescriptor()) && Intrinsics.areEqual(var0.getProperty().getDescriptor().getVisibility(), DescriptorVisibilities.INTERNAL)) {
                  Class var14 = InlineClassAwareCallerKt.toInlineClass(var0.getProperty().getDescriptor().getContainingDeclaration());
                  if (var14 != null) {
                     var9 = InlineClassAwareCallerKt.getUnboxMethod(var14, (CallableMemberDescriptor)var0.getProperty().getDescriptor());
                     if (var9 != null) {
                        InternalUnderlyingValOfInlineClass var15;
                        if (var0.isBound()) {
                           var15 = (InternalUnderlyingValOfInlineClass)(new InternalUnderlyingValOfInlineClass.Bound(var9, getBoundReceiver(var0)));
                        } else {
                           var15 = (InternalUnderlyingValOfInlineClass)(new InternalUnderlyingValOfInlineClass.Unbound(var9));
                        }

                        var11 = (Caller)var15;
                        return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default(var11, (CallableMemberDescriptor)var0.getDescriptor(), false, 2, (Object)null);
                     }
                  }

                  var13 = new StringBuilder();
                  var13.append("Underlying property of inline class ");
                  var13.append(var0.getProperty());
                  var13.append(" should have a field");
                  throw new KotlinReflectionInternalError(var13.toString());
               } else {
                  Field var12 = var0.getProperty().getJavaField();
                  if (var12 == null) {
                     var13 = new StringBuilder();
                     var13.append("No accessors or field is found for property ");
                     var13.append(var0.getProperty());
                     throw new KotlinReflectionInternalError(var13.toString());
                  }

                  var11 = (Caller)computeCallerForAccessor$computeFieldCaller(var0, var1, var12);
               }
            } else if (!Modifier.isStatic(var9.getModifiers())) {
               if (var0.isBound()) {
                  var10 = (CallerImpl.Method)(new CallerImpl.Method.BoundInstance(var9, getBoundReceiver(var0)));
               } else {
                  var10 = (CallerImpl.Method)(new CallerImpl.Method.Instance(var9));
               }

               var11 = (Caller)var10;
            } else if (computeCallerForAccessor$isJvmStaticProperty(var0)) {
               if (var0.isBound()) {
                  var10 = (CallerImpl.Method)(new CallerImpl.Method.BoundJvmStaticInObject(var9));
               } else {
                  var10 = (CallerImpl.Method)(new CallerImpl.Method.JvmStaticInObject(var9));
               }

               var11 = (Caller)var10;
            } else {
               if (var0.isBound()) {
                  var10 = (CallerImpl.Method)(new CallerImpl.Method.BoundStatic(var9, getBoundReceiver(var0)));
               } else {
                  var10 = (CallerImpl.Method)(new CallerImpl.Method.Static(var9));
               }

               var11 = (Caller)var10;
            }
         }

         return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default(var11, (CallableMemberDescriptor)var0.getDescriptor(), false, 2, (Object)null);
      }
   }

   private static final CallerImpl<Field> computeCallerForAccessor$computeFieldCaller(KPropertyImpl.Accessor<?, ?> var0, boolean var1, Field var2) {
      CallerImpl.FieldGetter var3;
      CallerImpl var4;
      if (!isJvmFieldPropertyInCompanionObject(var0.getProperty().getDescriptor()) && Modifier.isStatic(var2.getModifiers())) {
         if (computeCallerForAccessor$isJvmStaticProperty(var0)) {
            if (var1) {
               if (var0.isBound()) {
                  var3 = (CallerImpl.FieldGetter)(new CallerImpl.FieldGetter.BoundJvmStaticInObject(var2));
               } else {
                  var3 = (CallerImpl.FieldGetter)(new CallerImpl.FieldGetter.JvmStaticInObject(var2));
               }

               var4 = (CallerImpl)var3;
            } else if (var0.isBound()) {
               var4 = (CallerImpl)(new CallerImpl.FieldSetter.BoundJvmStaticInObject(var2, computeCallerForAccessor$isNotNullProperty(var0)));
            } else {
               var4 = (CallerImpl)(new CallerImpl.FieldSetter.JvmStaticInObject(var2, computeCallerForAccessor$isNotNullProperty(var0)));
            }
         } else if (var1) {
            var4 = (CallerImpl)(new CallerImpl.FieldGetter.Static(var2));
         } else {
            var4 = (CallerImpl)(new CallerImpl.FieldSetter.Static(var2, computeCallerForAccessor$isNotNullProperty(var0)));
         }
      } else if (var1) {
         if (var0.isBound()) {
            var3 = (CallerImpl.FieldGetter)(new CallerImpl.FieldGetter.BoundInstance(var2, getBoundReceiver(var0)));
         } else {
            var3 = (CallerImpl.FieldGetter)(new CallerImpl.FieldGetter.Instance(var2));
         }

         var4 = (CallerImpl)var3;
      } else if (var0.isBound()) {
         var4 = (CallerImpl)(new CallerImpl.FieldSetter.BoundInstance(var2, computeCallerForAccessor$isNotNullProperty(var0), getBoundReceiver(var0)));
      } else {
         var4 = (CallerImpl)(new CallerImpl.FieldSetter.Instance(var2, computeCallerForAccessor$isNotNullProperty(var0)));
      }

      return var4;
   }

   private static final boolean computeCallerForAccessor$isJvmStaticProperty(KPropertyImpl.Accessor<?, ?> var0) {
      return var0.getProperty().getDescriptor().getAnnotations().hasAnnotation(UtilKt.getJVM_STATIC());
   }

   private static final boolean computeCallerForAccessor$isNotNullProperty(KPropertyImpl.Accessor<?, ?> var0) {
      return TypeUtils.isNullableType(var0.getProperty().getDescriptor().getType()) ^ true;
   }

   public static final Object getBoundReceiver(KPropertyImpl.Accessor<?, ?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getProperty().getBoundReceiver();
   }

   private static final boolean isJvmFieldPropertyInCompanionObject(PropertyDescriptor var0) {
      DeclarationDescriptor var3 = var0.getContainingDeclaration();
      Intrinsics.checkNotNullExpressionValue(var3, "containingDeclaration");
      boolean var1 = DescriptorUtils.isCompanionObject(var3);
      boolean var2 = false;
      if (!var1) {
         return false;
      } else {
         var3 = var3.getContainingDeclaration();
         if (DescriptorUtils.isInterface(var3) || DescriptorUtils.isAnnotationClass(var3)) {
            var1 = var2;
            if (!(var0 instanceof DeserializedPropertyDescriptor)) {
               return var1;
            }

            var1 = var2;
            if (!JvmProtoBufUtil.isMovedFromInterfaceCompanion(((DeserializedPropertyDescriptor)var0).getProto())) {
               return var1;
            }
         }

         var1 = true;
         return var1;
      }
   }
}
