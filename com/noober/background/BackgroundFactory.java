package com.noober.background;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.collection.ArrayMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class BackgroundFactory implements LayoutInflater.Factory2 {
   private static final Object[] mConstructorArgs = new Object[2];
   private static final HashMap<String, HashMap<String, Method>> methodMap = new HashMap();
   private static final Map<String, Constructor<? extends View>> sConstructorMap = new ArrayMap();
   private static final Class<?>[] sConstructorSignature = new Class[]{Context.class, AttributeSet.class};
   private LayoutInflater.Factory mViewCreateFactory;
   private LayoutInflater.Factory2 mViewCreateFactory2;

   private static View createView(Context var0, String var1, String var2) throws InflateException {
      StringBuilder var10;
      label34: {
         Map var5 = sConstructorMap;
         Constructor var4 = (Constructor)var5.get(var1);
         Constructor var3 = var4;
         boolean var10001;
         if (var4 == null) {
            ClassLoader var13;
            try {
               var13 = var0.getClassLoader();
            } catch (Exception var9) {
               var10001 = false;
               break label34;
            }

            String var11;
            if (var2 != null) {
               try {
                  var10 = new StringBuilder();
                  var10.append(var2);
                  var10.append(var1);
                  var11 = var10.toString();
               } catch (Exception var8) {
                  var10001 = false;
                  break label34;
               }
            } else {
               var11 = var1;
            }

            try {
               var3 = var13.loadClass(var11).asSubclass(View.class).getConstructor(sConstructorSignature);
               var5.put(var1, var3);
            } catch (Exception var7) {
               var10001 = false;
               break label34;
            }
         }

         try {
            var3.setAccessible(true);
            View var12 = (View)var3.newInstance(mConstructorArgs);
            return var12;
         } catch (Exception var6) {
            var10001 = false;
         }
      }

      var10 = new StringBuilder();
      var10.append("cannot create 【");
      var10.append(var1);
      var10.append("】 : ");
      Log.w("BackgroundLibrary", var10.toString());
      return null;
   }

   private static View createViewFromTag(Context param0, String param1, AttributeSet param2) {
      // $FF: Couldn't be decompiled
   }

   private static Method findDeclaredMethod(Class var0, String var1) {
      Method var2 = null;

      Method var3;
      label36: {
         label31: {
            boolean var10001;
            try {
               var3 = var0.getDeclaredMethod(var1);
            } catch (NoSuchMethodException var5) {
               var10001 = false;
               break label31;
            }

            var2 = var3;

            try {
               var3.setAccessible(true);
               break label36;
            } catch (NoSuchMethodException var4) {
               var10001 = false;
            }
         }

         if (var0.getSuperclass() != null) {
            var2 = findDeclaredMethod(var0.getSuperclass(), var1);
         }

         return var2;
      }

      var2 = var3;
      return var2;
   }

   private static Method findMethod(Class var0, String var1) {
      Method var2;
      Method var4;
      try {
         var2 = var0.getMethod(var1);
      } catch (NoSuchMethodException var3) {
         var4 = findDeclaredMethod(var0, var1);
         return var4;
      }

      var4 = var2;
      return var4;
   }

   private static Method getMethod(Class var0, String var1) {
      HashMap var2 = methodMap;
      HashMap var3 = (HashMap)var2.get(var0.getCanonicalName());
      Method var6;
      if (var3 != null) {
         var6 = (Method)((HashMap)var2.get(var0.getCanonicalName())).get(var1);
      } else {
         var3 = new HashMap();
         var2.put(var0.getCanonicalName(), var3);
         var6 = null;
      }

      Method var4 = var6;
      if (var6 == null) {
         Method var5 = findMethod(var0, var1);
         var4 = var5;
         if (var5 != null) {
            var3.put(var1, var5);
            var4 = var5;
         }
      }

      return var4;
   }

   private static boolean hasGradientState(TypedArray var0) {
      boolean var1;
      if (!var0.hasValue(R.styleable.background_bl_checkable_gradient_startColor) && !var0.hasValue(R.styleable.background_bl_checked_gradient_startColor) && !var0.hasValue(R.styleable.background_bl_enabled_gradient_startColor) && !var0.hasValue(R.styleable.background_bl_selected_gradient_startColor) && !var0.hasValue(R.styleable.background_bl_pressed_gradient_startColor) && !var0.hasValue(R.styleable.background_bl_focused_gradient_startColor)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean hasStatus(int var0, int var1) {
      boolean var2;
      if ((var0 & var1) == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static void setBackground(Drawable var0, View var1, TypedArray var2) {
      Object var8 = var0;
      if (var2.hasValue(R.styleable.background_bl_stroke_width)) {
         var8 = var0;
         if (var2.hasValue(R.styleable.background_bl_stroke_position)) {
            float var3 = var2.getDimension(R.styleable.background_bl_stroke_width, 0.0F);
            int var7 = var2.getInt(R.styleable.background_bl_stroke_position, 0);
            float var4;
            if (hasStatus(var7, 2)) {
               var4 = var3;
            } else {
               var4 = -var3;
            }

            float var5;
            if (hasStatus(var7, 4)) {
               var5 = var3;
            } else {
               var5 = -var3;
            }

            float var6;
            if (hasStatus(var7, 8)) {
               var6 = var3;
            } else {
               var6 = -var3;
            }

            if (!hasStatus(var7, 16)) {
               var3 = -var3;
            }

            var8 = new LayerDrawable(new Drawable[]{var0});
            LayerDrawable var9 = (LayerDrawable)var8;
            ((LayerDrawable)var8).setLayerInset(0, (int)var4, (int)var5, (int)var6, (int)var3);
         }
      }

      if (VERSION.SDK_INT >= 16) {
         var1.setBackground((Drawable)var8);
      } else {
         var1.setBackgroundDrawable((Drawable)var8);
      }

   }

   private static void setDrawable(Drawable var0, View var1, TypedArray var2, TypedArray var3) {
      if (var1 instanceof TextView) {
         if (var2.hasValue(R.styleable.bl_other_bl_position)) {
            if (var2.getInt(R.styleable.bl_other_bl_position, 0) == 1) {
               var0.setBounds(0, 0, var0.getMinimumWidth(), var0.getMinimumHeight());
               ((TextView)var1).setCompoundDrawables(var0, (Drawable)null, (Drawable)null, (Drawable)null);
            } else if (var2.getInt(R.styleable.bl_other_bl_position, 0) == 2) {
               var0.setBounds(0, 0, var0.getMinimumWidth(), var0.getMinimumHeight());
               ((TextView)var1).setCompoundDrawables((Drawable)null, var0, (Drawable)null, (Drawable)null);
            } else if (var2.getInt(R.styleable.bl_other_bl_position, 0) == 4) {
               var0.setBounds(0, 0, var0.getMinimumWidth(), var0.getMinimumHeight());
               ((TextView)var1).setCompoundDrawables((Drawable)null, (Drawable)null, var0, (Drawable)null);
            } else if (var2.getInt(R.styleable.bl_other_bl_position, 0) == 8) {
               var0.setBounds(0, 0, var0.getMinimumWidth(), var0.getMinimumHeight());
               ((TextView)var1).setCompoundDrawables((Drawable)null, (Drawable)null, (Drawable)null, var0);
            }
         } else {
            setBackground(var0, var1, var3);
         }
      } else {
         setBackground(var0, var1, var3);
      }

   }

   public static View setViewBackground(Context var0, AttributeSet var1, View var2) {
      return setViewBackground((String)null, var0, var1, var2);
   }

   private static View setViewBackground(String param0, Context param1, AttributeSet param2, View param3) {
      // $FF: Couldn't be decompiled
   }

   public View onCreateView(View var1, String var2, Context var3, AttributeSet var4) {
      return this.onCreateView(var2, var3, var4);
   }

   public View onCreateView(String var1, Context var2, AttributeSet var3) {
      boolean var4 = var1.startsWith("com.noober.background.view");
      View var5 = null;
      if (var4) {
         return null;
      } else {
         LayoutInflater.Factory2 var6 = this.mViewCreateFactory2;
         if (var6 != null) {
            var5 = var6.onCreateView(var1, var2, var3);
            if (var5 == null) {
               var5 = this.mViewCreateFactory2.onCreateView((View)null, var1, var2, var3);
            }
         } else {
            LayoutInflater.Factory var7 = this.mViewCreateFactory;
            if (var7 != null) {
               var5 = var7.onCreateView(var1, var2, var3);
            }
         }

         return setViewBackground(var1, var2, var3, var5);
      }
   }

   public void setInterceptFactory(LayoutInflater.Factory var1) {
      this.mViewCreateFactory = var1;
   }

   public void setInterceptFactory2(LayoutInflater.Factory2 var1) {
      this.mViewCreateFactory2 = var1;
   }
}
