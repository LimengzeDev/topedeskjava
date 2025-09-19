package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;

@Metadata(
   d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a9\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\u00022\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0012\"\u0004\u0018\u00010\u0013H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a7\u0010\u0015\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\u00022\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0016H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0017\u001a\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0019\u001a\u00020\u001aH\u0007\"$\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"$\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\"(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"},
   d2 = {"extensionReceiverParameter", "Lkotlin/reflect/KParameter;", "Lkotlin/reflect/KCallable;", "getExtensionReceiverParameter$annotations", "(Lkotlin/reflect/KCallable;)V", "getExtensionReceiverParameter", "(Lkotlin/reflect/KCallable;)Lkotlin/reflect/KParameter;", "instanceParameter", "getInstanceParameter$annotations", "getInstanceParameter", "valueParameters", "", "getValueParameters$annotations", "getValueParameters", "(Lkotlin/reflect/KCallable;)Ljava/util/List;", "callSuspend", "R", "args", "", "", "(Lkotlin/reflect/KCallable;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callSuspendBy", "", "(Lkotlin/reflect/KCallable;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findParameterByName", "name", "", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KCallables {
   public static final <R> Object callSuspend(KCallable<? extends R> var0, Object[] var1, Continuation<? super R> var2) {
      Object var8;
      label41: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var8 = var4;
               break label41;
            }
         }

         var8 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return KCallables.callSuspend((KCallable)null, (Object[])null, (Continuation)this);
            }
         };
      }

      Object var11 = ((<undefinedtype>)var8).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var8).label;
      Object var7;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Object[] var6 = (Object[])((<undefinedtype>)var8).L$1;
         var0 = (KCallable)((<undefinedtype>)var8).L$0;
         ResultKt.throwOnFailure(var11);
         var7 = var11;
      } else {
         ResultKt.throwOnFailure(var11);
         if (!var0.isSuspend()) {
            return var0.call(Arrays.copyOf(var1, var1.length));
         }

         if (!(var0 instanceof KFunction)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Cannot callSuspend on a property ");
            var9.append(var0);
            var9.append(": suspend properties are not supported yet");
            throw new IllegalArgumentException(var9.toString());
         }

         ((<undefinedtype>)var8).L$0 = var0;
         ((<undefinedtype>)var8).L$1 = var1;
         ((<undefinedtype>)var8).label = 1;
         Continuation var12 = (Continuation)var8;
         SpreadBuilder var10 = new SpreadBuilder(2);
         var10.addSpread(var1);
         var10.add(var12);
         var8 = var0.call(var10.toArray(new Object[var10.size()]));
         if (var8 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var12);
         }

         var7 = var8;
         if (var8 == var5) {
            return var5;
         }
      }

      return Intrinsics.areEqual((Object)var0.getReturnType().getClassifier(), (Object)Reflection.getOrCreateKotlinClass(Unit.class)) && !var0.getReturnType().isMarkedNullable() ? (Object)Unit.INSTANCE : var7;
   }

   public static final <R> Object callSuspendBy(KCallable<? extends R> var0, Map<KParameter, ? extends Object> var1, Continuation<? super R> var2) {
      Object var10;
      label45: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var10 = var4;
               break label45;
            }
         }

         var10 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return KCallables.callSuspendBy((KCallable)null, (Map)null, (Continuation)this);
            }
         };
      }

      Object var12 = ((<undefinedtype>)var10).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var10).label;
      Object var9;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         KCallableImpl var7 = (KCallableImpl)((<undefinedtype>)var10).L$2;
         Map var8 = (Map)((<undefinedtype>)var10).L$1;
         var0 = (KCallable)((<undefinedtype>)var10).L$0;
         ResultKt.throwOnFailure(var12);
         var9 = var12;
      } else {
         ResultKt.throwOnFailure(var12);
         if (!var0.isSuspend()) {
            return var0.callBy(var1);
         }

         StringBuilder var11;
         if (!(var0 instanceof KFunction)) {
            var11 = new StringBuilder();
            var11.append("Cannot callSuspendBy on a property ");
            var11.append(var0);
            var11.append(": suspend properties are not supported yet");
            throw new IllegalArgumentException(var11.toString());
         }

         KCallableImpl var13 = UtilKt.asKCallableImpl(var0);
         if (var13 == null) {
            var11 = new StringBuilder();
            var11.append("This callable does not support a default call: ");
            var11.append(var0);
            throw new KotlinReflectionInternalError(var11.toString());
         }

         ((<undefinedtype>)var10).L$0 = var0;
         ((<undefinedtype>)var10).L$1 = var1;
         ((<undefinedtype>)var10).L$2 = var13;
         ((<undefinedtype>)var10).label = 1;
         Continuation var6 = (Continuation)var10;
         var10 = var13.callDefaultMethod$kotlin_reflection(var1, var6);
         if (var10 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var6);
         }

         var9 = var10;
         if (var10 == var5) {
            return var5;
         }
      }

      return Intrinsics.areEqual((Object)var0.getReturnType().getClassifier(), (Object)Reflection.getOrCreateKotlinClass(Unit.class)) && !var0.getReturnType().isMarkedNullable() ? (Object)Unit.INSTANCE : var9;
   }

   public static final KParameter findParameterByName(KCallable<?> var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      Iterator var5 = ((Iterable)var0.getParameters()).iterator();
      Object var3 = null;
      boolean var2 = false;
      Object var6 = null;

      while(true) {
         if (!var5.hasNext()) {
            if (!var2) {
               var6 = var3;
            }
            break;
         }

         Object var4 = var5.next();
         if (Intrinsics.areEqual((Object)((KParameter)var4).getName(), (Object)var1)) {
            if (var2) {
               var6 = var3;
               break;
            }

            var2 = true;
            var6 = var4;
         }
      }

      return (KParameter)var6;
   }

   public static final KParameter getExtensionReceiverParameter(KCallable<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterator var5 = ((Iterable)var0.getParameters()).iterator();
      Object var3 = null;
      Object var6 = null;
      boolean var1 = false;

      while(true) {
         if (!var5.hasNext()) {
            if (!var1) {
               var6 = var3;
            }
            break;
         }

         Object var4 = var5.next();
         boolean var2;
         if (((KParameter)var4).getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            if (var1) {
               var6 = var3;
               break;
            }

            var6 = var4;
            var1 = true;
         }
      }

      return (KParameter)var6;
   }

   // $FF: synthetic method
   public static void getExtensionReceiverParameter$annotations(KCallable var0) {
   }

   public static final KParameter getInstanceParameter(KCallable<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterator var5 = ((Iterable)var0.getParameters()).iterator();
      Object var3 = null;
      Object var6 = null;
      boolean var1 = false;

      while(true) {
         if (!var5.hasNext()) {
            if (!var1) {
               var6 = var3;
            }
            break;
         }

         Object var4 = var5.next();
         boolean var2;
         if (((KParameter)var4).getKind() == KParameter.Kind.INSTANCE) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            if (var1) {
               var6 = var3;
               break;
            }

            var6 = var4;
            var1 = true;
         }
      }

      return (KParameter)var6;
   }

   // $FF: synthetic method
   public static void getInstanceParameter$annotations(KCallable var0) {
   }

   public static final List<KParameter> getValueParameters(KCallable<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var2 = (Iterable)var0.getParameters();
      Collection var4 = (Collection)(new ArrayList());
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         Object var5 = var3.next();
         boolean var1;
         if (((KParameter)var5).getKind() == KParameter.Kind.VALUE) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var4.add(var5);
         }
      }

      return (List)var4;
   }

   // $FF: synthetic method
   public static void getValueParameters$annotations(KCallable var0) {
   }
}
