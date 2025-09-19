package kotlin.reflect.jvm.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty0;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u001cB\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\r\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0019J\n\u0010\u001a\u001a\u0004\u0018\u00010\rH\u0016J\u000e\u0010\u001b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0019R(\u0010\u000f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000 \u0012*\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00110\u00110\u0010X\u0088\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"},
   d2 = {"Lkotlin/reflect/jvm/internal/KProperty0Impl;", "V", "Lkotlin/reflect/KProperty0;", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "name", "", "signature", "boundReceiver", "", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "_getter", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Lkotlin/reflect/jvm/internal/KProperty0Impl$Getter;", "kotlin.jvm.PlatformType", "delegateValue", "Lkotlin/Lazy;", "getter", "getGetter", "()Lkotlin/reflect/jvm/internal/KProperty0Impl$Getter;", "get", "()Ljava/lang/Object;", "getDelegate", "invoke", "Getter", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public class KProperty0Impl<V> extends KPropertyImpl<V> implements KProperty0<V> {
   private final ReflectProperties.LazyVal<Getter<V>> _getter;
   private final Lazy<Object> delegateValue;

   public KProperty0Impl(KDeclarationContainerImpl var1, String var2, String var3, Object var4) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "name");
      Intrinsics.checkNotNullParameter(var3, "signature");
      super(var1, var2, var3, var4);
      ReflectProperties.LazyVal var5 = ReflectProperties.lazy((Function0)(new Function0<Getter<? extends V>>(this) {
         final KProperty0Impl<V> this$0;

         {
            this.this$0 = var1;
         }

         public final Getter<V> invoke() {
            return new Getter(this.this$0);
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var5, "lazy { Getter(this) }");
      this._getter = var5;
      this.delegateValue = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<Object>(this) {
         final KProperty0Impl<V> this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke() {
            KProperty0Impl var1 = this.this$0;
            return var1.getDelegateImpl(var1.computeDelegateSource(), (Object)null, (Object)null);
         }
      }));
   }

   public KProperty0Impl(KDeclarationContainerImpl var1, PropertyDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "descriptor");
      super(var1, var2);
      ReflectProperties.LazyVal var3 = ReflectProperties.lazy((Function0)(new Function0<Getter<? extends V>>(this) {
         final KProperty0Impl<V> this$0;

         {
            this.this$0 = var1;
         }

         public final Getter<V> invoke() {
            return new Getter(this.this$0);
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var3, "lazy { Getter(this) }");
      this._getter = var3;
      this.delegateValue = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<Object>(this) {
         final KProperty0Impl<V> this$0;

         {
            this.this$0 = var1;
         }

         public final Object invoke() {
            KProperty0Impl var1 = this.this$0;
            return var1.getDelegateImpl(var1.computeDelegateSource(), (Object)null, (Object)null);
         }
      }));
   }

   public V get() {
      return this.getGetter().call(new Object[0]);
   }

   public Object getDelegate() {
      return this.delegateValue.getValue();
   }

   public Getter<V> getGetter() {
      Object var1 = this._getter.invoke();
      Intrinsics.checkNotNullExpressionValue(var1, "_getter()");
      return (Getter)var1;
   }

   public V invoke() {
      return this.get();
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"},
      d2 = {"Lkotlin/reflect/jvm/internal/KProperty0Impl$Getter;", "R", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "Lkotlin/reflect/KProperty0$Getter;", "property", "Lkotlin/reflect/jvm/internal/KProperty0Impl;", "(Lkotlin/reflect/jvm/internal/KProperty0Impl;)V", "getProperty", "()Lkotlin/reflect/jvm/internal/KProperty0Impl;", "invoke", "()Ljava/lang/Object;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Getter<R> extends KPropertyImpl.Getter<R> implements KProperty0.Getter<R> {
      private final KProperty0Impl<R> property;

      public Getter(KProperty0Impl<? extends R> var1) {
         Intrinsics.checkNotNullParameter(var1, "property");
         super();
         this.property = var1;
      }

      public KProperty0Impl<R> getProperty() {
         return this.property;
      }

      public R invoke() {
         return this.getProperty().get();
      }
   }
}
