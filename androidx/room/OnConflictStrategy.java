package androidx.room;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.CLASS)
public @interface OnConflictStrategy {
   int ABORT = 3;
   @Deprecated
   int FAIL = 4;
   int IGNORE = 5;
   int REPLACE = 1;
   @Deprecated
   int ROLLBACK = 2;
}
