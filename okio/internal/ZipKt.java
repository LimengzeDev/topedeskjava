package okio.internal;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okio.BufferedSource;
import okio.FileHandle;
import okio.FileMetadata;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.ZipFileSystem;

@Metadata(
   d1 = {"\u0000j\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\"\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0002\u001a\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001b\u001a.\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020#0\"H\u0000\u001a\f\u0010$\u001a\u00020\u0015*\u00020%H\u0000\u001a\f\u0010&\u001a\u00020'*\u00020%H\u0002\u001a.\u0010(\u001a\u00020)*\u00020%2\u0006\u0010*\u001a\u00020\u00012\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020)0,H\u0002\u001a\u0014\u0010-\u001a\u00020.*\u00020%2\u0006\u0010/\u001a\u00020.H\u0000\u001a\u0018\u00100\u001a\u0004\u0018\u00010.*\u00020%2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002\u001a\u0014\u00101\u001a\u00020'*\u00020%2\u0006\u00102\u001a\u00020'H\u0002\u001a\f\u00103\u001a\u00020)*\u00020%H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u00064"},
   d2 = {"BIT_FLAG_ENCRYPTED", "", "BIT_FLAG_UNSUPPORTED_MASK", "CENTRAL_FILE_HEADER_SIGNATURE", "COMPRESSION_METHOD_DEFLATED", "COMPRESSION_METHOD_STORED", "END_OF_CENTRAL_DIRECTORY_SIGNATURE", "HEADER_ID_EXTENDED_TIMESTAMP", "HEADER_ID_ZIP64_EXTENDED_INFO", "LOCAL_FILE_HEADER_SIGNATURE", "MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE", "", "ZIP64_EOCD_RECORD_SIGNATURE", "ZIP64_LOCATOR_SIGNATURE", "hex", "", "getHex", "(I)Ljava/lang/String;", "buildIndex", "", "Lokio/Path;", "Lokio/internal/ZipEntry;", "entries", "", "dosDateTimeToEpochMillis", "date", "time", "(II)Ljava/lang/Long;", "openZip", "Lokio/ZipFileSystem;", "zipPath", "fileSystem", "Lokio/FileSystem;", "predicate", "Lkotlin/Function1;", "", "readEntry", "Lokio/BufferedSource;", "readEocdRecord", "Lokio/internal/EocdRecord;", "readExtra", "", "extraSize", "block", "Lkotlin/Function2;", "readLocalHeader", "Lokio/FileMetadata;", "basicMetadata", "readOrSkipLocalHeader", "readZip64EocdRecord", "regularRecord", "skipLocalHeader", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class ZipKt {
   private static final int BIT_FLAG_ENCRYPTED = 1;
   private static final int BIT_FLAG_UNSUPPORTED_MASK = 1;
   private static final int CENTRAL_FILE_HEADER_SIGNATURE = 33639248;
   public static final int COMPRESSION_METHOD_DEFLATED = 8;
   public static final int COMPRESSION_METHOD_STORED = 0;
   private static final int END_OF_CENTRAL_DIRECTORY_SIGNATURE = 101010256;
   private static final int HEADER_ID_EXTENDED_TIMESTAMP = 21589;
   private static final int HEADER_ID_ZIP64_EXTENDED_INFO = 1;
   private static final int LOCAL_FILE_HEADER_SIGNATURE = 67324752;
   private static final long MAX_ZIP_ENTRY_AND_ARCHIVE_SIZE = 4294967295L;
   private static final int ZIP64_EOCD_RECORD_SIGNATURE = 101075792;
   private static final int ZIP64_LOCATOR_SIGNATURE = 117853008;

   private static final Map<Path, ZipEntry> buildIndex(List<ZipEntry> var0) {
      Map var2 = (Map)(new LinkedHashMap());
      Iterator var3 = CollectionsKt.sortedWith((Iterable)var0, (Comparator)(new Comparator() {
         public final int compare(T var1, T var2) {
            return ComparisonsKt.compareValues((Comparable)((ZipEntry)var1).getCanonicalPath(), (Comparable)((ZipEntry)var2).getCanonicalPath());
         }
      })).iterator();

      while(true) {
         while(true) {
            ZipEntry var1;
            ZipEntry var5;
            do {
               if (!var3.hasNext()) {
                  return var2;
               }

               var1 = (ZipEntry)var3.next();
               var5 = var1;
            } while((ZipEntry)var2.put(var1.getCanonicalPath(), var1) != null);

            while(true) {
               Path var4 = var5.getCanonicalPath().parent();
               if (var4 == null) {
                  break;
               }

               var1 = (ZipEntry)var2.get(var4);
               if (var1 != null) {
                  ((Collection)var1.getChildren()).add(var5.getCanonicalPath());
                  break;
               }

               var1 = new ZipEntry(var4, true, (String)null, 0L, 0L, 0L, 0, (Long)null, 0L, 508, (DefaultConstructorMarker)null);
               var2.put(var4, var1);
               ((Collection)var1.getChildren()).add(var5.getCanonicalPath());
               var5 = var1;
            }
         }
      }
   }

   private static final Long dosDateTimeToEpochMillis(int var0, int var1) {
      if (var1 == -1) {
         return null;
      } else {
         GregorianCalendar var2 = new GregorianCalendar();
         var2.set(14, 0);
         var2.set((var0 >> 9 & 127) + 1980, (var0 >> 5 & 15) - 1, var0 & 31, var1 >> 11 & 31, var1 >> 5 & 63, (var1 & 31) << 1);
         return var2.getTime().getTime();
      }
   }

   private static final String getHex(int var0) {
      String var1 = Integer.toString(var0, CharsKt.checkRadix(16));
      Intrinsics.checkNotNullExpressionValue(var1, "java.lang.Integer.toStri…(this, checkRadix(radix))");
      return Intrinsics.stringPlus("0x", var1);
   }

   public static final ZipFileSystem openZip(Path var0, FileSystem var1, Function1<? super ZipEntry, Boolean> var2) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "zipPath");
      Intrinsics.checkNotNullParameter(var1, "fileSystem");
      Intrinsics.checkNotNullParameter(var2, "predicate");
      Closeable var12 = (Closeable)var1.openReadOnly(var0);
      Throwable var10 = (Throwable)null;

      Throwable var10000;
      Throwable var1724;
      label11517: {
         FileHandle var14;
         boolean var10001;
         try {
            var14 = (FileHandle)var12;
         } catch (Throwable var1718) {
            var10000 = var1718;
            var10001 = false;
            break label11517;
         }

         long var4 = 0L;

         Closeable var1727;
         try {
            var1727 = (Closeable)Okio.buffer(FileHandle.source$default(var14, 0L, 1, (Object)null));
            Throwable var11 = (Throwable)null;
         } catch (Throwable var1717) {
            var10000 = var1717;
            var10001 = false;
            break label11517;
         }

         Throwable var1722;
         label11505: {
            int var3;
            try {
               var3 = ((BufferedSource)var1727).readIntLe();
            } catch (Throwable var1716) {
               var10000 = var1716;
               var10001 = false;
               break label11505;
            }

            IOException var1719;
            if (var3 != 67324752) {
               if (var3 == 101010256) {
                  label11396:
                  try {
                     var1719 = new IOException("unsupported zip: empty");
                     throw var1719;
                  } catch (Throwable var1690) {
                     var10000 = var1690;
                     var10001 = false;
                     break label11396;
                  }
               } else {
                  label11398:
                  try {
                     StringBuilder var1720 = new StringBuilder();
                     var1720.append("not a zip: expected ");
                     var1720.append(getHex(67324752));
                     var1720.append(" but was ");
                     var1720.append(getHex(var3));
                     var1719 = new IOException(var1720.toString());
                     throw var1719;
                  } catch (Throwable var1691) {
                     var10000 = var1691;
                     var10001 = false;
                     break label11398;
                  }
               }
            } else {
               label11518: {
                  Unit var1730;
                  try {
                     var1730 = Unit.INSTANCE;
                  } catch (Throwable var1715) {
                     var10000 = var1715;
                     var10001 = false;
                     break label11518;
                  }

                  long var6;
                  try {
                     CloseableKt.closeFinally(var1727, (Throwable)null);
                     var6 = var14.size() - (long)22;
                  } catch (Throwable var1714) {
                     var10000 = var1714;
                     var10001 = false;
                     break label11517;
                  }

                  if (var6 >= 0L) {
                     long var8;
                     try {
                        var8 = Math.max(var6 - 65536L, 0L);
                     } catch (Throwable var1712) {
                        var10000 = var1712;
                        var10001 = false;
                        break label11517;
                     }

                     while(true) {
                        BufferedSource var1728;
                        try {
                           var1728 = Okio.buffer(var14.source(var6));
                        } catch (Throwable var1710) {
                           var10000 = var1710;
                           var10001 = false;
                           break label11517;
                        }

                        String var13;
                        EocdRecord var1731;
                        label11520: {
                           try {
                              if (var1728.readIntLe() == 101010256) {
                                 var1731 = readEocdRecord(var1728);
                                 var13 = var1728.readUtf8((long)var1731.getCommentByteCount());
                                 break label11520;
                              }
                           } finally {
                              try {
                                 var1728.close();
                              } catch (Throwable var1688) {
                                 var10000 = var1688;
                                 var10001 = false;
                                 break label11517;
                              }
                           }

                           --var6;
                           if (var6 >= var8) {
                              continue;
                           }

                           try {
                              var1719 = new IOException("not a zip: end of central directory signature not found");
                              throw var1719;
                           } catch (Throwable var1709) {
                              var10000 = var1709;
                              var10001 = false;
                              break label11517;
                           }
                        }

                        Closeable var15;
                        label11530: {
                           var6 -= (long)20;
                           EocdRecord var1729 = var1731;
                           if (var6 > var4) {
                              label11528: {
                                 try {
                                    var15 = (Closeable)Okio.buffer(var14.source(var6));
                                    var10 = (Throwable)null;
                                 } catch (Throwable var1701) {
                                    var10000 = var1701;
                                    var10001 = false;
                                    break label11517;
                                 }

                                 BufferedSource var16;
                                 try {
                                    var16 = (BufferedSource)var15;
                                 } catch (Throwable var1705) {
                                    var10000 = var1705;
                                    var10001 = false;
                                    break label11530;
                                 }

                                 var1729 = var1731;

                                 label11523: {
                                    label11524: {
                                       try {
                                          if (var16.readIntLe() != 117853008) {
                                             break label11524;
                                          }

                                          var3 = var16.readIntLe();
                                          var4 = var16.readLongLe();
                                          if (var16.readIntLe() != 1) {
                                             break label11523;
                                          }
                                       } catch (Throwable var1708) {
                                          var10000 = var1708;
                                          var10001 = false;
                                          break label11530;
                                       }

                                       if (var3 != 0) {
                                          break label11523;
                                       }

                                       Closeable var1737;
                                       try {
                                          var1737 = (Closeable)Okio.buffer(var14.source(var4));
                                          var10 = (Throwable)null;
                                       } catch (Throwable var1704) {
                                          var10000 = var1704;
                                          var10001 = false;
                                          break label11530;
                                       }

                                       label11452: {
                                          try {
                                             var1728 = (BufferedSource)var1737;
                                             var3 = var1728.readIntLe();
                                          } catch (Throwable var1707) {
                                             var10000 = var1707;
                                             var10001 = false;
                                             break label11452;
                                          }

                                          if (var3 == 101075792) {
                                             label11448: {
                                                try {
                                                   var1729 = readZip64EocdRecord(var1728, var1731);
                                                   var1730 = Unit.INSTANCE;
                                                } catch (Throwable var1706) {
                                                   var10000 = var1706;
                                                   var10001 = false;
                                                   break label11448;
                                                }

                                                try {
                                                   CloseableKt.closeFinally(var1737, (Throwable)null);
                                                   break label11524;
                                                } catch (Throwable var1703) {
                                                   var10000 = var1703;
                                                   var10001 = false;
                                                   break label11530;
                                                }
                                             }
                                          } else {
                                             label11401:
                                             try {
                                                StringBuilder var1721 = new StringBuilder();
                                                var1721.append("bad zip: expected ");
                                                var1721.append(getHex(101075792));
                                                var1721.append(" but was ");
                                                var1721.append(getHex(var3));
                                                IOException var1726 = new IOException(var1721.toString());
                                                throw var1726;
                                             } catch (Throwable var1692) {
                                                var10000 = var1692;
                                                var10001 = false;
                                                break label11401;
                                             }
                                          }
                                       }

                                       var1722 = var10000;

                                       try {
                                          throw var1722;
                                       } finally {
                                          try {
                                             CloseableKt.closeFinally(var1737, var1722);
                                          } catch (Throwable var1686) {
                                             var10000 = var1686;
                                             var10001 = false;
                                             break label11530;
                                          }
                                       }
                                    }

                                    try {
                                       var1730 = Unit.INSTANCE;
                                    } catch (Throwable var1702) {
                                       var10000 = var1702;
                                       var10001 = false;
                                       break label11530;
                                    }

                                    try {
                                       CloseableKt.closeFinally(var15, (Throwable)null);
                                       break label11528;
                                    } catch (Throwable var1700) {
                                       var10000 = var1700;
                                       var10001 = false;
                                       break label11517;
                                    }
                                 }

                                 try {
                                    var1719 = new IOException("unsupported zip: spanned");
                                    throw var1719;
                                 } catch (Throwable var1693) {
                                    var10000 = var1693;
                                    var10001 = false;
                                    break label11530;
                                 }
                              }
                           }

                           Closeable var1733;
                           List var1736;
                           try {
                              ArrayList var1732 = new ArrayList();
                              var1736 = (List)var1732;
                              var1733 = (Closeable)Okio.buffer(var14.source(var1729.getCentralDirectoryOffset()));
                              Throwable var1734 = (Throwable)null;
                           } catch (Throwable var1699) {
                              var10000 = var1699;
                              var10001 = false;
                              break label11517;
                           }

                           label11531: {
                              BufferedSource var1735;
                              try {
                                 var1735 = (BufferedSource)var1733;
                                 var8 = var1729.getEntryCount();
                              } catch (Throwable var1698) {
                                 var10000 = var1698;
                                 var10001 = false;
                                 break label11531;
                              }

                              var4 = 0L;
                              if (0L < var8) {
                                 label11529: {
                                    while(true) {
                                       var6 = var4 + 1L;

                                       try {
                                          ZipEntry var1738 = readEntry(var1735);
                                          if (var1738.getOffset() >= var1729.getCentralDirectoryOffset()) {
                                             break;
                                          }

                                          if ((Boolean)var2.invoke(var1738)) {
                                             ((Collection)var1736).add(var1738);
                                          }
                                       } catch (Throwable var1697) {
                                          var10000 = var1697;
                                          var10001 = false;
                                          break label11531;
                                       }

                                       var4 = var6;
                                       if (var6 >= var8) {
                                          break label11529;
                                       }
                                    }

                                    try {
                                       var1719 = new IOException("bad zip: local file header offset >= central directory offset");
                                       throw var1719;
                                    } catch (Throwable var1694) {
                                       var10000 = var1694;
                                       var10001 = false;
                                       break label11531;
                                    }
                                 }
                              }

                              try {
                                 Unit var1725 = Unit.INSTANCE;
                              } catch (Throwable var1696) {
                                 var10000 = var1696;
                                 var10001 = false;
                                 break label11531;
                              }

                              ZipFileSystem var1723;
                              try {
                                 CloseableKt.closeFinally(var1733, (Throwable)null);
                                 var1723 = new ZipFileSystem(var0, var1, buildIndex(var1736), var13);
                              } catch (Throwable var1695) {
                                 var10000 = var1695;
                                 var10001 = false;
                                 break label11517;
                              }

                              CloseableKt.closeFinally(var12, (Throwable)null);
                              return var1723;
                           }

                           var1724 = var10000;

                           try {
                              throw var1724;
                           } finally {
                              try {
                                 CloseableKt.closeFinally(var1733, var1724);
                              } catch (Throwable var1681) {
                                 var10000 = var1681;
                                 var10001 = false;
                                 break label11517;
                              }
                           }
                        }

                        var1722 = var10000;

                        try {
                           throw var1722;
                        } finally {
                           try {
                              CloseableKt.closeFinally(var15, var1722);
                           } catch (Throwable var1684) {
                              var10000 = var1684;
                              var10001 = false;
                              break label11517;
                           }
                        }
                     }
                  } else {
                     try {
                        var1719 = new IOException(Intrinsics.stringPlus("not a zip: size=", var14.size()));
                        throw var1719;
                     } catch (Throwable var1713) {
                        var10000 = var1713;
                        var10001 = false;
                        break label11517;
                     }
                  }
               }
            }
         }

         var1722 = var10000;

         try {
            throw var1722;
         } finally {
            label11372:
            try {
               CloseableKt.closeFinally(var1727, var1722);
            } catch (Throwable var1682) {
               var10000 = var1682;
               var10001 = false;
               break label11372;
            }
         }
      }

      var1724 = var10000;

      try {
         throw var1724;
      } finally {
         CloseableKt.closeFinally(var12, var1724);
      }
   }

   // $FF: synthetic method
   public static ZipFileSystem openZip$default(Path var0, FileSystem var1, Function1 var2, int var3, Object var4) throws IOException {
      if ((var3 & 4) != 0) {
         var2 = (Function1)null.INSTANCE;
      }

      return openZip(var0, var1, var2);
   }

   public static final ZipEntry readEntry(BufferedSource var0) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = var0.readIntLe();
      if (var1 == 33639248) {
         var0.skip(4L);
         var1 = var0.readShortLe() & '\uffff';
         if ((var1 & 1) == 0) {
            short var19 = var0.readShortLe();
            short var2 = var0.readShortLe();
            Long var11 = dosDateTimeToEpochMillis(var0.readShortLe() & '\uffff', var2 & '\uffff');
            long var9 = (long)var0.readIntLe();
            Ref.LongRef var14 = new Ref.LongRef();
            var14.element = (long)var0.readIntLe() & 4294967295L;
            Ref.LongRef var12 = new Ref.LongRef();
            var12.element = (long)var0.readIntLe() & 4294967295L;
            var2 = var0.readShortLe();
            short var3 = var0.readShortLe();
            short var4 = var0.readShortLe();
            var0.skip(8L);
            Ref.LongRef var13 = new Ref.LongRef();
            var13.element = (long)var0.readIntLe() & 4294967295L;
            String var15 = var0.readUtf8((long)(var2 & '\uffff'));
            if (!StringsKt.contains$default((CharSequence)var15, '\u0000', false, 2, (Object)null)) {
               long var7;
               if (var12.element == 4294967295L) {
                  var7 = (long)8 + 0L;
               } else {
                  var7 = 0L;
               }

               long var5 = var7;
               if (var14.element == 4294967295L) {
                  var5 = var7 + (long)8;
               }

               var7 = var5;
               if (var13.element == 4294967295L) {
                  var7 = var5 + (long)8;
               }

               Ref.BooleanRef var16 = new Ref.BooleanRef();
               readExtra(var0, var3 & '\uffff', (Function2)(new Function2<Integer, Long, Unit>(var16, var7, var12, var0, var14, var13) {
                  final Ref.LongRef $compressedSize;
                  final Ref.BooleanRef $hasZip64Extra;
                  final Ref.LongRef $offset;
                  final long $requiredZip64ExtraSize;
                  final Ref.LongRef $size;
                  final BufferedSource $this_readEntry;

                  {
                     this.$hasZip64Extra = var1;
                     this.$requiredZip64ExtraSize = var2;
                     this.$size = var4;
                     this.$this_readEntry = var5;
                     this.$compressedSize = var6;
                     this.$offset = var7;
                  }

                  public final void invoke(int var1, long var2) {
                     if (var1 == 1) {
                        if (this.$hasZip64Extra.element) {
                           throw new IOException("bad zip: zip64 extra repeated");
                        }

                        this.$hasZip64Extra.element = true;
                        if (var2 < this.$requiredZip64ExtraSize) {
                           throw new IOException("bad zip: zip64 extra too short");
                        }

                        Ref.LongRef var6 = this.$size;
                        if (var6.element == 4294967295L) {
                           var2 = this.$this_readEntry.readLongLe();
                        } else {
                           var2 = this.$size.element;
                        }

                        var6.element = var2;
                        var6 = this.$compressedSize;
                        var2 = var6.element;
                        long var4 = 0L;
                        if (var2 == 4294967295L) {
                           var2 = this.$this_readEntry.readLongLe();
                        } else {
                           var2 = 0L;
                        }

                        var6.element = var2;
                        var6 = this.$offset;
                        var2 = var4;
                        if (var6.element == 4294967295L) {
                           var2 = this.$this_readEntry.readLongLe();
                        }

                        var6.element = var2;
                     }

                  }
               }));
               if (var7 > 0L && !var16.element) {
                  throw new IOException("bad zip: zip64 extra required but absent");
               } else {
                  String var18 = var0.readUtf8((long)(var4 & '\uffff'));
                  return new ZipEntry(Path.Companion.get$default(Path.Companion, (String)"/", false, 1, (Object)null).resolve(var15), StringsKt.endsWith$default(var15, "/", false, 2, (Object)null), var18, var9 & 4294967295L, var14.element, var12.element, var19 & '\uffff', var11, var13.element);
               }
            } else {
               throw new IOException("bad zip: filename contains 0x00");
            }
         } else {
            throw new IOException(Intrinsics.stringPlus("unsupported zip: general purpose bit flag=", getHex(var1)));
         }
      } else {
         StringBuilder var17 = new StringBuilder();
         var17.append("bad zip: expected ");
         var17.append(getHex(33639248));
         var17.append(" but was ");
         var17.append(getHex(var1));
         throw new IOException(var17.toString());
      }
   }

   private static final EocdRecord readEocdRecord(BufferedSource var0) throws IOException {
      short var2 = var0.readShortLe();
      short var1 = var0.readShortLe();
      long var3 = (long)(var0.readShortLe() & '\uffff');
      if (var3 == (long)(var0.readShortLe() & '\uffff') && (var2 & '\uffff') == 0 && (var1 & '\uffff') == 0) {
         var0.skip(4L);
         return new EocdRecord(var3, 4294967295L & (long)var0.readIntLe(), var0.readShortLe() & '\uffff');
      } else {
         throw new IOException("unsupported zip: spanned");
      }
   }

   private static final void readExtra(BufferedSource var0, int var1, Function2<? super Integer, ? super Long, Unit> var2) {
      long var6;
      for(long var4 = (long)var1; var4 != 0L; var4 -= var6) {
         if (var4 < 4L) {
            throw new IOException("bad zip: truncated header in extra field");
         }

         int var3 = var0.readShortLe() & '\uffff';
         var6 = (long)var0.readShortLe() & 65535L;
         var4 -= (long)4;
         if (var4 < var6) {
            throw new IOException("bad zip: truncated value in extra field");
         }

         var0.require(var6);
         long var8 = var0.getBuffer().size();
         var2.invoke(var3, var6);
         var8 = var0.getBuffer().size() + var6 - var8;
         long var10;
         var1 = (var10 = var8 - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
         if (var1 < 0) {
            throw new IOException(Intrinsics.stringPlus("unsupported zip: too many bytes processed for ", var3));
         }

         if (var1 > 0) {
            var0.getBuffer().skip(var8);
         }
      }

   }

   public static final FileMetadata readLocalHeader(BufferedSource var0, FileMetadata var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "basicMetadata");
      FileMetadata var2 = readOrSkipLocalHeader(var0, var1);
      Intrinsics.checkNotNull(var2);
      return var2;
   }

   private static final FileMetadata readOrSkipLocalHeader(BufferedSource var0, FileMetadata var1) {
      Ref.ObjectRef var6 = new Ref.ObjectRef();
      Long var5;
      if (var1 == null) {
         var5 = null;
      } else {
         var5 = var1.getLastModifiedAtMillis();
      }

      var6.element = var5;
      Ref.ObjectRef var7 = new Ref.ObjectRef();
      Ref.ObjectRef var9 = new Ref.ObjectRef();
      int var2 = var0.readIntLe();
      if (var2 == 67324752) {
         var0.skip(2L);
         var2 = var0.readShortLe() & '\uffff';
         if ((var2 & 1) == 0) {
            var0.skip(18L);
            long var3 = (long)var0.readShortLe();
            var2 = var0.readShortLe() & '\uffff';
            var0.skip(var3 & 65535L);
            if (var1 == null) {
               var0.skip((long)var2);
               return null;
            } else {
               readExtra(var0, var2, (Function2)(new Function2<Integer, Long, Unit>(var0, var6, var7, var9) {
                  final Ref.ObjectRef<Long> $createdAtMillis;
                  final Ref.ObjectRef<Long> $lastAccessedAtMillis;
                  final Ref.ObjectRef<Long> $lastModifiedAtMillis;
                  final BufferedSource $this_readOrSkipLocalHeader;

                  {
                     this.$this_readOrSkipLocalHeader = var1;
                     this.$lastModifiedAtMillis = var2;
                     this.$lastAccessedAtMillis = var3;
                     this.$createdAtMillis = var4;
                  }

                  public final void invoke(int var1, long var2) {
                     if (var1 == 21589) {
                        long var9 = 1L;
                        if (var2 < 1L) {
                           throw new IOException("bad zip: extended timestamp extra too short");
                        }

                        int var6 = this.$this_readOrSkipLocalHeader.readByte() & 255;
                        boolean var5 = false;
                        boolean var12;
                        if ((var6 & 1) == 1) {
                           var12 = true;
                        } else {
                           var12 = false;
                        }

                        boolean var4;
                        if ((var6 & 2) == 2) {
                           var4 = true;
                        } else {
                           var4 = false;
                        }

                        if ((var6 & 4) == 4) {
                           var5 = true;
                        }

                        BufferedSource var11 = this.$this_readOrSkipLocalHeader;
                        if (var12) {
                           var9 = 5L;
                        }

                        long var7 = var9;
                        if (var4) {
                           var7 = var9 + 4L;
                        }

                        var9 = var7;
                        if (var5) {
                           var9 = var7 + 4L;
                        }

                        if (var2 < var9) {
                           throw new IOException("bad zip: extended timestamp extra too short");
                        }

                        if (var12) {
                           this.$lastModifiedAtMillis.element = (long)var11.readIntLe() * 1000L;
                        }

                        if (var4) {
                           this.$lastAccessedAtMillis.element = (long)this.$this_readOrSkipLocalHeader.readIntLe() * 1000L;
                        }

                        if (var5) {
                           this.$createdAtMillis.element = (long)this.$this_readOrSkipLocalHeader.readIntLe() * 1000L;
                        }
                     }

                  }
               }));
               return new FileMetadata(var1.isRegularFile(), var1.isDirectory(), (Path)null, var1.getSize(), (Long)var9.element, (Long)var6.element, (Long)var7.element, (Map)null, 128, (DefaultConstructorMarker)null);
            }
         } else {
            throw new IOException(Intrinsics.stringPlus("unsupported zip: general purpose bit flag=", getHex(var2)));
         }
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("bad zip: expected ");
         var8.append(getHex(67324752));
         var8.append(" but was ");
         var8.append(getHex(var2));
         throw new IOException(var8.toString());
      }
   }

   private static final EocdRecord readZip64EocdRecord(BufferedSource var0, EocdRecord var1) throws IOException {
      var0.skip(12L);
      int var2 = var0.readIntLe();
      int var3 = var0.readIntLe();
      long var4 = var0.readLongLe();
      if (var4 == var0.readLongLe() && var2 == 0 && var3 == 0) {
         var0.skip(8L);
         return new EocdRecord(var4, var0.readLongLe(), var1.getCommentByteCount());
      } else {
         throw new IOException("unsupported zip: spanned");
      }
   }

   public static final void skipLocalHeader(BufferedSource var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      readOrSkipLocalHeader(var0, (FileMetadata)null);
   }
}
