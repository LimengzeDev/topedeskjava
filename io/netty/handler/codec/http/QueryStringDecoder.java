package io.netty.handler.codec.http;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class QueryStringDecoder {
   private static final int DEFAULT_MAX_PARAMS = 1024;
   private final Charset charset;
   private final int maxParams;
   private Map<String, List<String>> params;
   private String path;
   private int pathEndIdx;
   private final String uri;

   public QueryStringDecoder(String var1) {
      this(var1, HttpConstants.DEFAULT_CHARSET);
   }

   public QueryStringDecoder(String var1, Charset var2) {
      this(var1, var2, true);
   }

   public QueryStringDecoder(String var1, Charset var2, boolean var3) {
      this(var1, var2, var3, 1024);
   }

   public QueryStringDecoder(String var1, Charset var2, boolean var3, int var4) {
      this.uri = (String)ObjectUtil.checkNotNull(var1, "uri");
      this.charset = (Charset)ObjectUtil.checkNotNull(var2, "charset");
      this.maxParams = ObjectUtil.checkPositive(var4, "maxParams");
      byte var5;
      if (var3) {
         var5 = -1;
      } else {
         var5 = 0;
      }

      this.pathEndIdx = var5;
   }

   public QueryStringDecoder(String var1, boolean var2) {
      this(var1, HttpConstants.DEFAULT_CHARSET, var2);
   }

   public QueryStringDecoder(URI var1) {
      this(var1, HttpConstants.DEFAULT_CHARSET);
   }

   public QueryStringDecoder(URI var1, Charset var2) {
      this(var1, var2, 1024);
   }

   public QueryStringDecoder(URI var1, Charset var2, int var3) {
      String var5 = var1.getRawPath();
      String var4 = var5;
      if (var5 == null) {
         var4 = "";
      }

      var5 = var1.getRawQuery();
      String var6;
      if (var5 == null) {
         var6 = var4;
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append(var4);
         var7.append('?');
         var7.append(var5);
         var6 = var7.toString();
      }

      this.uri = var6;
      this.charset = (Charset)ObjectUtil.checkNotNull(var2, "charset");
      this.maxParams = ObjectUtil.checkPositive(var3, "maxParams");
      this.pathEndIdx = var4.length();
   }

   private static boolean addParam(String var0, int var1, int var2, int var3, Map<String, List<String>> var4, Charset var5) {
      if (var1 >= var3) {
         return false;
      } else {
         int var6 = var2;
         if (var2 <= var1) {
            var6 = var3 + 1;
         }

         String var7 = decodeComponent(var0, var1, var6 - 1, var5, false);
         String var8 = decodeComponent(var0, var6, var3, var5, false);
         List var10 = (List)var4.get(var7);
         Object var9 = var10;
         if (var10 == null) {
            var9 = new ArrayList(1);
            var4.put(var7, var9);
         }

         ((List)var9).add(var8);
         return true;
      }
   }

   public static String decodeComponent(String var0) {
      return decodeComponent(var0, HttpConstants.DEFAULT_CHARSET);
   }

   private static String decodeComponent(String var0, int var1, int var2, Charset var3, boolean var4) {
      int var9 = var2 - var1;
      if (var9 <= 0) {
         return "";
      } else {
         int var8 = var1;

         int var7;
         while(true) {
            if (var8 >= var2) {
               var7 = -1;
               break;
            }

            char var10 = var0.charAt(var8);
            var7 = var8;
            if (var10 == '%') {
               break;
            }

            if (var10 == '+' && !var4) {
               var7 = var8;
               break;
            }

            ++var8;
         }

         if (var7 == -1) {
            return var0.substring(var1, var2);
         } else {
            CharsetDecoder var13 = CharsetUtil.decoder(var3);
            var8 = (var2 - var7) / 3;
            ByteBuffer var12 = ByteBuffer.allocate(var8);
            CharBuffer var16 = CharBuffer.allocate(var8);
            StringBuilder var11 = new StringBuilder(var9);
            var11.append(var0, var1, var7);

            for(var1 = var7; var1 < var2; ++var1) {
               char var6 = var0.charAt(var1);
               if (var6 != '%') {
                  char var5 = var6;
                  if (var6 == '+') {
                     if (var4) {
                        var5 = var6;
                     } else {
                        var5 = ' ';
                     }
                  }

                  var11.append(var5);
               } else {
                  var12.clear();

                  while(true) {
                     var7 = var1 + 3;
                     if (var7 > var2) {
                        StringBuilder var17 = new StringBuilder();
                        var17.append("unterminated escape sequence at index ");
                        var17.append(var1);
                        var17.append(" of: ");
                        var17.append(var0);
                        throw new IllegalArgumentException(var17.toString());
                     }

                     var12.put(StringUtil.decodeHexByte(var0, var1 + 1));
                     if (var7 >= var2 || var0.charAt(var7) != '%') {
                        var1 = var7 - 1;
                        var12.flip();
                        var16.clear();
                        CoderResult var14 = var13.reset().decode(var12, var16, true);

                        try {
                           if (!var14.isUnderflow()) {
                              var14.throwException();
                           }

                           var14 = var13.flush(var16);
                           if (!var14.isUnderflow()) {
                              var14.throwException();
                           }
                        } catch (CharacterCodingException var15) {
                           throw new IllegalStateException(var15);
                        }

                        var11.append(var16.flip());
                        break;
                     }

                     var1 = var7;
                  }
               }
            }

            return var11.toString();
         }
      }
   }

   public static String decodeComponent(String var0, Charset var1) {
      return var0 == null ? "" : decodeComponent(var0, 0, var0.length(), var1, false);
   }

   private static Map<String, List<String>> decodeParams(String var0, int var1, Charset var2, int var3) {
      int var9 = var0.length();
      if (var1 >= var9) {
         return Collections.emptyMap();
      } else {
         int var4 = var1;
         if (var0.charAt(var1) == '?') {
            var4 = var1 + 1;
         }

         LinkedHashMap var10 = new LinkedHashMap();
         var1 = var4;
         int var5 = var4;
         var4 = -1;

         int var6;
         int var8;
         for(var6 = var1; var5 < var9; var3 = var8) {
            char var11 = var0.charAt(var5);
            if (var11 == '#') {
               break;
            }

            int var7;
            label55: {
               if (var11 != '&' && var11 != ';') {
                  if (var11 != '=') {
                     var1 = var6;
                     var7 = var4;
                     var8 = var3;
                     break label55;
                  }

                  if (var6 != var5) {
                     var1 = var6;
                     var7 = var4;
                     var8 = var3;
                     if (var4 < var6) {
                        var7 = var5 + 1;
                        var1 = var6;
                        var8 = var3;
                     }
                     break label55;
                  }

                  var1 = var3;
               } else {
                  var1 = var3;
                  if (addParam(var0, var6, var4, var5, var10, var2)) {
                     --var3;
                     var1 = var3;
                     if (var3 == 0) {
                        return var10;
                     }
                  }
               }

               var3 = var5 + 1;
               var8 = var1;
               var7 = var4;
               var1 = var3;
            }

            ++var5;
            var6 = var1;
            var4 = var7;
         }

         addParam(var0, var6, var4, var5, var10, var2);
         return var10;
      }
   }

   private static int findPathEndIndex(String var0) {
      int var2 = var0.length();

      for(int var1 = 0; var1 < var2; ++var1) {
         char var3 = var0.charAt(var1);
         if (var3 == '?' || var3 == '#') {
            return var1;
         }
      }

      return var2;
   }

   private int pathEndIdx() {
      if (this.pathEndIdx == -1) {
         this.pathEndIdx = findPathEndIndex(this.uri);
      }

      return this.pathEndIdx;
   }

   public Map<String, List<String>> parameters() {
      if (this.params == null) {
         this.params = decodeParams(this.uri, this.pathEndIdx(), this.charset, this.maxParams);
      }

      return this.params;
   }

   public String path() {
      if (this.path == null) {
         this.path = decodeComponent(this.uri, 0, this.pathEndIdx(), this.charset, true);
      }

      return this.path;
   }

   public String rawPath() {
      return this.uri.substring(0, this.pathEndIdx());
   }

   public String rawQuery() {
      int var1 = this.pathEndIdx() + 1;
      String var2;
      if (var1 < this.uri.length()) {
         var2 = this.uri.substring(var1);
      } else {
         var2 = "";
      }

      return var2;
   }

   public String toString() {
      return this.uri();
   }

   public String uri() {
      return this.uri;
   }
}
