package androidx.room;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface ColumnInfo {
   int BINARY = 2;
   int BLOB = 5;
   String INHERIT_FIELD_NAME = "[field-name]";
   int INTEGER = 3;
   int LOCALIZED = 5;
   int NOCASE = 3;
   int REAL = 4;
   int RTRIM = 4;
   int TEXT = 2;
   int UNDEFINED = 1;
   int UNICODE = 6;
   int UNSPECIFIED = 1;
   String VALUE_UNSPECIFIED = "[value-unspecified]";

   int collate() default 1;

   String defaultValue() default "[value-unspecified]";

   boolean index() default false;

   String name() default "[field-name]";

   int typeAffinity() default 1;

   @Retention(RetentionPolicy.CLASS)
   public @interface Collate {
   }

   @Retention(RetentionPolicy.CLASS)
   public @interface SQLiteTypeAffinity {
   }
}
