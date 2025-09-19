package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class ConstantValueFactory {
   public static final ConstantValueFactory INSTANCE = new ConstantValueFactory();

   private ConstantValueFactory() {
   }

   private final ArrayValue createArrayValue(List<?> var1, PrimitiveType var2) {
      Iterable var3 = (Iterable)CollectionsKt.toList((Iterable)var1);
      Collection var5 = (Collection)(new ArrayList());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         ConstantValue var6 = this.createConstantValue(var4.next());
         if (var6 != null) {
            var5.add(var6);
         }
      }

      return new ArrayValue((List)var5, (Function1)(new Function1<ModuleDescriptor, KotlinType>(var2) {
         final PrimitiveType $componentType;

         {
            this.$componentType = var1;
         }

         public final KotlinType invoke(ModuleDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "module");
            SimpleType var2 = var1.getBuiltIns().getPrimitiveArrayKotlinType(this.$componentType);
            Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.getPrimi…KotlinType(componentType)");
            return (KotlinType)var2;
         }
      }));
   }

   public final ArrayValue createArrayValue(List<? extends ConstantValue<?>> var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "value");
      Intrinsics.checkNotNullParameter(var2, "type");
      return new ArrayValue(var1, (Function1)(new Function1<ModuleDescriptor, KotlinType>(var2) {
         final KotlinType $type;

         {
            this.$type = var1;
         }

         public final KotlinType invoke(ModuleDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return this.$type;
         }
      }));
   }

   public final ConstantValue<?> createConstantValue(Object var1) {
      ConstantValue var2;
      if (var1 instanceof Byte) {
         var2 = (ConstantValue)(new ByteValue(((Number)var1).byteValue()));
      } else if (var1 instanceof Short) {
         var2 = (ConstantValue)(new ShortValue(((Number)var1).shortValue()));
      } else if (var1 instanceof Integer) {
         var2 = (ConstantValue)(new IntValue(((Number)var1).intValue()));
      } else if (var1 instanceof Long) {
         var2 = (ConstantValue)(new LongValue(((Number)var1).longValue()));
      } else if (var1 instanceof Character) {
         var2 = (ConstantValue)(new CharValue((Character)var1));
      } else if (var1 instanceof Float) {
         var2 = (ConstantValue)(new FloatValue(((Number)var1).floatValue()));
      } else if (var1 instanceof Double) {
         var2 = (ConstantValue)(new DoubleValue(((Number)var1).doubleValue()));
      } else if (var1 instanceof Boolean) {
         var2 = (ConstantValue)(new BooleanValue((Boolean)var1));
      } else if (var1 instanceof String) {
         var2 = (ConstantValue)(new StringValue((String)var1));
      } else if (var1 instanceof byte[]) {
         var2 = (ConstantValue)this.createArrayValue(ArraysKt.toList((byte[])var1), PrimitiveType.BYTE);
      } else if (var1 instanceof short[]) {
         var2 = (ConstantValue)this.createArrayValue(ArraysKt.toList((short[])var1), PrimitiveType.SHORT);
      } else if (var1 instanceof int[]) {
         var2 = (ConstantValue)this.createArrayValue(ArraysKt.toList((int[])var1), PrimitiveType.INT);
      } else if (var1 instanceof long[]) {
         var2 = (ConstantValue)this.createArrayValue(ArraysKt.toList((long[])var1), PrimitiveType.LONG);
      } else if (var1 instanceof char[]) {
         var2 = (ConstantValue)this.createArrayValue(ArraysKt.toList((char[])var1), PrimitiveType.CHAR);
      } else if (var1 instanceof float[]) {
         var2 = (ConstantValue)this.createArrayValue(ArraysKt.toList((float[])var1), PrimitiveType.FLOAT);
      } else if (var1 instanceof double[]) {
         var2 = (ConstantValue)this.createArrayValue(ArraysKt.toList((double[])var1), PrimitiveType.DOUBLE);
      } else if (var1 instanceof boolean[]) {
         var2 = (ConstantValue)this.createArrayValue(ArraysKt.toList((boolean[])var1), PrimitiveType.BOOLEAN);
      } else if (var1 == null) {
         var2 = (ConstantValue)(new NullValue());
      } else {
         var2 = null;
      }

      return var2;
   }
}
