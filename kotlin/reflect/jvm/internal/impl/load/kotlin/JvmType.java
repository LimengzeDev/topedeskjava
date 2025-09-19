package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public abstract class JvmType {
   private static final Primitive BOOLEAN;
   private static final Primitive BYTE;
   private static final Primitive CHAR;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Primitive DOUBLE;
   private static final Primitive FLOAT;
   private static final Primitive INT;
   private static final Primitive LONG;
   private static final Primitive SHORT;

   static {
      BOOLEAN = new Primitive(JvmPrimitiveType.BOOLEAN);
      CHAR = new Primitive(JvmPrimitiveType.CHAR);
      BYTE = new Primitive(JvmPrimitiveType.BYTE);
      SHORT = new Primitive(JvmPrimitiveType.SHORT);
      INT = new Primitive(JvmPrimitiveType.INT);
      FLOAT = new Primitive(JvmPrimitiveType.FLOAT);
      LONG = new Primitive(JvmPrimitiveType.LONG);
      DOUBLE = new Primitive(JvmPrimitiveType.DOUBLE);
   }

   private JvmType() {
   }

   // $FF: synthetic method
   public JvmType(DefaultConstructorMarker var1) {
      this();
   }

   public String toString() {
      return JvmTypeFactoryImpl.INSTANCE.toString(this);
   }

   public static final class Array extends JvmType {
      private final JvmType elementType;

      public Array(JvmType var1) {
         Intrinsics.checkNotNullParameter(var1, "elementType");
         super((DefaultConstructorMarker)null);
         this.elementType = var1;
      }

      public final JvmType getElementType() {
         return this.elementType;
      }
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final Primitive getBOOLEAN$descriptors_jvm() {
         return JvmType.BOOLEAN;
      }

      public final Primitive getBYTE$descriptors_jvm() {
         return JvmType.BYTE;
      }

      public final Primitive getCHAR$descriptors_jvm() {
         return JvmType.CHAR;
      }

      public final Primitive getDOUBLE$descriptors_jvm() {
         return JvmType.DOUBLE;
      }

      public final Primitive getFLOAT$descriptors_jvm() {
         return JvmType.FLOAT;
      }

      public final Primitive getINT$descriptors_jvm() {
         return JvmType.INT;
      }

      public final Primitive getLONG$descriptors_jvm() {
         return JvmType.LONG;
      }

      public final Primitive getSHORT$descriptors_jvm() {
         return JvmType.SHORT;
      }
   }

   public static final class Object extends JvmType {
      private final String internalName;

      public Object(String var1) {
         Intrinsics.checkNotNullParameter(var1, "internalName");
         super((DefaultConstructorMarker)null);
         this.internalName = var1;
      }

      public final String getInternalName() {
         return this.internalName;
      }
   }

   public static final class Primitive extends JvmType {
      private final JvmPrimitiveType jvmPrimitiveType;

      public Primitive(JvmPrimitiveType var1) {
         super((DefaultConstructorMarker)null);
         this.jvmPrimitiveType = var1;
      }

      public final JvmPrimitiveType getJvmPrimitiveType() {
         return this.jvmPrimitiveType;
      }
   }
}
