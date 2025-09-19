package com.lzy.okgo.utils;

import android.os.StatFs;
import android.os.Build.VERSION;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayWriter;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class IOUtils {
   public static boolean canRead(String var0) {
      return (new File(var0)).canRead();
   }

   public static boolean canWrite(String var0) {
      return (new File(var0)).canWrite();
   }

   public static void closeQuietly(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Exception var1) {
            OkLogger.printStackTrace(var1);
         }

      }
   }

   public static boolean contentEquals(InputStream var0, InputStream var1) throws IOException {
      BufferedInputStream var4 = toBufferedInputStream(var0);
      BufferedInputStream var5 = toBufferedInputStream(var1);
      int var2 = var4.read();

      while(true) {
         boolean var3 = false;
         if (-1 == var2) {
            if (var5.read() == -1) {
               var3 = true;
            }

            return var3;
         }

         if (var2 != var5.read()) {
            return false;
         }

         var2 = var4.read();
      }
   }

   public static boolean contentEquals(Reader var0, Reader var1) throws IOException {
      BufferedReader var4 = toBufferedReader(var0);
      BufferedReader var5 = toBufferedReader(var1);
      int var2 = var4.read();

      while(true) {
         boolean var3 = false;
         if (-1 == var2) {
            if (var5.read() == -1) {
               var3 = true;
            }

            return var3;
         }

         if (var2 != var5.read()) {
            return false;
         }

         var2 = var4.read();
      }
   }

   public static boolean contentEqualsIgnoreEOL(Reader var0, Reader var1) throws IOException {
      BufferedReader var3 = toBufferedReader(var0);
      BufferedReader var4 = toBufferedReader(var1);
      String var6 = var3.readLine();

      String var5;
      for(var5 = var4.readLine(); var6 != null && var5 != null && var6.equals(var5); var5 = var4.readLine()) {
         var6 = var3.readLine();
      }

      boolean var2;
      if (var6 == null || var5 != null && !var6.equals(var5)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static boolean createFile(File var0) {
      if (var0.exists()) {
         if (var0.isFile()) {
            return true;
         }

         delFileOrFolder(var0);
      }

      try {
         boolean var1 = var0.createNewFile();
         return var1;
      } catch (IOException var2) {
         return false;
      }
   }

   public static boolean createFile(String var0) {
      return !TextUtils.isEmpty(var0) ? createFile(new File(var0)) : false;
   }

   public static boolean createFolder(File var0) {
      if (var0.exists()) {
         if (var0.isDirectory()) {
            return true;
         }

         var0.delete();
      }

      return var0.mkdirs();
   }

   public static boolean createFolder(String var0) {
      return !TextUtils.isEmpty(var0) ? createFolder(new File(var0)) : false;
   }

   public static boolean createNewFile(File var0) {
      if (var0.exists()) {
         delFileOrFolder(var0);
      }

      try {
         boolean var1 = var0.createNewFile();
         return var1;
      } catch (IOException var2) {
         return false;
      }
   }

   public static boolean createNewFile(String var0) {
      return !TextUtils.isEmpty(var0) ? createNewFile(new File(var0)) : false;
   }

   public static boolean createNewFolder(File var0) {
      boolean var1;
      if (delFileOrFolder(var0) && createFolder(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean createNewFolder(String var0) {
      boolean var1;
      if (delFileOrFolder(var0) && createFolder(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean delFileOrFolder(File var0) {
      if (var0 != null && var0.exists()) {
         if (var0.isFile()) {
            var0.delete();
         } else if (var0.isDirectory()) {
            File[] var3 = var0.listFiles();
            if (var3 != null) {
               int var2 = var3.length;

               for(int var1 = 0; var1 < var2; ++var1) {
                  delFileOrFolder(var3[var1]);
               }
            }

            var0.delete();
         }
      }

      return true;
   }

   public static boolean delFileOrFolder(String var0) {
      return TextUtils.isEmpty(var0) ? false : delFileOrFolder(new File(var0));
   }

   public static void flushQuietly(Flushable var0) {
      if (var0 != null) {
         try {
            var0.flush();
         } catch (Exception var1) {
            OkLogger.printStackTrace(var1);
         }

      }
   }

   public static long getDirSize(String var0) {
      StatFs var2;
      try {
         var2 = new StatFs(var0);
      } catch (Exception var1) {
         OkLogger.printStackTrace(var1);
         return 0L;
      }

      return VERSION.SDK_INT >= 18 ? getStatFsSize(var2, "getBlockSizeLong", "getAvailableBlocksLong") : getStatFsSize(var2, "getBlockSize", "getAvailableBlocks");
   }

   private static long getStatFsSize(StatFs var0, String var1, String var2) {
      long var3;
      long var5;
      try {
         Method var9 = var0.getClass().getMethod(var1);
         var9.setAccessible(true);
         Method var10 = var0.getClass().getMethod(var2);
         var10.setAccessible(true);
         var5 = (Long)var9.invoke(var0);
         var3 = (Long)var10.invoke(var0);
      } catch (Throwable var8) {
         OkLogger.printStackTrace(var8);
         return 0L;
      }

      return var5 * var3;
   }

   public static List<String> readLines(InputStream var0) throws IOException {
      return readLines((Reader)(new InputStreamReader(var0)));
   }

   public static List<String> readLines(InputStream var0, String var1) throws IOException {
      return readLines((Reader)(new InputStreamReader(var0, var1)));
   }

   public static List<String> readLines(Reader var0) throws IOException {
      BufferedReader var2 = toBufferedReader(var0);
      ArrayList var1 = new ArrayList();

      for(String var3 = var2.readLine(); var3 != null; var3 = var2.readLine()) {
         var1.add(var3);
      }

      return var1;
   }

   public static BufferedInputStream toBufferedInputStream(InputStream var0) {
      BufferedInputStream var1;
      if (var0 instanceof BufferedInputStream) {
         var1 = (BufferedInputStream)var0;
      } else {
         var1 = new BufferedInputStream(var0);
      }

      return var1;
   }

   public static BufferedOutputStream toBufferedOutputStream(OutputStream var0) {
      BufferedOutputStream var1;
      if (var0 instanceof BufferedOutputStream) {
         var1 = (BufferedOutputStream)var0;
      } else {
         var1 = new BufferedOutputStream(var0);
      }

      return var1;
   }

   public static BufferedReader toBufferedReader(Reader var0) {
      BufferedReader var1;
      if (var0 instanceof BufferedReader) {
         var1 = (BufferedReader)var0;
      } else {
         var1 = new BufferedReader(var0);
      }

      return var1;
   }

   public static BufferedWriter toBufferedWriter(Writer var0) {
      BufferedWriter var1;
      if (var0 instanceof BufferedWriter) {
         var1 = (BufferedWriter)var0;
      } else {
         var1 = new BufferedWriter(var0);
      }

      return var1;
   }

   public static byte[] toByteArray(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      write((InputStream)var0, (OutputStream)var1);
      var1.close();
      return var1.toByteArray();
   }

   public static byte[] toByteArray(Reader var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      write((Reader)var0, (OutputStream)var1);
      var1.close();
      return var1.toByteArray();
   }

   public static byte[] toByteArray(Reader var0, String var1) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      write((Reader)var0, (OutputStream)var2, var1);
      var2.close();
      return var2.toByteArray();
   }

   public static byte[] toByteArray(CharSequence var0) {
      return var0 == null ? new byte[0] : var0.toString().getBytes();
   }

   public static byte[] toByteArray(CharSequence var0, String var1) throws UnsupportedEncodingException {
      return var0 == null ? new byte[0] : var0.toString().getBytes(var1);
   }

   public static byte[] toByteArray(Object param0) {
      // $FF: Couldn't be decompiled
   }

   public static char[] toCharArray(InputStream var0) throws IOException {
      CharArrayWriter var1 = new CharArrayWriter();
      write((InputStream)var0, (Writer)var1);
      return var1.toCharArray();
   }

   public static char[] toCharArray(InputStream var0, String var1) throws IOException {
      CharArrayWriter var2 = new CharArrayWriter();
      write((InputStream)var0, (Writer)var2, var1);
      return var2.toCharArray();
   }

   public static char[] toCharArray(Reader var0) throws IOException {
      CharArrayWriter var1 = new CharArrayWriter();
      write((Reader)var0, (Writer)var1);
      return var1.toCharArray();
   }

   public static char[] toCharArray(CharSequence var0) throws IOException {
      CharArrayWriter var1 = new CharArrayWriter();
      write((CharSequence)var0, (Writer)var1);
      return var1.toCharArray();
   }

   public static InputStream toInputStream(CharSequence var0) {
      return new ByteArrayInputStream(var0.toString().getBytes());
   }

   public static InputStream toInputStream(CharSequence var0, String var1) throws UnsupportedEncodingException {
      return new ByteArrayInputStream(var0.toString().getBytes(var1));
   }

   public static Object toObject(byte[] param0) {
      // $FF: Couldn't be decompiled
   }

   public static String toString(InputStream var0) throws IOException {
      return new String(toByteArray(var0));
   }

   public static String toString(InputStream var0, String var1) throws IOException {
      return new String(toByteArray(var0), var1);
   }

   public static String toString(Reader var0) throws IOException {
      return new String(toByteArray(var0));
   }

   public static String toString(Reader var0, String var1) throws IOException {
      return new String(toByteArray(var0), var1);
   }

   public static String toString(byte[] var0) {
      return new String(var0);
   }

   public static String toString(byte[] var0, String var1) {
      try {
         var1 = new String(var0, var1);
         return var1;
      } catch (UnsupportedEncodingException var2) {
         return new String(var0);
      }
   }

   public static void write(InputStream var0, OutputStream var1) throws IOException {
      byte[] var3 = new byte[4096];

      while(true) {
         int var2 = var0.read(var3);
         if (var2 == -1) {
            return;
         }

         var1.write(var3, 0, var2);
      }
   }

   public static void write(InputStream var0, OutputStream var1, String var2) throws IOException {
      write((Reader)(new InputStreamReader(var0, var2)), (OutputStream)var1);
   }

   public static void write(InputStream var0, Writer var1) throws IOException {
      write((Reader)(new InputStreamReader(var0)), (Writer)var1);
   }

   public static void write(InputStream var0, Writer var1, String var2) throws IOException {
      write((Reader)(new InputStreamReader(var0, var2)), (Writer)var1);
   }

   public static void write(Reader var0, OutputStream var1) throws IOException {
      OutputStreamWriter var2 = new OutputStreamWriter(var1);
      write((Reader)var0, (Writer)var2);
      var2.flush();
   }

   public static void write(Reader var0, OutputStream var1, String var2) throws IOException {
      OutputStreamWriter var3 = new OutputStreamWriter(var1, var2);
      write((Reader)var0, (Writer)var3);
      var3.flush();
   }

   public static void write(Reader var0, Writer var1) throws IOException {
      char[] var3 = new char[4096];

      while(true) {
         int var2 = var0.read(var3);
         if (-1 == var2) {
            return;
         }

         var1.write(var3, 0, var2);
      }
   }

   public static void write(CharSequence var0, OutputStream var1) throws IOException {
      if (var0 != null) {
         var1.write(var0.toString().getBytes());
      }

   }

   public static void write(CharSequence var0, OutputStream var1, String var2) throws IOException {
      if (var0 != null) {
         var1.write(var0.toString().getBytes(var2));
      }

   }

   public static void write(CharSequence var0, Writer var1) throws IOException {
      if (var0 != null) {
         var1.write(var0.toString());
      }

   }

   public static void write(byte[] var0, OutputStream var1) throws IOException {
      if (var0 != null) {
         var1.write(var0);
      }

   }

   public static void write(byte[] var0, Writer var1) throws IOException {
      if (var0 != null) {
         var1.write(new String(var0));
      }

   }

   public static void write(byte[] var0, Writer var1, String var2) throws IOException {
      if (var0 != null) {
         var1.write(new String(var0, var2));
      }

   }

   public static void write(char[] var0, OutputStream var1) throws IOException {
      if (var0 != null) {
         var1.write((new String(var0)).getBytes());
      }

   }

   public static void write(char[] var0, OutputStream var1, String var2) throws IOException {
      if (var0 != null) {
         var1.write((new String(var0)).getBytes(var2));
      }

   }

   public static void write(char[] var0, Writer var1) throws IOException {
      if (var0 != null) {
         var1.write(var0);
      }

   }
}
