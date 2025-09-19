package androidx.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target({ElementType.METHOD})
public @interface InspectableProperty {
   int attributeId() default 0;

   EnumEntry[] enumMapping() default {};

   FlagEntry[] flagMapping() default {};

   boolean hasAttributeId() default true;

   String name() default "";

   ValueType valueType() default InspectableProperty.ValueType.INFERRED;

   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE})
   public @interface EnumEntry {
      String name();

      int value();
   }

   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE})
   public @interface FlagEntry {
      int mask() default 0;

      String name();

      int target();
   }

   public static enum ValueType {
      private static final ValueType[] $VALUES;
      COLOR,
      GRAVITY,
      INFERRED,
      INT_ENUM,
      INT_FLAG,
      NONE,
      RESOURCE_ID;

      static {
         ValueType var5 = new ValueType("NONE", 0);
         NONE = var5;
         ValueType var3 = new ValueType("INFERRED", 1);
         INFERRED = var3;
         ValueType var0 = new ValueType("INT_ENUM", 2);
         INT_ENUM = var0;
         ValueType var2 = new ValueType("INT_FLAG", 3);
         INT_FLAG = var2;
         ValueType var6 = new ValueType("COLOR", 4);
         COLOR = var6;
         ValueType var4 = new ValueType("GRAVITY", 5);
         GRAVITY = var4;
         ValueType var1 = new ValueType("RESOURCE_ID", 6);
         RESOURCE_ID = var1;
         $VALUES = new ValueType[]{var5, var3, var0, var2, var6, var4, var1};
      }
   }
}
