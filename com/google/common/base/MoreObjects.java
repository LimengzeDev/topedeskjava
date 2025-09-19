package com.google.common.base;

import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class MoreObjects {
   private MoreObjects() {
   }

   public static <T> T firstNonNull(@NullableDecl T var0, @NullableDecl T var1) {
      if (var0 != null) {
         return var0;
      } else {
         java.util.Objects.requireNonNull(var1, "Both parameters are null");
         return var1;
      }
   }

   public static ToStringHelper toStringHelper(Class<?> var0) {
      return new ToStringHelper(var0.getSimpleName());
   }

   public static ToStringHelper toStringHelper(Object var0) {
      return new ToStringHelper(var0.getClass().getSimpleName());
   }

   public static ToStringHelper toStringHelper(String var0) {
      return new ToStringHelper(var0);
   }

   public static final class ToStringHelper {
      private final String className;
      private final ValueHolder holderHead;
      private ValueHolder holderTail;
      private boolean omitNullValues;

      private ToStringHelper(String var1) {
         ValueHolder var2 = new ValueHolder();
         this.holderHead = var2;
         this.holderTail = var2;
         this.omitNullValues = false;
         this.className = (String)Preconditions.checkNotNull(var1);
      }

      // $FF: synthetic method
      ToStringHelper(String var1, Object var2) {
         this(var1);
      }

      private ValueHolder addHolder() {
         ValueHolder var1 = new ValueHolder();
         this.holderTail.next = var1;
         this.holderTail = var1;
         return var1;
      }

      private ToStringHelper addHolder(@NullableDecl Object var1) {
         this.addHolder().value = var1;
         return this;
      }

      private ToStringHelper addHolder(String var1, @NullableDecl Object var2) {
         ValueHolder var3 = this.addHolder();
         var3.value = var2;
         var3.name = (String)Preconditions.checkNotNull(var1);
         return this;
      }

      public ToStringHelper add(String var1, char var2) {
         return this.addHolder(var1, String.valueOf(var2));
      }

      public ToStringHelper add(String var1, double var2) {
         return this.addHolder(var1, String.valueOf(var2));
      }

      public ToStringHelper add(String var1, float var2) {
         return this.addHolder(var1, String.valueOf(var2));
      }

      public ToStringHelper add(String var1, int var2) {
         return this.addHolder(var1, String.valueOf(var2));
      }

      public ToStringHelper add(String var1, long var2) {
         return this.addHolder(var1, String.valueOf(var2));
      }

      public ToStringHelper add(String var1, @NullableDecl Object var2) {
         return this.addHolder(var1, var2);
      }

      public ToStringHelper add(String var1, boolean var2) {
         return this.addHolder(var1, String.valueOf(var2));
      }

      public ToStringHelper addValue(char var1) {
         return this.addHolder(String.valueOf(var1));
      }

      public ToStringHelper addValue(double var1) {
         return this.addHolder(String.valueOf(var1));
      }

      public ToStringHelper addValue(float var1) {
         return this.addHolder(String.valueOf(var1));
      }

      public ToStringHelper addValue(int var1) {
         return this.addHolder(String.valueOf(var1));
      }

      public ToStringHelper addValue(long var1) {
         return this.addHolder(String.valueOf(var1));
      }

      public ToStringHelper addValue(@NullableDecl Object var1) {
         return this.addHolder(var1);
      }

      public ToStringHelper addValue(boolean var1) {
         return this.addHolder(String.valueOf(var1));
      }

      public ToStringHelper omitNullValues() {
         this.omitNullValues = true;
         return this;
      }

      public String toString() {
         boolean var1 = this.omitNullValues;
         StringBuilder var5 = new StringBuilder(32);
         var5.append(this.className);
         var5.append('{');
         ValueHolder var2 = this.holderHead.next;

         String var4;
         for(String var3 = ""; var2 != null; var3 = var4) {
            label35: {
               Object var6 = var2.value;
               if (var1) {
                  var4 = var3;
                  if (var6 == null) {
                     break label35;
                  }
               }

               var5.append(var3);
               if (var2.name != null) {
                  var5.append(var2.name);
                  var5.append('=');
               }

               if (var6 != null && var6.getClass().isArray()) {
                  var3 = Arrays.deepToString(new Object[]{var6});
                  var5.append(var3, 1, var3.length() - 1);
               } else {
                  var5.append(var6);
               }

               var4 = ", ";
            }

            var2 = var2.next;
         }

         var5.append('}');
         return var5.toString();
      }

      private static final class ValueHolder {
         @NullableDecl
         String name;
         @NullableDecl
         ValueHolder next;
         @NullableDecl
         Object value;

         private ValueHolder() {
         }

         // $FF: synthetic method
         ValueHolder(Object var1) {
            this();
         }
      }
   }
}
