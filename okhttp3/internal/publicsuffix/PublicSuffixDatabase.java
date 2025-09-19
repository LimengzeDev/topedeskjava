package okhttp3.internal.publicsuffix;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Okio;
import okio.Source;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0016\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "()V", "listRead", "Ljava/util/concurrent/atomic/AtomicBoolean;", "publicSuffixExceptionListBytes", "", "publicSuffixListBytes", "readCompleteLatch", "Ljava/util/concurrent/CountDownLatch;", "findMatchingRule", "", "", "domainLabels", "getEffectiveTldPlusOne", "domain", "readTheList", "", "readTheListUninterruptibly", "setListBytes", "splitDomain", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class PublicSuffixDatabase {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final char EXCEPTION_MARKER = '!';
   private static final List<String> PREVAILING_RULE = CollectionsKt.listOf("*");
   public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
   private static final byte[] WILDCARD_LABEL = new byte[]{42};
   private static final PublicSuffixDatabase instance = new PublicSuffixDatabase();
   private final AtomicBoolean listRead = new AtomicBoolean(false);
   private byte[] publicSuffixExceptionListBytes;
   private byte[] publicSuffixListBytes;
   private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

   private final List<String> findMatchingRule(List<String> var1) {
      if (!this.listRead.get() && this.listRead.compareAndSet(false, true)) {
         this.readTheListUninterruptibly();
      } else {
         try {
            this.readCompleteLatch.await();
         } catch (InterruptedException var11) {
            Thread.currentThread().interrupt();
         }
      }

      boolean var2;
      if (this.publicSuffixListBytes != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2) {
         throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
      } else {
         int var3 = var1.size();
         byte[][] var8 = new byte[var3][];

         String var4;
         int var14;
         byte[] var15;
         for(var14 = 0; var14 < var3; ++var14) {
            var4 = (String)var1.get(var14);
            Charset var5 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(var5, "UTF_8");
            var15 = var4.getBytes(var5);
            Intrinsics.checkNotNullExpressionValue(var15, "this as java.lang.String).getBytes(charset)");
            var8[var14] = var15;
         }

         Object[] var7 = (Object[])var8;
         var3 = var7.length;
         var14 = 0;

         Object var6;
         String var13;
         while(true) {
            var6 = null;
            if (var14 >= var3) {
               var13 = null;
               break;
            }

            Companion var16 = Companion;
            var15 = this.publicSuffixListBytes;
            byte[] var12 = var15;
            if (var15 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
               var12 = null;
            }

            var13 = var16.binarySearch(var12, var8, var14);
            if (var13 != null) {
               break;
            }

            ++var14;
         }

         String var18;
         label110: {
            if (var7.length > 1) {
               byte[][] var9 = (byte[][])var7.clone();
               var3 = ((Object[])var9).length;

               for(var14 = 0; var14 < var3 - 1; ++var14) {
                  var9[var14] = WILDCARD_LABEL;
                  Companion var10 = Companion;
                  byte[] var17 = this.publicSuffixListBytes;
                  var15 = var17;
                  if (var17 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("publicSuffixListBytes");
                     var15 = null;
                  }

                  var18 = var10.binarySearch(var15, var9, var14);
                  if (var18 != null) {
                     break label110;
                  }
               }
            }

            var18 = null;
         }

         label98: {
            if (var18 != null) {
               var3 = var7.length;

               for(var14 = 0; var14 < var3 - 1; ++var14) {
                  Companion var22 = Companion;
                  byte[] var20 = this.publicSuffixExceptionListBytes;
                  var15 = var20;
                  if (var20 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("publicSuffixExceptionListBytes");
                     var15 = null;
                  }

                  var4 = var22.binarySearch(var15, var8, var14);
                  if (var4 != null) {
                     break label98;
                  }
               }
            }

            var4 = null;
         }

         if (var4 != null) {
            return StringsKt.split$default((CharSequence)Intrinsics.stringPlus("!", var4), new char[]{'.'}, false, 0, 6, (Object)null);
         } else if (var13 == null && var18 == null) {
            return PREVAILING_RULE;
         } else {
            List var21;
            if (var13 == null) {
               var21 = null;
            } else {
               var21 = StringsKt.split$default((CharSequence)var13, new char[]{'.'}, false, 0, 6, (Object)null);
            }

            var1 = var21;
            if (var21 == null) {
               var1 = CollectionsKt.emptyList();
            }

            if (var18 == null) {
               var21 = (List)var6;
            } else {
               var21 = StringsKt.split$default((CharSequence)var18, new char[]{'.'}, false, 0, 6, (Object)null);
            }

            List var19 = var21;
            if (var21 == null) {
               var19 = CollectionsKt.emptyList();
            }

            if (var1.size() <= var19.size()) {
               var1 = var19;
            }

            return var1;
         }
      }
   }

   private final void readTheList() throws IOException {
      InputStream var1 = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
      if (var1 != null) {
         Closeable var17 = (Closeable)Okio.buffer((Source)(new GzipSource(Okio.source(var1))));

         byte[] var19;
         byte[] var20;
         try {
            BufferedSource var3 = (BufferedSource)var17;
            var19 = var3.readByteArray((long)var3.readInt());
            var20 = var3.readByteArray((long)var3.readInt());
            Unit var4 = Unit.INSTANCE;
         } catch (Throwable var16) {
            Throwable var2 = var16;

            try {
               throw var2;
            } finally {
               CloseableKt.closeFinally(var17, var16);
            }
         }

         CloseableKt.closeFinally(var17, (Throwable)null);
         synchronized(this){}

         try {
            Intrinsics.checkNotNull(var19);
            this.publicSuffixListBytes = var19;
            Intrinsics.checkNotNull(var20);
            this.publicSuffixExceptionListBytes = var20;
            Unit var18 = Unit.INSTANCE;
         } finally {
            ;
         }

         this.readCompleteLatch.countDown();
      }
   }

   private final void readTheListUninterruptibly() {
      boolean var1 = false;

      while(true) {
         boolean var6 = false;

         label85: {
            try {
               var6 = true;
               this.readTheList();
               var6 = false;
               break;
            } catch (InterruptedIOException var7) {
               Thread.interrupted();
               var6 = false;
            } catch (IOException var8) {
               Platform.Companion.get().log("Failed to read public suffix list", 5, (Throwable)var8);
               var6 = false;
               break label85;
            } finally {
               if (var6) {
                  if (var1) {
                     Thread.currentThread().interrupt();
                  }

               }
            }

            var1 = true;
            continue;
         }

         if (var1) {
            Thread.currentThread().interrupt();
         }

         return;
      }

      if (var1) {
         Thread.currentThread().interrupt();
      }

   }

   private final List<String> splitDomain(String var1) {
      List var2 = StringsKt.split$default((CharSequence)var1, new char[]{'.'}, false, 0, 6, (Object)null);
      return Intrinsics.areEqual(CollectionsKt.last(var2), "") ? CollectionsKt.dropLast(var2, 1) : var2;
   }

   public final String getEffectiveTldPlusOne(String var1) {
      Intrinsics.checkNotNullParameter(var1, "domain");
      String var4 = IDN.toUnicode(var1);
      Intrinsics.checkNotNullExpressionValue(var4, "unicodeDomain");
      List var6 = this.splitDomain(var4);
      List var5 = this.findMatchingRule(var6);
      if (var6.size() == var5.size() && ((String)var5.get(0)).charAt(0) != '!') {
         return null;
      } else {
         int var2;
         int var3;
         if (((String)var5.get(0)).charAt(0) == '!') {
            var3 = var6.size();
            var2 = var5.size();
         } else {
            var3 = var6.size();
            var2 = var5.size() + 1;
         }

         return SequencesKt.joinToString$default(SequencesKt.drop(CollectionsKt.asSequence((Iterable)this.splitDomain(var1)), var3 - var2), (CharSequence)".", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      }
   }

   public final void setListBytes(byte[] var1, byte[] var2) {
      Intrinsics.checkNotNullParameter(var1, "publicSuffixListBytes");
      Intrinsics.checkNotNullParameter(var2, "publicSuffixExceptionListBytes");
      this.publicSuffixListBytes = var1;
      this.publicSuffixExceptionListBytes = var2;
      this.listRead.set(true);
      this.readCompleteLatch.countDown();
   }

   @Metadata(
      d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\fJ)\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"},
      d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase$Companion;", "", "()V", "EXCEPTION_MARKER", "", "PREVAILING_RULE", "", "", "PUBLIC_SUFFIX_RESOURCE", "WILDCARD_LABEL", "", "instance", "Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "get", "binarySearch", "labels", "", "labelIndex", "", "([B[[BI)Ljava/lang/String;", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final String binarySearch(byte[] var1, byte[][] var2, int var3) {
         int var8 = var1.length;
         int var7 = 0;

         String var14;
         while(var7 < var8) {
            int var4;
            for(var4 = (var7 + var8) / 2; var4 > -1 && var1[var4] != 10; --var4) {
            }

            int var11 = var4 + 1;
            var4 = 1;

            while(true) {
               int var12 = var11 + var4;
               if (var1[var12] == 10) {
                  int var13 = var12 - var11;
                  int var9 = var3;
                  boolean var5 = false;
                  var4 = 0;
                  int var6 = 0;

                  int var10;
                  while(true) {
                     if (var5) {
                        var10 = 46;
                        var5 = false;
                     } else {
                        var10 = Util.and((byte)var2[var9][var4], 255);
                     }

                     var10 -= Util.and((byte)var1[var11 + var6], 255);
                     if (var10 != 0) {
                        break;
                     }

                     ++var6;
                     ++var4;
                     if (var6 == var13) {
                        break;
                     }

                     if (var2[var9].length == var4) {
                        if (var9 == ((Object[])var2).length - 1) {
                           break;
                        }

                        ++var9;
                        var5 = true;
                        var4 = -1;
                     }
                  }

                  if (var10 >= 0) {
                     label96: {
                        if (var10 <= 0) {
                           var6 = var13 - var6;
                           int var16 = var2[var9].length - var4;
                           var4 = var9 + 1;

                           for(var9 = ((Object[])var2).length; var4 < var9; ++var4) {
                              var16 += var2[var4].length;
                           }

                           if (var16 < var6) {
                              break label96;
                           }

                           if (var16 <= var6) {
                              Charset var15 = StandardCharsets.UTF_8;
                              Intrinsics.checkNotNullExpressionValue(var15, "UTF_8");
                              var14 = new String(var1, var11, var13, var15);
                              return var14;
                           }
                        }

                        var7 = var12 + 1;
                        break;
                     }
                  }

                  var8 = var11 - 1;
                  break;
               }

               ++var4;
            }
         }

         var14 = null;
         return var14;
      }

      public final PublicSuffixDatabase get() {
         return PublicSuffixDatabase.instance;
      }
   }
}
