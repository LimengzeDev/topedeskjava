package okio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0015B\u001f\b\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000eH\u0096\u0002R\u001e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"},
   d2 = {"Lokio/Options;", "Lkotlin/collections/AbstractList;", "Lokio/ByteString;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "byteStrings", "", "trie", "", "([Lokio/ByteString;[I)V", "getByteStrings$okio", "()[Lokio/ByteString;", "[Lokio/ByteString;", "size", "", "getSize", "()I", "getTrie$okio", "()[I", "get", "index", "Companion", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class Options extends AbstractList<ByteString> implements RandomAccess {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final ByteString[] byteStrings;
   private final int[] trie;

   private Options(ByteString[] var1, int[] var2) {
      this.byteStrings = var1;
      this.trie = var2;
   }

   // $FF: synthetic method
   public Options(ByteString[] var1, int[] var2, DefaultConstructorMarker var3) {
      this(var1, var2);
   }

   @JvmStatic
   public static final Options of(ByteString... var0) {
      return Companion.of(var0);
   }

   public ByteString get(int var1) {
      return this.byteStrings[var1];
   }

   public final ByteString[] getByteStrings$okio() {
      return this.byteStrings;
   }

   public int getSize() {
      return this.byteStrings.length;
   }

   public final int[] getTrie$okio() {
      return this.trie;
   }

   @Metadata(
      d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002J!\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0016\"\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0017R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"},
      d2 = {"Lokio/Options$Companion;", "", "()V", "intCount", "", "Lokio/Buffer;", "getIntCount", "(Lokio/Buffer;)J", "buildTrieRecursive", "", "nodeOffset", "node", "byteStringOffset", "", "byteStrings", "", "Lokio/ByteString;", "fromIndex", "toIndex", "indexes", "of", "Lokio/Options;", "", "([Lokio/ByteString;)Lokio/Options;", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final void buildTrieRecursive(long var1, Buffer var3, int var4, List<? extends ByteString> var5, int var6, int var7, List<Integer> var8) {
         int var9 = var4;
         boolean var17;
         if (var6 < var7) {
            var17 = true;
         } else {
            var17 = false;
         }

         if (!var17) {
            throw (Throwable)(new IllegalArgumentException("Failed requirement.".toString()));
         } else {
            int var10;
            if (var6 < var7) {
               var4 = var6;

               while(true) {
                  var10 = var4 + 1;
                  if (((ByteString)var5.get(var4)).size() >= var9) {
                     var17 = true;
                  } else {
                     var17 = false;
                  }

                  if (!var17) {
                     throw (Throwable)(new IllegalArgumentException("Failed requirement.".toString()));
                  }

                  if (var10 >= var7) {
                     break;
                  }

                  var4 = var10;
               }
            }

            ByteString var15 = (ByteString)var5.get(var6);
            ByteString var16 = (ByteString)var5.get(var7 - 1);
            int var11;
            if (var9 == var15.size()) {
               var11 = ((Number)var8.get(var6)).intValue();
               var4 = var6 + 1;
               var15 = (ByteString)var5.get(var4);
            } else {
               var4 = var6;
               var11 = -1;
            }

            int var12;
            int var13;
            Buffer var21;
            if (var15.getByte(var9) != var16.getByte(var9)) {
               var12 = var4 + 1;
               var6 = 1;
               var10 = 1;
               if (var12 < var7) {
                  while(true) {
                     var13 = var12 + 1;
                     var6 = var10;
                     if (((ByteString)var5.get(var12 - 1)).getByte(var9) != ((ByteString)var5.get(var12)).getByte(var9)) {
                        var6 = var10 + 1;
                     }

                     if (var13 >= var7) {
                        break;
                     }

                     var12 = var13;
                     var10 = var6;
                  }
               }

               var1 = var1 + this.getIntCount(var3) + (long)2 + (long)(var6 * 2);
               var3.writeInt(var6);
               var3.writeInt(var11);
               if (var4 < var7) {
                  var6 = var4;

                  while(true) {
                     var10 = var6 + 1;
                     byte var19 = ((ByteString)var5.get(var6)).getByte(var9);
                     if (var6 == var4 || var19 != ((ByteString)var5.get(var6 - 1)).getByte(var9)) {
                        var3.writeInt(var19 & 255);
                     }

                     if (var10 >= var7) {
                        break;
                     }

                     var6 = var10;
                  }
               }

               var21 = new Buffer();

               for(var6 = var4; var6 < var7; var6 = var4) {
                  label117: {
                     byte var20 = ((ByteString)var5.get(var6)).getByte(var9);
                     var10 = var6 + 1;
                     if (var10 < var7) {
                        var4 = var10;

                        while(true) {
                           var11 = var4 + 1;
                           if (var20 != ((ByteString)var5.get(var4)).getByte(var9)) {
                              break label117;
                           }

                           if (var11 >= var7) {
                              break;
                           }

                           var4 = var11;
                        }
                     }

                     var4 = var7;
                  }

                  if (var10 == var4 && var9 + 1 == ((ByteString)var5.get(var6)).size()) {
                     var3.writeInt(((Number)var8.get(var6)).intValue());
                  } else {
                     var3.writeInt((int)(var1 + this.getIntCount(var21)) * -1);
                     this.buildTrieRecursive(var1, var21, var9 + 1, var5, var6, var4, var8);
                  }
               }

               var3.writeAll((Source)var21);
            } else {
               int var14 = Math.min(var15.size(), var16.size());
               if (var9 >= var14) {
                  var6 = 0;
               } else {
                  var12 = var9;
                  var6 = 0;

                  while(true) {
                     var13 = var12 + 1;
                     var10 = var6;
                     if (var15.getByte(var12) != var16.getByte(var12)) {
                        break;
                     }

                     ++var6;
                     if (var13 >= var14) {
                        var10 = var6;
                        break;
                     }

                     var12 = var13;
                  }

                  var6 = var10;
               }

               var1 = var1 + this.getIntCount(var3) + (long)2 + (long)var6 + 1L;
               var3.writeInt(-var6);
               var3.writeInt(var11);
               var10 = var9 + var6;
               if (var9 < var10) {
                  while(true) {
                     var6 = var9 + 1;
                     var3.writeInt(var15.getByte(var9) & 255);
                     if (var6 >= var10) {
                        break;
                     }

                     var9 = var6;
                  }
               }

               if (var4 + 1 == var7) {
                  boolean var18;
                  if (var10 == ((ByteString)var5.get(var4)).size()) {
                     var18 = true;
                  } else {
                     var18 = false;
                  }

                  if (!var18) {
                     throw (Throwable)(new IllegalStateException("Check failed.".toString()));
                  }

                  var3.writeInt(((Number)var8.get(var4)).intValue());
               } else {
                  var21 = new Buffer();
                  var3.writeInt((int)(this.getIntCount(var21) + var1) * -1);
                  this.buildTrieRecursive(var1, var21, var10, var5, var4, var7, var8);
                  var3.writeAll((Source)var21);
               }
            }

         }
      }

      // $FF: synthetic method
      static void buildTrieRecursive$default(Companion var0, long var1, Buffer var3, int var4, List var5, int var6, int var7, List var8, int var9, Object var10) {
         if ((var9 & 1) != 0) {
            var1 = 0L;
         }

         if ((var9 & 4) != 0) {
            var4 = 0;
         }

         if ((var9 & 16) != 0) {
            var6 = 0;
         }

         if ((var9 & 32) != 0) {
            var7 = var5.size();
         }

         var0.buildTrieRecursive(var1, var3, var4, var5, var6, var7, var8);
      }

      private final long getIntCount(Buffer var1) {
         return var1.size() / (long)4;
      }

      @JvmStatic
      public final Options of(ByteString... var1) {
         Intrinsics.checkNotNullParameter(var1, "byteStrings");
         int var2 = var1.length;
         byte var6 = 0;
         boolean var12;
         if (var2 == 0) {
            var12 = true;
         } else {
            var12 = false;
         }

         if (var12) {
            return new Options(new ByteString[0], new int[]{0, -1}, (DefaultConstructorMarker)null);
         } else {
            List var7 = ArraysKt.toMutableList(var1);
            CollectionsKt.sort(var7);
            Collection var9 = (Collection)(new ArrayList(var1.length));
            int var3 = var1.length;

            for(var2 = 0; var2 < var3; ++var2) {
               ByteString var10000 = var1[var2];
               var9.add(-1);
            }

            Object[] var8 = ((Collection)((List)var9)).toArray(new Integer[0]);
            Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Array<T>");
            Integer[] var14 = (Integer[])var8;
            List var15 = CollectionsKt.mutableListOf(Arrays.copyOf(var14, var14.length));
            int var4 = var1.length;
            var3 = 0;

            for(var2 = 0; var3 < var4; ++var2) {
               var15.set(CollectionsKt.binarySearch$default(var7, (Comparable)var1[var3], 0, 0, 6, (Object)null), var2);
               ++var3;
            }

            if (((ByteString)var7.get(0)).size() > 0) {
               var12 = true;
            } else {
               var12 = false;
            }

            if (!var12) {
               throw (Throwable)(new IllegalArgumentException("the empty byte string is not a supported option".toString()));
            } else {
               for(var2 = 0; var2 < var7.size(); var2 = var3) {
                  ByteString var16 = (ByteString)var7.get(var2);
                  var3 = var2 + 1;
                  var4 = var3;

                  while(var4 < var7.size()) {
                     ByteString var10 = (ByteString)var7.get(var4);
                     if (!var10.startsWith(var16)) {
                        break;
                     }

                     boolean var5;
                     if (var10.size() != var16.size()) {
                        var5 = true;
                     } else {
                        var5 = false;
                     }

                     if (!var5) {
                        throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("duplicate option: ", var10).toString()));
                     }

                     if (((Number)var15.get(var4)).intValue() > ((Number)var15.get(var2)).intValue()) {
                        var7.remove(var4);
                        var15.remove(var4);
                     } else {
                        ++var4;
                     }
                  }
               }

               Buffer var17 = new Buffer();
               buildTrieRecursive$default(this, 0L, var17, 0, var7, 0, 0, var15, 53, (Object)null);
               int[] var13 = new int[(int)this.getIntCount(var17)];

               for(var2 = var6; !var17.exhausted(); ++var2) {
                  var13[var2] = var17.readInt();
               }

               Object[] var11 = Arrays.copyOf(var1, var1.length);
               Intrinsics.checkNotNullExpressionValue(var11, "java.util.Arrays.copyOf(this, size)");
               return new Options((ByteString[])var11, var13, (DefaultConstructorMarker)null);
            }
         }
      }
   }
}
