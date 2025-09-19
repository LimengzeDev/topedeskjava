package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public enum PrimitiveType {
   private static final PrimitiveType[] $VALUES;
   BOOLEAN("Boolean"),
   BYTE,
   CHAR;

   public static final Companion Companion;
   DOUBLE,
   FLOAT,
   INT,
   LONG;

   public static final Set<PrimitiveType> NUMBER_TYPES;
   SHORT;

   private final Lazy arrayTypeFqName$delegate;
   private final Name arrayTypeName;
   private final Lazy typeFqName$delegate;
   private final Name typeName;

   // $FF: synthetic method
   private static final PrimitiveType[] $values() {
      return new PrimitiveType[]{BOOLEAN, CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE};
   }

   static {
      PrimitiveType var5 = new PrimitiveType("CHAR", 1, "Char");
      CHAR = var5;
      PrimitiveType var2 = new PrimitiveType("BYTE", 2, "Byte");
      BYTE = var2;
      PrimitiveType var0 = new PrimitiveType("SHORT", 3, "Short");
      SHORT = var0;
      PrimitiveType var1 = new PrimitiveType("INT", 4, "Int");
      INT = var1;
      PrimitiveType var3 = new PrimitiveType("FLOAT", 5, "Float");
      FLOAT = var3;
      PrimitiveType var6 = new PrimitiveType("LONG", 6, "Long");
      LONG = var6;
      PrimitiveType var4 = new PrimitiveType("DOUBLE", 7, "Double");
      DOUBLE = var4;
      $VALUES = $values();
      Companion = new Companion((DefaultConstructorMarker)null);
      NUMBER_TYPES = SetsKt.setOf(new PrimitiveType[]{var5, var2, var0, var1, var3, var6, var4});
   }

   private PrimitiveType(String var3) {
      Name var4 = Name.identifier(var3);
      Intrinsics.checkNotNullExpressionValue(var4, "identifier(typeName)");
      this.typeName = var4;
      StringBuilder var5 = new StringBuilder();
      var5.append(var3);
      var5.append("Array");
      var4 = Name.identifier(var5.toString());
      Intrinsics.checkNotNullExpressionValue(var4, "identifier(\"${typeName}Array\")");
      this.arrayTypeName = var4;
      this.typeFqName$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<FqName>(this) {
         final PrimitiveType this$0;

         {
            this.this$0 = var1;
         }

         public final FqName invoke() {
            FqName var1 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(this.this$0.getTypeName());
            Intrinsics.checkNotNullExpressionValue(var1, "BUILT_INS_PACKAGE_FQ_NAME.child(this.typeName)");
            return var1;
         }
      }));
      this.arrayTypeFqName$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<FqName>(this) {
         final PrimitiveType this$0;

         {
            this.this$0 = var1;
         }

         public final FqName invoke() {
            FqName var1 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(this.this$0.getArrayTypeName());
            Intrinsics.checkNotNullExpressionValue(var1, "BUILT_INS_PACKAGE_FQ_NAME.child(arrayTypeName)");
            return var1;
         }
      }));
   }

   public final FqName getArrayTypeFqName() {
      return (FqName)this.arrayTypeFqName$delegate.getValue();
   }

   public final Name getArrayTypeName() {
      return this.arrayTypeName;
   }

   public final FqName getTypeFqName() {
      return (FqName)this.typeFqName$delegate.getValue();
   }

   public final Name getTypeName() {
      return this.typeName;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
