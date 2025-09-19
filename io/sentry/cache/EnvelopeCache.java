package io.sentry.cache;

import io.sentry.DateUtils;
import io.sentry.Hint;
import io.sentry.SentryCrashLastRunState;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.hints.DiskFlushNotification;
import io.sentry.hints.SessionEnd;
import io.sentry.hints.SessionStart;
import io.sentry.transport.NoOpEnvelopeCache;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class EnvelopeCache extends CacheStrategy implements IEnvelopeCache {
   public static final String CRASH_MARKER_FILE = "last_crash";
   public static final String NATIVE_CRASH_MARKER_FILE = ".sentry-native/last_crash";
   public static final String PREFIX_CURRENT_SESSION_FILE = "session";
   public static final String STARTUP_CRASH_MARKER_FILE = "startup_crash";
   static final String SUFFIX_CURRENT_SESSION_FILE = ".json";
   public static final String SUFFIX_ENVELOPE_FILE = ".envelope";
   private final Map<SentryEnvelope, String> fileNameMap = new WeakHashMap();

   public EnvelopeCache(SentryOptions var1, String var2, int var3) {
      super(var1, var2, var3);
   }

   private File[] allEnvelopeFiles() {
      if (this.isDirectoryValid()) {
         File[] var1 = this.directory.listFiles(EnvelopeCache$$ExternalSyntheticLambda0.INSTANCE);
         if (var1 != null) {
            return var1;
         }
      }

      return new File[0];
   }

   public static IEnvelopeCache create(SentryOptions var0) {
      String var2 = var0.getCacheDirPath();
      int var1 = var0.getMaxCacheItems();
      if (var2 == null) {
         var0.getLogger().log(SentryLevel.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache");
         return NoOpEnvelopeCache.getInstance();
      } else {
         return new EnvelopeCache(var0, var2, var1);
      }
   }

   private File getCurrentSessionFile() {
      return new File(this.directory.getAbsolutePath(), "session.json");
   }

   private File getEnvelopeFile(SentryEnvelope var1) {
      synchronized(this){}

      Throwable var10000;
      label315: {
         String var34;
         boolean var10001;
         label314: {
            try {
               if (this.fileNameMap.containsKey(var1)) {
                  var34 = (String)this.fileNameMap.get(var1);
                  break label314;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label315;
            }

            String var2;
            label316: {
               try {
                  if (var1.getHeader().getEventId() != null) {
                     var2 = var1.getHeader().getEventId().toString();
                     break label316;
                  }
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label315;
               }

               try {
                  var2 = UUID.randomUUID().toString();
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label315;
               }
            }

            try {
               StringBuilder var3 = new StringBuilder();
               var3.append(var2);
               var3.append(".envelope");
               var2 = var3.toString();
               this.fileNameMap.put(var1, var2);
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label315;
            }

            var34 = var2;
         }

         label287:
         try {
            File var36 = new File(this.directory.getAbsolutePath(), var34);
            return var36;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label287;
         }
      }

      Throwable var35 = var10000;
      throw var35;
   }

   private Date getTimestampFromCrashMarkerFile(File var1) {
      IOException var41;
      label156: {
         IllegalArgumentException var10000;
         label150: {
            BufferedReader var2;
            boolean var10001;
            try {
               FileInputStream var3 = new FileInputStream(var1);
               InputStreamReader var4 = new InputStreamReader(var3, UTF_8);
               var2 = new BufferedReader(var4);
            } catch (IOException var33) {
               var41 = var33;
               var10001 = false;
               break label156;
            } catch (IllegalArgumentException var34) {
               var10000 = var34;
               var10001 = false;
               break label150;
            }

            Date var37;
            try {
               String var36 = var2.readLine();
               this.options.getLogger().log(SentryLevel.DEBUG, "Crash marker file has %s timestamp.", var36);
               var37 = DateUtils.getDateTime(var36);
            } catch (Throwable var32) {
               Throwable var35 = var32;

               try {
                  var2.close();
               } catch (Throwable var29) {
                  Throwable var39 = var29;

                  label133:
                  try {
                     var35.addSuppressed(var39);
                     break label133;
                  } catch (IOException var27) {
                     var41 = var27;
                     var10001 = false;
                     break label156;
                  } catch (IllegalArgumentException var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label150;
                  }
               }

               try {
                  throw var35;
               } catch (IOException var25) {
                  var41 = var25;
                  var10001 = false;
                  break label156;
               } catch (IllegalArgumentException var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label150;
               }
            }

            try {
               var2.close();
               return var37;
            } catch (IOException var30) {
               var41 = var30;
               var10001 = false;
               break label156;
            } catch (IllegalArgumentException var31) {
               var10000 = var31;
               var10001 = false;
            }
         }

         IllegalArgumentException var38 = var10000;
         this.options.getLogger().log(SentryLevel.ERROR, var38, "Error converting the crash timestamp.");
         return null;
      }

      IOException var40 = var41;
      this.options.getLogger().log(SentryLevel.ERROR, "Error reading the crash marker file.", (Throwable)var40);
      return null;
   }

   // $FF: synthetic method
   static boolean lambda$allEnvelopeFiles$0(File var0, String var1) {
      return var1.endsWith(".envelope");
   }

   private void updateCurrentSession(File var1, SentryEnvelope var2) {
      Iterable var79 = var2.getItems();
      if (!var79.iterator().hasNext()) {
         this.options.getLogger().log(SentryLevel.INFO, "Current envelope %s is empty", var1.getAbsolutePath());
      } else {
         SentryEnvelopeItem var3 = (SentryEnvelopeItem)var79.iterator().next();
         if (SentryItemType.Session.equals(var3.getHeader().getType())) {
            Throwable var78;
            Throwable var10000;
            label587: {
               BufferedReader var80;
               boolean var10001;
               try {
                  ByteArrayInputStream var5 = new ByteArrayInputStream(var3.getData());
                  InputStreamReader var4 = new InputStreamReader(var5, UTF_8);
                  var80 = new BufferedReader(var4);
               } catch (Throwable var77) {
                  var10000 = var77;
                  var10001 = false;
                  break label587;
               }

               label588: {
                  label575: {
                     Session var82;
                     try {
                        var82 = (Session)this.serializer.deserialize(var80, Session.class);
                     } catch (Throwable var76) {
                        var10000 = var76;
                        var10001 = false;
                        break label575;
                     }

                     if (var82 == null) {
                        label569:
                        try {
                           this.options.getLogger().log(SentryLevel.ERROR, "Item of type %s returned null by the parser.", var3.getHeader().getType());
                        } catch (Throwable var74) {
                           var10000 = var74;
                           var10001 = false;
                           break label569;
                        }
                     } else {
                        label571:
                        try {
                           this.writeSessionToDisk(var1, var82);
                        } catch (Throwable var75) {
                           var10000 = var75;
                           var10001 = false;
                           break label571;
                        }
                     }
                     break label588;
                  }

                  var78 = var10000;

                  try {
                     var80.close();
                  } catch (Throwable var72) {
                     Throwable var81 = var72;

                     label558:
                     try {
                        var78.addSuppressed(var81);
                        break label558;
                     } catch (Throwable var71) {
                        var10000 = var71;
                        var10001 = false;
                        break label587;
                     }
                  }

                  try {
                     throw var78;
                  } catch (Throwable var70) {
                     var10000 = var70;
                     var10001 = false;
                     break label587;
                  }
               }

               label565:
               try {
                  var80.close();
                  return;
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label565;
               }
            }

            var78 = var10000;
            this.options.getLogger().log(SentryLevel.ERROR, "Item failed to process.", var78);
         } else {
            this.options.getLogger().log(SentryLevel.INFO, "Current envelope has a different envelope type %s", var3.getHeader().getType());
         }
      }

   }

   private void writeCrashMarkerFile() {
      File var2 = new File(this.options.getCacheDirPath(), "last_crash");

      Throwable var45;
      Throwable var10000;
      label302: {
         FileOutputStream var1;
         boolean var10001;
         try {
            var1 = new FileOutputStream(var2);
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label302;
         }

         try {
            var1.write(DateUtils.getTimestamp(DateUtils.getCurrentDateTime()).getBytes(UTF_8));
            var1.flush();
         } catch (Throwable var43) {
            Throwable var46 = var43;

            try {
               var1.close();
            } catch (Throwable var41) {
               var45 = var41;

               label284:
               try {
                  var46.addSuppressed(var45);
                  break label284;
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label302;
               }
            }

            try {
               throw var46;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               break label302;
            }
         }

         label291:
         try {
            var1.close();
            return;
         } catch (Throwable var42) {
            var10000 = var42;
            var10001 = false;
            break label291;
         }
      }

      var45 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, "Error writing the crash marker file to the disk", var45);
   }

   private void writeEnvelopeToDisk(File var1, SentryEnvelope var2) {
      if (var1.exists()) {
         this.options.getLogger().log(SentryLevel.DEBUG, "Overwriting envelope to offline storage: %s", var1.getAbsolutePath());
         if (!var1.delete()) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to delete: %s", var1.getAbsolutePath());
         }
      }

      Throwable var46;
      Throwable var10000;
      label330: {
         FileOutputStream var3;
         boolean var10001;
         try {
            var3 = new FileOutputStream(var1);
         } catch (Throwable var45) {
            var10000 = var45;
            var10001 = false;
            break label330;
         }

         try {
            this.serializer.serialize((SentryEnvelope)var2, (OutputStream)var3);
         } catch (Throwable var44) {
            var46 = var44;

            try {
               var3.close();
            } catch (Throwable var42) {
               Throwable var47 = var42;

               label311:
               try {
                  var46.addSuppressed(var47);
                  break label311;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label330;
               }
            }

            try {
               throw var46;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               break label330;
            }
         }

         label318:
         try {
            var3.close();
            return;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label318;
         }
      }

      var46 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, var46, "Error writing Envelope %s to offline storage", var1.getAbsolutePath());
   }

   private void writeSessionToDisk(File var1, Session var2) {
      if (var1.exists()) {
         this.options.getLogger().log(SentryLevel.DEBUG, "Overwriting session to offline storage: %s", var2.getSessionId());
         if (!var1.delete()) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to delete: %s", var1.getAbsolutePath());
         }
      }

      Throwable var138;
      Throwable var10000;
      label936: {
         FileOutputStream var3;
         boolean var10001;
         try {
            var3 = new FileOutputStream(var1);
         } catch (Throwable var136) {
            var10000 = var136;
            var10001 = false;
            break label936;
         }

         label937: {
            label938: {
               BufferedWriter var4;
               try {
                  OutputStreamWriter var137 = new OutputStreamWriter(var3, UTF_8);
                  var4 = new BufferedWriter(var137);
               } catch (Throwable var135) {
                  var10000 = var135;
                  var10001 = false;
                  break label938;
               }

               try {
                  this.serializer.serialize((Object)var2, (Writer)var4);
               } catch (Throwable var134) {
                  var138 = var134;

                  try {
                     var4.close();
                  } catch (Throwable var132) {
                     Throwable var140 = var132;

                     label911:
                     try {
                        var138.addSuppressed(var140);
                        break label911;
                     } catch (Throwable var131) {
                        var10000 = var131;
                        var10001 = false;
                        break label938;
                     }
                  }

                  try {
                     throw var138;
                  } catch (Throwable var129) {
                     var10000 = var129;
                     var10001 = false;
                     break label938;
                  }
               }

               label919:
               try {
                  var4.close();
                  break label937;
               } catch (Throwable var133) {
                  var10000 = var133;
                  var10001 = false;
                  break label919;
               }
            }

            var138 = var10000;

            try {
               var3.close();
            } catch (Throwable var128) {
               Throwable var139 = var128;

               label899:
               try {
                  var138.addSuppressed(var139);
                  break label899;
               } catch (Throwable var127) {
                  var10000 = var127;
                  var10001 = false;
                  break label936;
               }
            }

            try {
               throw var138;
            } catch (Throwable var126) {
               var10000 = var126;
               var10001 = false;
               break label936;
            }
         }

         label908:
         try {
            var3.close();
            return;
         } catch (Throwable var130) {
            var10000 = var130;
            var10001 = false;
            break label908;
         }
      }

      var138 = var10000;
      this.options.getLogger().log(SentryLevel.ERROR, var138, "Error writing Session to offline storage: %s", var2.getSessionId());
   }

   public void discard(SentryEnvelope var1) {
      Objects.requireNonNull(var1, "Envelope is required.");
      File var2 = this.getEnvelopeFile(var1);
      if (var2.exists()) {
         this.options.getLogger().log(SentryLevel.DEBUG, "Discarding envelope from cache: %s", var2.getAbsolutePath());
         if (!var2.delete()) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to delete envelope: %s", var2.getAbsolutePath());
         }
      } else {
         this.options.getLogger().log(SentryLevel.DEBUG, "Envelope was not cached: %s", var2.getAbsolutePath());
      }

   }

   public Iterator<SentryEnvelope> iterator() {
      File[] var5 = this.allEnvelopeFiles();
      ArrayList var4 = new ArrayList(var5.length);
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         File var3 = var5[var1];

         label180: {
            IOException var10000;
            label189: {
               BufferedInputStream var7;
               boolean var10001;
               try {
                  FileInputStream var6 = new FileInputStream(var3);
                  var7 = new BufferedInputStream(var6);
               } catch (FileNotFoundException var36) {
                  var10001 = false;
                  break label180;
               } catch (IOException var37) {
                  var10000 = var37;
                  var10001 = false;
                  break label189;
               }

               try {
                  var4.add(this.serializer.deserializeEnvelope(var7));
               } catch (Throwable var35) {
                  Throwable var38 = var35;

                  try {
                     var7.close();
                  } catch (Throwable var32) {
                     Throwable var40 = var32;

                     label166:
                     try {
                        var38.addSuppressed(var40);
                        break label166;
                     } catch (FileNotFoundException var30) {
                        var10001 = false;
                        break label180;
                     } catch (IOException var31) {
                        var10000 = var31;
                        var10001 = false;
                        break label189;
                     }
                  }

                  try {
                     throw var38;
                  } catch (FileNotFoundException var28) {
                     var10001 = false;
                     break label180;
                  } catch (IOException var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label189;
                  }
               }

               try {
                  var7.close();
                  continue;
               } catch (FileNotFoundException var33) {
                  var10001 = false;
                  break label180;
               } catch (IOException var34) {
                  var10000 = var34;
                  var10001 = false;
               }
            }

            IOException var39 = var10000;
            this.options.getLogger().log(SentryLevel.ERROR, String.format("Error while reading cached envelope from file %s", var3.getAbsolutePath()), (Throwable)var39);
            continue;
         }

         this.options.getLogger().log(SentryLevel.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", var3.getAbsolutePath());
      }

      return var4.iterator();
   }

   // $FF: synthetic method
   public void store(SentryEnvelope var1) {
      IEnvelopeCache$-CC.$default$store(this, var1);
   }

   public void store(SentryEnvelope var1, Hint var2) {
      Objects.requireNonNull(var1, "Envelope is required.");
      this.rotateCacheIfNeeded(this.allEnvelopeFiles());
      File var6 = this.getCurrentSessionFile();
      if (HintUtils.hasType(var2, SessionEnd.class) && !var6.delete()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Current envelope doesn't exist.");
      }

      File var169;
      if (HintUtils.hasType(var2, SessionStart.class)) {
         boolean var3;
         boolean var4;
         if (var6.exists()) {
            this.options.getLogger().log(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.");

            BufferedReader var7;
            try {
               FileInputStream var5 = new FileInputStream(var6);
               InputStreamReader var8 = new InputStreamReader(var5, UTF_8);
               var7 = new BufferedReader(var8);
            } finally {
               ;
            }

            label1933: {
               label1945: {
                  Throwable var10000;
                  label1946: {
                     boolean var10001;
                     label1947: {
                        Object var166;
                        label1929: {
                           label1928: {
                              Session var170;
                              try {
                                 var170 = (Session)this.serializer.deserialize(var7, Session.class);
                              } catch (Throwable var165) {
                                 var10000 = var165;
                                 var10001 = false;
                                 break label1928;
                              }

                              if (var170 == null) {
                                 label1899: {
                                    try {
                                       this.options.getLogger().log(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", var6.getAbsolutePath());
                                    } catch (Throwable var159) {
                                       var10000 = var159;
                                       var10001 = false;
                                       break label1899;
                                    }

                                    var3 = false;
                                 }
                              } else {
                                 label1954: {
                                    File var9;
                                    try {
                                       var9 = new File(this.options.getCacheDirPath(), ".sentry-native/last_crash");
                                       var3 = var9.exists();
                                    } catch (Throwable var164) {
                                       var10000 = var164;
                                       var10001 = false;
                                       break label1954;
                                    }

                                    var166 = null;
                                    if (var3) {
                                       try {
                                          this.options.getLogger().log(SentryLevel.INFO, "Crash marker file exists, last Session is gonna be Crashed.");
                                          var166 = this.getTimestampFromCrashMarkerFile(var9);
                                       } catch (Throwable var161) {
                                          var10000 = var161;
                                          var10001 = false;
                                          break label1954;
                                       }

                                       label1916: {
                                          label1915: {
                                             try {
                                                if (!var9.delete()) {
                                                   this.options.getLogger().log(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", var9.getAbsolutePath());
                                                }
                                             } catch (Throwable var163) {
                                                var10000 = var163;
                                                var10001 = false;
                                                break label1915;
                                             }

                                             label1912:
                                             try {
                                                var170.update(Session.State.Crashed, (String)null, true);
                                                break label1916;
                                             } catch (Throwable var162) {
                                                var10000 = var162;
                                                var10001 = false;
                                                break label1912;
                                             }
                                          }

                                          var166 = var10000;
                                          var3 = true;
                                          break label1929;
                                       }

                                       var3 = true;
                                    } else {
                                       var3 = false;
                                    }

                                    try {
                                       var170.end((Date)var166);
                                       var166 = SentryEnvelope.from(this.serializer, var170, this.options.getSdkVersion());
                                       this.writeEnvelopeToDisk(this.getEnvelopeFile((SentryEnvelope)var166), (SentryEnvelope)var166);
                                    } finally {
                                       break label1929;
                                    }
                                 }
                              }
                              break label1947;
                           }

                           var166 = var10000;
                           var3 = false;
                        }

                        try {
                           var7.close();
                        } catch (Throwable var157) {
                           Throwable var167 = var157;
                           var4 = var3;

                           label1887:
                           try {
                              ((Throwable)var166).addSuppressed(var167);
                              break label1887;
                           } catch (Throwable var156) {
                              var10000 = var156;
                              var10001 = false;
                              break label1946;
                           }
                        }

                        var4 = var3;

                        try {
                           throw var166;
                        } catch (Throwable var155) {
                           var10000 = var155;
                           var10001 = false;
                           break label1946;
                        }
                     }

                     var4 = var3;

                     label1893:
                     try {
                        var7.close();
                        break label1945;
                     } catch (Throwable var158) {
                        var10000 = var158;
                        var10001 = false;
                        break label1893;
                     }
                  }

                  Throwable var168 = var10000;
                  this.options.getLogger().log(SentryLevel.ERROR, "Error processing session.", var168);
                  break label1933;
               }

               var4 = var3;
            }

            var3 = var4;
            if (!var6.delete()) {
               this.options.getLogger().log(SentryLevel.WARNING, "Failed to delete the current session file.");
               var3 = var4;
            }
         } else {
            var3 = false;
         }

         this.updateCurrentSession(var6, var1);
         var4 = var3;
         if (!var3) {
            var169 = new File(this.options.getCacheDirPath(), "last_crash");
            var4 = var3;
            if (var169.exists()) {
               this.options.getLogger().log(SentryLevel.INFO, "Crash marker file exists, crashedLastRun will return true.");
               if (!var169.delete()) {
                  this.options.getLogger().log(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", var169.getAbsolutePath());
               }

               var4 = true;
            }
         }

         SentryCrashLastRunState.getInstance().setCrashedLastRun(var4);
      }

      var169 = this.getEnvelopeFile(var1);
      if (var169.exists()) {
         this.options.getLogger().log(SentryLevel.WARNING, "Not adding Envelope to offline storage because it already exists: %s", var169.getAbsolutePath());
      } else {
         this.options.getLogger().log(SentryLevel.DEBUG, "Adding Envelope to offline storage: %s", var169.getAbsolutePath());
         this.writeEnvelopeToDisk(var169, var1);
         if (HintUtils.hasType(var2, DiskFlushNotification.class)) {
            this.writeCrashMarkerFile();
         }

      }
   }
}
