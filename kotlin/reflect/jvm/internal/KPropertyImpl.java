package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.full.IllegalPropertyDelegateAccessException;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.DescriptorsJvmAbiUtil;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;

@Metadata(
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\b \u0018\u0000 @*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0004?@ABB)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB\u0017\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eB3\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0011J\n\u00104\u001a\u0004\u0018\u000105H\u0004J\u0013\u00106\u001a\u00020)2\b\u00107\u001a\u0004\u0018\u00010\nH\u0096\u0002J(\u00108\u001a\u0004\u0018\u00010\n2\b\u00109\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u00010\n2\b\u0010;\u001a\u0004\u0018\u00010\nH\u0004J\b\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020\u0007H\u0016R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\r0\r0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001dR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010*R\u0014\u0010+\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010*R\u0014\u0010,\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0013\u0010.\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u00102¨\u0006C"},
   d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl;", "V", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "Lkotlin/reflect/KProperty;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "name", "", "signature", "boundReceiver", "", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "descriptorInitialValue", "rawBoundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ljava/lang/Object;)V", "_descriptor", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "kotlin.jvm.PlatformType", "_javaField", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Ljava/lang/reflect/Field;", "getBoundReceiver", "()Ljava/lang/Object;", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "defaultCaller", "getDefaultCaller", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "getter", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "getGetter", "()Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "isBound", "", "()Z", "isConst", "isLateinit", "isSuspend", "javaField", "getJavaField", "()Ljava/lang/reflect/Field;", "getName", "()Ljava/lang/String;", "getSignature", "computeDelegateSource", "Ljava/lang/reflect/Member;", "equals", "other", "getDelegateImpl", "fieldOrMethod", "receiver1", "receiver2", "hashCode", "", "toString", "Accessor", "Companion", "Getter", "Setter", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class KPropertyImpl<V> extends KCallableImpl<V> implements KProperty<V> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Object EXTENSION_PROPERTY_DELEGATE = new Object();
   private final ReflectProperties.LazySoftVal<PropertyDescriptor> _descriptor;
   private final ReflectProperties.LazyVal<Field> _javaField;
   private final KDeclarationContainerImpl container;
   private final String name;
   private final Object rawBoundReceiver;
   private final String signature;

   public KPropertyImpl(KDeclarationContainerImpl var1, String var2, String var3, Object var4) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "name");
      Intrinsics.checkNotNullParameter(var3, "signature");
      this(var1, var2, var3, (PropertyDescriptor)null, var4);
   }

   private KPropertyImpl(KDeclarationContainerImpl var1, String var2, String var3, PropertyDescriptor var4, Object var5) {
      this.container = var1;
      this.name = var2;
      this.signature = var3;
      this.rawBoundReceiver = var5;
      ReflectProperties.LazyVal var6 = ReflectProperties.lazy((Function0)(new Function0<Field>(this) {
         final KPropertyImpl<V> this$0;

         {
            this.this$0 = var1;
         }

         public final Field invoke() {
            JvmPropertySignature var2 = RuntimeTypeMapper.INSTANCE.mapPropertySignature(this.this$0.getDescriptor());
            boolean var1 = var2 instanceof JvmPropertySignature.KotlinProperty;
            Object var4 = null;
            Field var8;
            if (var1) {
               JvmPropertySignature.KotlinProperty var3 = (JvmPropertySignature.KotlinProperty)var2;
               PropertyDescriptor var6 = var3.getDescriptor();
               JvmMemberSignature.Field var5 = JvmProtoBufUtil.getJvmFieldSignature$default(JvmProtoBufUtil.INSTANCE, var3.getProto(), var3.getNameResolver(), var3.getTypeTable(), false, 8, (Object)null);
               var8 = (Field)var4;
               if (var5 != null) {
                  KPropertyImpl var9 = this.this$0;
                  Class var10;
                  if (!DescriptorsJvmAbiUtil.isPropertyWithBackingFieldInOuterClass(var6) && !JvmProtoBufUtil.isMovedFromInterfaceCompanion(var3.getProto())) {
                     DeclarationDescriptor var11 = var6.getContainingDeclaration();
                     if (var11 instanceof ClassDescriptor) {
                        var10 = UtilKt.toJavaClass((ClassDescriptor)var11);
                     } else {
                        var10 = var9.getContainer().getJClass();
                     }
                  } else {
                     var10 = var9.getContainer().getJClass().getEnclosingClass();
                  }

                  var8 = (Field)var4;
                  if (var10 != null) {
                     try {
                        var8 = var10.getDeclaredField(var5.getName());
                     } catch (NoSuchFieldException var7) {
                        var8 = (Field)null;
                        var8 = (Field)var4;
                     }
                  }
               }
            } else if (var2 instanceof JvmPropertySignature.JavaField) {
               var8 = ((JvmPropertySignature.JavaField)var2).getField();
            } else if (var2 instanceof JvmPropertySignature.JavaMethodProperty) {
               var8 = (Field)var4;
            } else {
               if (!(var2 instanceof JvmPropertySignature.MappedKotlinProperty)) {
                  throw new NoWhenBranchMatchedException();
               }

               var8 = (Field)var4;
            }

            return var8;
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var6, "lazy {\n        when (val…y -> null\n        }\n    }");
      this._javaField = var6;
      ReflectProperties.LazySoftVal var7 = ReflectProperties.lazySoft(var4, (Function0)(new Function0<PropertyDescriptor>(this) {
         final KPropertyImpl<V> this$0;

         {
            this.this$0 = var1;
         }

         public final PropertyDescriptor invoke() {
            return this.this$0.getContainer().findPropertyDescriptor(this.this$0.getName(), this.this$0.getSignature());
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var7, "lazySoft(descriptorIniti…or(name, signature)\n    }");
      this._descriptor = var7;
   }

   public KPropertyImpl(KDeclarationContainerImpl var1, PropertyDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "descriptor");
      String var3 = var2.getName().asString();
      Intrinsics.checkNotNullExpressionValue(var3, "descriptor.name.asString()");
      this(var1, var3, RuntimeTypeMapper.INSTANCE.mapPropertySignature(var2).asString(), var2, CallableReference.NO_RECEIVER);
   }

   protected final Member computeDelegateSource() {
      if (!this.getDescriptor().isDelegated()) {
         return null;
      } else {
         JvmPropertySignature var1 = RuntimeTypeMapper.INSTANCE.mapPropertySignature(this.getDescriptor());
         if (var1 instanceof JvmPropertySignature.KotlinProperty) {
            JvmPropertySignature.KotlinProperty var2 = (JvmPropertySignature.KotlinProperty)var1;
            if (var2.getSignature().hasDelegateMethod()) {
               JvmProtoBuf.JvmMethodSignature var3 = var2.getSignature().getDelegateMethod();
               if (var3.hasName() && var3.hasDesc()) {
                  String var4 = var2.getNameResolver().getString(var3.getName());
                  String var5 = var2.getNameResolver().getString(var3.getDesc());
                  return (Member)this.getContainer().findMethodBySignature(var4, var5);
               }

               return null;
            }
         }

         return (Member)this.getJavaField();
      }
   }

   public boolean equals(Object var1) {
      KPropertyImpl var4 = UtilKt.asKPropertyImpl(var1);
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

   public final Object getBoundReceiver() {
      return InlineClassAwareCallerKt.coerceToExpectedReceiverType(this.rawBoundReceiver, (CallableMemberDescriptor)this.getDescriptor());
   }

   public Caller<?> getCaller() {
      return this.getGetter().getCaller();
   }

   public KDeclarationContainerImpl getContainer() {
      return this.container;
   }

   public Caller<?> getDefaultCaller() {
      return this.getGetter().getDefaultCaller();
   }

   protected final Object getDelegateImpl(Member var1, Object var2, Object var3) {
      IllegalAccessException var10000;
      label159: {
         Object var7;
         boolean var10001;
         try {
            var7 = EXTENSION_PROPERTY_DELEGATE;
         } catch (IllegalAccessException var18) {
            var10000 = var18;
            var10001 = false;
            break label159;
         }

         StringBuilder var26;
         label166: {
            if (var2 == var7 || var3 == var7) {
               try {
                  if (this.getDescriptor().getExtensionReceiverParameter() == null) {
                     break label166;
                  }
               } catch (IllegalAccessException var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label159;
               }
            }

            Object var5;
            label145: {
               try {
                  if (this.isBound()) {
                     var5 = this.getBoundReceiver();
                     break label145;
                  }
               } catch (IllegalAccessException var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label159;
               }

               var5 = var2;
            }

            boolean var4;
            if (var5 != var7) {
               var4 = true;
            } else {
               var4 = false;
            }

            Method var6 = null;
            if (!var4) {
               var5 = null;
            }

            label137: {
               try {
                  if (this.isBound()) {
                     break label137;
                  }
               } catch (IllegalAccessException var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label159;
               }

               var2 = var3;
            }

            if (var2 != var7) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (!var4) {
               var2 = null;
            }

            Object var25;
            if (var1 == null) {
               var25 = var6;
            } else {
               try {
                  if (var1 instanceof Field) {
                     var25 = ((Field)var1).get(var5);
                     return var25;
                  }
               } catch (IllegalAccessException var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label159;
               }

               int var33;
               label127: {
                  try {
                     if (var1 instanceof Method) {
                        var33 = ((Method)var1).getParameterTypes().length;
                        break label127;
                     }
                  } catch (IllegalAccessException var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label159;
                  }

                  try {
                     var26 = new StringBuilder();
                     var26.append("delegate field/method ");
                     var26.append(var1);
                     var26.append(" neither field nor method");
                     AssertionError var27 = new AssertionError(var26.toString());
                     throw var27;
                  } catch (IllegalAccessException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label159;
                  }
               }

               if (var33 != 0) {
                  Class var24;
                  if (var33 != 1) {
                     if (var33 != 2) {
                        try {
                           StringBuilder var31 = new StringBuilder();
                           var31.append("delegate method ");
                           var31.append(var1);
                           var31.append(" should take 0, 1, or 2 parameters");
                           AssertionError var29 = new AssertionError(var31.toString());
                           throw var29;
                        } catch (IllegalAccessException var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label159;
                        }
                     }

                     try {
                        var6 = (Method)var1;
                     } catch (IllegalAccessException var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label159;
                     }

                     var3 = var2;
                     if (var2 == null) {
                        try {
                           var24 = ((Method)var1).getParameterTypes()[1];
                           Intrinsics.checkNotNullExpressionValue(var24, "fieldOrMethod.parameterTypes[1]");
                           var3 = UtilKt.defaultPrimitiveValue((Type)var24);
                        } catch (IllegalAccessException var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label159;
                        }
                     }

                     try {
                        var25 = var6.invoke((Object)null, var5, var3);
                     } catch (IllegalAccessException var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label159;
                     }
                  } else {
                     Method var32;
                     try {
                        var32 = (Method)var1;
                     } catch (IllegalAccessException var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label159;
                     }

                     var2 = var5;
                     if (var5 == null) {
                        try {
                           var24 = ((Method)var1).getParameterTypes()[0];
                           Intrinsics.checkNotNullExpressionValue(var24, "fieldOrMethod.parameterTypes[0]");
                           var2 = UtilKt.defaultPrimitiveValue((Type)var24);
                        } catch (IllegalAccessException var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label159;
                        }
                     }

                     try {
                        var25 = var32.invoke((Object)null, var2);
                     } catch (IllegalAccessException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label159;
                     }
                  }
               } else {
                  try {
                     var25 = ((Method)var1).invoke((Object)null);
                  } catch (IllegalAccessException var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label159;
                  }
               }
            }

            return var25;
         }

         try {
            var26 = new StringBuilder();
            var26.append('\'');
            var26.append(this);
            var26.append("' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            RuntimeException var30 = new RuntimeException(var26.toString());
            throw var30;
         } catch (IllegalAccessException var10) {
            var10000 = var10;
            var10001 = false;
         }
      }

      IllegalAccessException var28 = var10000;
      throw new IllegalPropertyDelegateAccessException(var28);
   }

   public PropertyDescriptor getDescriptor() {
      Object var1 = this._descriptor.invoke();
      Intrinsics.checkNotNullExpressionValue(var1, "_descriptor()");
      return (PropertyDescriptor)var1;
   }

   public abstract Getter<V> getGetter();

   public final Field getJavaField() {
      return (Field)this._javaField.invoke();
   }

   public String getName() {
      return this.name;
   }

   public final String getSignature() {
      return this.signature;
   }

   public int hashCode() {
      return (this.getContainer().hashCode() * 31 + this.getName().hashCode()) * 31 + this.signature.hashCode();
   }

   public boolean isBound() {
      return Intrinsics.areEqual(this.rawBoundReceiver, CallableReference.NO_RECEIVER) ^ true;
   }

   public boolean isConst() {
      return this.getDescriptor().isConst();
   }

   public boolean isLateinit() {
      return this.getDescriptor().isLateInit();
   }

   public boolean isSuspend() {
      return false;
   }

   public String toString() {
      return ReflectionObjectRenderer.INSTANCE.renderProperty(this.getDescriptor());
   }

   @Metadata(
      d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0001*\u0006\b\u0002\u0010\u0002 \u00012\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00020\u0005B\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0015R\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001cX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"},
      d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "PropertyType", "ReturnType", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "Lkotlin/reflect/KProperty$Accessor;", "Lkotlin/reflect/KFunction;", "()V", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "defaultCaller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getDefaultCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyAccessorDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "isBound", "", "()Z", "isExternal", "isInfix", "isInline", "isOperator", "isSuspend", "property", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", "getProperty", "()Lkotlin/reflect/jvm/internal/KPropertyImpl;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public abstract static class Accessor<PropertyType, ReturnType> extends KCallableImpl<ReturnType> implements KFunction<ReturnType>, KProperty.Accessor<PropertyType> {
      public KDeclarationContainerImpl getContainer() {
         return this.getProperty().getContainer();
      }

      public Caller<?> getDefaultCaller() {
         return null;
      }

      public abstract PropertyAccessorDescriptor getDescriptor();

      public abstract KPropertyImpl<PropertyType> getProperty();

      public boolean isBound() {
         return this.getProperty().isBound();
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
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"},
      d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Companion;", "", "()V", "EXTENSION_PROPERTY_DELEGATE", "getEXTENSION_PROPERTY_DELEGATE", "()Ljava/lang/Object;", "kotlin-reflection"},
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

      public final Object getEXTENSION_PROPERTY_DELEGATE() {
         return KPropertyImpl.EXTENSION_PROPERTY_DELEGATE;
      }
   }

   @Metadata(
      d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0016R\u001f\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"},
      d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "V", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "Lkotlin/reflect/KProperty$Getter;", "()V", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyGetterDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", "descriptor$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "name", "", "getName", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public abstract static class Getter<V> extends Accessor<V, V> implements KProperty.Getter<V> {
      static final KProperty<Object>[] $$delegatedProperties;
      private final ReflectProperties.LazyVal caller$delegate = ReflectProperties.lazy((Function0)(new Function0<Caller<?>>(this) {
         final Getter<V> this$0;

         {
            this.this$0 = var1;
         }

         public final Caller<?> invoke() {
            return KPropertyImplKt.access$computeCallerForAccessor((Accessor)this.this$0, true);
         }
      }));
      private final ReflectProperties.LazySoftVal descriptor$delegate = ReflectProperties.lazySoft((Function0)(new Function0<PropertyGetterDescriptor>(this) {
         final Getter<V> this$0;

         {
            this.this$0 = var1;
         }

         public final PropertyGetterDescriptor invoke() {
            PropertyGetterDescriptor var2 = this.this$0.getProperty().getDescriptor().getGetter();
            PropertyGetterDescriptor var1 = var2;
            if (var2 == null) {
               var1 = (PropertyGetterDescriptor)DescriptorFactory.createDefaultGetter(this.this$0.getProperty().getDescriptor(), Annotations.Companion.getEMPTY());
            }

            return var1;
         }
      }));

      static {
         Class var0 = Getter.class;
         $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;")))};
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof Getter && Intrinsics.areEqual(this.getProperty(), ((Getter)var1).getProperty())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public Caller<?> getCaller() {
         Object var1 = this.caller$delegate.getValue(this, $$delegatedProperties[1]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-caller>(...)");
         return (Caller)var1;
      }

      public PropertyGetterDescriptor getDescriptor() {
         Object var1 = this.descriptor$delegate.getValue(this, $$delegatedProperties[0]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-descriptor>(...)");
         return (PropertyGetterDescriptor)var1;
      }

      public String getName() {
         StringBuilder var1 = new StringBuilder();
         var1.append("<get-");
         var1.append(this.getProperty().getName());
         var1.append('>');
         return var1.toString();
      }

      public int hashCode() {
         return this.getProperty().hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("getter of ");
         var1.append(this.getProperty());
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0016R\u001f\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001d"},
      d2 = {"Lkotlin/reflect/jvm/internal/KPropertyImpl$Setter;", "V", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "", "Lkotlin/reflect/KMutableProperty$Setter;", "()V", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertySetterDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", "descriptor$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "name", "", "getName", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public abstract static class Setter<V> extends Accessor<V, Unit> implements KMutableProperty.Setter<V> {
      static final KProperty<Object>[] $$delegatedProperties;
      private final ReflectProperties.LazyVal caller$delegate = ReflectProperties.lazy((Function0)(new Function0<Caller<?>>(this) {
         final Setter<V> this$0;

         {
            this.this$0 = var1;
         }

         public final Caller<?> invoke() {
            return KPropertyImplKt.access$computeCallerForAccessor((Accessor)this.this$0, false);
         }
      }));
      private final ReflectProperties.LazySoftVal descriptor$delegate = ReflectProperties.lazySoft((Function0)(new Function0<PropertySetterDescriptor>(this) {
         final Setter<V> this$0;

         {
            this.this$0 = var1;
         }

         public final PropertySetterDescriptor invoke() {
            PropertySetterDescriptor var2 = this.this$0.getProperty().getDescriptor().getSetter();
            PropertySetterDescriptor var1 = var2;
            if (var2 == null) {
               var1 = (PropertySetterDescriptor)DescriptorFactory.createDefaultSetter(this.this$0.getProperty().getDescriptor(), Annotations.Companion.getEMPTY(), Annotations.Companion.getEMPTY());
            }

            return var1;
         }
      }));

      static {
         Class var0 = Setter.class;
         $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;")))};
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof Setter && Intrinsics.areEqual(this.getProperty(), ((Setter)var1).getProperty())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public Caller<?> getCaller() {
         Object var1 = this.caller$delegate.getValue(this, $$delegatedProperties[1]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-caller>(...)");
         return (Caller)var1;
      }

      public PropertySetterDescriptor getDescriptor() {
         Object var1 = this.descriptor$delegate.getValue(this, $$delegatedProperties[0]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-descriptor>(...)");
         return (PropertySetterDescriptor)var1;
      }

      public String getName() {
         StringBuilder var1 = new StringBuilder();
         var1.append("<set-");
         var1.append(this.getProperty().getName());
         var1.append('>');
         return var1.toString();
      }

      public int hashCode() {
         return this.getProperty().hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("setter of ");
         var1.append(this.getProperty());
         return var1.toString();
      }
   }
}
