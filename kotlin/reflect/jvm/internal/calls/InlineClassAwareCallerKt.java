package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

@Metadata(
   d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a6\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\n\b\u0000\u0010\n*\u0004\u0018\u00010\u000b*\b\u0012\u0004\u0012\u0002H\n0\t2\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\u0018\u0010\u0011\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\f\u0010\u0012\u001a\u00020\r*\u00020\u0002H\u0002\u001a\u0014\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010*\u0004\u0018\u00010\u0014H\u0000\u001a\u0012\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010*\u00020\u0001H\u0000\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0015"},
   d2 = {"expectedReceiverType", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "coerceToExpectedReceiverType", "", "descriptor", "createInlineClassAwareCallerIfNeeded", "Lkotlin/reflect/jvm/internal/calls/Caller;", "M", "Ljava/lang/reflect/Member;", "isDefault", "", "getBoxMethod", "Ljava/lang/reflect/Method;", "Ljava/lang/Class;", "getUnboxMethod", "hasInlineClassReceiver", "toInlineClass", "Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class InlineClassAwareCallerKt {
   public static final Object coerceToExpectedReceiverType(Object var0, CallableMemberDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      if (var1 instanceof PropertyDescriptor && InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass((VariableDescriptor)var1)) {
         return var0;
      } else {
         KotlinType var3 = getExpectedReceiverType(var1);
         Object var2 = var0;
         if (var3 != null) {
            Class var5 = toInlineClass(var3);
            var2 = var0;
            if (var5 != null) {
               Method var4 = getUnboxMethod(var5, var1);
               if (var4 == null) {
                  var2 = var0;
               } else {
                  var2 = var4.invoke(var0);
               }
            }
         }

         return var2;
      }
   }

   public static final <M extends Member> Caller<M> createInlineClassAwareCallerIfNeeded(Caller<? extends M> var0, CallableMemberDescriptor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      boolean var6 = InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfInlineClass((CallableDescriptor)var1);
      boolean var5 = true;
      boolean var3 = var5;
      if (!var6) {
         boolean var4;
         label56: {
            List var7 = var1.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var7, "descriptor.valueParameters");
            Iterable var9 = (Iterable)var7;
            if (!(var9 instanceof Collection) || !((Collection)var9).isEmpty()) {
               Iterator var10 = var9.iterator();

               while(var10.hasNext()) {
                  KotlinType var8 = ((ValueParameterDescriptor)var10.next()).getType();
                  Intrinsics.checkNotNullExpressionValue(var8, "it.type");
                  if (InlineClassesUtilsKt.isInlineClassType(var8)) {
                     var4 = true;
                     break label56;
                  }
               }
            }

            var4 = false;
         }

         var3 = var5;
         if (!var4) {
            KotlinType var11 = var1.getReturnType();
            if (var11 != null && InlineClassesUtilsKt.isInlineClassType(var11)) {
               var4 = true;
            } else {
               var4 = false;
            }

            var3 = var5;
            if (!var4) {
               if (!(var0 instanceof BoundCaller) && hasInlineClassReceiver(var1)) {
                  var3 = var5;
               } else {
                  var3 = false;
               }
            }
         }
      }

      Caller var12 = var0;
      if (var3) {
         var12 = (Caller)(new InlineClassAwareCaller(var1, var0, var2));
      }

      return var12;
   }

   // $FF: synthetic method
   public static Caller createInlineClassAwareCallerIfNeeded$default(Caller var0, CallableMemberDescriptor var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return createInlineClassAwareCallerIfNeeded(var0, var1, var2);
   }

   public static final Method getBoxMethod(Class<?> var0, CallableMemberDescriptor var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "descriptor");

      try {
         Method var4 = var0.getDeclaredMethod("box-impl", getUnboxMethod(var0, var1).getReturnType());
         Intrinsics.checkNotNullExpressionValue(var4, "{\n        getDeclaredMet…riptor).returnType)\n    }");
         return var4;
      } catch (NoSuchMethodException var3) {
         StringBuilder var2 = new StringBuilder();
         var2.append("No box method found in inline class: ");
         var2.append(var0);
         var2.append(" (calling ");
         var2.append(var1);
         var2.append(')');
         throw new KotlinReflectionInternalError(var2.toString());
      }
   }

   private static final KotlinType getExpectedReceiverType(CallableMemberDescriptor var0) {
      ReceiverParameterDescriptor var3 = var0.getExtensionReceiverParameter();
      ReceiverParameterDescriptor var4 = var0.getDispatchReceiverParameter();
      Object var2 = null;
      SimpleType var1 = null;
      KotlinType var5;
      if (var3 != null) {
         var5 = var3.getType();
      } else if (var4 == null) {
         var5 = (KotlinType)var2;
      } else if (var0 instanceof ConstructorDescriptor) {
         var5 = var4.getType();
      } else {
         DeclarationDescriptor var6 = var0.getContainingDeclaration();
         ClassDescriptor var7;
         if (var6 instanceof ClassDescriptor) {
            var7 = (ClassDescriptor)var6;
         } else {
            var7 = null;
         }

         if (var7 != null) {
            var1 = var7.getDefaultType();
         }

         var5 = (KotlinType)var1;
      }

      return var5;
   }

   public static final Method getUnboxMethod(Class<?> var0, CallableMemberDescriptor var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "descriptor");

      try {
         Method var4 = var0.getDeclaredMethod("unbox-impl");
         Intrinsics.checkNotNullExpressionValue(var4, "{\n        getDeclaredMet…LINE_CLASS_MEMBERS)\n    }");
         return var4;
      } catch (NoSuchMethodException var3) {
         StringBuilder var2 = new StringBuilder();
         var2.append("No unbox method found in inline class: ");
         var2.append(var0);
         var2.append(" (calling ");
         var2.append(var1);
         var2.append(')');
         throw new KotlinReflectionInternalError(var2.toString());
      }
   }

   private static final boolean hasInlineClassReceiver(CallableMemberDescriptor var0) {
      KotlinType var2 = getExpectedReceiverType(var0);
      boolean var1 = true;
      if (var2 == null || !InlineClassesUtilsKt.isInlineClassType(var2)) {
         var1 = false;
      }

      return var1;
   }

   public static final Class<?> toInlineClass(DeclarationDescriptor var0) {
      Class var3;
      if (var0 instanceof ClassDescriptor && InlineClassesUtilsKt.isInlineClass(var0)) {
         ClassDescriptor var2 = (ClassDescriptor)var0;
         Class var1 = UtilKt.toJavaClass(var2);
         if (var1 == null) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Class object for the class ");
            var4.append(var2.getName());
            var4.append(" cannot be found (classId=");
            var4.append(DescriptorUtilsKt.getClassId((ClassifierDescriptor)var0));
            var4.append(')');
            throw new KotlinReflectionInternalError(var4.toString());
         }

         var3 = var1;
      } else {
         var3 = null;
      }

      return var3;
   }

   public static final Class<?> toInlineClass(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Class var1 = toInlineClass((DeclarationDescriptor)var0.getConstructor().getDeclarationDescriptor());
      if (var1 == null) {
         return null;
      } else if (!TypeUtils.isNullableType(var0)) {
         return var1;
      } else {
         var0 = InlineClassesUtilsKt.unsubstitutedUnderlyingType(var0);
         if (var0 == null) {
            return null;
         } else {
            return !TypeUtils.isNullableType(var0) && !KotlinBuiltIns.isPrimitiveType(var0) ? var1 : null;
         }
      }
   }
}
