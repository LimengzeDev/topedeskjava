package okhttp3.internal.ws;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.internal.Util;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cBE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003JN\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\u000e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lokhttp3/internal/ws/WebSocketExtensions;", "", "perMessageDeflate", "", "clientMaxWindowBits", "", "clientNoContextTakeover", "serverMaxWindowBits", "serverNoContextTakeover", "unknownValues", "(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)V", "Ljava/lang/Integer;", "component1", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "copy", "(ZLjava/lang/Integer;ZLjava/lang/Integer;ZZ)Lokhttp3/internal/ws/WebSocketExtensions;", "equals", "other", "hashCode", "noContextTakeover", "clientOriginated", "toString", "", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class WebSocketExtensions {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String HEADER_WEB_SOCKET_EXTENSION = "Sec-WebSocket-Extensions";
   public final Integer clientMaxWindowBits;
   public final boolean clientNoContextTakeover;
   public final boolean perMessageDeflate;
   public final Integer serverMaxWindowBits;
   public final boolean serverNoContextTakeover;
   public final boolean unknownValues;

   public WebSocketExtensions() {
      this(false, (Integer)null, false, (Integer)null, false, false, 63, (DefaultConstructorMarker)null);
   }

   public WebSocketExtensions(boolean var1, Integer var2, boolean var3, Integer var4, boolean var5, boolean var6) {
      this.perMessageDeflate = var1;
      this.clientMaxWindowBits = var2;
      this.clientNoContextTakeover = var3;
      this.serverMaxWindowBits = var4;
      this.serverNoContextTakeover = var5;
      this.unknownValues = var6;
   }

   // $FF: synthetic method
   public WebSocketExtensions(boolean var1, Integer var2, boolean var3, Integer var4, boolean var5, boolean var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 1) != 0) {
         var1 = false;
      }

      var8 = null;
      if ((var7 & 2) != 0) {
         var2 = null;
      }

      if ((var7 & 4) != 0) {
         var3 = false;
      }

      if ((var7 & 8) != 0) {
         var4 = var8;
      }

      if ((var7 & 16) != 0) {
         var5 = false;
      }

      if ((var7 & 32) != 0) {
         var6 = false;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static WebSocketExtensions copy$default(WebSocketExtensions var0, boolean var1, Integer var2, boolean var3, Integer var4, boolean var5, boolean var6, int var7, Object var8) {
      if ((var7 & 1) != 0) {
         var1 = var0.perMessageDeflate;
      }

      if ((var7 & 2) != 0) {
         var2 = var0.clientMaxWindowBits;
      }

      if ((var7 & 4) != 0) {
         var3 = var0.clientNoContextTakeover;
      }

      if ((var7 & 8) != 0) {
         var4 = var0.serverMaxWindowBits;
      }

      if ((var7 & 16) != 0) {
         var5 = var0.serverNoContextTakeover;
      }

      if ((var7 & 32) != 0) {
         var6 = var0.unknownValues;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6);
   }

   public final boolean component1() {
      return this.perMessageDeflate;
   }

   public final Integer component2() {
      return this.clientMaxWindowBits;
   }

   public final boolean component3() {
      return this.clientNoContextTakeover;
   }

   public final Integer component4() {
      return this.serverMaxWindowBits;
   }

   public final boolean component5() {
      return this.serverNoContextTakeover;
   }

   public final boolean component6() {
      return this.unknownValues;
   }

   public final WebSocketExtensions copy(boolean var1, Integer var2, boolean var3, Integer var4, boolean var5, boolean var6) {
      return new WebSocketExtensions(var1, var2, var3, var4, var5, var6);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof WebSocketExtensions)) {
         return false;
      } else {
         WebSocketExtensions var2 = (WebSocketExtensions)var1;
         if (this.perMessageDeflate != var2.perMessageDeflate) {
            return false;
         } else if (!Intrinsics.areEqual(this.clientMaxWindowBits, var2.clientMaxWindowBits)) {
            return false;
         } else if (this.clientNoContextTakeover != var2.clientNoContextTakeover) {
            return false;
         } else if (!Intrinsics.areEqual(this.serverMaxWindowBits, var2.serverMaxWindowBits)) {
            return false;
         } else if (this.serverNoContextTakeover != var2.serverNoContextTakeover) {
            return false;
         } else {
            return this.unknownValues == var2.unknownValues;
         }
      }
   }

   public int hashCode() {
      int var2 = this.perMessageDeflate;
      byte var6 = 1;
      byte var1 = (byte)var2;
      if (var2 != 0) {
         var1 = 1;
      }

      Integer var8 = this.clientMaxWindowBits;
      int var4 = 0;
      if (var8 == null) {
         var2 = 0;
      } else {
         var2 = var8.hashCode();
      }

      byte var5 = this.clientNoContextTakeover;
      byte var3 = var5;
      if (var5 != 0) {
         var3 = 1;
      }

      var8 = this.serverMaxWindowBits;
      if (var8 != null) {
         var4 = var8.hashCode();
      }

      byte var7 = this.serverNoContextTakeover;
      var5 = var7;
      if (var7 != 0) {
         var5 = 1;
      }

      var7 = this.unknownValues;
      if (var7 == 0) {
         var6 = var7;
      }

      return ((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6;
   }

   public final boolean noContextTakeover(boolean var1) {
      if (var1) {
         var1 = this.clientNoContextTakeover;
      } else {
         var1 = this.serverNoContextTakeover;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("WebSocketExtensions(perMessageDeflate=");
      var1.append(this.perMessageDeflate);
      var1.append(", clientMaxWindowBits=");
      var1.append(this.clientMaxWindowBits);
      var1.append(", clientNoContextTakeover=");
      var1.append(this.clientNoContextTakeover);
      var1.append(", serverMaxWindowBits=");
      var1.append(this.serverMaxWindowBits);
      var1.append(", serverNoContextTakeover=");
      var1.append(this.serverNoContextTakeover);
      var1.append(", unknownValues=");
      var1.append(this.unknownValues);
      var1.append(')');
      return var1.toString();
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"},
      d2 = {"Lokhttp3/internal/ws/WebSocketExtensions$Companion;", "", "()V", "HEADER_WEB_SOCKET_EXTENSION", "", "parse", "Lokhttp3/internal/ws/WebSocketExtensions;", "responseHeaders", "Lokhttp3/Headers;", "okhttp"},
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

      public final WebSocketExtensions parse(Headers var1) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "responseHeaders");
         int var5 = var1.size();
         int var3 = 0;
         boolean var11 = false;
         Integer var18 = null;
         boolean var10 = false;
         Integer var17 = null;
         boolean var9 = false;

         boolean var8;
         boolean var12;
         for(var8 = false; var3 < var5; var8 = var12) {
            boolean var13;
            boolean var14;
            boolean var15;
            Integer var16;
            Integer var19;
            if (!StringsKt.equals(var1.name(var3), "Sec-WebSocket-Extensions", true)) {
               var12 = var8;
               var13 = var9;
               var16 = var17;
               var14 = var10;
               var19 = var18;
               var15 = var11;
            } else {
               String var21 = var1.value(var3);
               int var2 = 0;

               label100:
               while(true) {
                  while(true) {
                     var15 = var11;
                     var19 = var18;
                     var14 = var10;
                     var16 = var17;
                     var13 = var9;
                     var12 = var8;
                     if (var2 >= var21.length()) {
                        break label100;
                     }

                     int var6 = Util.delimiterOffset$default(var21, ',', var2, 0, 4, (Object)null);
                     int var4 = Util.delimiterOffset(var21, ';', var2, var6);
                     String var23 = Util.trimSubstring(var21, var2, var4);
                     var2 = var4 + 1;
                     if (StringsKt.equals(var23, "permessage-deflate", true)) {
                        if (var11) {
                           var8 = true;
                        }

                        while(true) {
                           while(var2 < var6) {
                              var4 = Util.delimiterOffset(var21, ';', var2, var6);
                              int var7 = Util.delimiterOffset(var21, '=', var2, var4);
                              String var22 = Util.trimSubstring(var21, var2, var7);
                              String var20;
                              if (var7 < var4) {
                                 var20 = StringsKt.removeSurrounding(Util.trimSubstring(var21, var7 + 1, var4), (CharSequence)"\"");
                              } else {
                                 var23 = (String)null;
                                 var20 = null;
                              }

                              ++var4;
                              if (StringsKt.equals(var22, "client_max_window_bits", true)) {
                                 if (var18 != null) {
                                    var8 = true;
                                 }

                                 if (var20 == null) {
                                    var16 = null;
                                 } else {
                                    var16 = StringsKt.toIntOrNull(var20);
                                 }

                                 var18 = var16;
                                 var2 = var4;
                                 if (var16 != null) {
                                    continue;
                                 }

                                 var19 = var16;
                                 var16 = var17;
                              } else {
                                 if (StringsKt.equals(var22, "client_no_context_takeover", true)) {
                                    if (var10) {
                                       var8 = true;
                                    }

                                    if (var20 != null) {
                                       var8 = true;
                                    }

                                    var10 = true;
                                    var2 = var4;
                                    continue;
                                 }

                                 if (StringsKt.equals(var22, "server_max_window_bits", true)) {
                                    if (var17 != null) {
                                       var8 = true;
                                    }

                                    if (var20 == null) {
                                       var16 = null;
                                    } else {
                                       var16 = StringsKt.toIntOrNull(var20);
                                    }

                                    var17 = var16;
                                    var2 = var4;
                                    if (var16 != null) {
                                       continue;
                                    }

                                    var19 = var18;
                                 } else {
                                    var19 = var18;
                                    var16 = var17;
                                    if (StringsKt.equals(var22, "server_no_context_takeover", true)) {
                                       if (var9) {
                                          var8 = true;
                                       }

                                       if (var20 != null) {
                                          var8 = true;
                                       }

                                       var9 = true;
                                       var2 = var4;
                                       continue;
                                    }
                                 }
                              }

                              var8 = true;
                              var18 = var19;
                              var17 = var16;
                              var2 = var4;
                           }

                           var11 = true;
                           break;
                        }
                     } else {
                        var8 = true;
                     }
                  }
               }
            }

            ++var3;
            var11 = var15;
            var18 = var19;
            var10 = var14;
            var17 = var16;
            var9 = var13;
         }

         return new WebSocketExtensions(var11, var18, var10, var17, var9, var8);
      }
   }
}
