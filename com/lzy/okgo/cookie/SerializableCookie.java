package com.lzy.okgo.cookie;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.utils.OkLogger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Locale;
import okhttp3.Cookie;

public class SerializableCookie implements Serializable {
   public static final String COOKIE = "cookie";
   public static final String DOMAIN = "domain";
   public static final String HOST = "host";
   public static final String NAME = "name";
   private static final long serialVersionUID = 6374381323722046732L;
   private transient Cookie clientCookie;
   private transient Cookie cookie;
   public String domain;
   public String host;
   public String name;

   public SerializableCookie(String var1, Cookie var2) {
      this.cookie = var2;
      this.host = var1;
      this.name = var2.name();
      this.domain = var2.domain();
   }

   private static String byteArrayToHexString(byte[] var0) {
      StringBuilder var4 = new StringBuilder(var0.length * 2);
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         int var3 = var0[var1] & 255;
         if (var3 < 16) {
            var4.append('0');
         }

         var4.append(Integer.toHexString(var3));
      }

      return var4.toString().toUpperCase(Locale.US);
   }

   public static Cookie bytesToCookie(byte[] var0) {
      ByteArrayInputStream var3 = new ByteArrayInputStream(var0);

      Cookie var4;
      try {
         ObjectInputStream var1 = new ObjectInputStream(var3);
         var4 = ((SerializableCookie)var1.readObject()).getCookie();
      } catch (Exception var2) {
         OkLogger.printStackTrace(var2);
         var4 = null;
      }

      return var4;
   }

   public static byte[] cookieToBytes(String var0, Cookie var1) {
      SerializableCookie var4 = new SerializableCookie(var0, var1);
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      try {
         ObjectOutputStream var5 = new ObjectOutputStream(var2);
         var5.writeObject(var4);
      } catch (IOException var3) {
         OkLogger.printStackTrace(var3);
         return null;
      }

      return var2.toByteArray();
   }

   public static Cookie decodeCookie(String var0) {
      return bytesToCookie(hexStringToByteArray(var0));
   }

   public static String encodeCookie(String var0, Cookie var1) {
      return var1 == null ? null : byteArrayToHexString(cookieToBytes(var0, var1));
   }

   public static ContentValues getContentValues(SerializableCookie var0) {
      ContentValues var1 = new ContentValues();
      var1.put("host", var0.host);
      var1.put("name", var0.name);
      var1.put("domain", var0.domain);
      var1.put("cookie", cookieToBytes(var0.host, var0.getCookie()));
      return var1;
   }

   private static byte[] hexStringToByteArray(String var0) {
      int var2 = var0.length();
      byte[] var3 = new byte[var2 / 2];

      for(int var1 = 0; var1 < var2; var1 += 2) {
         var3[var1 / 2] = (byte)((Character.digit(var0.charAt(var1), 16) << 4) + Character.digit(var0.charAt(var1 + 1), 16));
      }

      return var3;
   }

   public static SerializableCookie parseCursorToBean(Cursor var0) {
      return new SerializableCookie(var0.getString(var0.getColumnIndex("host")), bytesToCookie(var0.getBlob(var0.getColumnIndex("cookie"))));
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      String var10 = (String)var1.readObject();
      String var9 = (String)var1.readObject();
      long var5 = var1.readLong();
      String var8 = (String)var1.readObject();
      String var7 = (String)var1.readObject();
      boolean var4 = var1.readBoolean();
      boolean var2 = var1.readBoolean();
      boolean var3 = var1.readBoolean();
      var1.readBoolean();
      Cookie.Builder var11 = (new Cookie.Builder()).name(var10).value(var9).expiresAt(var5);
      if (var3) {
         var11 = var11.hostOnlyDomain(var8);
      } else {
         var11 = var11.domain(var8);
      }

      Cookie.Builder var12 = var11.path(var7);
      var11 = var12;
      if (var4) {
         var11 = var12.secure();
      }

      var12 = var11;
      if (var2) {
         var12 = var11.httpOnly();
      }

      this.clientCookie = var12.build();
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeObject(this.cookie.name());
      var1.writeObject(this.cookie.value());
      var1.writeLong(this.cookie.expiresAt());
      var1.writeObject(this.cookie.domain());
      var1.writeObject(this.cookie.path());
      var1.writeBoolean(this.cookie.secure());
      var1.writeBoolean(this.cookie.httpOnly());
      var1.writeBoolean(this.cookie.hostOnly());
      var1.writeBoolean(this.cookie.persistent());
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         String var3;
         SerializableCookie var4;
         label42: {
            var4 = (SerializableCookie)var1;
            var3 = this.host;
            if (var3 != null) {
               if (var3.equals(var4.host)) {
                  break label42;
               }
            } else if (var4.host == null) {
               break label42;
            }

            return false;
         }

         label35: {
            var3 = this.name;
            if (var3 != null) {
               if (var3.equals(var4.name)) {
                  break label35;
               }
            } else if (var4.name == null) {
               break label35;
            }

            return false;
         }

         var3 = this.domain;
         String var5 = var4.domain;
         if (var3 != null) {
            var2 = var3.equals(var5);
         } else if (var5 != null) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public Cookie getCookie() {
      Cookie var1 = this.cookie;
      Cookie var2 = this.clientCookie;
      if (var2 != null) {
         var1 = var2;
      }

      return var1;
   }

   public int hashCode() {
      String var4 = this.host;
      int var3 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      var4 = this.name;
      int var2;
      if (var4 != null) {
         var2 = var4.hashCode();
      } else {
         var2 = 0;
      }

      var4 = this.domain;
      if (var4 != null) {
         var3 = var4.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }
}
