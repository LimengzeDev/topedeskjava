package androidx.room;

import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.Iterator;

public abstract class EntityDeletionOrUpdateAdapter<T> extends SharedSQLiteStatement {
   public EntityDeletionOrUpdateAdapter(RoomDatabase var1) {
      super(var1);
   }

   protected abstract void bind(SupportSQLiteStatement var1, T var2);

   protected abstract String createQuery();

   public final int handle(T var1) {
      SupportSQLiteStatement var3 = this.acquire();

      int var2;
      try {
         this.bind(var3, var1);
         var2 = var3.executeUpdateDelete();
      } finally {
         this.release(var3);
      }

      return var2;
   }

   public final int handleMultiple(Iterable<? extends T> var1) {
      SupportSQLiteStatement var4 = this.acquire();
      int var2 = 0;

      label78: {
         Throwable var10000;
         label77: {
            boolean var10001;
            Iterator var11;
            try {
               var11 = var1.iterator();
            } catch (Throwable var10) {
               var10000 = var10;
               var10001 = false;
               break label77;
            }

            while(true) {
               int var3;
               try {
                  if (!var11.hasNext()) {
                     break label78;
                  }

                  this.bind(var4, var11.next());
                  var3 = var4.executeUpdateDelete();
               } catch (Throwable var9) {
                  var10000 = var9;
                  var10001 = false;
                  break;
               }

               var2 += var3;
            }
         }

         Throwable var12 = var10000;
         this.release(var4);
         throw var12;
      }

      this.release(var4);
      return var2;
   }

   public final int handleMultiple(T[] var1) {
      SupportSQLiteStatement var6 = this.acquire();

      Throwable var10000;
      label92: {
         boolean var10001;
         int var4;
         try {
            var4 = var1.length;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label92;
         }

         int var3 = 0;
         int var2 = 0;

         while(true) {
            if (var3 >= var4) {
               this.release(var6);
               return var2;
            }

            int var5;
            try {
               this.bind(var6, var1[var3]);
               var5 = var6.executeUpdateDelete();
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break;
            }

            var2 += var5;
            ++var3;
         }
      }

      Throwable var13 = var10000;
      this.release(var6);
      throw var13;
   }
}
