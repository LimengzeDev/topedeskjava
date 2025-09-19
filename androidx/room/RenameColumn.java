package androidx.room;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Repeatable(Entries.class)
@Retention(RetentionPolicy.CLASS)
@Target({ElementType.TYPE})
public @interface RenameColumn {
   String fromColumnName();

   String tableName();

   String toColumnName();

   @Retention(RetentionPolicy.CLASS)
   @Target({ElementType.TYPE})
   public @interface Entries {
      RenameColumn[] value();
   }
}
