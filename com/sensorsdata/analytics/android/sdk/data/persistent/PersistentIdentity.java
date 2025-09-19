package com.sensorsdata.analytics.android.sdk.data.persistent;

import android.content.SharedPreferences;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public abstract class PersistentIdentity<T> {
   private static final String TAG = "SA.PersistentIdentity";
   private T item;
   private final Future<SharedPreferences> loadStoredPreferences;
   private final String persistentKey;
   private final PersistentSerializer serializer;

   PersistentIdentity(Future<SharedPreferences> var1, String var2, PersistentSerializer<T> var3) {
      this.loadStoredPreferences = var1;
      this.serializer = var3;
      this.persistentKey = var2;
   }

   public void commit(T var1) {
      this.item = var1;
      Future var2 = this.loadStoredPreferences;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label475: {
         SharedPreferences var77;
         label474: {
            label473: {
               ExecutionException var76;
               label472: {
                  InterruptedException var75;
                  try {
                     try {
                        var77 = (SharedPreferences)this.loadStoredPreferences.get();
                        break label474;
                     } catch (ExecutionException var72) {
                        var76 = var72;
                        break label472;
                     } catch (InterruptedException var73) {
                        var75 = var73;
                     }
                  } catch (Throwable var74) {
                     var10000 = var74;
                     var10001 = false;
                     break label475;
                  }

                  try {
                     SALog.d("SA.PersistentIdentity", "Cannot read distinct ids from sharedPreferences.", var75);
                     break label473;
                  } catch (Throwable var71) {
                     var10000 = var71;
                     var10001 = false;
                     break label475;
                  }
               }

               try {
                  SALog.d("SA.PersistentIdentity", "Cannot read distinct ids from sharedPreferences.", var76.getCause());
               } catch (Throwable var70) {
                  var10000 = var70;
                  var10001 = false;
                  break label475;
               }
            }

            var77 = null;
         }

         if (var77 == null) {
            label456:
            try {
               return;
            } catch (Throwable var67) {
               var10000 = var67;
               var10001 = false;
               break label456;
            }
         } else {
            label461: {
               SharedPreferences.Editor var78;
               try {
                  var78 = var77.edit();
                  if (this.item == null) {
                     this.item = this.serializer.create();
                  }
               } catch (Throwable var69) {
                  var10000 = var69;
                  var10001 = false;
                  break label461;
               }

               label458:
               try {
                  var78.putString(this.persistentKey, this.serializer.save(this.item));
                  var78.apply();
                  return;
               } catch (Throwable var68) {
                  var10000 = var68;
                  var10001 = false;
                  break label458;
               }
            }
         }
      }

      while(true) {
         Throwable var79 = var10000;

         try {
            throw var79;
         } catch (Throwable var66) {
            var10000 = var66;
            var10001 = false;
            continue;
         }
      }
   }

   public T get() {
      // $FF: Couldn't be decompiled
   }

   interface PersistentSerializer<T> {
      T create();

      T load(String var1);

      String save(T var1);
   }
}
