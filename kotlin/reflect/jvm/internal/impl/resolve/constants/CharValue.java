package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class CharValue extends IntegerValueConstant<Character> {
   public CharValue(char var1) {
      super(var1);
   }

   private final String getPrintablePart(char var1) {
      String var2;
      if (var1 == '\b') {
         var2 = "\\b";
      } else if (var1 == '\t') {
         var2 = "\\t";
      } else if (var1 == '\n') {
         var2 = "\\n";
      } else if (var1 == '\f') {
         var2 = "\\f";
      } else if (var1 == '\r') {
         var2 = "\\r";
      } else if (this.isPrintableUnicode(var1)) {
         var2 = String.valueOf(var1);
      } else {
         var2 = "?";
      }

      return var2;
   }

   private final boolean isPrintableUnicode(char var1) {
      byte var2 = (byte)Character.getType(var1);
      boolean var3;
      if (var2 != 0 && var2 != 13 && var2 != 14 && var2 != 15 && var2 != 16 && var2 != 18 && var2 != 19) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public SimpleType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      SimpleType var2 = var1.getBuiltIns().getCharType();
      Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.charType");
      return var2;
   }

   public String toString() {
      String var1 = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf((Character)this.getValue()), this.getPrintablePart((Character)this.getValue())}, 2));
      Intrinsics.checkNotNullExpressionValue(var1, "format(this, *args)");
      return var1;
   }
}
