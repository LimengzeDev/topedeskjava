package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class BuiltInAnnotationDescriptor implements AnnotationDescriptor {
   private final Map<Name, ConstantValue<?>> allValueArguments;
   private final KotlinBuiltIns builtIns;
   private final FqName fqName;
   private final Lazy type$delegate;

   public BuiltInAnnotationDescriptor(KotlinBuiltIns var1, FqName var2, Map<Name, ? extends ConstantValue<?>> var3) {
      Intrinsics.checkNotNullParameter(var1, "builtIns");
      Intrinsics.checkNotNullParameter(var2, "fqName");
      Intrinsics.checkNotNullParameter(var3, "allValueArguments");
      super();
      this.builtIns = var1;
      this.fqName = var2;
      this.allValueArguments = var3;
      this.type$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<SimpleType>(this) {
         final BuiltInAnnotationDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final SimpleType invoke() {
            return this.this$0.builtIns.getBuiltInClassByFqName(this.this$0.getFqName()).getDefaultType();
         }
      }));
   }

   public Map<Name, ConstantValue<?>> getAllValueArguments() {
      return this.allValueArguments;
   }

   public FqName getFqName() {
      return this.fqName;
   }

   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE");
      return var1;
   }

   public KotlinType getType() {
      Object var1 = this.type$delegate.getValue();
      Intrinsics.checkNotNullExpressionValue(var1, "<get-type>(...)");
      return (KotlinType)var1;
   }
}
