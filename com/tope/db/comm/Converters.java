package com.tope.db.comm;

import java.util.Date;
import kotlin.Metadata;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"},
   d2 = {"Lcom/tope/db/comm/Converters;", "", "()V", "dateToTimestamp", "", "date", "Ljava/util/Date;", "(Ljava/util/Date;)Ljava/lang/Long;", "fromTimestamp", "value", "(Ljava/lang/Long;)Ljava/util/Date;", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class Converters {
   public final Long dateToTimestamp(Date var1) {
      Long var2;
      if (var1 != null) {
         var2 = var1.getTime();
      } else {
         var2 = null;
      }

      return var2;
   }

   public final Date fromTimestamp(Long var1) {
      Date var2;
      if (var1 != null) {
         var2 = new Date(((Number)var1).longValue());
      } else {
         var2 = null;
      }

      return var2;
   }
}
