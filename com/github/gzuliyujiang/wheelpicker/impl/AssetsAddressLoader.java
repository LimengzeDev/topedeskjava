package com.github.gzuliyujiang.wheelpicker.impl;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Handler;
import android.os.Looper;
import com.github.gzuliyujiang.wheelpicker.contract.AddressLoader;
import com.github.gzuliyujiang.wheelpicker.contract.AddressReceiver;
import com.github.gzuliyujiang.wheelpicker.entity.ProvinceEntity;
import com.github.gzuliyujiang.wheelpicker.utility.AddressParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class AssetsAddressLoader implements AddressLoader {
   private final Context context;
   private final String path;

   public AssetsAddressLoader(Context var1, String var2) {
      this.context = var1;
      this.path = var2;
   }

   private List<ProvinceEntity> loadFromAssets() {
      StringBuilder var2 = new StringBuilder();
      AssetManager var3 = this.context.getAssets();

      label344: {
         BufferedReader var1;
         boolean var10001;
         try {
            InputStreamReader var4 = new InputStreamReader(var3.open(this.path));
            var1 = new BufferedReader(var4);
         } catch (IOException var47) {
            var10001 = false;
            return new ArrayList();
         }

         Throwable var10000;
         while(true) {
            String var54;
            try {
               var54 = var1.readLine();
            } catch (Throwable var49) {
               var10000 = var49;
               var10001 = false;
               break;
            }

            if (var54 == null) {
               try {
                  var1.close();
                  break label344;
               } catch (IOException var46) {
                  var10001 = false;
                  return new ArrayList();
               }
            }

            try {
               var2.append(var54);
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break;
            }
         }

         Throwable var53 = var10000;

         try {
            throw var53;
         } finally {
            try {
               var1.close();
            } catch (Throwable var44) {
               Throwable var50 = var44;

               label301:
               try {
                  var53.addSuppressed(var50);
                  break label301;
               } catch (IOException var43) {
                  var10001 = false;
                  return new ArrayList();
               }
            }

            try {
               ;
            } catch (IOException var42) {
               var10001 = false;
               return new ArrayList();
            }
         }
      }

      String var51 = var2.toString();

      try {
         List var52 = AddressParser.parseData(var51);
         return var52;
      } catch (Exception var41) {
         return new ArrayList();
      }
   }

   public void loadJson(AddressReceiver var1) {
      Executors.newSingleThreadExecutor().execute(new Runnable(this, var1) {
         final AssetsAddressLoader this$0;
         final AddressReceiver val$receiver;

         {
            this.this$0 = var1;
            this.val$receiver = var2;
         }

         public void run() {
            List var1 = this.this$0.loadFromAssets();
            (new Handler(Looper.getMainLooper())).post(new Runnable(this, var1) {
               final <undefinedtype> this$1;
               final List val$data;

               {
                  this.this$1 = var1;
                  this.val$data = var2;
               }

               public void run() {
                  this.this$1.val$receiver.onAddressReceived(this.val$data);
               }
            });
         }
      });
   }
}
