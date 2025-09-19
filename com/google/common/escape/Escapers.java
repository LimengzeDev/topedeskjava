package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class Escapers {
   private static final Escaper NULL_ESCAPER = new CharEscaper() {
      public String escape(String var1) {
         return (String)Preconditions.checkNotNull(var1);
      }

      protected char[] escape(char var1) {
         return null;
      }
   };

   private Escapers() {
   }

   static UnicodeEscaper asUnicodeEscaper(Escaper var0) {
      Preconditions.checkNotNull(var0);
      if (var0 instanceof UnicodeEscaper) {
         return (UnicodeEscaper)var0;
      } else if (var0 instanceof CharEscaper) {
         return wrap((CharEscaper)var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot create a UnicodeEscaper from: ");
         var1.append(var0.getClass().getName());
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static Builder builder() {
      return new Builder();
   }

   public static String computeReplacement(CharEscaper var0, char var1) {
      return stringOrNull(var0.escape(var1));
   }

   public static String computeReplacement(UnicodeEscaper var0, int var1) {
      return stringOrNull(var0.escape(var1));
   }

   public static Escaper nullEscaper() {
      return NULL_ESCAPER;
   }

   private static String stringOrNull(char[] var0) {
      String var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = new String(var0);
      }

      return var1;
   }

   private static UnicodeEscaper wrap(CharEscaper var0) {
      return new UnicodeEscaper(var0) {
         final CharEscaper val$escaper;

         {
            this.val$escaper = var1;
         }

         protected char[] escape(int var1) {
            if (var1 < 65536) {
               return this.val$escaper.escape((char)var1);
            } else {
               char[] var5 = new char[2];
               byte var3 = 0;
               Character.toChars(var1, var5, 0);
               char[] var4 = this.val$escaper.escape(var5[0]);
               char[] var7 = this.val$escaper.escape(var5[1]);
               if (var4 == null && var7 == null) {
                  return null;
               } else {
                  if (var4 != null) {
                     var1 = var4.length;
                  } else {
                     var1 = 1;
                  }

                  int var2;
                  if (var7 != null) {
                     var2 = var7.length;
                  } else {
                     var2 = 1;
                  }

                  char[] var6 = new char[var2 + var1];
                  if (var4 != null) {
                     for(var2 = 0; var2 < var4.length; ++var2) {
                        var6[var2] = var4[var2];
                     }
                  } else {
                     var6[0] = var5[0];
                  }

                  if (var7 != null) {
                     for(var2 = var3; var2 < var7.length; ++var2) {
                        var6[var1 + var2] = var7[var2];
                     }
                  } else {
                     var6[var1] = var5[1];
                  }

                  return var6;
               }
            }
         }
      };
   }

   public static final class Builder {
      private final Map<Character, String> replacementMap;
      private char safeMax;
      private char safeMin;
      private String unsafeReplacement;

      private Builder() {
         this.replacementMap = new HashMap();
         this.safeMin = 0;
         this.safeMax = '\uffff';
         this.unsafeReplacement = null;
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      public Builder addEscape(char var1, String var2) {
         Preconditions.checkNotNull(var2);
         this.replacementMap.put(var1, var2);
         return this;
      }

      public Escaper build() {
         return new ArrayBasedCharEscaper(this, this.replacementMap, this.safeMin, this.safeMax) {
            private final char[] replacementChars;
            final Builder this$0;

            {
               this.this$0 = var1;
               char[] var5;
               if (var1.unsafeReplacement != null) {
                  var5 = var1.unsafeReplacement.toCharArray();
               } else {
                  var5 = null;
               }

               this.replacementChars = var5;
            }

            protected char[] escapeUnsafe(char var1) {
               return this.replacementChars;
            }
         };
      }

      public Builder setSafeRange(char var1, char var2) {
         this.safeMin = var1;
         this.safeMax = var2;
         return this;
      }

      public Builder setUnsafeReplacement(@NullableDecl String var1) {
         this.unsafeReplacement = var1;
         return this;
      }
   }
}
