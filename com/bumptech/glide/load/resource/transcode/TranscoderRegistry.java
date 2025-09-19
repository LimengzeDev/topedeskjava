package com.bumptech.glide.load.resource.transcode;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TranscoderRegistry {
   private final List<Entry<?, ?>> transcoders = new ArrayList();

   public <Z, R> ResourceTranscoder<Z, R> get(Class<Z> var1, Class<R> var2) {
      synchronized(this){}

      ResourceTranscoder var7;
      try {
         if (!var2.isAssignableFrom(var1)) {
            Iterator var4 = this.transcoders.iterator();

            Entry var3;
            do {
               if (!var4.hasNext()) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("No transcoder registered to transcode from ");
                  var9.append(var1);
                  var9.append(" to ");
                  var9.append(var2);
                  IllegalArgumentException var8 = new IllegalArgumentException(var9.toString());
                  throw var8;
               }

               var3 = (Entry)var4.next();
            } while(!var3.handles(var1, var2));

            var7 = var3.transcoder;
            return var7;
         }

         var7 = UnitTranscoder.get();
      } finally {
         ;
      }

      return var7;
   }

   public <Z, R> List<Class<R>> getTranscodeClasses(Class<Z> var1, Class<R> var2) {
      synchronized(this){}

      Throwable var10000;
      label205: {
         boolean var10001;
         ArrayList var5;
         try {
            var5 = new ArrayList();
            if (var2.isAssignableFrom(var1)) {
               var5.add(var2);
               return var5;
            }
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label205;
         }

         Iterator var3;
         try {
            var3 = this.transcoders.iterator();
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label205;
         }

         while(true) {
            try {
               while(var3.hasNext()) {
                  Entry var4 = (Entry)var3.next();
                  if (var4.handles(var1, var2) && !var5.contains(var4.toClass)) {
                     var5.add(var4.toClass);
                  }
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break;
            }

            return var5;
         }
      }

      Throwable var18 = var10000;
      throw var18;
   }

   public <Z, R> void register(Class<Z> var1, Class<R> var2, ResourceTranscoder<Z, R> var3) {
      synchronized(this){}

      try {
         List var5 = this.transcoders;
         Entry var4 = new Entry(var1, var2, var3);
         var5.add(var4);
      } finally {
         ;
      }

   }

   private static final class Entry<Z, R> {
      final Class<Z> fromClass;
      final Class<R> toClass;
      final ResourceTranscoder<Z, R> transcoder;

      Entry(Class<Z> var1, Class<R> var2, ResourceTranscoder<Z, R> var3) {
         this.fromClass = var1;
         this.toClass = var2;
         this.transcoder = var3;
      }

      public boolean handles(Class<?> var1, Class<?> var2) {
         boolean var3;
         if (this.fromClass.isAssignableFrom(var1) && var2.isAssignableFrom(this.toClass)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }
}
