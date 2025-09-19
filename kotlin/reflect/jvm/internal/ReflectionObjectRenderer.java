package kotlin.reflect.jvm.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter;
import kotlin.reflect.KParameter.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014J\u001a\u0010\u0015\u001a\u00020\u0016*\u00060\u0017j\u0002`\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u0016*\u00060\u0017j\u0002`\u00182\u0006\u0010\u001c\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lkotlin/reflect/jvm/internal/ReflectionObjectRenderer;", "", "()V", "renderer", "Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;", "renderCallable", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "renderFunction", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "renderLambda", "invoke", "renderParameter", "parameter", "Lkotlin/reflect/jvm/internal/KParameterImpl;", "renderProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "renderType", "type", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "appendReceiverType", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "receiver", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "appendReceivers", "callable", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ReflectionObjectRenderer {
   public static final ReflectionObjectRenderer INSTANCE = new ReflectionObjectRenderer();
   private static final DescriptorRenderer renderer;

   static {
      renderer = DescriptorRenderer.FQ_NAMES_IN_TYPES;
   }

   private ReflectionObjectRenderer() {
   }

   private final void appendReceiverType(StringBuilder var1, ReceiverParameterDescriptor var2) {
      if (var2 != null) {
         KotlinType var3 = var2.getType();
         Intrinsics.checkNotNullExpressionValue(var3, "receiver.type");
         var1.append(this.renderType(var3));
         var1.append(".");
      }

   }

   private final void appendReceivers(StringBuilder var1, CallableDescriptor var2) {
      ReceiverParameterDescriptor var4 = UtilKt.getInstanceReceiverParameter(var2);
      ReceiverParameterDescriptor var5 = var2.getExtensionReceiverParameter();
      this.appendReceiverType(var1, var4);
      boolean var3;
      if (var4 != null && var5 != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         var1.append("(");
      }

      this.appendReceiverType(var1, var5);
      if (var3) {
         var1.append(")");
      }

   }

   private final String renderCallable(CallableDescriptor var1) {
      String var3;
      if (var1 instanceof PropertyDescriptor) {
         var3 = this.renderProperty((PropertyDescriptor)var1);
      } else {
         if (!(var1 instanceof FunctionDescriptor)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Illegal callable: ");
            var2.append(var1);
            throw new IllegalStateException(var2.toString().toString());
         }

         var3 = this.renderFunction((FunctionDescriptor)var1);
      }

      return var3;
   }

   public final String renderFunction(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      StringBuilder var3 = new StringBuilder();
      var3.append("fun ");
      ReflectionObjectRenderer var2 = INSTANCE;
      var2.appendReceivers(var3, (CallableDescriptor)var1);
      DescriptorRenderer var5 = renderer;
      Name var4 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "descriptor.name");
      var3.append(var5.renderName(var4, true));
      List var8 = var1.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var8, "descriptor.valueParameters");
      CollectionsKt.joinTo$default((Iterable)var8, (Appendable)var3, (CharSequence)", ", (CharSequence)"(", (CharSequence)")", 0, (CharSequence)null, (Function1)null.INSTANCE, 48, (Object)null);
      var3.append(": ");
      KotlinType var6 = var1.getReturnType();
      Intrinsics.checkNotNull(var6);
      var3.append(var2.renderType(var6));
      String var7 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var7, "StringBuilder().apply(builderAction).toString()");
      return var7;
   }

   public final String renderLambda(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "invoke");
      StringBuilder var2 = new StringBuilder();
      ReflectionObjectRenderer var3 = INSTANCE;
      var3.appendReceivers(var2, (CallableDescriptor)var1);
      List var4 = var1.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "invoke.valueParameters");
      CollectionsKt.joinTo$default((Iterable)var4, (Appendable)var2, (CharSequence)", ", (CharSequence)"(", (CharSequence)")", 0, (CharSequence)null, (Function1)null.INSTANCE, 48, (Object)null);
      var2.append(" -> ");
      KotlinType var5 = var1.getReturnType();
      Intrinsics.checkNotNull(var5);
      var2.append(var3.renderType(var5));
      String var6 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var6, "StringBuilder().apply(builderAction).toString()");
      return var6;
   }

   public final String renderParameter(KParameterImpl var1) {
      Intrinsics.checkNotNullParameter(var1, "parameter");
      StringBuilder var3 = new StringBuilder();
      KParameter.Kind var4 = var1.getKind();
      int var2 = ReflectionObjectRenderer.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               StringBuilder var6 = new StringBuilder();
               var6.append("parameter #");
               var6.append(var1.getIndex());
               var6.append(' ');
               var6.append(var1.getName());
               var3.append(var6.toString());
            }
         } else {
            var3.append("instance parameter");
         }
      } else {
         var3.append("extension receiver parameter");
      }

      var3.append(" of ");
      var3.append(INSTANCE.renderCallable((CallableDescriptor)var1.getCallable().getDescriptor()));
      String var5 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var5, "StringBuilder().apply(builderAction).toString()");
      return var5;
   }

   public final String renderProperty(PropertyDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      StringBuilder var3 = new StringBuilder();
      String var2;
      if (var1.isVar()) {
         var2 = "var ";
      } else {
         var2 = "val ";
      }

      var3.append(var2);
      ReflectionObjectRenderer var8 = INSTANCE;
      var8.appendReceivers(var3, (CallableDescriptor)var1);
      DescriptorRenderer var5 = renderer;
      Name var4 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "descriptor.name");
      var3.append(var5.renderName(var4, true));
      var3.append(": ");
      KotlinType var6 = var1.getType();
      Intrinsics.checkNotNullExpressionValue(var6, "descriptor.type");
      var3.append(var8.renderType(var6));
      String var7 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var7, "StringBuilder().apply(builderAction).toString()");
      return var7;
   }

   public final String renderType(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return renderer.renderType(var1);
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Kind.values().length];
         var0[Kind.EXTENSION_RECEIVER.ordinal()] = 1;
         var0[Kind.INSTANCE.ordinal()] = 2;
         var0[Kind.VALUE.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
