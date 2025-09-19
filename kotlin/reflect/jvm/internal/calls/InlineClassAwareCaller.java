package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0001 \u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u001cB#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0016¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"},
   d2 = {"Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller;", "M", "Ljava/lang/reflect/Member;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "caller", "isDefault", "", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "data", "Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;", "member", "getMember", "()Ljava/lang/reflect/Member;", "parameterTypes", "", "Ljava/lang/reflect/Type;", "getParameterTypes", "()Ljava/util/List;", "returnType", "getReturnType", "()Ljava/lang/reflect/Type;", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "BoxUnboxData", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class InlineClassAwareCaller<M extends Member> implements Caller<M> {
   private final Caller<M> caller;
   private final BoxUnboxData data;
   private final boolean isDefault;

   public InlineClassAwareCaller(CallableMemberDescriptor var1, Caller<? extends M> var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "caller");
      super();
      this.caller = var2;
      this.isDefault = var3;
      InlineClassAwareCaller var13 = (InlineClassAwareCaller)this;
      KotlinType var14 = var1.getReturnType();
      Intrinsics.checkNotNull(var14);
      Class var15 = InlineClassAwareCallerKt.toInlineClass(var14);
      Method var16;
      if (var15 != null) {
         var16 = InlineClassAwareCallerKt.getBoxMethod(var15, var1);
      } else {
         var16 = null;
      }

      BoxUnboxData var12;
      if (InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfInlineClass((CallableDescriptor)var1)) {
         var12 = new BoxUnboxData(IntRange.Companion.getEMPTY(), (Method[])((Object[])(new Method[0])), var16);
      } else {
         Caller var8 = this.caller;
         var3 = var8 instanceof CallerImpl.Method.BoundStatic;
         byte var4 = -1;
         DeclarationDescriptor var19;
         if (!var3) {
            label113: {
               if (var1 instanceof ConstructorDescriptor) {
                  if (var8 instanceof BoundCaller) {
                     break label113;
                  }
               } else if (var1.getDispatchReceiverParameter() != null && !(this.caller instanceof BoundCaller)) {
                  var19 = var1.getContainingDeclaration();
                  Intrinsics.checkNotNullExpressionValue(var19, "descriptor.containingDeclaration");
                  if (!InlineClassesUtilsKt.isInlineClass(var19)) {
                     var4 = 1;
                     break label113;
                  }
               }

               var4 = 0;
            }
         }

         int var5;
         if (this.isDefault) {
            var5 = 2;
         } else {
            var5 = 0;
         }

         int var6;
         if (var1 instanceof FunctionDescriptor && ((FunctionDescriptor)var1).isSuspend()) {
            var6 = 1;
         } else {
            var6 = 0;
         }

         ArrayList var9 = new ArrayList();
         ReceiverParameterDescriptor var20 = var1.getExtensionReceiverParameter();
         KotlinType var21;
         if (var20 != null) {
            var21 = var20.getType();
         } else {
            var21 = null;
         }

         if (var21 != null) {
            var9.add(var21);
         } else if (var1 instanceof ConstructorDescriptor) {
            ClassDescriptor var23 = ((ConstructorDescriptor)var1).getConstructedClass();
            Intrinsics.checkNotNullExpressionValue(var23, "descriptor.constructedClass");
            if (var23.isInner()) {
               var19 = var23.getContainingDeclaration();
               Intrinsics.checkNotNull(var19, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
               var9.add(((ClassDescriptor)var19).getDefaultType());
            }
         } else {
            var19 = var1.getContainingDeclaration();
            Intrinsics.checkNotNullExpressionValue(var19, "descriptor.containingDeclaration");
            if (var19 instanceof ClassDescriptor && InlineClassesUtilsKt.isInlineClass(var19)) {
               var9.add(((ClassDescriptor)var19).getDefaultType());
            }
         }

         List var25 = var1.getValueParameters();
         Intrinsics.checkNotNullExpressionValue(var25, "descriptor.valueParameters");
         Iterator var26 = ((Iterable)var25).iterator();

         while(var26.hasNext()) {
            Object var10 = var26.next();
            ((Collection)var9).add(((ValueParameterDescriptor)var10).getType());
         }

         Collection var27 = (Collection)var9;
         List var22 = (List)var9;
         int var7 = var22.size() + var4 + var5 + var6;
         var8 = (Caller)this;
         if (CallerKt.getArity(var8) != var7) {
            StringBuilder var17 = new StringBuilder();
            var17.append("Inconsistent number of parameters in the descriptor and Java reflection object: ");
            var17.append(CallerKt.getArity(var8));
            var17.append(" != ");
            var17.append(var7);
            var17.append("\nCalling: ");
            var17.append(var1);
            var17.append("\nParameter types: ");
            var17.append(this.getParameterTypes());
            var17.append(")\nDefault: ");
            var17.append(this.isDefault);
            throw new KotlinReflectionInternalError(var17.toString());
         }

         IntRange var11 = RangesKt.until(Math.max(var4, 0), var22.size() + var4);
         Method[] var24 = new Method[var7];

         for(var5 = 0; var5 < var7; ++var5) {
            var6 = var11.getFirst();
            boolean var18;
            if (var5 <= var11.getLast() && var6 <= var5) {
               var18 = true;
            } else {
               var18 = false;
            }

            Method var29;
            label78: {
               if (var18) {
                  Class var28 = InlineClassAwareCallerKt.toInlineClass((KotlinType)var22.get(var5 - var4));
                  if (var28 != null) {
                     var29 = InlineClassAwareCallerKt.getUnboxMethod(var28, var1);
                     break label78;
                  }
               }

               var29 = null;
            }

            var24[var5] = var29;
         }

         var12 = new BoxUnboxData(var11, var24, var16);
      }

      this.data = var12;
   }

   public Object call(Object[] var1) {
      Intrinsics.checkNotNullParameter(var1, "args");
      BoxUnboxData var5 = this.data;
      IntRange var4 = var5.component1();
      Method[] var7 = var5.component2();
      Method var6 = var5.component3();
      Object[] var8 = Arrays.copyOf(var1, var1.length);
      Intrinsics.checkNotNullExpressionValue(var8, "copyOf(this, size)");
      Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
      int var2 = var4.getFirst();
      int var3 = var4.getLast();
      Object var11;
      if (var2 <= var3) {
         while(true) {
            Method var9 = var7[var2];
            Object var13 = var1[var2];
            var11 = var13;
            if (var9 != null) {
               if (var13 != null) {
                  var11 = var9.invoke(var13);
               } else {
                  Class var12 = var9.getReturnType();
                  Intrinsics.checkNotNullExpressionValue(var12, "method.returnType");
                  var11 = UtilKt.defaultPrimitiveValue((Type)var12);
               }
            }

            var8[var2] = var11;
            if (var2 == var3) {
               break;
            }

            ++var2;
         }
      }

      var11 = this.caller.call(var8);
      Object var10 = var11;
      if (var6 != null) {
         var10 = var6.invoke((Object)null, var11);
         if (var10 == null) {
            var10 = var11;
         }
      }

      return var10;
   }

   public M getMember() {
      return this.caller.getMember();
   }

   public List<Type> getParameterTypes() {
      return this.caller.getParameterTypes();
   }

   public Type getReturnType() {
      return this.caller.getReturnType();
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u0086\u0002J\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0086\u0002¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0086\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/InlineClassAwareCaller$BoxUnboxData;", "", "argumentRange", "Lkotlin/ranges/IntRange;", "unbox", "", "Ljava/lang/reflect/Method;", "box", "(Lkotlin/ranges/IntRange;[Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "getArgumentRange", "()Lkotlin/ranges/IntRange;", "getBox", "()Ljava/lang/reflect/Method;", "getUnbox", "()[Ljava/lang/reflect/Method;", "[Ljava/lang/reflect/Method;", "component1", "component2", "component3", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   private static final class BoxUnboxData {
      private final IntRange argumentRange;
      private final Method box;
      private final Method[] unbox;

      public BoxUnboxData(IntRange var1, Method[] var2, Method var3) {
         Intrinsics.checkNotNullParameter(var1, "argumentRange");
         Intrinsics.checkNotNullParameter(var2, "unbox");
         super();
         this.argumentRange = var1;
         this.unbox = var2;
         this.box = var3;
      }

      public final IntRange component1() {
         return this.argumentRange;
      }

      public final Method[] component2() {
         return this.unbox;
      }

      public final Method component3() {
         return this.box;
      }
   }
}
