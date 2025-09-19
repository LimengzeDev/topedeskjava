package com.noober.background;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.LayoutInflaterCompat;
import java.lang.reflect.Field;

public class BackgroundLibrary {
   private static void forceSetFactory2(LayoutInflater var0) {
      Class var3 = LayoutInflaterCompat.class;
      Class var1 = LayoutInflater.class;

      IllegalAccessException var14;
      label56: {
         NoSuchFieldException var10000;
         label42: {
            Field var2;
            BackgroundFactory var12;
            Field var13;
            boolean var10001;
            label48: {
               try {
                  var2 = var3.getDeclaredField("sCheckedField");
                  var2.setAccessible(true);
                  var2.setBoolean(var3, false);
                  var2 = var1.getDeclaredField("mFactory");
                  var2.setAccessible(true);
                  var13 = var1.getDeclaredField("mFactory2");
                  var13.setAccessible(true);
                  var12 = new BackgroundFactory();
                  if (var0.getFactory2() != null) {
                     var12.setInterceptFactory2(var0.getFactory2());
                     break label48;
                  }
               } catch (IllegalAccessException var8) {
                  var14 = var8;
                  var10001 = false;
                  break label56;
               } catch (NoSuchFieldException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label42;
               }

               try {
                  if (var0.getFactory() != null) {
                     var12.setInterceptFactory(var0.getFactory());
                  }
               } catch (IllegalAccessException var6) {
                  var14 = var6;
                  var10001 = false;
                  break label56;
               } catch (NoSuchFieldException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label42;
               }
            }

            try {
               var13.set(var0, var12);
               var2.set(var0, var12);
               return;
            } catch (IllegalAccessException var4) {
               var14 = var4;
               var10001 = false;
               break label56;
            } catch (NoSuchFieldException var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         NoSuchFieldException var10 = var10000;
         var10.printStackTrace();
         return;
      }

      IllegalAccessException var11 = var14;
      var11.printStackTrace();
   }

   public static LayoutInflater inject(Context var0) {
      LayoutInflater var1;
      if (var0 instanceof Activity) {
         var1 = ((Activity)var0).getLayoutInflater();
      } else {
         var1 = LayoutInflater.from(var0);
      }

      if (var1 == null) {
         return null;
      } else {
         if (var1.getFactory2() == null) {
            var1.setFactory2(setDelegateFactory(var0));
         } else if (!(var1.getFactory2() instanceof BackgroundFactory)) {
            forceSetFactory2(var1);
         }

         return var1;
      }
   }

   public static LayoutInflater inject2(Context var0) {
      LayoutInflater var1;
      if (var0 instanceof Activity) {
         var1 = ((Activity)var0).getLayoutInflater();
      } else {
         var1 = LayoutInflater.from(var0);
      }

      if (var1 == null) {
         return null;
      } else {
         forceSetFactory2(var1);
         return var1;
      }
   }

   private static BackgroundFactory setDelegateFactory(Context var0) {
      BackgroundFactory var1 = new BackgroundFactory();
      if (var0 instanceof AppCompatActivity) {
         var1.setInterceptFactory(new LayoutInflater.Factory(((AppCompatActivity)var0).getDelegate()) {
            final AppCompatDelegate val$delegate;

            {
               this.val$delegate = var1;
            }

            public View onCreateView(String var1, Context var2, AttributeSet var3) {
               return this.val$delegate.createView((View)null, var1, var2, var3);
            }
         });
      }

      return var1;
   }
}
