package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

@Immutable
abstract class AbstractCompositeHashFunction extends AbstractHashFunction {
   private static final long serialVersionUID = 0L;
   final HashFunction[] functions;

   AbstractCompositeHashFunction(HashFunction... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Preconditions.checkNotNull(var1[var2]);
      }

      this.functions = var1;
   }

   private Hasher fromHashers(Hasher[] var1) {
      return new Hasher(this, var1) {
         final AbstractCompositeHashFunction this$0;
         final Hasher[] val$hashers;

         {
            this.this$0 = var1;
            this.val$hashers = var2;
         }

         public HashCode hash() {
            return this.this$0.makeHash(this.val$hashers);
         }

         public Hasher putBoolean(boolean var1) {
            Hasher[] var4 = this.val$hashers;
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].putBoolean(var1);
            }

            return this;
         }

         public Hasher putByte(byte var1) {
            Hasher[] var4 = this.val$hashers;
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].putByte(var1);
            }

            return this;
         }

         public Hasher putBytes(ByteBuffer var1) {
            int var4 = var1.position();
            Hasher[] var5 = this.val$hashers;
            int var3 = var5.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               Hasher var6 = var5[var2];
               var1.position(var4);
               var6.putBytes(var1);
            }

            return this;
         }

         public Hasher putBytes(byte[] var1) {
            Hasher[] var4 = this.val$hashers;
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].putBytes(var1);
            }

            return this;
         }

         public Hasher putBytes(byte[] var1, int var2, int var3) {
            Hasher[] var6 = this.val$hashers;
            int var5 = var6.length;

            for(int var4 = 0; var4 < var5; ++var4) {
               var6[var4].putBytes(var1, var2, var3);
            }

            return this;
         }

         public Hasher putChar(char var1) {
            Hasher[] var4 = this.val$hashers;
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].putChar(var1);
            }

            return this;
         }

         public Hasher putDouble(double var1) {
            Hasher[] var5 = this.val$hashers;
            int var4 = var5.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               var5[var3].putDouble(var1);
            }

            return this;
         }

         public Hasher putFloat(float var1) {
            Hasher[] var4 = this.val$hashers;
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].putFloat(var1);
            }

            return this;
         }

         public Hasher putInt(int var1) {
            Hasher[] var4 = this.val$hashers;
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].putInt(var1);
            }

            return this;
         }

         public Hasher putLong(long var1) {
            Hasher[] var5 = this.val$hashers;
            int var4 = var5.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               var5[var3].putLong(var1);
            }

            return this;
         }

         public <T> Hasher putObject(T var1, Funnel<? super T> var2) {
            Hasher[] var5 = this.val$hashers;
            int var4 = var5.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               var5[var3].putObject(var1, var2);
            }

            return this;
         }

         public Hasher putShort(short var1) {
            Hasher[] var4 = this.val$hashers;
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].putShort(var1);
            }

            return this;
         }

         public Hasher putString(CharSequence var1, Charset var2) {
            Hasher[] var5 = this.val$hashers;
            int var4 = var5.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               var5[var3].putString(var1, var2);
            }

            return this;
         }

         public Hasher putUnencodedChars(CharSequence var1) {
            Hasher[] var4 = this.val$hashers;
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].putUnencodedChars(var1);
            }

            return this;
         }
      };
   }

   abstract HashCode makeHash(Hasher[] var1);

   public Hasher newHasher() {
      int var2 = this.functions.length;
      Hasher[] var3 = new Hasher[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = this.functions[var1].newHasher();
      }

      return this.fromHashers(var3);
   }

   public Hasher newHasher(int var1) {
      int var2 = 0;
      boolean var4;
      if (var1 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4);
      int var3 = this.functions.length;

      Hasher[] var5;
      for(var5 = new Hasher[var3]; var2 < var3; ++var2) {
         var5[var2] = this.functions[var2].newHasher(var1);
      }

      return this.fromHashers(var5);
   }
}
