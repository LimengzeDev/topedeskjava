package org.mp4parser.aspectj.runtime.reflect;

import java.lang.ref.SoftReference;
import java.util.StringTokenizer;
import org.mp4parser.aspectj.lang.Signature;

abstract class SignatureImpl implements Signature {
   static Class[] EMPTY_CLASS_ARRAY = new Class[0];
   static String[] EMPTY_STRING_ARRAY = new String[0];
   static final String INNER_SEP = ":";
   static final char SEP = '-';
   private static boolean useCache;
   Class declaringType;
   String declaringTypeName;
   ClassLoader lookupClassLoader = null;
   int modifiers = -1;
   String name;
   Cache stringCache;
   private String stringRep;

   SignatureImpl(int var1, String var2, Class var3) {
      this.modifiers = var1;
      this.name = var2;
      this.declaringType = var3;
   }

   public SignatureImpl(String var1) {
      this.stringRep = var1;
   }

   private ClassLoader getLookupClassLoader() {
      if (this.lookupClassLoader == null) {
         this.lookupClassLoader = this.getClass().getClassLoader();
      }

      return this.lookupClassLoader;
   }

   static boolean getUseCache() {
      return useCache;
   }

   static void setUseCache(boolean var0) {
      useCache = var0;
   }

   void addFullTypeNames(StringBuffer var1, Class[] var2) {
      for(int var3 = 0; var3 < var2.length; ++var3) {
         if (var3 > 0) {
            var1.append(", ");
         }

         var1.append(this.fullTypeName(var2[var3]));
      }

   }

   void addShortTypeNames(StringBuffer var1, Class[] var2) {
      for(int var3 = 0; var3 < var2.length; ++var3) {
         if (var3 > 0) {
            var1.append(", ");
         }

         var1.append(this.shortTypeName(var2[var3]));
      }

   }

   void addTypeArray(StringBuffer var1, Class[] var2) {
      this.addFullTypeNames(var1, var2);
   }

   protected abstract String createToString(StringMaker var1);

   int extractInt(int var1) {
      return Integer.parseInt(this.extractString(var1), 16);
   }

   String extractString(int var1) {
      int var4 = this.stringRep.indexOf(45);
      int var3 = 0;
      int var2 = var1;

      for(var1 = var4; var2 > 0; --var2) {
         var3 = var1 + 1;
         var1 = this.stringRep.indexOf(45, var3);
      }

      var2 = var1;
      if (var1 == -1) {
         var2 = this.stringRep.length();
      }

      return this.stringRep.substring(var3, var2);
   }

   String[] extractStrings(int var1) {
      StringTokenizer var3 = new StringTokenizer(this.extractString(var1), ":");
      int var2 = var3.countTokens();
      String[] var4 = new String[var2];

      for(var1 = 0; var1 < var2; ++var1) {
         var4[var1] = var3.nextToken();
      }

      return var4;
   }

   Class extractType(int var1) {
      return Factory.makeClass(this.extractString(var1), this.getLookupClassLoader());
   }

   Class[] extractTypes(int var1) {
      StringTokenizer var3 = new StringTokenizer(this.extractString(var1), ":");
      int var2 = var3.countTokens();
      Class[] var4 = new Class[var2];

      for(var1 = 0; var1 < var2; ++var1) {
         var4[var1] = Factory.makeClass(var3.nextToken(), this.getLookupClassLoader());
      }

      return var4;
   }

   String fullTypeName(Class var1) {
      if (var1 == null) {
         return "ANONYMOUS";
      } else if (var1.isArray()) {
         StringBuffer var2 = new StringBuffer();
         var2.append(this.fullTypeName(var1.getComponentType()));
         var2.append("[]");
         return var2.toString();
      } else {
         return var1.getName().replace('$', '.');
      }
   }

   public Class getDeclaringType() {
      if (this.declaringType == null) {
         this.declaringType = this.extractType(2);
      }

      return this.declaringType;
   }

   public String getDeclaringTypeName() {
      if (this.declaringTypeName == null) {
         this.declaringTypeName = this.getDeclaringType().getName();
      }

      return this.declaringTypeName;
   }

   public int getModifiers() {
      if (this.modifiers == -1) {
         this.modifiers = this.extractInt(0);
      }

      return this.modifiers;
   }

   public String getName() {
      if (this.name == null) {
         this.name = this.extractString(1);
      }

      return this.name;
   }

   public void setLookupClassLoader(ClassLoader var1) {
      this.lookupClassLoader = var1;
   }

   String shortTypeName(Class var1) {
      if (var1 == null) {
         return "ANONYMOUS";
      } else if (var1.isArray()) {
         StringBuffer var2 = new StringBuffer();
         var2.append(this.shortTypeName(var1.getComponentType()));
         var2.append("[]");
         return var2.toString();
      } else {
         return this.stripPackageName(var1.getName()).replace('$', '.');
      }
   }

   String stripPackageName(String var1) {
      int var2 = var1.lastIndexOf(46);
      return var2 == -1 ? var1 : var1.substring(var2 + 1);
   }

   public final String toLongString() {
      return this.toString(StringMaker.longStringMaker);
   }

   public final String toShortString() {
      return this.toString(StringMaker.shortStringMaker);
   }

   public final String toString() {
      return this.toString(StringMaker.middleStringMaker);
   }

   String toString(StringMaker var1) {
      String var7;
      label54: {
         if (useCache) {
            Cache var2 = this.stringCache;
            if (var2 != null) {
               var7 = var2.get(var1.cacheOffset);
               break label54;
            }

            try {
               CacheImpl var6 = new CacheImpl();
               this.stringCache = var6;
            } finally {
               ;
            }
         }

         var7 = null;
      }

      String var3 = var7;
      if (var7 == null) {
         var3 = this.createToString(var1);
      }

      if (useCache) {
         this.stringCache.set(var1.cacheOffset, var3);
      }

      return var3;
   }

   private interface Cache {
      String get(int var1);

      void set(int var1, String var2);
   }

   private static final class CacheImpl implements Cache {
      private SoftReference toStringCacheRef;

      public CacheImpl() {
         this.makeCache();
      }

      private String[] array() {
         return (String[])this.toStringCacheRef.get();
      }

      private String[] makeCache() {
         String[] var1 = new String[3];
         this.toStringCacheRef = new SoftReference(var1);
         return var1;
      }

      public String get(int var1) {
         String[] var2 = this.array();
         return var2 == null ? null : var2[var1];
      }

      public void set(int var1, String var2) {
         String[] var4 = this.array();
         String[] var3 = var4;
         if (var4 == null) {
            var3 = this.makeCache();
         }

         var3[var1] = var2;
      }
   }
}
