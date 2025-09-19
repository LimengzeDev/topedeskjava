package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

public class JvmDescriptorTypeWriter<T> {
   private T jvmCurrentType;
   private int jvmCurrentTypeArrayLevel;
   private final JvmTypeFactory<T> jvmTypeFactory;

   public void writeArrayEnd() {
   }

   public void writeArrayType() {
      if (this.jvmCurrentType == null) {
         ++this.jvmCurrentTypeArrayLevel;
      }

   }

   public void writeClass(T var1) {
      Intrinsics.checkNotNullParameter(var1, "objectType");
      this.writeJvmTypeAsIs(var1);
   }

   protected final void writeJvmTypeAsIs(T var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      if (this.jvmCurrentType == null) {
         Object var2 = var1;
         if (this.jvmCurrentTypeArrayLevel > 0) {
            JvmTypeFactory var4 = this.jvmTypeFactory;
            StringBuilder var3 = new StringBuilder();
            var3.append(StringsKt.repeat((CharSequence)"[", this.jvmCurrentTypeArrayLevel));
            var3.append(this.jvmTypeFactory.toString(var1));
            var2 = var4.createFromString(var3.toString());
         }

         this.jvmCurrentType = var2;
      }

   }

   public void writeTypeVariable(Name var1, T var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "type");
      this.writeJvmTypeAsIs(var2);
   }
}
