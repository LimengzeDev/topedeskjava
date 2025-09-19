package io.sentry;

import io.sentry.clientreport.ClientReport;
import io.sentry.exception.SentryEnvelopeException;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.Objects;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.concurrent.Callable;

public final class SentryEnvelopeItem {
   private static final Charset UTF_8 = Charset.forName("UTF-8");
   private byte[] data;
   private final Callable<byte[]> dataFactory;
   private final SentryEnvelopeItemHeader header;

   SentryEnvelopeItem(SentryEnvelopeItemHeader var1, Callable<byte[]> var2) {
      this.header = (SentryEnvelopeItemHeader)Objects.requireNonNull(var1, "SentryEnvelopeItemHeader is required.");
      this.dataFactory = (Callable)Objects.requireNonNull(var2, "DataFactory is required.");
      this.data = null;
   }

   SentryEnvelopeItem(SentryEnvelopeItemHeader var1, byte[] var2) {
      this.header = (SentryEnvelopeItemHeader)Objects.requireNonNull(var1, "SentryEnvelopeItemHeader is required.");
      this.data = var2;
      this.dataFactory = null;
   }

   public static SentryEnvelopeItem fromAttachment(Attachment var0, long var1) {
      CachedItem var3 = new CachedItem(new SentryEnvelopeItem$$ExternalSyntheticLambda0(var0, var1));
      return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Attachment, new SentryEnvelopeItem$$ExternalSyntheticLambda13(var3), var0.getContentType(), var0.getFilename(), var0.getAttachmentType()), new SentryEnvelopeItem$$ExternalSyntheticLambda14(var3));
   }

   public static SentryEnvelopeItem fromClientReport(ISerializer var0, ClientReport var1) throws IOException {
      Objects.requireNonNull(var0, "ISerializer is required.");
      Objects.requireNonNull(var1, "ClientReport is required.");
      CachedItem var2 = new CachedItem(new SentryEnvelopeItem$$ExternalSyntheticLambda12(var0, var1));
      return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.resolve(var1), new SentryEnvelopeItem$$ExternalSyntheticLambda15(var2), "application/json", (String)null), new SentryEnvelopeItem$$ExternalSyntheticLambda16(var2));
   }

   public static SentryEnvelopeItem fromEvent(ISerializer var0, SentryBaseEvent var1) throws IOException {
      Objects.requireNonNull(var0, "ISerializer is required.");
      Objects.requireNonNull(var1, "SentryEvent is required.");
      CachedItem var2 = new CachedItem(new SentryEnvelopeItem$$ExternalSyntheticLambda9(var0, var1));
      return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.resolve(var1), new SentryEnvelopeItem$$ExternalSyntheticLambda17(var2), "application/json", (String)null), new SentryEnvelopeItem$$ExternalSyntheticLambda1(var2));
   }

   public static SentryEnvelopeItem fromProfilingTrace(ProfilingTraceData var0, long var1, ISerializer var3) throws SentryEnvelopeException {
      File var4 = var0.getTraceFile();
      CachedItem var5 = new CachedItem(new SentryEnvelopeItem$$ExternalSyntheticLambda8(var4, var1, var0, var3));
      return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Profile, new SentryEnvelopeItem$$ExternalSyntheticLambda2(var5), "application-json", var4.getName()), new SentryEnvelopeItem$$ExternalSyntheticLambda3(var5));
   }

   public static SentryEnvelopeItem fromSession(ISerializer var0, Session var1) throws IOException {
      Objects.requireNonNull(var0, "ISerializer is required.");
      Objects.requireNonNull(var1, "Session is required.");
      CachedItem var2 = new CachedItem(new SentryEnvelopeItem$$ExternalSyntheticLambda10(var0, var1));
      return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.Session, new SentryEnvelopeItem$$ExternalSyntheticLambda4(var2), "application/json", (String)null), new SentryEnvelopeItem$$ExternalSyntheticLambda5(var2));
   }

   public static SentryEnvelopeItem fromUserFeedback(ISerializer var0, UserFeedback var1) {
      Objects.requireNonNull(var0, "ISerializer is required.");
      Objects.requireNonNull(var1, "UserFeedback is required.");
      CachedItem var2 = new CachedItem(new SentryEnvelopeItem$$ExternalSyntheticLambda11(var0, var1));
      return new SentryEnvelopeItem(new SentryEnvelopeItemHeader(SentryItemType.UserFeedback, new SentryEnvelopeItem$$ExternalSyntheticLambda6(var2), "application/json", (String)null), new SentryEnvelopeItem$$ExternalSyntheticLambda7(var2));
   }

   // $FF: synthetic method
   static Integer lambda$fromAttachment$10(CachedItem var0) throws Exception {
      return var0.getBytes().length;
   }

   // $FF: synthetic method
   static byte[] lambda$fromAttachment$11(CachedItem var0) throws Exception {
      return var0.getBytes();
   }

   // $FF: synthetic method
   static byte[] lambda$fromAttachment$9(Attachment var0, long var1) throws Exception {
      if (var0.getBytes() != null) {
         if ((long)var0.getBytes().length <= var1) {
            return var0.getBytes();
         } else {
            throw new SentryEnvelopeException(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", var0.getFilename(), var0.getBytes().length, var1));
         }
      } else if (var0.getPathname() != null) {
         return readBytesFromFile(var0.getPathname(), var1);
      } else {
         throw new SentryEnvelopeException(String.format("Couldn't attach the attachment %s.\nPlease check that either bytes or a path is set.", var0.getFilename()));
      }
   }

   // $FF: synthetic method
   static byte[] lambda$fromClientReport$15(ISerializer var0, ClientReport var1) throws Exception {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      byte[] var62;
      label408: {
         Throwable var10000;
         Throwable var61;
         label409: {
            BufferedWriter var3;
            boolean var10001;
            try {
               OutputStreamWriter var4 = new OutputStreamWriter(var2, UTF_8);
               var3 = new BufferedWriter(var4);
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break label409;
            }

            try {
               var0.serialize((Object)var1, (Writer)var3);
               var62 = var2.toByteArray();
            } catch (Throwable var59) {
               var61 = var59;

               try {
                  var3.close();
               } catch (Throwable var57) {
                  Throwable var63 = var57;

                  label390:
                  try {
                     var61.addSuppressed(var63);
                     break label390;
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break label409;
                  }
               }

               try {
                  throw var61;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break label409;
               }
            }

            label397:
            try {
               var3.close();
               break label408;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label397;
            }
         }

         var61 = var10000;

         try {
            var2.close();
         } catch (Throwable var54) {
            var61.addSuppressed(var54);
            throw var61;
         }

         throw var61;
      }

      var2.close();
      return var62;
   }

   // $FF: synthetic method
   static Integer lambda$fromClientReport$16(CachedItem var0) throws Exception {
      return var0.getBytes().length;
   }

   // $FF: synthetic method
   static byte[] lambda$fromClientReport$17(CachedItem var0) throws Exception {
      return var0.getBytes();
   }

   // $FF: synthetic method
   static byte[] lambda$fromEvent$3(ISerializer var0, SentryBaseEvent var1) throws Exception {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      byte[] var62;
      label408: {
         Throwable var10000;
         Throwable var61;
         label409: {
            BufferedWriter var3;
            boolean var10001;
            try {
               OutputStreamWriter var4 = new OutputStreamWriter(var2, UTF_8);
               var3 = new BufferedWriter(var4);
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break label409;
            }

            try {
               var0.serialize((Object)var1, (Writer)var3);
               var62 = var2.toByteArray();
            } catch (Throwable var59) {
               var61 = var59;

               try {
                  var3.close();
               } catch (Throwable var57) {
                  Throwable var63 = var57;

                  label390:
                  try {
                     var61.addSuppressed(var63);
                     break label390;
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break label409;
                  }
               }

               try {
                  throw var61;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break label409;
               }
            }

            label397:
            try {
               var3.close();
               break label408;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label397;
            }
         }

         var61 = var10000;

         try {
            var2.close();
         } catch (Throwable var54) {
            var61.addSuppressed(var54);
            throw var61;
         }

         throw var61;
      }

      var2.close();
      return var62;
   }

   // $FF: synthetic method
   static Integer lambda$fromEvent$4(CachedItem var0) throws Exception {
      return var0.getBytes().length;
   }

   // $FF: synthetic method
   static byte[] lambda$fromEvent$5(CachedItem var0) throws Exception {
      return var0.getBytes();
   }

   // $FF: synthetic method
   static byte[] lambda$fromProfilingTrace$12(File param0, long param1, ProfilingTraceData param3, ISerializer param4) throws Exception {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   static Integer lambda$fromProfilingTrace$13(CachedItem var0) throws Exception {
      return var0.getBytes().length;
   }

   // $FF: synthetic method
   static byte[] lambda$fromProfilingTrace$14(CachedItem var0) throws Exception {
      return var0.getBytes();
   }

   // $FF: synthetic method
   static byte[] lambda$fromSession$0(ISerializer var0, Session var1) throws Exception {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      byte[] var62;
      label408: {
         Throwable var10000;
         Throwable var61;
         label409: {
            BufferedWriter var3;
            boolean var10001;
            try {
               OutputStreamWriter var4 = new OutputStreamWriter(var2, UTF_8);
               var3 = new BufferedWriter(var4);
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break label409;
            }

            try {
               var0.serialize((Object)var1, (Writer)var3);
               var62 = var2.toByteArray();
            } catch (Throwable var59) {
               var61 = var59;

               try {
                  var3.close();
               } catch (Throwable var57) {
                  Throwable var63 = var57;

                  label390:
                  try {
                     var61.addSuppressed(var63);
                     break label390;
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break label409;
                  }
               }

               try {
                  throw var61;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break label409;
               }
            }

            label397:
            try {
               var3.close();
               break label408;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label397;
            }
         }

         var61 = var10000;

         try {
            var2.close();
         } catch (Throwable var54) {
            var61.addSuppressed(var54);
            throw var61;
         }

         throw var61;
      }

      var2.close();
      return var62;
   }

   // $FF: synthetic method
   static Integer lambda$fromSession$1(CachedItem var0) throws Exception {
      return var0.getBytes().length;
   }

   // $FF: synthetic method
   static byte[] lambda$fromSession$2(CachedItem var0) throws Exception {
      return var0.getBytes();
   }

   // $FF: synthetic method
   static byte[] lambda$fromUserFeedback$6(ISerializer var0, UserFeedback var1) throws Exception {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      byte[] var62;
      label408: {
         Throwable var10000;
         Throwable var61;
         label409: {
            BufferedWriter var3;
            boolean var10001;
            try {
               OutputStreamWriter var4 = new OutputStreamWriter(var2, UTF_8);
               var3 = new BufferedWriter(var4);
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break label409;
            }

            try {
               var0.serialize((Object)var1, (Writer)var3);
               var62 = var2.toByteArray();
            } catch (Throwable var59) {
               var61 = var59;

               try {
                  var3.close();
               } catch (Throwable var57) {
                  Throwable var63 = var57;

                  label390:
                  try {
                     var61.addSuppressed(var63);
                     break label390;
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break label409;
                  }
               }

               try {
                  throw var61;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  break label409;
               }
            }

            label397:
            try {
               var3.close();
               break label408;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label397;
            }
         }

         var61 = var10000;

         try {
            var2.close();
         } catch (Throwable var54) {
            var61.addSuppressed(var54);
            throw var61;
         }

         throw var61;
      }

      var2.close();
      return var62;
   }

   // $FF: synthetic method
   static Integer lambda$fromUserFeedback$7(CachedItem var0) throws Exception {
      return var0.getBytes().length;
   }

   // $FF: synthetic method
   static byte[] lambda$fromUserFeedback$8(CachedItem var0) throws Exception {
      return var0.getBytes();
   }

   private static byte[] readBytesFromFile(String var0, long var1) throws SentryEnvelopeException {
      Object var474;
      IOException var479;
      label2664: {
         SecurityException var10000;
         label2651: {
            boolean var10001;
            FileInputStream var472;
            label2646: {
               SentryEnvelopeException var4;
               File var5;
               label2645: {
                  label2644: {
                     try {
                        var5 = new File(var0);
                        if (var5.isFile()) {
                           if (!var5.canRead()) {
                              break label2644;
                           }

                           if (var5.length() > var1) {
                              break label2645;
                           }

                           var472 = new FileInputStream(var0);
                           break label2646;
                        }
                     } catch (IOException var470) {
                        var479 = var470;
                        var10001 = false;
                        break label2664;
                     } catch (SecurityException var471) {
                        var10000 = var471;
                        var10001 = false;
                        break label2651;
                     }

                     try {
                        var4 = new SentryEnvelopeException(String.format("Reading the item %s failed, because the file located at the path is not a file.", var0));
                        throw var4;
                     } catch (IOException var468) {
                        var479 = var468;
                        var10001 = false;
                        break label2664;
                     } catch (SecurityException var469) {
                        var10000 = var469;
                        var10001 = false;
                        break label2651;
                     }
                  }

                  try {
                     var4 = new SentryEnvelopeException(String.format("Reading the item %s failed, because can't read the file.", var0));
                     throw var4;
                  } catch (IOException var466) {
                     var479 = var466;
                     var10001 = false;
                     break label2664;
                  } catch (SecurityException var467) {
                     var10000 = var467;
                     var10001 = false;
                     break label2651;
                  }
               }

               try {
                  var4 = new SentryEnvelopeException(String.format("Dropping item, because its size located at '%s' with %d bytes is bigger than the maximum allowed size of %d bytes.", var0, var5.length(), var1));
                  throw var4;
               } catch (IOException var464) {
                  var479 = var464;
                  var10001 = false;
                  break label2664;
               } catch (SecurityException var465) {
                  var10000 = var465;
                  var10001 = false;
                  break label2651;
               }
            }

            byte[] var7;
            label2653: {
               Throwable var476;
               Throwable var480;
               label2654: {
                  BufferedInputStream var475;
                  try {
                     var475 = new BufferedInputStream(var472);
                  } catch (Throwable var463) {
                     var480 = var463;
                     var10001 = false;
                     break label2654;
                  }

                  label2655: {
                     Throwable var477;
                     label2656: {
                        ByteArrayOutputStream var6;
                        try {
                           var6 = new ByteArrayOutputStream();
                        } catch (Throwable var462) {
                           var480 = var462;
                           var10001 = false;
                           break label2656;
                        }

                        label2657: {
                           label2612: {
                              try {
                                 var7 = new byte[1024];
                              } catch (Throwable var461) {
                                 var480 = var461;
                                 var10001 = false;
                                 break label2612;
                              }

                              while(true) {
                                 int var3;
                                 try {
                                    var3 = var475.read(var7);
                                 } catch (Throwable var459) {
                                    var480 = var459;
                                    var10001 = false;
                                    break;
                                 }

                                 if (var3 == -1) {
                                    try {
                                       var7 = var6.toByteArray();
                                       break label2657;
                                    } catch (Throwable var458) {
                                       var480 = var458;
                                       var10001 = false;
                                       break;
                                    }
                                 }

                                 try {
                                    var6.write(var7, 0, var3);
                                 } catch (Throwable var460) {
                                    var480 = var460;
                                    var10001 = false;
                                    break;
                                 }
                              }
                           }

                           Throwable var478 = var480;

                           try {
                              var6.close();
                           } catch (Throwable var456) {
                              var477 = var456;

                              label2590:
                              try {
                                 var478.addSuppressed(var477);
                                 break label2590;
                              } catch (Throwable var455) {
                                 var480 = var455;
                                 var10001 = false;
                                 break label2656;
                              }
                           }

                           try {
                              throw var478;
                           } catch (Throwable var444) {
                              var480 = var444;
                              var10001 = false;
                              break label2656;
                           }
                        }

                        label2598:
                        try {
                           var6.close();
                           break label2655;
                        } catch (Throwable var457) {
                           var480 = var457;
                           var10001 = false;
                           break label2598;
                        }
                     }

                     var477 = var480;

                     try {
                        var475.close();
                     } catch (Throwable var453) {
                        var476 = var453;

                        label2579:
                        try {
                           var477.addSuppressed(var476);
                           break label2579;
                        } catch (Throwable var452) {
                           var480 = var452;
                           var10001 = false;
                           break label2654;
                        }
                     }

                     try {
                        throw var477;
                     } catch (Throwable var443) {
                        var480 = var443;
                        var10001 = false;
                        break label2654;
                     }
                  }

                  label2587:
                  try {
                     var475.close();
                     break label2653;
                  } catch (Throwable var454) {
                     var480 = var454;
                     var10001 = false;
                     break label2587;
                  }
               }

               var476 = var480;

               try {
                  var472.close();
               } catch (Throwable var449) {
                  Throwable var473 = var449;

                  label2569:
                  try {
                     var476.addSuppressed(var473);
                     break label2569;
                  } catch (IOException var447) {
                     var479 = var447;
                     var10001 = false;
                     break label2664;
                  } catch (SecurityException var448) {
                     var10000 = var448;
                     var10001 = false;
                     break label2651;
                  }
               }

               try {
                  throw var476;
               } catch (IOException var445) {
                  var479 = var445;
                  var10001 = false;
                  break label2664;
               } catch (SecurityException var446) {
                  var10000 = var446;
                  var10001 = false;
                  break label2651;
               }
            }

            try {
               var472.close();
               return var7;
            } catch (IOException var450) {
               var479 = var450;
               var10001 = false;
               break label2664;
            } catch (SecurityException var451) {
               var10000 = var451;
               var10001 = false;
            }
         }

         var474 = var10000;
         throw new SentryEnvelopeException(String.format("Reading the item %s failed.\n%s", var0, ((Exception)var474).getMessage()));
      }

      var474 = var479;
      throw new SentryEnvelopeException(String.format("Reading the item %s failed.\n%s", var0, ((Exception)var474).getMessage()));
   }

   public ClientReport getClientReport(ISerializer var1) throws Exception {
      SentryEnvelopeItemHeader var2 = this.header;
      if (var2 != null && var2.getType() == SentryItemType.ClientReport) {
         BufferedReader var10 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(this.getData()), UTF_8));

         ClientReport var9;
         try {
            var9 = (ClientReport)var1.deserialize(var10, ClientReport.class);
         } catch (Throwable var8) {
            try {
               var10.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
               throw var8;
            }

            throw var8;
         }

         var10.close();
         return var9;
      } else {
         return null;
      }
   }

   public byte[] getData() throws Exception {
      if (this.data == null) {
         Callable var1 = this.dataFactory;
         if (var1 != null) {
            this.data = (byte[])var1.call();
         }
      }

      return this.data;
   }

   public SentryEvent getEvent(ISerializer var1) throws Exception {
      SentryEnvelopeItemHeader var2 = this.header;
      if (var2 != null && var2.getType() == SentryItemType.Event) {
         BufferedReader var10 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(this.getData()), UTF_8));

         SentryEvent var9;
         try {
            var9 = (SentryEvent)var1.deserialize(var10, SentryEvent.class);
         } catch (Throwable var8) {
            try {
               var10.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
               throw var8;
            }

            throw var8;
         }

         var10.close();
         return var9;
      } else {
         return null;
      }
   }

   public SentryEnvelopeItemHeader getHeader() {
      return this.header;
   }

   public SentryTransaction getTransaction(ISerializer var1) throws Exception {
      SentryEnvelopeItemHeader var2 = this.header;
      if (var2 != null && var2.getType() == SentryItemType.Transaction) {
         BufferedReader var10 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(this.getData()), UTF_8));

         SentryTransaction var9;
         try {
            var9 = (SentryTransaction)var1.deserialize(var10, SentryTransaction.class);
         } catch (Throwable var8) {
            try {
               var10.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
               throw var8;
            }

            throw var8;
         }

         var10.close();
         return var9;
      } else {
         return null;
      }
   }

   private static class CachedItem {
      private byte[] bytes;
      private final Callable<byte[]> dataFactory;

      public CachedItem(Callable<byte[]> var1) {
         this.dataFactory = var1;
      }

      private static byte[] orEmptyArray(byte[] var0) {
         if (var0 == null) {
            var0 = new byte[0];
         }

         return var0;
      }

      public byte[] getBytes() throws Exception {
         if (this.bytes == null) {
            Callable var1 = this.dataFactory;
            if (var1 != null) {
               this.bytes = (byte[])var1.call();
            }
         }

         return orEmptyArray(this.bytes);
      }
   }
}
