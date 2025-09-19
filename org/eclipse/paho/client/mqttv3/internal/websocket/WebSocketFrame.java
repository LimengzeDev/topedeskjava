package org.eclipse.paho.client.mqttv3.internal.websocket;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.SecureRandom;

public class WebSocketFrame {
   public static final int frameLengthOverhead = 6;
   private boolean closeFlag;
   private boolean fin;
   private byte opcode;
   private byte[] payload;

   public WebSocketFrame(byte var1, boolean var2, byte[] var3) {
      this.closeFlag = false;
      this.opcode = var1;
      this.fin = var2;
      this.payload = var3;
   }

   public WebSocketFrame(InputStream var1) throws IOException {
      byte var6 = 0;
      this.closeFlag = false;
      this.setFinAndOpCode((byte)var1.read());
      int var2 = this.opcode;
      int var3 = 2;
      if (var2 != 2) {
         if (var2 == 8) {
            this.closeFlag = true;
         } else {
            StringBuilder var10 = new StringBuilder("Invalid Frame: Opcode: ");
            var10.append(this.opcode);
            throw new IOException(var10.toString());
         }
      } else {
         var2 = (byte)var1.read();
         boolean var4;
         if ((var2 & 128) != 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         var2 = (byte)(var2 & 127);
         if (var2 == 127) {
            var3 = 8;
         } else if (var2 != 126) {
            var3 = 0;
         }

         int var5 = var3;
         if (var3 > 0) {
            var2 = 0;
            var5 = var3;
         }

         while(true) {
            --var5;
            if (var5 < 0) {
               byte[] var8;
               if (var4) {
                  var8 = new byte[4];
                  var1.read(var8, 0, 4);
               } else {
                  var8 = null;
               }

               this.payload = new byte[var2];
               var3 = var2;

               int var7;
               for(var5 = 0; var5 != var2; var3 -= var7) {
                  var7 = var1.read(this.payload, var5, var3);
                  var5 += var7;
               }

               if (var4) {
                  var2 = var6;

                  while(true) {
                     byte[] var9 = this.payload;
                     if (var2 >= var9.length) {
                        break;
                     }

                     var9[var2] ^= var8[var2 % 4];
                     ++var2;
                  }
               }

               return;
            }

            var2 |= ((byte)var1.read() & 255) << var5 * 8;
         }
      }
   }

   public WebSocketFrame(byte[] var1) {
      byte var5 = 0;
      this.closeFlag = false;
      ByteBuffer var6 = ByteBuffer.wrap(var1);
      this.setFinAndOpCode(var6.get());
      int var2 = var6.get();
      boolean var3;
      if ((var2 & 128) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      int var4 = (byte)(var2 & 127);
      if (var4 == 127) {
         var2 = 8;
      } else if (var4 == 126) {
         var2 = 2;
      } else {
         var2 = 0;
      }

      while(true) {
         --var2;
         if (var2 <= 0) {
            var1 = null;
            if (var3) {
               var1 = new byte[4];
               var6.get(var1, 0, 4);
            }

            byte[] var7 = new byte[var4];
            this.payload = var7;
            var6.get(var7, 0, var4);
            if (var3) {
               var2 = var5;

               while(true) {
                  byte[] var8 = this.payload;
                  if (var2 >= var8.length) {
                     break;
                  }

                  var8[var2] ^= var1[var2 % 4];
                  ++var2;
               }
            }

            return;
         }

         var4 |= (var6.get() & 255) << var2 * 8;
      }
   }

   public static void appendFinAndOpCode(ByteBuffer var0, byte var1, boolean var2) {
      byte var3;
      if (var2) {
         var3 = (byte)128;
      } else {
         var3 = 0;
      }

      var0.put((byte)(var1 & 15 | var3));
   }

   private static void appendLength(ByteBuffer var0, int var1, boolean var2) {
      if (var1 >= 0) {
         byte var3;
         if (var2) {
            var3 = -128;
         } else {
            var3 = 0;
         }

         if (var1 > 65535) {
            var0.put((byte)(var3 | 127));
            var0.put((byte)0);
            var0.put((byte)0);
            var0.put((byte)0);
            var0.put((byte)0);
            var0.put((byte)(var1 >> 24 & 255));
            var0.put((byte)(var1 >> 16 & 255));
            var0.put((byte)(var1 >> 8 & 255));
            var0.put((byte)(var1 & 255));
         } else if (var1 >= 126) {
            var0.put((byte)(var3 | 126));
            var0.put((byte)(var1 >> 8));
            var0.put((byte)(var1 & 255));
         } else {
            var0.put((byte)(var1 | var3));
         }

      } else {
         throw new IllegalArgumentException("Length cannot be negative");
      }
   }

   public static void appendLengthAndMask(ByteBuffer var0, int var1, byte[] var2) {
      if (var2 != null) {
         appendLength(var0, var1, true);
         var0.put(var2);
      } else {
         appendLength(var0, var1, false);
      }

   }

   public static byte[] generateMaskingKey() {
      SecureRandom var4 = new SecureRandom();
      int var2 = var4.nextInt(255);
      int var3 = var4.nextInt(255);
      int var0 = var4.nextInt(255);
      int var1 = var4.nextInt(255);
      return new byte[]{(byte)var2, (byte)var3, (byte)var0, (byte)var1};
   }

   private void setFinAndOpCode(byte var1) {
      boolean var2;
      if ((var1 & 128) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.fin = var2;
      this.opcode = (byte)(var1 & 15);
   }

   public byte[] encodeFrame() {
      byte[] var4 = this.payload;
      int var3 = var4.length + 6;
      int var2;
      if (var4.length > 65535) {
         var2 = var3 + 8;
      } else {
         var2 = var3;
         if (var4.length >= 126) {
            var2 = var3 + 2;
         }
      }

      ByteBuffer var7 = ByteBuffer.allocate(var2);
      appendFinAndOpCode(var7, this.opcode, this.fin);
      byte[] var6 = generateMaskingKey();
      appendLengthAndMask(var7, this.payload.length, var6);
      var2 = 0;

      while(true) {
         byte[] var5 = this.payload;
         if (var2 >= var5.length) {
            var7.flip();
            return var7.array();
         }

         byte var1 = (byte)(var5[var2] ^ var6[var2 % 4]);
         var5[var2] = var1;
         var7.put(var1);
         ++var2;
      }
   }

   public byte getOpcode() {
      return this.opcode;
   }

   public byte[] getPayload() {
      return this.payload;
   }

   public boolean isCloseFlag() {
      return this.closeFlag;
   }

   public boolean isFin() {
      return this.fin;
   }
}
