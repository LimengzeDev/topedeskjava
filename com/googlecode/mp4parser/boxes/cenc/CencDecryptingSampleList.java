package com.googlecode.mp4parser.boxes.cenc;

import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.io.PrintStream;
import java.nio.ByteBuffer;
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
import javax.crypto.spec.IvParameterSpec;

public class CencDecryptingSampleList extends AbstractList<Sample> {
   String encryptionAlgo;
   RangeStartMap<Integer, SecretKey> keys;
   List<Sample> parent;
   List<CencSampleAuxiliaryDataFormat> sencInfo;

   public CencDecryptingSampleList(RangeStartMap<Integer, SecretKey> var1, List<Sample> var2, List<CencSampleAuxiliaryDataFormat> var3, String var4) {
      this.keys = new RangeStartMap();
      this.sencInfo = var3;
      this.keys = var1;
      this.parent = var2;
      this.encryptionAlgo = var4;
   }

   public CencDecryptingSampleList(SecretKey var1, List<Sample> var2, List<CencSampleAuxiliaryDataFormat> var3) {
      this(new RangeStartMap(0, var1), var2, var3, "cenc");
   }

   public Sample get(int var1) {
      if (this.keys.get(var1) != null) {
         Sample var8 = (Sample)this.parent.get(var1);
         ByteBuffer var6 = var8.asByteBuffer();
         var6.rewind();
         ByteBuffer var5 = ByteBuffer.allocate(var6.limit());
         CencSampleAuxiliaryDataFormat var10 = (CencSampleAuxiliaryDataFormat)this.sencInfo.get(var1);
         Cipher var7 = this.getCipher((SecretKey)this.keys.get(var1), var10.iv);

         label111: {
            IllegalBlockSizeException var36;
            label110: {
               BadPaddingException var10000;
               label117: {
                  CencSampleAuxiliaryDataFormat.Pair[] var9;
                  boolean var10001;
                  try {
                     var9 = var10.pairs;
                  } catch (IllegalBlockSizeException var27) {
                     var36 = var27;
                     var10001 = false;
                     break label110;
                  } catch (BadPaddingException var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label117;
                  }

                  label105: {
                     int var2;
                     label121: {
                        var1 = 0;
                        if (var9 != null) {
                           try {
                              if (var10.pairs.length > 0) {
                                 var9 = var10.pairs;
                                 var2 = var9.length;
                                 break label121;
                              }
                           } catch (IllegalBlockSizeException var25) {
                              var36 = var25;
                              var10001 = false;
                              break label110;
                           } catch (BadPaddingException var26) {
                              var10000 = var26;
                              var10001 = false;
                              break label117;
                           }
                        }

                        byte[] var31;
                        try {
                           var2 = var6.limit();
                           var31 = new byte[var2];
                           var6.get(var31);
                           if ("cbc1".equals(this.encryptionAlgo)) {
                              var1 = var2 / 16 * 16;
                              var5.put(var7.doFinal(var31, 0, var1));
                              var5.put(var31, var1, var2 - var1);
                              break label105;
                           }
                        } catch (IllegalBlockSizeException var23) {
                           var36 = var23;
                           var10001 = false;
                           break label110;
                        } catch (BadPaddingException var24) {
                           var10000 = var24;
                           var10001 = false;
                           break label117;
                        }

                        try {
                           if ("cenc".equals(this.encryptionAlgo)) {
                              var5.put(var7.doFinal(var31));
                           }
                           break label105;
                        } catch (IllegalBlockSizeException var13) {
                           var36 = var13;
                           var10001 = false;
                           break label110;
                        } catch (BadPaddingException var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label117;
                        }
                     }

                     while(true) {
                        if (var1 >= var2) {
                           try {
                              if (var6.remaining() > 0) {
                                 PrintStream var35 = System.err;
                                 StringBuilder var32 = new StringBuilder("Decrypted sample but still data remaining: ");
                                 var32.append(var8.getSize());
                                 var35.println(var32.toString());
                              }
                           } catch (IllegalBlockSizeException var21) {
                              var36 = var21;
                              var10001 = false;
                              break label110;
                           } catch (BadPaddingException var22) {
                              var10000 = var22;
                              var10001 = false;
                              break label117;
                           }

                           try {
                              var5.put(var7.doFinal());
                              break;
                           } catch (IllegalBlockSizeException var15) {
                              var36 = var15;
                              var10001 = false;
                              break label110;
                           } catch (BadPaddingException var16) {
                              var10000 = var16;
                              var10001 = false;
                              break label117;
                           }
                        }

                        CencSampleAuxiliaryDataFormat.Pair var33 = var9[var1];

                        int var3;
                        byte[] var34;
                        try {
                           int var4 = var33.clear();
                           var3 = CastUtils.l2i(var33.encrypted());
                           var34 = new byte[var4];
                           var6.get(var34);
                           var5.put(var34);
                        } catch (IllegalBlockSizeException var19) {
                           var36 = var19;
                           var10001 = false;
                           break label110;
                        } catch (BadPaddingException var20) {
                           var10000 = var20;
                           var10001 = false;
                           break label117;
                        }

                        if (var3 > 0) {
                           try {
                              var34 = new byte[var3];
                              var6.get(var34);
                              var5.put(var7.update(var34));
                           } catch (IllegalBlockSizeException var17) {
                              var36 = var17;
                              var10001 = false;
                              break label110;
                           } catch (BadPaddingException var18) {
                              var10000 = var18;
                              var10001 = false;
                              break label117;
                           }
                        }

                        ++var1;
                     }
                  }

                  try {
                     var6.rewind();
                     break label111;
                  } catch (IllegalBlockSizeException var11) {
                     var36 = var11;
                     var10001 = false;
                     break label110;
                  } catch (BadPaddingException var12) {
                     var10000 = var12;
                     var10001 = false;
                  }
               }

               BadPaddingException var29 = var10000;
               throw new RuntimeException(var29);
            }

            IllegalBlockSizeException var30 = var36;
            throw new RuntimeException(var30);
         }

         var5.rewind();
         return new SampleImpl(var5);
      } else {
         return (Sample)this.parent.get(var1);
      }
   }

   Cipher getCipher(SecretKey var1, byte[] var2) {
      byte[] var3 = new byte[16];
      System.arraycopy(var2, 0, var3, 0, var2.length);

      try {
         if ("cenc".equals(this.encryptionAlgo)) {
            Cipher var11 = Cipher.getInstance("AES/CTR/NoPadding");
            IvParameterSpec var12 = new IvParameterSpec(var3);
            var11.init(2, var1, var12);
            return var11;
         } else if ("cbc1".equals(this.encryptionAlgo)) {
            Cipher var4 = Cipher.getInstance("AES/CBC/NoPadding");
            IvParameterSpec var10 = new IvParameterSpec(var3);
            var4.init(2, var1, var10);
            return var4;
         } else {
            RuntimeException var9 = new RuntimeException("Only cenc & cbc1 is supported as encryptionAlgo");
            throw var9;
         }
      } catch (NoSuchAlgorithmException var5) {
         throw new RuntimeException(var5);
      } catch (NoSuchPaddingException var6) {
         throw new RuntimeException(var6);
      } catch (InvalidAlgorithmParameterException var7) {
         throw new RuntimeException(var7);
      } catch (InvalidKeyException var8) {
         throw new RuntimeException(var8);
      }
   }

   public int size() {
      return this.parent.size();
   }
}
