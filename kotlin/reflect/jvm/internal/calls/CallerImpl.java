package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

@Metadata(
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u001e*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\b\u001b\u001c\u001d\u001e\u001f !\"B3\b\u0004\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0002\u0010\u000bJ\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0004R\u0017\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\u0007#$%&'()¨\u0006*"},
   d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "M", "Ljava/lang/reflect/Member;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "member", "returnType", "Ljava/lang/reflect/Type;", "instanceClass", "Ljava/lang/Class;", "valueParameterTypes", "", "(Ljava/lang/reflect/Member;Ljava/lang/reflect/Type;Ljava/lang/Class;[Ljava/lang/reflect/Type;)V", "getInstanceClass", "()Ljava/lang/Class;", "getMember", "()Ljava/lang/reflect/Member;", "Ljava/lang/reflect/Member;", "parameterTypes", "", "getParameterTypes", "()Ljava/util/List;", "getReturnType", "()Ljava/lang/reflect/Type;", "checkObjectInstance", "", "obj", "", "AccessorForHiddenBoundConstructor", "AccessorForHiddenConstructor", "BoundConstructor", "Companion", "Constructor", "FieldGetter", "FieldSetter", "Method", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$BoundConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Constructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class CallerImpl<M extends Member> implements Caller<M> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Class<?> instanceClass;
   private final M member;
   private final List<Type> parameterTypes;
   private final Type returnType;

   private CallerImpl(M var1, Type var2, Class<?> var3, Type[] var4) {
      List var6;
      label11: {
         super();
         this.member = var1;
         this.returnType = var2;
         this.instanceClass = var3;
         if (var3 != null) {
            SpreadBuilder var5 = new SpreadBuilder(2);
            var5.add(var3);
            var5.addSpread(var4);
            List var7 = CollectionsKt.listOf(var5.toArray(new Type[var5.size()]));
            var6 = var7;
            if (var7 != null) {
               break label11;
            }
         }

         var6 = ArraysKt.toList(var4);
      }

      this.parameterTypes = var6;
   }

   // $FF: synthetic method
   public CallerImpl(Member var1, Type var2, Class var3, Type[] var4, DefaultConstructorMarker var5) {
      this(var1, var2, var3, var4);
   }

   public void checkArguments(Object[] var1) {
      Caller.DefaultImpls.checkArguments(this, var1);
   }

   protected final void checkObjectInstance(Object var1) {
      if (var1 == null || !this.member.getDeclaringClass().isInstance(var1)) {
         throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
      }
   }

   public final Class<?> getInstanceClass() {
      return this.instanceClass;
   }

   public final M getMember() {
      return this.member;
   }

   public List<Type> getParameterTypes() {
      return this.parameterTypes;
   }

   public final Type getReturnType() {
      return this.returnType;
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u00020\u0003B\u001b\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenBoundConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "constructor", "boundReceiver", "", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class AccessorForHiddenBoundConstructor extends CallerImpl<java.lang.reflect.Constructor<?>> implements BoundCaller {
      private final Object boundReceiver;

      public AccessorForHiddenBoundConstructor(java.lang.reflect.Constructor<?> var1, Object var2) {
         Intrinsics.checkNotNullParameter(var1, "constructor");
         Member var3 = (Member)var1;
         Class var4 = var1.getDeclaringClass();
         Intrinsics.checkNotNullExpressionValue(var4, "constructor.declaringClass");
         Type var8 = (Type)var4;
         Companion var5 = CallerImpl.Companion;
         Type[] var6 = var1.getGenericParameterTypes();
         Intrinsics.checkNotNullExpressionValue(var6, "constructor.genericParameterTypes");
         Object[] var7 = (Object[])var6;
         if (var7.length <= 2) {
            var7 = (Object[])(new Type[0]);
         } else {
            var7 = ArraysKt.copyOfRange(var7, 1, var7.length - 1);
            Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.reflect.jvm.internal.calls.CallerImpl.Companion.dropFirstAndLast>");
         }

         super(var3, var8, (Class)null, (Type[])var7, (DefaultConstructorMarker)null);
         this.boundReceiver = var2;
      }

      public Object call(Object[] var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         this.checkArguments(var1);
         java.lang.reflect.Constructor var2 = (java.lang.reflect.Constructor)this.getMember();
         SpreadBuilder var3 = new SpreadBuilder(3);
         var3.add(this.boundReceiver);
         var3.addSpread(var1);
         var3.add((Object)null);
         return var2.newInstance(var3.toArray(new Object[var3.size()]));
      }
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$AccessorForHiddenConstructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "(Ljava/lang/reflect/Constructor;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class AccessorForHiddenConstructor extends CallerImpl<java.lang.reflect.Constructor<?>> {
      public AccessorForHiddenConstructor(java.lang.reflect.Constructor<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "constructor");
         Member var2 = (Member)var1;
         Class var3 = var1.getDeclaringClass();
         Intrinsics.checkNotNullExpressionValue(var3, "constructor.declaringClass");
         Type var7 = (Type)var3;
         Companion var4 = CallerImpl.Companion;
         Type[] var5 = var1.getGenericParameterTypes();
         Intrinsics.checkNotNullExpressionValue(var5, "constructor.genericParameterTypes");
         Object[] var6 = (Object[])var5;
         if (var6.length <= 1) {
            var6 = (Object[])(new Type[0]);
         } else {
            var6 = ArraysKt.copyOfRange(var6, 0, var6.length - 1);
            Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.reflect.jvm.internal.calls.CallerImpl.Companion.dropLast>");
         }

         super(var2, var7, (Class)null, (Type[])var6, (DefaultConstructorMarker)null);
      }

      public Object call(Object[] var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         this.checkArguments(var1);
         java.lang.reflect.Constructor var3 = (java.lang.reflect.Constructor)this.getMember();
         SpreadBuilder var2 = new SpreadBuilder(2);
         var2.addSpread(var1);
         var2.add((Object)null);
         return var3.newInstance(var2.toArray(new Object[var2.size()]));
      }
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002B\u001b\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$BoundConstructor;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "boundReceiver", "", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class BoundConstructor extends CallerImpl<java.lang.reflect.Constructor<?>> implements BoundCaller {
      private final Object boundReceiver;

      public BoundConstructor(java.lang.reflect.Constructor<?> var1, Object var2) {
         Intrinsics.checkNotNullParameter(var1, "constructor");
         Member var3 = (Member)var1;
         Class var4 = var1.getDeclaringClass();
         Intrinsics.checkNotNullExpressionValue(var4, "constructor.declaringClass");
         Type var6 = (Type)var4;
         Type[] var5 = var1.getGenericParameterTypes();
         Intrinsics.checkNotNullExpressionValue(var5, "constructor.genericParameterTypes");
         super(var3, var6, (Class)null, var5, (DefaultConstructorMarker)null);
         this.boundReceiver = var2;
      }

      public Object call(Object[] var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         this.checkArguments(var1);
         java.lang.reflect.Constructor var2 = (java.lang.reflect.Constructor)this.getMember();
         SpreadBuilder var3 = new SpreadBuilder(2);
         var3.add(this.boundReceiver);
         var3.addSpread(var1);
         return var2.newInstance(var3.toArray(new Object[var3.size()]));
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0006\b\u0001\u0010\u0005\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00050\u0004H\u0086\b¢\u0006\u0002\u0010\u0006J(\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0006\b\u0001\u0010\u0005\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00050\u0004H\u0086\b¢\u0006\u0002\u0010\u0006J(\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0006\b\u0001\u0010\u0005\u0018\u0001*\n\u0012\u0006\b\u0001\u0012\u0002H\u00050\u0004H\u0086\b¢\u0006\u0002\u0010\u0006¨\u0006\t"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Companion;", "", "()V", "dropFirst", "", "T", "([Ljava/lang/Object;)[Ljava/lang/Object;", "dropFirstAndLast", "dropLast", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Constructor;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "constructor", "(Ljava/lang/reflect/Constructor;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Constructor extends CallerImpl<java.lang.reflect.Constructor<?>> {
      public Constructor(java.lang.reflect.Constructor<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "constructor");
         Member var3 = (Member)var1;
         Class var2 = var1.getDeclaringClass();
         Intrinsics.checkNotNullExpressionValue(var2, "constructor.declaringClass");
         Type var4 = (Type)var2;
         Class var5 = var1.getDeclaringClass();
         var2 = var5.getDeclaringClass();
         if (var2 == null || Modifier.isStatic(var5.getModifiers())) {
            var2 = null;
         }

         Type[] var6 = var1.getGenericParameterTypes();
         Intrinsics.checkNotNullExpressionValue(var6, "constructor.genericParameterTypes");
         super(var3, var4, var2, var6, (DefaultConstructorMarker)null);
      }

      public Object call(Object[] var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         this.checkArguments(var1);
         return ((java.lang.reflect.Constructor)this.getMember()).newInstance(Arrays.copyOf(var1, var1.length));
      }
   }

   @Metadata(
      d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\f\r\u000e\u000f\u0010B\u0017\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000b\u0082\u0001\u0005\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Field;", "field", "requiresInstance", "", "(Ljava/lang/reflect/Field;Z)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "BoundInstance", "BoundJvmStaticInObject", "Instance", "JvmStaticInObject", "Static", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Static;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public abstract static class FieldGetter extends CallerImpl<Field> {
      private FieldGetter(Field var1, boolean var2) {
         Member var3 = (Member)var1;
         Type var4 = var1.getGenericType();
         Intrinsics.checkNotNullExpressionValue(var4, "field.genericType");
         Class var5;
         if (var2) {
            var5 = var1.getDeclaringClass();
         } else {
            var5 = null;
         }

         super(var3, var4, var5, (Type[])((Object[])(new Type[0])), (DefaultConstructorMarker)null);
      }

      // $FF: synthetic method
      public FieldGetter(Field var1, boolean var2, DefaultConstructorMarker var3) {
         this(var1, var2);
      }

      public Object call(Object[] var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         this.checkArguments(var1);
         Field var2 = (Field)this.getMember();
         Object var3;
         if (this.getInstanceClass() != null) {
            var3 = ArraysKt.first(var1);
         } else {
            var3 = null;
         }

         return var2.get(var3);
      }

      @Metadata(
         d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "boundReceiver", "", "(Ljava/lang/reflect/Field;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class BoundInstance extends FieldGetter implements BoundCaller {
         private final Object boundReceiver;

         public BoundInstance(Field var1, Object var2) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, false, (DefaultConstructorMarker)null);
            this.boundReceiver = var2;
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            return ((Field)this.getMember()).get(this.boundReceiver);
         }
      }

      @Metadata(
         d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class BoundJvmStaticInObject extends FieldGetter implements BoundCaller {
         public BoundJvmStaticInObject(Field var1) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, false, (DefaultConstructorMarker)null);
         }
      }

      @Metadata(
         d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class Instance extends FieldGetter {
         public Instance(Field var1) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, true, (DefaultConstructorMarker)null);
         }
      }

      @Metadata(
         d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "checkArguments", "", "args", "", "([Ljava/lang/Object;)V", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class JvmStaticInObject extends FieldGetter {
         public JvmStaticInObject(Field var1) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, true, (DefaultConstructorMarker)null);
         }

         public void checkArguments(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            super.checkArguments(var1);
            this.checkObjectInstance(ArraysKt.firstOrNull(var1));
         }
      }

      @Metadata(
         d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldGetter;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class Static extends FieldGetter {
         public Static(Field var1) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, false, (DefaultConstructorMarker)null);
         }
      }
   }

   @Metadata(
      d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\u0010\u0011\u0012\u0013\u0014B\u001f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0019\u0010\r\u001a\u00020\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0005\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Field;", "field", "notNull", "", "requiresInstance", "(Ljava/lang/reflect/Field;ZZ)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "checkArguments", "", "([Ljava/lang/Object;)V", "BoundInstance", "BoundJvmStaticInObject", "Instance", "JvmStaticInObject", "Static", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Static;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public abstract static class FieldSetter extends CallerImpl<Field> {
      private final boolean notNull;

      private FieldSetter(Field var1, boolean var2, boolean var3) {
         Member var5 = (Member)var1;
         Class var4 = Void.TYPE;
         Intrinsics.checkNotNullExpressionValue(var4, "TYPE");
         Type var6 = (Type)var4;
         if (var3) {
            var4 = var1.getDeclaringClass();
         } else {
            var4 = null;
         }

         Type var7 = var1.getGenericType();
         Intrinsics.checkNotNullExpressionValue(var7, "field.genericType");
         super(var5, var6, var4, new Type[]{var7}, (DefaultConstructorMarker)null);
         this.notNull = var2;
      }

      // $FF: synthetic method
      public FieldSetter(Field var1, boolean var2, boolean var3, DefaultConstructorMarker var4) {
         this(var1, var2, var3);
      }

      public Object call(Object[] var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         this.checkArguments(var1);
         Field var3 = (Field)this.getMember();
         Object var2;
         if (this.getInstanceClass() != null) {
            var2 = ArraysKt.first(var1);
         } else {
            var2 = null;
         }

         var3.set(var2, ArraysKt.last(var1));
         return Unit.INSTANCE;
      }

      public void checkArguments(Object[] var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         super.checkArguments(var1);
         if (this.notNull && ArraysKt.last(var1) == null) {
            throw new IllegalArgumentException("null is not allowed as a value for this property.");
         }
      }

      @Metadata(
         d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0002\u0010\rR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "boundReceiver", "", "(Ljava/lang/reflect/Field;ZLjava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class BoundInstance extends FieldSetter implements BoundCaller {
         private final Object boundReceiver;

         public BoundInstance(Field var1, boolean var2, Object var3) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, var2, false, (DefaultConstructorMarker)null);
            this.boundReceiver = var3;
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            ((Field)this.getMember()).set(this.boundReceiver, ArraysKt.first(var1));
            return Unit.INSTANCE;
         }
      }

      @Metadata(
         d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0019\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "(Ljava/lang/reflect/Field;Z)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class BoundJvmStaticInObject extends FieldSetter implements BoundCaller {
         public BoundJvmStaticInObject(Field var1, boolean var2) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, var2, false, (DefaultConstructorMarker)null);
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            ((Field)this.getMember()).set((Object)null, ArraysKt.last(var1));
            return Unit.INSTANCE;
         }
      }

      @Metadata(
         d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class Instance extends FieldSetter {
         public Instance(Field var1, boolean var2) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, var2, true, (DefaultConstructorMarker)null);
         }
      }

      @Metadata(
         d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "(Ljava/lang/reflect/Field;Z)V", "checkArguments", "", "args", "", "([Ljava/lang/Object;)V", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class JvmStaticInObject extends FieldSetter {
         public JvmStaticInObject(Field var1, boolean var2) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, var2, true, (DefaultConstructorMarker)null);
         }

         public void checkArguments(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            super.checkArguments(var1);
            this.checkObjectInstance(ArraysKt.firstOrNull(var1));
         }
      }

      @Metadata(
         d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$FieldSetter;", "field", "Ljava/lang/reflect/Field;", "notNull", "", "(Ljava/lang/reflect/Field;Z)V", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class Static extends FieldSetter {
         public Static(Field var1, boolean var2) {
            Intrinsics.checkNotNullParameter(var1, "field");
            super(var1, var2, false, (DefaultConstructorMarker)null);
         }
      }
   }

   @Metadata(
      d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B)\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ%\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0004¢\u0006\u0002\u0010\u000fR\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0006\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Method;", "method", "requiresInstance", "", "parameterTypes", "", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Method;Z[Ljava/lang/reflect/Type;)V", "isVoidMethod", "callMethod", "", "instance", "args", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", "BoundInstance", "BoundJvmStaticInObject", "BoundStatic", "Instance", "JvmStaticInObject", "Static", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Static;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public abstract static class Method extends CallerImpl<java.lang.reflect.Method> {
      private final boolean isVoidMethod;

      private Method(java.lang.reflect.Method var1, boolean var2, Type[] var3) {
         Member var4 = (Member)var1;
         Type var5 = var1.getGenericReturnType();
         Intrinsics.checkNotNullExpressionValue(var5, "method.genericReturnType");
         Class var6;
         if (var2) {
            var6 = var1.getDeclaringClass();
         } else {
            var6 = null;
         }

         super(var4, var5, var6, var3, (DefaultConstructorMarker)null);
         this.isVoidMethod = Intrinsics.areEqual(this.getReturnType(), Void.TYPE);
      }

      // $FF: synthetic method
      public Method(java.lang.reflect.Method var1, boolean var2, Type[] var3, int var4, DefaultConstructorMarker var5) {
         if ((var4 & 2) != 0) {
            var2 = Modifier.isStatic(var1.getModifiers()) ^ true;
         }

         if ((var4 & 4) != 0) {
            var3 = var1.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(var3, "method.genericParameterTypes");
         }

         this(var1, var2, var3, (DefaultConstructorMarker)null);
      }

      // $FF: synthetic method
      public Method(java.lang.reflect.Method var1, boolean var2, Type[] var3, DefaultConstructorMarker var4) {
         this(var1, var2, var3);
      }

      protected final Object callMethod(Object var1, Object[] var2) {
         Intrinsics.checkNotNullParameter(var2, "args");
         var1 = ((java.lang.reflect.Method)this.getMember()).invoke(var1, Arrays.copyOf(var2, var2.length));
         if (this.isVoidMethod) {
            var1 = Unit.INSTANCE;
         }

         return var1;
      }

      @Metadata(
         d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundInstance;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "boundReceiver", "", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class BoundInstance extends Method implements BoundCaller {
         private final Object boundReceiver;

         public BoundInstance(java.lang.reflect.Method var1, Object var2) {
            Intrinsics.checkNotNullParameter(var1, "method");
            super(var1, false, (Type[])null, 4, (DefaultConstructorMarker)null);
            this.boundReceiver = var2;
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            return this.callMethod(this.boundReceiver, var1);
         }
      }

      @Metadata(
         d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0016¢\u0006\u0002\u0010\n¨\u0006\u000b"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundJvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class BoundJvmStaticInObject extends Method implements BoundCaller {
         public BoundJvmStaticInObject(java.lang.reflect.Method var1) {
            Intrinsics.checkNotNullParameter(var1, "method");
            super(var1, false, (Type[])null, 4, (DefaultConstructorMarker)null);
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            return this.callMethod((Object)null, var1);
         }
      }

      @Metadata(
         d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0002\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$BoundStatic;", "Lkotlin/reflect/jvm/internal/calls/BoundCaller;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "boundReceiver", "", "(Ljava/lang/reflect/Method;Ljava/lang/Object;)V", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class BoundStatic extends Method implements BoundCaller {
         private final Object boundReceiver;

         public BoundStatic(java.lang.reflect.Method var1, Object var2) {
            Intrinsics.checkNotNullParameter(var1, "method");
            Companion var3 = CallerImpl.Companion;
            Type[] var4 = var1.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(var4, "method.genericParameterTypes");
            Object[] var5 = (Object[])var4;
            if (var5.length <= 1) {
               var5 = (Object[])(new Type[0]);
            } else {
               var5 = ArraysKt.copyOfRange(var5, 1, var5.length);
               Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.reflect.jvm.internal.calls.CallerImpl.Companion.dropFirst>");
            }

            super(var1, false, (Type[])var5, (DefaultConstructorMarker)null);
            this.boundReceiver = var2;
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            SpreadBuilder var2 = new SpreadBuilder(2);
            var2.add(this.boundReceiver);
            var2.addSpread(var1);
            return this.callMethod((Object)null, var2.toArray(new Object[var2.size()]));
         }
      }

      @Metadata(
         d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Instance;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class Instance extends Method {
         public Instance(java.lang.reflect.Method var1) {
            Intrinsics.checkNotNullParameter(var1, "method");
            super(var1, false, (Type[])null, 6, (DefaultConstructorMarker)null);
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            Object var2 = var1[0];
            Companion var3 = CallerImpl.Companion;
            if (var1.length <= 1) {
               var1 = new Object[0];
            } else {
               var1 = ArraysKt.copyOfRange(var1, 1, var1.length);
               Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type kotlin.Array<T of kotlin.reflect.jvm.internal.calls.CallerImpl.Companion.dropFirst>");
            }

            return this.callMethod(var2, var1);
         }
      }

      @Metadata(
         d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$JvmStaticInObject;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class JvmStaticInObject extends Method {
         public JvmStaticInObject(java.lang.reflect.Method var1) {
            Intrinsics.checkNotNullParameter(var1, "method");
            super(var1, true, (Type[])null, 4, (DefaultConstructorMarker)null);
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            this.checkObjectInstance(ArraysKt.firstOrNull(var1));
            Companion var2 = CallerImpl.Companion;
            if (var1.length <= 1) {
               var1 = new Object[0];
            } else {
               var1 = ArraysKt.copyOfRange(var1, 1, var1.length);
               Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type kotlin.Array<T of kotlin.reflect.jvm.internal.calls.CallerImpl.Companion.dropFirst>");
            }

            return this.callMethod((Object)null, var1);
         }
      }

      @Metadata(
         d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"},
         d2 = {"Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method$Static;", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/reflect/Method;)V", "call", "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      public static final class Static extends Method {
         public Static(java.lang.reflect.Method var1) {
            Intrinsics.checkNotNullParameter(var1, "method");
            super(var1, false, (Type[])null, 6, (DefaultConstructorMarker)null);
         }

         public Object call(Object[] var1) {
            Intrinsics.checkNotNullParameter(var1, "args");
            this.checkArguments(var1);
            return this.callMethod((Object)null, var1);
         }
      }
   }
}
