package com.googlecode.mp4parser.boxes.cenc;

import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractList;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;

public class CencEncryptingSampleList extends AbstractList<Sample> {
   List<CencSampleAuxiliaryDataFormat> auxiliaryDataFormats;
   RangeStartMap<Integer, SecretKey> ceks;
   Cipher cipher;
   private final String encryptionAlgo;
   List<Sample> parent;

   public CencEncryptingSampleList(RangeStartMap<Integer, SecretKey> var1, List<Sample> var2, List<CencSampleAuxiliaryDataFormat> var3, String var4) {
      this.ceks = new RangeStartMap();
      this.auxiliaryDataFormats = var3;
      this.ceks = var1;
      this.encryptionAlgo = var4;
      this.parent = var2;

      try {
         if ("cenc".equals(var4)) {
            this.cipher = Cipher.getInstance("AES/CTR/NoPadding");
         } else {
            if (!"cbc1".equals(var4)) {
               RuntimeException var7 = new RuntimeException("Only cenc & cbc1 is supported as encryptionAlgo");
               throw var7;
            }

            this.cipher = Cipher.getInstance("AES/CBC/NoPadding");
         }

      } catch (NoSuchAlgorithmException var5) {
         throw new RuntimeException(var5);
      } catch (NoSuchPaddingException var6) {
         throw new RuntimeException(var6);
      }
   }

   public CencEncryptingSampleList(SecretKey var1, List<Sample> var2, List<CencSampleAuxiliaryDataFormat> var3) {
      this(new RangeStartMap(0, var1), var2, var3, "cenc");
   }

   public Sample get(int var1) {
      Sample var2 = (Sample)this.parent.get(var1);
      return (Sample)(this.ceks.get(var1) != null ? new EncryptedSampleImpl(this, var2, (CencSampleAuxiliaryDataFormat)this.auxiliaryDataFormats.get(var1), this.cipher, (SecretKey)this.ceks.get(var1), (EncryptedSampleImpl)null) : var2);
   }

   protected void initCipher(byte[] var1, SecretKey var2) {
      try {
         byte[] var3 = new byte[16];
         System.arraycopy(var1, 0, var3, 0, var1.length);
         Cipher var4 = this.cipher;
         IvParameterSpec var7 = new IvParameterSpec(var3);
         var4.init(1, var2, var7);
      } catch (InvalidAlgorithmParameterException var5) {
         throw new RuntimeException(var5);
      } catch (InvalidKeyException var6) {
         throw new RuntimeException(var6);
      }
   }

   public int size() {
      return this.parent.size();
   }

   private class EncryptedSampleImpl implements Sample {
      static final boolean $assertionsDisabled = false;
      private final SecretKey cek;
      private final CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat;
      private final Cipher cipher;
      private final Sample clearSample;
      final CencEncryptingSampleList this$0;

      private EncryptedSampleImpl(CencEncryptingSampleList var1, Sample var2, CencSampleAuxiliaryDataFormat var3, Cipher var4, SecretKey var5) {
         this.this$0 = var1;
         this.clearSample = var2;
         this.cencSampleAuxiliaryDataFormat = var3;
         this.cipher = var4;
         this.cek = var5;
      }

      // $FF: synthetic method
      EncryptedSampleImpl(CencEncryptingSampleList var1, Sample var2, CencSampleAuxiliaryDataFormat var3, Cipher var4, SecretKey var5, EncryptedSampleImpl var6) {
         this(var1, var2, var3, var4, var5);
      }

      public ByteBuffer asByteBuffer() {
         ByteBuffer var4 = (ByteBuffer)this.clearSample.asByteBuffer().rewind();
         ByteBuffer var3 = ByteBuffer.allocate(var4.limit());
         CencSampleAuxiliaryDataFormat var6 = this.cencSampleAuxiliaryDataFormat;
         this.this$0.initCipher(var6.iv, this.cek);

         label80: {
            BadPaddingException var10000;
            label79: {
               IllegalBlockSizeException var25;
               label84: {
                  CencSampleAuxiliaryDataFormat.Pair[] var5;
                  boolean var10001;
                  try {
                     var5 = var6.pairs;
                  } catch (IllegalBlockSizeException var18) {
                     var25 = var18;
                     var10001 = false;
                     break label84;
                  } catch (BadPaddingException var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label79;
                  }

                  int var1 = 0;
                  int var2;
                  if (var5 != null) {
                     try {
                        var5 = var6.pairs;
                        var2 = var5.length;
                     } catch (IllegalBlockSizeException var12) {
                        var25 = var12;
                        var10001 = false;
                        break label84;
                     } catch (BadPaddingException var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label79;
                     }

                     for(; var1 < var2; ++var1) {
                        CencSampleAuxiliaryDataFormat.Pair var23 = var5[var1];

                        try {
                           byte[] var7 = new byte[var23.clear()];
                           var4.get(var7);
                           var3.put(var7);
                           if (var23.encrypted() > 0L) {
                              byte[] var24 = new byte[CastUtils.l2i(var23.encrypted())];
                              var4.get(var24);
                              var3.put(this.cipher.update(var24));
                           }
                        } catch (IllegalBlockSizeException var16) {
                           var25 = var16;
                           var10001 = false;
                           break label84;
                        } catch (BadPaddingException var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label79;
                        }
                     }
                  } else {
                     label86: {
                        byte[] var22;
                        try {
                           var1 = var4.limit();
                           var22 = new byte[var1];
                           var4.get(var22);
                           if ("cbc1".equals(this.this$0.encryptionAlgo)) {
                              var2 = var1 / 16 * 16;
                              var3.put(this.cipher.doFinal(var22, 0, var2));
                              var3.put(var22, var2, var1 - var2);
                              break label86;
                           }
                        } catch (IllegalBlockSizeException var14) {
                           var25 = var14;
                           var10001 = false;
                           break label84;
                        } catch (BadPaddingException var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label79;
                        }

                        try {
                           if ("cenc".equals(this.this$0.encryptionAlgo)) {
                              var3.put(this.cipher.doFinal(var22));
                           }
                        } catch (IllegalBlockSizeException var10) {
                           var25 = var10;
                           var10001 = false;
                           break label84;
                        } catch (BadPaddingException var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label79;
                        }
                     }
                  }

                  try {
                     var4.rewind();
                     break label80;
                  } catch (IllegalBlockSizeException var8) {
                     var25 = var8;
                     var10001 = false;
                  } catch (BadPaddingException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label79;
                  }
               }

               IllegalBlockSizeException var21 = var25;
               throw new RuntimeException(var21);
            }

            BadPaddingException var20 = var10000;
            throw new RuntimeException(var20);
         }

         var3.rewind();
         return var3;
      }

      public long getSize() {
         return this.clearSample.getSize();
      }

      public void writeTo(WritableByteChannel var1) throws IOException {
         ByteBuffer var5 = (ByteBuffer)this.clearSample.asByteBuffer().rewind();
         this.this$0.initCipher(this.cencSampleAuxiliaryDataFormat.iv, this.cek);

         IllegalBlockSizeException var36;
         label115: {
            BadPaddingException var35;
            label114: {
               ShortBufferException var10000;
               label119: {
                  CencSampleAuxiliaryDataFormat.Pair[] var6;
                  boolean var10001;
                  try {
                     var6 = this.cencSampleAuxiliaryDataFormat.pairs;
                  } catch (IllegalBlockSizeException var27) {
                     var36 = var27;
                     var10001 = false;
                     break label115;
                  } catch (BadPaddingException var28) {
                     var35 = var28;
                     var10001 = false;
                     break label114;
                  } catch (ShortBufferException var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label119;
                  }

                  label125: {
                     int var3 = 0;
                     int var2;
                     if (var6 != null) {
                        label124: {
                           int var4;
                           byte[] var7;
                           CencSampleAuxiliaryDataFormat.Pair[] var8;
                           try {
                              if (this.cencSampleAuxiliaryDataFormat.pairs.length <= 0) {
                                 break label124;
                              }

                              var7 = new byte[var5.limit()];
                              var5.get(var7);
                              var8 = this.cencSampleAuxiliaryDataFormat.pairs;
                              var4 = var8.length;
                           } catch (IllegalBlockSizeException var24) {
                              var36 = var24;
                              var10001 = false;
                              break label115;
                           } catch (BadPaddingException var25) {
                              var35 = var25;
                              var10001 = false;
                              break label114;
                           } catch (ShortBufferException var26) {
                              var10000 = var26;
                              var10001 = false;
                              break label119;
                           }

                           for(var2 = 0; var3 < var4; ++var3) {
                              CencSampleAuxiliaryDataFormat.Pair var33 = var8[var3];

                              try {
                                 var2 += var33.clear();
                                 if (var33.encrypted() > 0L) {
                                    this.cipher.update(var7, var2, CastUtils.l2i(var33.encrypted()), var7, var2);
                                    var2 = (int)((long)var2 + var33.encrypted());
                                 }
                              } catch (IllegalBlockSizeException var18) {
                                 var36 = var18;
                                 var10001 = false;
                                 break label115;
                              } catch (BadPaddingException var19) {
                                 var35 = var19;
                                 var10001 = false;
                                 break label114;
                              } catch (ShortBufferException var20) {
                                 var10000 = var20;
                                 var10001 = false;
                                 break label119;
                              }
                           }

                           try {
                              var1.write(ByteBuffer.wrap(var7));
                              break label125;
                           } catch (IllegalBlockSizeException var15) {
                              var36 = var15;
                              var10001 = false;
                              break label115;
                           } catch (BadPaddingException var16) {
                              var35 = var16;
                              var10001 = false;
                              break label114;
                           } catch (ShortBufferException var17) {
                              var10000 = var17;
                              var10001 = false;
                              break label119;
                           }
                        }
                     }

                     byte[] var34;
                     try {
                        var3 = var5.limit();
                        var34 = new byte[var3];
                        var5.get(var34);
                        if ("cbc1".equals(this.this$0.encryptionAlgo)) {
                           var2 = var3 / 16 * 16;
                           var1.write(ByteBuffer.wrap(this.cipher.doFinal(var34, 0, var2)));
                           var1.write(ByteBuffer.wrap(var34, var2, var3 - var2));
                           break label125;
                        }
                     } catch (IllegalBlockSizeException var21) {
                        var36 = var21;
                        var10001 = false;
                        break label115;
                     } catch (BadPaddingException var22) {
                        var35 = var22;
                        var10001 = false;
                        break label114;
                     } catch (ShortBufferException var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label119;
                     }

                     try {
                        if ("cenc".equals(this.this$0.encryptionAlgo)) {
                           var1.write(ByteBuffer.wrap(this.cipher.doFinal(var34)));
                        }
                     } catch (IllegalBlockSizeException var12) {
                        var36 = var12;
                        var10001 = false;
                        break label115;
                     } catch (BadPaddingException var13) {
                        var35 = var13;
                        var10001 = false;
                        break label114;
                     } catch (ShortBufferException var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label119;
                     }
                  }

                  try {
                     var5.rewind();
                     return;
                  } catch (IllegalBlockSizeException var9) {
                     var36 = var9;
                     var10001 = false;
                     break label115;
                  } catch (BadPaddingException var10) {
                     var35 = var10;
                     var10001 = false;
                     break label114;
                  } catch (ShortBufferException var11) {
                     var10000 = var11;
                     var10001 = false;
                  }
               }

               ShortBufferException var30 = var10000;
               throw new RuntimeException(var30);
            }

            BadPaddingException var31 = var35;
            throw new RuntimeException(var31);
         }

         IllegalBlockSizeException var32 = var36;
         throw new RuntimeException(var32);
      }
   }
}
