package io.netty.handler.codec.http;

import io.netty.util.AsciiString;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;

public class HttpMethod implements Comparable<HttpMethod> {
   public static final HttpMethod CONNECT;
   public static final HttpMethod DELETE;
   public static final HttpMethod GET;
   public static final HttpMethod HEAD;
   public static final HttpMethod OPTIONS;
   public static final HttpMethod PATCH;
   public static final HttpMethod POST;
   public static final HttpMethod PUT;
   public static final HttpMethod TRACE;
   private static final EnumNameMap<HttpMethod> methodMap;
   private final AsciiString name;

   static {
      HttpMethod var3 = new HttpMethod("OPTIONS");
      OPTIONS = var3;
      HttpMethod var6 = new HttpMethod("GET");
      GET = var6;
      HttpMethod var2 = new HttpMethod("HEAD");
      HEAD = var2;
      HttpMethod var4 = new HttpMethod("POST");
      POST = var4;
      HttpMethod var7 = new HttpMethod("PUT");
      PUT = var7;
      HttpMethod var0 = new HttpMethod("PATCH");
      PATCH = var0;
      HttpMethod var5 = new HttpMethod("DELETE");
      DELETE = var5;
      HttpMethod var8 = new HttpMethod("TRACE");
      TRACE = var8;
      HttpMethod var1 = new HttpMethod("CONNECT");
      CONNECT = var1;
      methodMap = new EnumNameMap(new EnumNameMap.Node[]{new EnumNameMap.Node(var3.toString(), var3), new EnumNameMap.Node(var6.toString(), var6), new EnumNameMap.Node(var2.toString(), var2), new EnumNameMap.Node(var4.toString(), var4), new EnumNameMap.Node(var7.toString(), var7), new EnumNameMap.Node(var0.toString(), var0), new EnumNameMap.Node(var5.toString(), var5), new EnumNameMap.Node(var8.toString(), var8), new EnumNameMap.Node(var1.toString(), var1)});
   }

   public HttpMethod(String var1) {
      var1 = ((String)ObjectUtil.checkNotNull(var1, "name")).trim();
      if (var1.isEmpty()) {
         throw new IllegalArgumentException("empty name");
      } else {
         for(int var3 = 0; var3 < var1.length(); ++var3) {
            char var2 = var1.charAt(var3);
            if (Character.isISOControl(var2) || Character.isWhitespace(var2)) {
               throw new IllegalArgumentException("invalid character in name");
            }
         }

         this.name = AsciiString.cached(var1);
      }
   }

   public static HttpMethod valueOf(String var0) {
      HttpMethod var1 = (HttpMethod)methodMap.get(var0);
      HttpMethod var2;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = new HttpMethod(var0);
      }

      return var2;
   }

   public AsciiString asciiName() {
      return this.name;
   }

   public int compareTo(HttpMethod var1) {
      return this.name().compareTo(var1.name());
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof HttpMethod)) {
         return false;
      } else {
         HttpMethod var2 = (HttpMethod)var1;
         return this.name().equals(var2.name());
      }
   }

   public int hashCode() {
      return this.name().hashCode();
   }

   public String name() {
      return this.name.toString();
   }

   public String toString() {
      return this.name.toString();
   }

   private static final class EnumNameMap<T> {
      private final Node<T>[] values;
      private final int valuesMask;

      EnumNameMap(Node<T>... var1) {
         Node[] var5 = (Node[])(new Node[MathUtil.findNextPositivePowerOfTwo(var1.length)]);
         this.values = var5;
         this.valuesMask = var5.length - 1;
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Node var8 = var1[var2];
            int var4 = hashCode(var8.key) & this.valuesMask;
            Node[] var6 = this.values;
            if (var6[var4] != null) {
               StringBuilder var7 = new StringBuilder();
               var7.append("index ");
               var7.append(var4);
               var7.append(" collision between values: [");
               var7.append(this.values[var4].key);
               var7.append(", ");
               var7.append(var8.key);
               var7.append(']');
               throw new IllegalArgumentException(var7.toString());
            }

            var6[var4] = var8;
         }

      }

      private static int hashCode(String var0) {
         return var0.hashCode() >>> 6;
      }

      T get(String var1) {
         Node var2 = this.values[hashCode(var1) & this.valuesMask];
         Object var3;
         if (var2 != null && var2.key.equals(var1)) {
            var3 = var2.value;
         } else {
            var3 = null;
         }

         return var3;
      }

      private static final class Node<T> {
         final String key;
         final T value;

         Node(String var1, T var2) {
            this.key = var1;
            this.value = var2;
         }
      }
   }
}
