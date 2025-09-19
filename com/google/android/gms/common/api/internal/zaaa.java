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

final class zaaa implements OnCompleteListener<Map<zai<?>, String>> {
   private final zax zafi;
   private SignInConnectionListener zafj;

   zaaa(zax var1, SignInConnectionListener var2) {
      this.zafi = var1;
      this.zafj = var2;
   }

   final void cancel() {
      this.zafj.onComplete();
   }

   public final void onComplete(Task<Map<zai<?>, String>> var1) {
      zax.zaa(this.zafi).lock();

      label1214: {
         Throwable var10000;
         label1218: {
            boolean var10001;
            try {
               if (!zax.zab(this.zafi)) {
                  this.zafj.onComplete();
                  break label1214;
               }
            } catch (Throwable var115) {
               var10000 = var115;
               var10001 = false;
               break label1218;
            }

            label1219: {
               ArrayMap var2;
               Iterator var120;
               label1204: {
                  try {
                     if (!var1.isSuccessful()) {
                        break label1204;
                     }

                     zax var116 = this.zafi;
                     var2 = new ArrayMap(zax.zam(this.zafi).size());
                     zax.zab(var116, var2);
                     var120 = zax.zam(this.zafi).values().iterator();
                  } catch (Throwable var114) {
                     var10000 = var114;
                     var10001 = false;
                     break label1218;
                  }

                  while(true) {
                     try {
                        if (!var120.hasNext()) {
                           break label1219;
                        }

                        zaw var117 = (zaw)var120.next();
                        zax.zag(this.zafi).put(var117.zak(), ConnectionResult.RESULT_SUCCESS);
                     } catch (Throwable var113) {
                        var10000 = var113;
                        var10001 = false;
                        break label1218;
                     }
                  }
               }

               AvailabilityException var118;
               label1192: {
                  label1191: {
                     try {
                        if (!(var1.getException() instanceof AvailabilityException)) {
                           break label1191;
                        }

                        var118 = (AvailabilityException)var1.getException();
                        if (!zax.zae(this.zafi)) {
                           break label1192;
                        }

                        zax var3 = this.zafi;
                        var2 = new ArrayMap(zax.zam(this.zafi).size());
                        zax.zab(var3, var2);
                        var120 = zax.zam(this.zafi).values().iterator();
                     } catch (Throwable var112) {
                        var10000 = var112;
                        var10001 = false;
                        break label1218;
                     }

                     while(true) {
                        while(true) {
                           ConnectionResult var5;
                           zai var121;
                           try {
                              if (!var120.hasNext()) {
                                 break label1219;
                              }

                              zaw var4 = (zaw)var120.next();
                              var121 = var4.zak();
                              var5 = var118.getConnectionResult(var4);
                              if (zax.zaa(this.zafi, var4, var5)) {
                                 Map var122 = zax.zag(this.zafi);
                                 var5 = new ConnectionResult(16);
                                 var122.put(var121, var5);
                                 continue;
                              }
                           } catch (Throwable var111) {
                              var10000 = var111;
                              var10001 = false;
                              break label1218;
                           }

                           try {
                              zax.zag(this.zafi).put(var121, var5);
                           } catch (Throwable var110) {
                              var10000 = var110;
                              var10001 = false;
                              break label1218;
                           }
                        }
                     }
                  }

                  try {
                     Log.e("ConnectionlessGAC", "Unexpected availability exception", var1.getException());
                     zax.zab(this.zafi, Collections.emptyMap());
                     break label1219;
                  } catch (Throwable var108) {
                     var10000 = var108;
                     var10001 = false;
                     break label1218;
                  }
               }

               try {
                  zax.zab(this.zafi, var118.zaj());
               } catch (Throwable var109) {
                  var10000 = var109;
                  var10001 = false;
                  break label1218;
               }
            }

            try {
               if (this.zafi.isConnected()) {
                  zax.zad(this.zafi).putAll(zax.zag(this.zafi));
                  if (zax.zaf(this.zafi) == null) {
                     zax.zai(this.zafi);
                     zax.zaj(this.zafi);
                     zax.zal(this.zafi).signalAll();
                  }
               }
            } catch (Throwable var107) {
               var10000 = var107;
               var10001 = false;
               break label1218;
            }

            try {
               this.zafj.onComplete();
            } catch (Throwable var106) {
               var10000 = var106;
               var10001 = false;
               break label1218;
            }

            zax.zaa(this.zafi).unlock();
            return;
         }

         Throwable var119 = var10000;
         zax.zaa(this.zafi).unlock();
         throw var119;
      }

      zax.zaa(this.zafi).unlock();
   }
}
