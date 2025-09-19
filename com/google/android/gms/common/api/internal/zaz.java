package com.google.android.gms.common.api.internal;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

final class zaz implements OnCompleteListener<Map<zai<?>, String>> {
   private final zax zafi;

   private zaz(zax var1) {
      this.zafi = var1;
   }

   // $FF: synthetic method
   zaz(zax var1, zay var2) {
      this(var1);
   }

   public final void onComplete(Task<Map<zai<?>, String>> var1) {
      zax.zaa(this.zafi).lock();

      label1741: {
         Throwable var10000;
         label1751: {
            boolean var2;
            boolean var10001;
            try {
               var2 = zax.zab(this.zafi);
            } catch (Throwable var188) {
               var10000 = var188;
               var10001 = false;
               break label1751;
            }

            if (!var2) {
               zax.zaa(this.zafi).unlock();
               return;
            }

            zax var190;
            label1735: {
               Iterator var195;
               label1746: {
                  zax var3;
                  try {
                     if (var1.isSuccessful()) {
                        var3 = this.zafi;
                        ArrayMap var192 = new ArrayMap(zax.zac(this.zafi).size());
                        zax.zaa((zax)var3, (Map)var192);
                        var195 = zax.zac(this.zafi).values().iterator();
                        break label1746;
                     }
                  } catch (Throwable var187) {
                     var10000 = var187;
                     var10001 = false;
                     break label1751;
                  }

                  label1747: {
                     label1720: {
                        AvailabilityException var189;
                        label1719: {
                           try {
                              if (!(var1.getException() instanceof AvailabilityException)) {
                                 break label1747;
                              }

                              var189 = (AvailabilityException)var1.getException();
                              if (!zax.zae(this.zafi)) {
                                 break label1719;
                              }

                              var3 = this.zafi;
                              ArrayMap var4 = new ArrayMap(zax.zac(this.zafi).size());
                              zax.zaa((zax)var3, (Map)var4);
                              var195 = zax.zac(this.zafi).values().iterator();
                           } catch (Throwable var185) {
                              var10000 = var185;
                              var10001 = false;
                              break label1751;
                           }

                           while(true) {
                              while(true) {
                                 zai var196;
                                 ConnectionResult var6;
                                 try {
                                    if (!var195.hasNext()) {
                                       break label1720;
                                    }

                                    zaw var5 = (zaw)var195.next();
                                    var196 = var5.zak();
                                    var6 = var189.getConnectionResult(var5);
                                    if (zax.zaa(this.zafi, var5, var6)) {
                                       Map var198 = zax.zad(this.zafi);
                                       ConnectionResult var197 = new ConnectionResult(16);
                                       var198.put(var196, var197);
                                       continue;
                                    }
                                 } catch (Throwable var184) {
                                    var10000 = var184;
                                    var10001 = false;
                                    break label1751;
                                 }

                                 try {
                                    zax.zad(this.zafi).put(var196, var6);
                                 } catch (Throwable var183) {
                                    var10000 = var183;
                                    var10001 = false;
                                    break label1751;
                                 }
                              }
                           }
                        }

                        try {
                           zax.zaa((zax)this.zafi, (Map)var189.zaj());
                        } catch (Throwable var182) {
                           var10000 = var182;
                           var10001 = false;
                           break label1751;
                        }
                     }

                     try {
                        var190 = this.zafi;
                        zax.zaa(var190, zax.zaf(var190));
                        break label1735;
                     } catch (Throwable var181) {
                        var10000 = var181;
                        var10001 = false;
                        break label1751;
                     }
                  }

                  try {
                     Log.e("ConnectionlessGAC", "Unexpected availability exception", var1.getException());
                     zax.zaa(this.zafi, Collections.emptyMap());
                     var3 = this.zafi;
                     ConnectionResult var191 = new ConnectionResult(8);
                     zax.zaa(var3, var191);
                     break label1735;
                  } catch (Throwable var180) {
                     var10000 = var180;
                     var10001 = false;
                     break label1751;
                  }
               }

               while(true) {
                  try {
                     if (!var195.hasNext()) {
                        break;
                     }

                     zaw var193 = (zaw)var195.next();
                     zax.zad(this.zafi).put(var193.zak(), ConnectionResult.RESULT_SUCCESS);
                  } catch (Throwable var186) {
                     var10000 = var186;
                     var10001 = false;
                     break label1751;
                  }
               }
            }

            try {
               if (zax.zag(this.zafi) != null) {
                  zax.zad(this.zafi).putAll(zax.zag(this.zafi));
                  var190 = this.zafi;
                  zax.zaa(var190, zax.zaf(var190));
               }
            } catch (Throwable var179) {
               var10000 = var179;
               var10001 = false;
               break label1751;
            }

            label1686: {
               try {
                  if (zax.zah(this.zafi) == null) {
                     zax.zai(this.zafi);
                     zax.zaj(this.zafi);
                     break label1686;
                  }
               } catch (Throwable var178) {
                  var10000 = var178;
                  var10001 = false;
                  break label1751;
               }

               try {
                  zax.zaa(this.zafi, false);
                  zax.zak(this.zafi).zac(zax.zah(this.zafi));
               } catch (Throwable var177) {
                  var10000 = var177;
                  var10001 = false;
                  break label1751;
               }
            }

            label1677:
            try {
               zax.zal(this.zafi).signalAll();
               break label1741;
            } catch (Throwable var176) {
               var10000 = var176;
               var10001 = false;
               break label1677;
            }
         }

         Throwable var194 = var10000;
         zax.zaa(this.zafi).unlock();
         throw var194;
      }

      zax.zaa(this.zafi).unlock();
   }
}
