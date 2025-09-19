package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.calls.CallerKt;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.InlineClassManglingRulesKt;

@Metadata(
   d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B)\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\fB\u0017\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fB5\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0012J.\u00102\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u000304032\n\u00105\u001a\u0006\u0012\u0002\b\u0003042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00106\u001a\u00020)H\u0002J\u0010\u00107\u001a\u0002082\u0006\u00105\u001a\u000209H\u0002J\u0010\u0010:\u001a\u0002082\u0006\u00105\u001a\u000209H\u0002J\u0010\u0010;\u001a\u0002082\u0006\u00105\u001a\u000209H\u0002J\u0013\u0010<\u001a\u00020)2\b\u0010=\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010>\u001a\u00020\u0014H\u0016J\b\u0010?\u001a\u00020\tH\u0016R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R!\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\"\u0010\u001cR\u001b\u0010\r\u001a\u00020\u000e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010*R\u0014\u0010+\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010*R\u0014\u0010,\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0014\u0010.\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*R\u0014\u0010/\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010*R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"},
   d2 = {"Lkotlin/reflect/jvm/internal/KFunctionImpl;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "Lkotlin/reflect/KFunction;", "Lkotlin/jvm/internal/FunctionBase;", "Lkotlin/reflect/jvm/internal/FunctionWithAllInvokes;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "name", "", "signature", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "descriptorInitialValue", "rawBoundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "arity", "", "getArity", "()I", "getBoundReceiver", "()Ljava/lang/Object;", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "defaultCaller", "getDefaultCaller", "defaultCaller$delegate", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "descriptor$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "isBound", "", "()Z", "isExternal", "isInfix", "isInline", "isOperator", "isSuspend", "getName", "()Ljava/lang/String;", "createConstructorCaller", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "member", "isDefault", "createInstanceMethodCaller", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "Ljava/lang/reflect/Method;", "createJvmStaticInObjectCaller", "createStaticMethodCaller", "equals", "other", "hashCode", "toString", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class KFunctionImpl extends KCallableImpl<Object> implements FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes {
   static final KProperty<Object>[] $$delegatedProperties;
   private final ReflectProperties.LazyVal caller$delegate;
   private final KDeclarationContainerImpl container;
   private final ReflectProperties.LazyVal defaultCaller$delegate;
   private final ReflectProperties.LazySoftVal descriptor$delegate;
   private final Object rawBoundReceiver;
   private final String signature;

   static {
      Class var0 = KFunctionImpl.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "defaultCaller", "getDefaultCaller()Lkotlin/reflect/jvm/internal/calls/Caller;")))};
   }

   public KFunctionImpl(KDeclarationContainerImpl var1, String var2, String var3, Object var4) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "name");
      Intrinsics.checkNotNullParameter(var3, "signature");
      this(var1, var2, var3, (FunctionDescriptor)null, var4);
   }

   private KFunctionImpl(KDeclarationContainerImpl var1, String var2, String var3, FunctionDescriptor var4, Object var5) {
      this.container = var1;
      this.signature = var3;
      this.rawBoundReceiver = var5;
      this.descriptor$delegate = ReflectProperties.lazySoft(var4, (Function0)(new Function0<FunctionDescriptor>(this, var2) {
         final String $name;
         final KFunctionImpl this$0;

         {
            this.this$0 = var1;
            this.$name = var2;
         }

         public final FunctionDescriptor invoke() {
            return this.this$0.getContainer().findFunctionDescriptor(this.$name, this.this$0.signature);
         }
      }));
      this.caller$delegate = ReflectProperties.lazy((Function0)(new Function0<Caller<? extends Member>>(this) {
         final KFunctionImpl this$0;

         {
            this.this$0 = var1;
         }

         public final Caller<Member> invoke() {
            JvmFunctionSignature var2 = RuntimeTypeMapper.INSTANCE.mapSignature(this.this$0.getDescriptor());
            Member var1;
            Iterator var4;
            Class var7;
            if (var2 instanceof JvmFunctionSignature.KotlinConstructor) {
               if (this.this$0.isAnnotationConstructor()) {
                  var7 = this.this$0.getContainer().getJClass();
                  Iterable var3 = (Iterable)this.this$0.getParameters();
                  Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
                  var4 = var3.iterator();

                  while(var4.hasNext()) {
                     String var11 = ((KParameter)var4.next()).getName();
                     Intrinsics.checkNotNull(var11);
                     var5.add(var11);
                  }

                  return (Caller)(new AnnotationConstructorCaller(var7, (List)var5, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.KOTLIN, (List)null, 16, (DefaultConstructorMarker)null));
               }

               var1 = (Member)this.this$0.getContainer().findConstructorBySignature(((JvmFunctionSignature.KotlinConstructor)var2).getConstructorDesc());
            } else if (var2 instanceof JvmFunctionSignature.KotlinFunction) {
               KDeclarationContainerImpl var6 = this.this$0.getContainer();
               JvmFunctionSignature.KotlinFunction var8 = (JvmFunctionSignature.KotlinFunction)var2;
               var1 = (Member)var6.findMethodBySignature(var8.getMethodName(), var8.getMethodDesc());
            } else if (var2 instanceof JvmFunctionSignature.JavaMethod) {
               var1 = (Member)((JvmFunctionSignature.JavaMethod)var2).getMethod();
            } else {
               if (!(var2 instanceof JvmFunctionSignature.JavaConstructor)) {
                  if (!(var2 instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor)) {
                     throw new NoWhenBranchMatchedException();
                  }

                  List var17 = ((JvmFunctionSignature.FakeJavaAnnotationConstructor)var2).getMethods();
                  var7 = this.this$0.getContainer().getJClass();
                  Iterable var16 = (Iterable)var17;
                  Collection var14 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
                  var4 = var16.iterator();

                  while(var4.hasNext()) {
                     var14.add(((Method)var4.next()).getName());
                  }

                  return (Caller)(new AnnotationConstructorCaller(var7, (List)var14, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.JAVA, var17));
               }

               var1 = (Member)((JvmFunctionSignature.JavaConstructor)var2).getConstructor();
            }

            CallerImpl var10;
            if (var1 instanceof Constructor) {
               KFunctionImpl var9 = this.this$0;
               var10 = var9.createConstructorCaller((Constructor)var1, var9.getDescriptor(), false);
            } else {
               if (!(var1 instanceof Method)) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("Could not compute caller for function: ");
                  var12.append(this.this$0.getDescriptor());
                  var12.append(" (member = ");
                  var12.append(var1);
                  var12.append(')');
                  throw new KotlinReflectionInternalError(var12.toString());
               }

               Method var13 = (Method)var1;
               CallerImpl.Method var15;
               if (!Modifier.isStatic(var13.getModifiers())) {
                  var15 = this.this$0.createInstanceMethodCaller(var13);
               } else if (this.this$0.getDescriptor().getAnnotations().findAnnotation(UtilKt.getJVM_STATIC()) != null) {
                  var15 = this.this$0.createJvmStaticInObjectCaller(var13);
               } else {
                  var15 = this.this$0.createStaticMethodCaller(var13);
               }

               var10 = (CallerImpl)var15;
            }

            return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default((Caller)var10, (CallableMemberDescriptor)this.this$0.getDescriptor(), false, 2, (Object)null);
         }
      }));
      this.defaultCaller$delegate = ReflectProperties.lazy((Function0)(new Function0<Caller<? extends Member>>(this) {
         final KFunctionImpl this$0;

         {
            this.this$0 = var1;
         }

         public final Caller<Member> invoke() {
            JvmFunctionSignature var4 = RuntimeTypeMapper.INSTANCE.mapSignature(this.this$0.getDescriptor());
            boolean var1 = var4 instanceof JvmFunctionSignature.KotlinFunction;
            Caller var3 = null;
            Member var7;
            if (var1) {
               KDeclarationContainerImpl var2 = this.this$0.getContainer();
               JvmFunctionSignature.KotlinFunction var5 = (JvmFunctionSignature.KotlinFunction)var4;
               String var10 = var5.getMethodName();
               String var6 = var5.getMethodDesc();
               Member var15 = this.this$0.getCaller().getMember();
               Intrinsics.checkNotNull(var15);
               var7 = (Member)var2.findDefaultMethod(var10, var6, Modifier.isStatic(var15.getModifiers()) ^ true);
            } else {
               Collection var8;
               Class var9;
               if (var4 instanceof JvmFunctionSignature.KotlinConstructor) {
                  if (this.this$0.isAnnotationConstructor()) {
                     var9 = this.this$0.getContainer().getJClass();
                     Iterable var12 = (Iterable)this.this$0.getParameters();
                     var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var12, 10)));
                     Iterator var14 = var12.iterator();

                     while(var14.hasNext()) {
                        String var17 = ((KParameter)var14.next()).getName();
                        Intrinsics.checkNotNull(var17);
                        var8.add(var17);
                     }

                     return (Caller)(new AnnotationConstructorCaller(var9, (List)var8, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.KOTLIN, (List)null, 16, (DefaultConstructorMarker)null));
                  }

                  var7 = (Member)this.this$0.getContainer().findDefaultConstructor(((JvmFunctionSignature.KotlinConstructor)var4).getConstructorDesc());
               } else {
                  if (var4 instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor) {
                     List var19 = ((JvmFunctionSignature.FakeJavaAnnotationConstructor)var4).getMethods();
                     var9 = this.this$0.getContainer().getJClass();
                     Iterable var20 = (Iterable)var19;
                     var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var20, 10)));
                     Iterator var21 = var20.iterator();

                     while(var21.hasNext()) {
                        var8.add(((Method)var21.next()).getName());
                     }

                     return (Caller)(new AnnotationConstructorCaller(var9, (List)var8, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.JAVA, var19));
                  }

                  var7 = (Member)null;
                  var7 = null;
               }
            }

            CallerImpl var11;
            if (var7 instanceof Constructor) {
               KFunctionImpl var16 = this.this$0;
               var11 = var16.createConstructorCaller((Constructor)var7, var16.getDescriptor(), true);
            } else if (var7 instanceof Method) {
               CallerImpl.Method var13;
               label54: {
                  if (this.this$0.getDescriptor().getAnnotations().findAnnotation(UtilKt.getJVM_STATIC()) != null) {
                     DeclarationDescriptor var18 = this.this$0.getDescriptor().getContainingDeclaration();
                     Intrinsics.checkNotNull(var18, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                     if (!((ClassDescriptor)var18).isCompanionObject()) {
                        var13 = this.this$0.createJvmStaticInObjectCaller((Method)var7);
                        break label54;
                     }
                  }

                  var13 = this.this$0.createStaticMethodCaller((Method)var7);
               }

               var11 = (CallerImpl)var13;
            } else {
               var11 = null;
            }

            if (var11 != null) {
               var3 = InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded((Caller)var11, (CallableMemberDescriptor)this.this$0.getDescriptor(), true);
            }

            return var3;
         }
      }));
   }

   // $FF: synthetic method
   KFunctionImpl(KDeclarationContainerImpl var1, String var2, String var3, FunctionDescriptor var4, Object var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 16) != 0) {
         var5 = CallableReference.NO_RECEIVER;
      }

      this(var1, var2, var3, var4, var5);
   }

   public KFunctionImpl(KDeclarationContainerImpl var1, FunctionDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "descriptor");
      String var3 = var2.getName().asString();
      Intrinsics.checkNotNullExpressionValue(var3, "descriptor.name.asString()");
      this(var1, var3, RuntimeTypeMapper.INSTANCE.mapSignature(var2).asString(), var2, (Object)null, 16, (DefaultConstructorMarker)null);
   }

   private final CallerImpl<Constructor<?>> createConstructorCaller(Constructor<?> var1, FunctionDescriptor var2, boolean var3) {
      CallerImpl var4;
      if (!var3 && InlineClassManglingRulesKt.shouldHideConstructorDueToInlineClassTypeValueParameters((CallableMemberDescriptor)var2)) {
         if (this.isBound()) {
            var4 = (CallerImpl)(new CallerImpl.AccessorForHiddenBoundConstructor(var1, this.getBoundReceiver()));
         } else {
            var4 = (CallerImpl)(new CallerImpl.AccessorForHiddenConstructor(var1));
         }
      } else if (this.isBound()) {
         var4 = (CallerImpl)(new CallerImpl.BoundConstructor(var1, this.getBoundReceiver()));
      } else {
         var4 = (CallerImpl)(new CallerImpl.Constructor(var1));
      }

      return var4;
   }

   private final CallerImpl.Method createInstanceMethodCaller(Method var1) {
      Object var2;
      if (this.isBound()) {
         var2 = new CallerImpl.Method.BoundInstance(var1, this.getBoundReceiver());
      } else {
         var2 = new CallerImpl.Method.Instance(var1);
      }

      return (CallerImpl.Method)var2;
   }

   private final CallerImpl.Method createJvmStaticInObjectCaller(Method var1) {
      Object var2;
      if (this.isBound()) {
         var2 = new CallerImpl.Method.BoundJvmStaticInObject(var1);
      } else {
         var2 = new CallerImpl.Method.JvmStaticInObject(var1);
      }

      return (CallerImpl.Method)var2;
   }

   private final CallerImpl.Method createStaticMethodCaller(Method var1) {
      Object var2;
      if (this.isBound()) {
         var2 = new CallerImpl.Method.BoundStatic(var1, this.getBoundReceiver());
      } else {
         var2 = new CallerImpl.Method.Static(var1);
      }

      return (CallerImpl.Method)var2;
   }

   private final Object getBoundReceiver() {
      return InlineClassAwareCallerKt.coerceToExpectedReceiverType(this.rawBoundReceiver, (CallableMemberDescriptor)this.getDescriptor());
   }

   public boolean equals(Object var1) {
      KFunctionImpl var4 = UtilKt.asKFunctionImpl(var1);
      boolean var3 = false;
      if (var4 == null) {
         return false;
      } else {
         boolean var2 = var3;
         if (Intrinsics.areEqual(this.getContainer(), var4.getContainer())) {
            var2 = var3;
            if (Intrinsics.areEqual(this.getName(), var4.getName())) {
               var2 = var3;
               if (Intrinsics.areEqual(this.signature, var4.signature)) {
                  var2 = var3;
                  if (Intrinsics.areEqual(this.rawBoundReceiver, var4.rawBoundReceiver)) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public int getArity() {
      return CallerKt.getArity(this.getCaller());
   }

   public Caller<?> getCaller() {
      Object var1 = this.caller$delegate.getValue(this, $$delegatedProperties[1]);
      Intrinsics.checkNotNullExpressionValue(var1, "<get-caller>(...)");
      return (Caller)var1;
   }

   public KDeclarationContainerImpl getContainer() {
      return this.container;
   }

   public Caller<?> getDefaultCaller() {
      return (Caller)this.defaultCaller$delegate.getValue(this, $$delegatedProperties[2]);
   }

   public FunctionDescriptor getDescriptor() {
      Object var1 = this.descriptor$delegate.getValue(this, $$delegatedProperties[0]);
      Intrinsics.checkNotNullExpressionValue(var1, "<get-descriptor>(...)");
      return (FunctionDescriptor)var1;
   }

   public String getName() {
      String var1 = this.getDescriptor().getName().asString();
      Intrinsics.checkNotNullExpressionValue(var1, "descriptor.name.asString()");
      return var1;
   }

   public int hashCode() {
      return (this.getContainer().hashCode() * 31 + this.getName().hashCode()) * 31 + this.signature.hashCode();
   }

   public Object invoke() {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this);
   }

   public Object invoke(Object var1) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1);
   }

   public Object invoke(Object var1, Object var2) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2);
   }

   public Object invoke(Object var1, Object var2, Object var3) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14, Object var15) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14, Object var15, Object var16) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14, Object var15, Object var16, Object var17) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14, Object var15, Object var16, Object var17, Object var18) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14, Object var15, Object var16, Object var17, Object var18, Object var19) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14, Object var15, Object var16, Object var17, Object var18, Object var19, Object var20) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14, Object var15, Object var16, Object var17, Object var18, Object var19, Object var20, Object var21) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21);
   }

   public Object invoke(Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, Object var7, Object var8, Object var9, Object var10, Object var11, Object var12, Object var13, Object var14, Object var15, Object var16, Object var17, Object var18, Object var19, Object var20, Object var21, Object var22) {
      return FunctionWithAllInvokes.DefaultImpls.invoke(this, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22);
   }

   public boolean isBound() {
      return Intrinsics.areEqual(this.rawBoundReceiver, CallableReference.NO_RECEIVER) ^ true;
   }

   public boolean isExternal() {
      return this.getDescriptor().isExternal();
   }

   public boolean isInfix() {
      return this.getDescriptor().isInfix();
   }

   public boolean isInline() {
      return this.getDescriptor().isInline();
   }

   public boolean isOperator() {
      return this.getDescriptor().isOperator();
   }

   public boolean isSuspend() {
      return this.getDescriptor().isSuspend();
   }

   public String toString() {
      return ReflectionObjectRenderer.INSTANCE.renderFunction(this.getDescriptor());
   }
}
