package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class Debug {
   public static void dumpLayoutParams(ViewGroup.LayoutParams var0, String var1) {
      StackTraceElement var4 = (new Throwable()).getStackTrace()[1];
      StringBuilder var3 = new StringBuilder();
      var3.append(".(");
      var3.append(var4.getFileName());
      var3.append(":");
      var3.append(var4.getLineNumber());
      var3.append(") ");
      var3.append(var1);
      var3.append("  ");
      var1 = var3.toString();
      PrintStream var10 = System.out;
      StringBuilder var12 = new StringBuilder();
      var12.append(" >>>>>>>>>>>>>>>>>>. dump ");
      var12.append(var1);
      var12.append("  ");
      var12.append(var0.getClass().getName());
      var10.println(var12.toString());
      Field[] var11 = var0.getClass().getFields();

      for(int var2 = 0; var2 < var11.length; ++var2) {
         Field var5 = var11[var2];

         try {
            Object var13 = var5.get(var0);
            String var6 = var5.getName();
            if (var6.contains("To") && !var13.toString().equals("-1")) {
               PrintStream var7 = System.out;
               StringBuilder var14 = new StringBuilder();
               var14.append(var1);
               var14.append("       ");
               var14.append(var6);
               var14.append(" ");
               var14.append(var13);
               var7.println(var14.toString());
            }
         } catch (IllegalAccessException var8) {
         }
      }

      var10 = System.out;
      StringBuilder var9 = new StringBuilder();
      var9.append(" <<<<<<<<<<<<<<<<< dump ");
      var9.append(var1);
      var10.println(var9.toString());
   }

   public static void dumpLayoutParams(ViewGroup var0, String var1) {
      StackTraceElement var6 = (new Throwable()).getStackTrace()[1];
      StringBuilder var5 = new StringBuilder();
      var5.append(".(");
      var5.append(var6.getFileName());
      var5.append(":");
      var5.append(var6.getLineNumber());
      var5.append(") ");
      var5.append(var1);
      var5.append("  ");
      String var14 = var5.toString();
      int var4 = var0.getChildCount();
      PrintStream var15 = System.out;
      StringBuilder var7 = new StringBuilder();
      var7.append(var1);
      var7.append(" children ");
      var7.append(var4);
      var15.println(var7.toString());

      for(int var2 = 0; var2 < var4; ++var2) {
         View var16 = var0.getChildAt(var2);
         PrintStream var12 = System.out;
         var7 = new StringBuilder();
         var7.append(var14);
         var7.append("     ");
         var7.append(getName(var16));
         var12.println(var7.toString());
         ViewGroup.LayoutParams var17 = var16.getLayoutParams();
         Field[] var13 = var17.getClass().getFields();

         for(int var3 = 0; var3 < var13.length; ++var3) {
            Field var10 = var13[var3];

            try {
               Object var18 = var10.get(var17);
               if (var10.getName().contains("To") && !var18.toString().equals("-1")) {
                  PrintStream var9 = System.out;
                  StringBuilder var8 = new StringBuilder();
                  var8.append(var14);
                  var8.append("       ");
                  var8.append(var10.getName());
                  var8.append(" ");
                  var8.append(var18);
                  var9.println(var8.toString());
               }
            } catch (IllegalAccessException var11) {
            }
         }
      }

   }

   public static void dumpPoc(Object var0) {
      StackTraceElement var2 = (new Throwable()).getStackTrace()[1];
      StringBuilder var3 = new StringBuilder();
      var3.append(".(");
      var3.append(var2.getFileName());
      var3.append(":");
      var3.append(var2.getLineNumber());
      var3.append(")");
      String var12 = var3.toString();
      Class var11 = var0.getClass();
      PrintStream var4 = System.out;
      StringBuilder var5 = new StringBuilder();
      var5.append(var12);
      var5.append("------------- ");
      var5.append(var11.getName());
      var5.append(" --------------------");
      var4.println(var5.toString());
      Field[] var13 = var11.getFields();

      for(int var1 = 0; var1 < var13.length; ++var1) {
         Field var6 = var13[var1];

         try {
            Object var8 = var6.get(var0);
            if (var6.getName().startsWith("layout_constraint") && (!(var8 instanceof Integer) || !var8.toString().equals("-1")) && (!(var8 instanceof Integer) || !var8.toString().equals("0")) && (!(var8 instanceof Float) || !var8.toString().equals("1.0")) && (!(var8 instanceof Float) || !var8.toString().equals("0.5"))) {
               PrintStream var15 = System.out;
               StringBuilder var7 = new StringBuilder();
               var7.append(var12);
               var7.append("    ");
               var7.append(var6.getName());
               var7.append(" ");
               var7.append(var8);
               var15.println(var7.toString());
            }
         } catch (IllegalAccessException var9) {
         }
      }

      PrintStream var10 = System.out;
      StringBuilder var14 = new StringBuilder();
      var14.append(var12);
      var14.append("------------- ");
      var14.append(var11.getSimpleName());
      var14.append(" --------------------");
      var10.println(var14.toString());
   }

   public static String getActionType(MotionEvent var0) {
      int var2 = var0.getAction();
      Field[] var5 = MotionEvent.class.getFields();

      for(int var1 = 0; var1 < var5.length; ++var1) {
         Field var3 = var5[var1];

         try {
            if (Modifier.isStatic(var3.getModifiers()) && var3.getType().equals(Integer.TYPE) && var3.getInt((Object)null) == var2) {
               String var6 = var3.getName();
               return var6;
            }
         } catch (IllegalAccessException var4) {
         }
      }

      return "---";
   }

   public static String getCallFrom(int var0) {
      StackTraceElement var2 = (new Throwable()).getStackTrace()[var0 + 2];
      StringBuilder var1 = new StringBuilder();
      var1.append(".(");
      var1.append(var2.getFileName());
      var1.append(":");
      var1.append(var2.getLineNumber());
      var1.append(")");
      return var1.toString();
   }

   public static String getLoc() {
      StackTraceElement var0 = (new Throwable()).getStackTrace()[1];
      StringBuilder var1 = new StringBuilder();
      var1.append(".(");
      var1.append(var0.getFileName());
      var1.append(":");
      var1.append(var0.getLineNumber());
      var1.append(") ");
      var1.append(var0.getMethodName());
      var1.append("()");
      return var1.toString();
   }

   public static String getLocation() {
      StackTraceElement var0 = (new Throwable()).getStackTrace()[1];
      StringBuilder var1 = new StringBuilder();
      var1.append(".(");
      var1.append(var0.getFileName());
      var1.append(":");
      var1.append(var0.getLineNumber());
      var1.append(")");
      return var1.toString();
   }

   public static String getLocation2() {
      StackTraceElement var0 = (new Throwable()).getStackTrace()[2];
      StringBuilder var1 = new StringBuilder();
      var1.append(".(");
      var1.append(var0.getFileName());
      var1.append(":");
      var1.append(var0.getLineNumber());
      var1.append(")");
      return var1.toString();
   }

   public static String getName(Context var0, int var1) {
      if (var1 != -1) {
         try {
            return var0.getResources().getResourceEntryName(var1);
         } catch (Exception var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append("?");
            var3.append(var1);
            return var3.toString();
         }
      } else {
         return "UNKNOWN";
      }
   }

   public static String getName(Context param0, int[] param1) {
      // $FF: Couldn't be decompiled
   }

   public static String getName(View var0) {
      try {
         String var2 = var0.getContext().getResources().getResourceEntryName(var0.getId());
         return var2;
      } catch (Exception var1) {
         return "UNKNOWN";
      }
   }

   public static String getState(MotionLayout var0, int var1) {
      return var1 == -1 ? "UNDEFINED" : var0.getContext().getResources().getResourceEntryName(var1);
   }

   public static void logStack(String var0, String var1, int var2) {
      StackTraceElement[] var6 = (new Throwable()).getStackTrace();
      int var4 = var6.length;
      byte var3 = 1;
      var4 = Math.min(var2, var4 - 1);
      String var5 = " ";

      for(var2 = var3; var2 <= var4; ++var2) {
         StackTraceElement var10000 = var6[var2];
         StringBuilder var7 = new StringBuilder();
         var7.append(".(");
         var7.append(var6[var2].getFileName());
         var7.append(":");
         var7.append(var6[var2].getLineNumber());
         var7.append(") ");
         var7.append(var6[var2].getMethodName());
         String var9 = var7.toString();
         StringBuilder var8 = new StringBuilder();
         var8.append(var5);
         var8.append(" ");
         var5 = var8.toString();
         var8 = new StringBuilder();
         var8.append(var1);
         var8.append(var5);
         var8.append(var9);
         var8.append(var5);
         Log.v(var0, var8.toString());
      }

   }

   public static void printStack(String var0, int var1) {
      StackTraceElement[] var5 = (new Throwable()).getStackTrace();
      int var3 = var5.length;
      byte var2 = 1;
      var3 = Math.min(var1, var3 - 1);
      String var4 = " ";

      for(var1 = var2; var1 <= var3; ++var1) {
         StackTraceElement var10000 = var5[var1];
         StringBuilder var6 = new StringBuilder();
         var6.append(".(");
         var6.append(var5[var1].getFileName());
         var6.append(":");
         var6.append(var5[var1].getLineNumber());
         var6.append(") ");
         String var9 = var6.toString();
         StringBuilder var7 = new StringBuilder();
         var7.append(var4);
         var7.append(" ");
         var4 = var7.toString();
         PrintStream var8 = System.out;
         var7 = new StringBuilder();
         var7.append(var0);
         var7.append(var4);
         var7.append(var9);
         var7.append(var4);
         var8.println(var7.toString());
      }

   }
}
