package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

@Metadata(
   d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\u0013\u0010)\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010+H\u0096\u0002J\b\u0010,\u001a\u00020\u0005H\u0016J\b\u0010-\u001a\u00020\"H\u0016R!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006."},
   d2 = {"Lkotlin/reflect/jvm/internal/KParameterImpl;", "Lkotlin/reflect/KParameter;", "callable", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "index", "", "kind", "Lkotlin/reflect/KParameter$Kind;", "computeDescriptor", "Lkotlin/Function0;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "(Lkotlin/reflect/jvm/internal/KCallableImpl;ILkotlin/reflect/KParameter$Kind;Lkotlin/jvm/functions/Function0;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "annotations$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getCallable", "()Lkotlin/reflect/jvm/internal/KCallableImpl;", "descriptor", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor$delegate", "getIndex", "()I", "isOptional", "", "()Z", "isVararg", "getKind", "()Lkotlin/reflect/KParameter$Kind;", "name", "", "getName", "()Ljava/lang/String;", "type", "Lkotlin/reflect/KType;", "getType", "()Lkotlin/reflect/KType;", "equals", "other", "", "hashCode", "toString", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class KParameterImpl implements KParameter {
   static final KProperty<Object>[] $$delegatedProperties;
   private final ReflectProperties.LazySoftVal annotations$delegate;
   private final KCallableImpl<?> callable;
   private final ReflectProperties.LazySoftVal descriptor$delegate;
   private final int index;
   private final KParameter.Kind kind;

   static {
      Class var0 = KParameterImpl.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "annotations", "getAnnotations()Ljava/util/List;")))};
   }

   public KParameterImpl(KCallableImpl<?> var1, int var2, KParameter.Kind var3, Function0<? extends ParameterDescriptor> var4) {
      Intrinsics.checkNotNullParameter(var1, "callable");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var4, "computeDescriptor");
      super();
      this.callable = var1;
      this.index = var2;
      this.kind = var3;
      this.descriptor$delegate = ReflectProperties.lazySoft(var4);
      this.annotations$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends Annotation>>(this) {
         final KParameterImpl this$0;

         {
            this.this$0 = var1;
         }

         public final List<Annotation> invoke() {
            return UtilKt.computeAnnotations((Annotated)this.this$0.getDescriptor());
         }
      }));
   }

   private final ParameterDescriptor getDescriptor() {
      Object var1 = this.descriptor$delegate.getValue(this, $$delegatedProperties[0]);
      Intrinsics.checkNotNullExpressionValue(var1, "<get-descriptor>(...)");
      return (ParameterDescriptor)var1;
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof KParameterImpl) {
         KCallableImpl var3 = this.callable;
         KParameterImpl var4 = (KParameterImpl)var1;
         if (Intrinsics.areEqual(var3, var4.callable) && this.getIndex() == var4.getIndex()) {
            var2 = true;
            return var2;
         }
      }

      var2 = false;
      return var2;
   }

   public List<Annotation> getAnnotations() {
      Object var1 = this.annotations$delegate.getValue(this, $$delegatedProperties[1]);
      Intrinsics.checkNotNullExpressionValue(var1, "<get-annotations>(...)");
      return (List)var1;
   }

   public final KCallableImpl<?> getCallable() {
      return this.callable;
   }

   public int getIndex() {
      return this.index;
   }

   public KParameter.Kind getKind() {
      return this.kind;
   }

   public String getName() {
      ParameterDescriptor var2 = this.getDescriptor();
      boolean var1 = var2 instanceof ValueParameterDescriptor;
      Object var3 = null;
      ValueParameterDescriptor var4;
      if (var1) {
         var4 = (ValueParameterDescriptor)var2;
      } else {
         var4 = null;
      }

      if (var4 == null) {
         return null;
      } else if (var4.getContainingDeclaration().hasSynthesizedParameterNames()) {
         return null;
      } else {
         Name var5 = var4.getName();
         Intrinsics.checkNotNullExpressionValue(var5, "valueParameter.name");
         String var6;
         if (var5.isSpecial()) {
            var6 = (String)var3;
         } else {
            var6 = var5.asString();
         }

         return var6;
      }
   }

   public KType getType() {
      KotlinType var1 = this.getDescriptor().getType();
      Intrinsics.checkNotNullExpressionValue(var1, "descriptor.type");
      return (KType)(new KTypeImpl(var1, (Function0)(new Function0<Type>(this) {
         final KParameterImpl this$0;

         {
            this.this$0 = var1;
         }

         public final Type invoke() {
            ParameterDescriptor var1 = this.this$0.getDescriptor();
            Type var3;
            if (var1 instanceof ReceiverParameterDescriptor && Intrinsics.areEqual(UtilKt.getInstanceReceiverParameter((CallableDescriptor)this.this$0.getCallable().getDescriptor()), var1) && this.this$0.getCallable().getDescriptor().getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
               DeclarationDescriptor var2 = this.this$0.getCallable().getDescriptor().getContainingDeclaration();
               Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
               Class var4 = UtilKt.toJavaClass((ClassDescriptor)var2);
               if (var4 == null) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Cannot determine receiver Java type of inherited declaration: ");
                  var5.append(var1);
                  throw new KotlinReflectionInternalError(var5.toString());
               }

               var3 = (Type)var4;
            } else {
               var3 = (Type)this.this$0.getCallable().getCaller().getParameterTypes().get(this.this$0.getIndex());
            }

            return var3;
         }
      })));
   }

   public int hashCode() {
      return this.callable.hashCode() * 31 + Integer.valueOf(this.getIndex()).hashCode();
   }

   public boolean isOptional() {
      ParameterDescriptor var2 = this.getDescriptor();
      ValueParameterDescriptor var3;
      if (var2 instanceof ValueParameterDescriptor) {
         var3 = (ValueParameterDescriptor)var2;
      } else {
         var3 = null;
      }

      boolean var1;
      if (var3 != null) {
         var1 = DescriptorUtilsKt.declaresOrInheritsDefaultValue(var3);
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isVararg() {
      ParameterDescriptor var2 = this.getDescriptor();
      boolean var1;
      if (var2 instanceof ValueParameterDescriptor && ((ValueParameterDescriptor)var2).getVarargElementType() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      return ReflectionObjectRenderer.INSTANCE.renderParameter(this);
   }
}
