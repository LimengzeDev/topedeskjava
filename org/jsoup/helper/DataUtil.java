package org.jsoup.helper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.UncheckedIOException;
import org.jsoup.internal.ConstrainableInputStream;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.XmlDeclaration;
import org.jsoup.parser.Parser;

public final class DataUtil {
   static final int boundaryLength = 32;
   static final int bufferSize = 32768;
   private static final Pattern charsetPattern = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
   static final String defaultCharset = "UTF-8";
   private static final int firstReadBufferSize = 5120;
   private static final char[] mimeBoundaryChars = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

   private DataUtil() {
   }

   static void crossStreams(InputStream var0, OutputStream var1) throws IOException {
      byte[] var3 = new byte['耀'];

      while(true) {
         int var2 = var0.read(var3);
         if (var2 == -1) {
            return;
         }

         var1.write(var3, 0, var2);
      }
   }

   private static BomCharset detectCharsetFromBom(ByteBuffer var0) {
      var0.mark();
      byte[] var1 = new byte[4];
      if (var0.remaining() >= 4) {
         var0.get(var1);
         var0.rewind();
      }

      if (var1[0] == 0 && var1[1] == 0 && var1[2] == -2 && var1[3] == -1 || var1[0] == -1 && var1[1] == -2 && var1[2] == 0 && var1[3] == 0) {
         return new BomCharset("UTF-32", false);
      } else if ((var1[0] != -2 || var1[1] != -1) && (var1[0] != -1 || var1[1] != -2)) {
         return var1[0] == -17 && var1[1] == -69 && var1[2] == -65 ? new BomCharset("UTF-8", true) : null;
      } else {
         return new BomCharset("UTF-16", false);
      }
   }

   static ByteBuffer emptyByteBuffer() {
      return ByteBuffer.allocate(0);
   }

   static String getCharsetFromContentType(String var0) {
      if (var0 == null) {
         return null;
      } else {
         Matcher var1 = charsetPattern.matcher(var0);
         return var1.find() ? validateCharset(var1.group(1).trim().replace("charset=", "")) : null;
      }
   }

   public static Document load(File var0, String var1, String var2) throws IOException {
      return parseInputStream(new FileInputStream(var0), var1, var2, Parser.htmlParser());
   }

   public static Document load(InputStream var0, String var1, String var2) throws IOException {
      return parseInputStream(var0, var1, var2, Parser.htmlParser());
   }

   public static Document load(InputStream var0, String var1, String var2, Parser var3) throws IOException {
      return parseInputStream(var0, var1, var2, var3);
   }

   static String mimeBoundary() {
      StringBuilder var2 = new StringBuilder(32);
      Random var1 = new Random();

      for(int var0 = 0; var0 < 32; ++var0) {
         char[] var3 = mimeBoundaryChars;
         var2.append(var3[var1.nextInt(var3.length)]);
      }

      return var2.toString();
   }

   static Document parseInputStream(InputStream var0, String var1, String var2, Parser var3) throws IOException {
      if (var0 == null) {
         return new Document(var2);
      } else {
         ConstrainableInputStream var9 = ConstrainableInputStream.wrap(var0, 32768, 0);
         var9.mark(32768);
         ByteBuffer var14 = readToByteBuffer(var9, 5119);
         boolean var4;
         if (var9.read() == -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         var9.reset();
         BomCharset var10 = detectCharsetFromBom(var14);
         String var5 = var1;
         if (var10 != null) {
            var5 = var10.charset;
         }

         String var6 = "UTF-8";
         Object var7 = null;
         String var15;
         Document var16;
         if (var5 == null) {
            Document var8 = var3.parseInput(Charset.forName("UTF-8").decode(var14).toString(), var2);
            Iterator var11 = var8.select("meta[http-equiv=content-type], meta[charset]").iterator();
            var1 = null;

            do {
               var15 = var1;
               if (!var11.hasNext()) {
                  break;
               }

               Element var12 = (Element)var11.next();
               if (var12.hasAttr("http-equiv")) {
                  var1 = getCharsetFromContentType(var12.attr("content"));
               }

               var15 = var1;
               if (var1 == null) {
                  var15 = var1;
                  if (var12.hasAttr("charset")) {
                     var15 = var12.attr("charset");
                  }
               }

               var1 = var15;
            } while(var15 == null);

            var1 = var15;
            if (var15 == null) {
               var1 = var15;
               if (var8.childNodeSize() > 0) {
                  var1 = var15;
                  if (var8.childNode(0) instanceof XmlDeclaration) {
                     XmlDeclaration var19 = (XmlDeclaration)var8.childNode(0);
                     var1 = var15;
                     if (var19.name().equals("xml")) {
                        var1 = var19.attr("encoding");
                     }
                  }
               }
            }

            var15 = validateCharset(var1);
            if (var15 != null && !var15.equalsIgnoreCase("UTF-8")) {
               var5 = var15.trim().replaceAll("[\"']", "");
               var16 = (Document)var7;
            } else if (!var4) {
               var16 = (Document)var7;
            } else {
               var16 = var8;
            }
         } else {
            Validate.notEmpty(var5, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
            var16 = (Document)var7;
         }

         Document var17 = var16;
         if (var16 == null) {
            if (var5 == null) {
               var15 = var6;
            } else {
               var15 = var5;
            }

            BufferedReader var18 = new BufferedReader(new InputStreamReader(var9, var15), 32768);
            if (var10 != null && var10.offset) {
               var18.skip(1L);
            }

            try {
               var17 = var3.parseInput((Reader)var18, var2);
            } catch (UncheckedIOException var13) {
               throw var13.ioException();
            }

            var17.outputSettings().charset(var15);
         }

         var9.close();
         return var17;
      }
   }

   static ByteBuffer readFileToByteBuffer(File var0) throws IOException {
      Object var2 = null;

      RandomAccessFile var1;
      try {
         var1 = new RandomAccessFile((File)var0, "r");
      } finally {
         ;
      }

      try {
         byte[] var9 = new byte[(int)var1.length()];
         var1.readFully(var9);
         var0 = ByteBuffer.wrap(var9);
      } finally {
         if (var1 != null) {
            var1.close();
         }

         throw var0;
      }

   }

   static ByteBuffer readToByteBuffer(InputStream var0) throws IOException {
      return readToByteBuffer(var0, 0);
   }

   public static ByteBuffer readToByteBuffer(InputStream var0, int var1) throws IOException {
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Validate.isTrue(var2, "maxSize must be 0 (unlimited) or larger");
      return ConstrainableInputStream.wrap(var0, 32768, var1).readToByteBuffer(var1);
   }

   private static String validateCharset(String var0) {
      if (var0 != null && var0.length() != 0) {
         var0 = var0.trim().replaceAll("[\"']", "");

         boolean var1;
         try {
            if (Charset.isSupported(var0)) {
               return var0;
            }

            var0 = var0.toUpperCase(Locale.ENGLISH);
            var1 = Charset.isSupported(var0);
         } catch (IllegalCharsetNameException var2) {
            return null;
         }

         if (var1) {
            return var0;
         }
      }

      return null;
   }

   private static class BomCharset {
      private final String charset;
      private final boolean offset;

      public BomCharset(String var1, boolean var2) {
         this.charset = var1;
         this.offset = var2;
      }
   }
}
