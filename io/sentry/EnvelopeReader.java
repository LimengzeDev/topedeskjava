package io.sentry;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

public final class EnvelopeReader implements IEnvelopeReader {
   private static final Charset UTF_8 = Charset.forName("UTF-8");
   private final ISerializer serializer;

   public EnvelopeReader(ISerializer var1) {
      this.serializer = var1;
   }

   private SentryEnvelopeHeader deserializeEnvelopeHeader(byte[] var1, int var2, int var3) {
      StringReader var4 = new StringReader(new String(var1, var2, var3, UTF_8));
      return (SentryEnvelopeHeader)this.serializer.deserialize(var4, SentryEnvelopeHeader.class);
   }

   private SentryEnvelopeItemHeader deserializeEnvelopeItemHeader(byte[] var1, int var2, int var3) {
      StringReader var4 = new StringReader(new String(var1, var2, var3, UTF_8));
      return (SentryEnvelopeItemHeader)this.serializer.deserialize(var4, SentryEnvelopeItemHeader.class);
   }

   public SentryEnvelope read(InputStream var1) throws IOException {
      byte[] var8 = new byte[1024];
      ByteArrayOutputStream var7 = new ByteArrayOutputStream();
      int var3 = -1;
      int var2 = 0;

      Throwable var10000;
      label3280:
      while(true) {
         int var6;
         boolean var10001;
         try {
            var6 = var1.read(var8);
         } catch (Throwable var354) {
            var10000 = var354;
            var10001 = false;
            break;
         }

         int var4;
         if (var6 > 0) {
            int var5 = 0;

            while(true) {
               var4 = var3;
               if (var3 != -1) {
                  break;
               }

               var4 = var3;
               if (var5 >= var6) {
                  break;
               }

               if (var8[var5] == 10) {
                  var4 = var2 + var5;
                  break;
               }

               ++var5;
            }

            try {
               var7.write(var8, 0, var6);
            } catch (Throwable var338) {
               var10000 = var338;
               var10001 = false;
               break;
            }

            var2 += var6;
            var3 = var4;
         } else {
            IllegalArgumentException var355;
            label3274: {
               try {
                  var8 = var7.toByteArray();
                  if (var8.length != 0) {
                     break label3274;
                  }
               } catch (Throwable var353) {
                  var10000 = var353;
                  var10001 = false;
                  break;
               }

               try {
                  var355 = new IllegalArgumentException("Empty stream.");
                  throw var355;
               } catch (Throwable var352) {
                  var10000 = var352;
                  var10001 = false;
                  break;
               }
            }

            if (var3 != -1) {
               SentryEnvelopeHeader var11;
               try {
                  var11 = this.deserializeEnvelopeHeader(var8, 0, var3);
               } catch (Throwable var350) {
                  var10000 = var350;
                  var10001 = false;
                  break;
               }

               if (var11 != null) {
                  var2 = var3 + 1;

                  ArrayList var356;
                  try {
                     var356 = new ArrayList();
                  } catch (Throwable var345) {
                     var10000 = var345;
                     var10001 = false;
                     break;
                  }

                  while(true) {
                     var3 = var2;

                     label3226: {
                        while(true) {
                           try {
                              if (var3 >= var8.length) {
                                 break;
                              }
                           } catch (Throwable var346) {
                              var10000 = var346;
                              var10001 = false;
                              break label3280;
                           }

                           if (var8[var3] == 10) {
                              break label3226;
                           }

                           ++var3;
                        }

                        var3 = -1;
                     }

                     StringBuilder var9;
                     if (var3 != -1) {
                        SentryEnvelopeItemHeader var10;
                        try {
                           var10 = this.deserializeEnvelopeItemHeader(var8, var2, var3 - var2);
                        } catch (Throwable var344) {
                           var10000 = var344;
                           var10001 = false;
                           break label3280;
                        }

                        label3250: {
                           label3293: {
                              if (var10 != null) {
                                 label3294: {
                                    try {
                                       if (var10.getLength() <= 0) {
                                          break label3294;
                                       }

                                       var4 = var10.getLength() + var3 + 1;
                                       if (var4 > var8.length) {
                                          break label3293;
                                       }

                                       byte[] var361 = Arrays.copyOfRange(var8, var3 + 1, var4);
                                       SentryEnvelopeItem var12 = new SentryEnvelopeItem(var10, var361);
                                       var356.add(var12);
                                       if (var4 == var8.length) {
                                          break label3250;
                                       }
                                    } catch (Throwable var348) {
                                       var10000 = var348;
                                       var10001 = false;
                                       break label3280;
                                    }

                                    var3 = var4 + 1;
                                    var2 = var3;

                                    try {
                                       if (var3 != var8.length) {
                                          continue;
                                       }
                                    } catch (Throwable var347) {
                                       var10000 = var347;
                                       var10001 = false;
                                       break label3280;
                                    }

                                    if (var8[var4] != 10) {
                                       try {
                                          var355 = new IllegalArgumentException("Envelope has invalid data following an item.");
                                          throw var355;
                                       } catch (Throwable var340) {
                                          var10000 = var340;
                                          var10001 = false;
                                          break label3280;
                                       }
                                    }
                                    break label3250;
                                 }
                              }

                              try {
                                 StringBuilder var360 = new StringBuilder();
                                 var360.append("Item header at index '");
                                 var360.append(var356.size());
                                 var360.append("' is null or empty.");
                                 IllegalArgumentException var362 = new IllegalArgumentException(var360.toString());
                                 throw var362;
                              } catch (Throwable var342) {
                                 var10000 = var342;
                                 var10001 = false;
                                 break label3280;
                              }
                           }

                           try {
                              var9 = new StringBuilder();
                              var9.append("Invalid length for item at index '");
                              var9.append(var356.size());
                              var9.append("'. Item is '");
                              var9.append(var4);
                              var9.append("' bytes. There are '");
                              var9.append(var8.length);
                              var9.append("' in the buffer.");
                              IllegalArgumentException var363 = new IllegalArgumentException(var9.toString());
                              throw var363;
                           } catch (Throwable var341) {
                              var10000 = var341;
                              var10001 = false;
                              break label3280;
                           }
                        }

                        SentryEnvelope var357;
                        try {
                           var357 = new SentryEnvelope(var11, var356);
                        } catch (Throwable var339) {
                           var10000 = var339;
                           var10001 = false;
                           break label3280;
                        }

                        var7.close();
                        return var357;
                     }

                     try {
                        var9 = new StringBuilder();
                        var9.append("Invalid envelope. Item at index '");
                        var9.append(var356.size());
                        var9.append("'. has no header delimiter.");
                        IllegalArgumentException var359 = new IllegalArgumentException(var9.toString());
                        throw var359;
                     } catch (Throwable var343) {
                        var10000 = var343;
                        var10001 = false;
                        break label3280;
                     }
                  }
               } else {
                  try {
                     var355 = new IllegalArgumentException("Envelope header is null.");
                     throw var355;
                  } catch (Throwable var349) {
                     var10000 = var349;
                     var10001 = false;
                     break;
                  }
               }
            } else {
               try {
                  var355 = new IllegalArgumentException("Envelope contains no header.");
                  throw var355;
               } catch (Throwable var351) {
                  var10000 = var351;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      Throwable var358 = var10000;

      try {
         var7.close();
      } catch (Throwable var337) {
         var358.addSuppressed(var337);
         throw var358;
      }

      throw var358;
   }
}
