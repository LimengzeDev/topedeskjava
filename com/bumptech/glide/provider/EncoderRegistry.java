package com.bumptech.glide.provider;

import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EncoderRegistry {
   private final List<Entry<?>> encoders = new ArrayList();

   public <T> void append(Class<T> var1, Encoder<T> var2) {
      synchronized(this){}

      try {
         List var3 = this.encoders;
         Entry var4 = new Entry(var1, var2);
         var3.add(var4);
      } finally {
         ;
      }

   }

   public <T> Encoder<T> getEncoder(Class<T> var1) {
      synchronized(this){}

      Encoder var6;
      try {
         Iterator var3 = this.encoders.iterator();

         Entry var2;
         do {
            if (!var3.hasNext()) {
               return null;
            }

            var2 = (Entry)var3.next();
         } while(!var2.handles(var1));

         var6 = var2.encoder;
      } finally {
         ;
      }

      return var6;
   }

   public <T> void prepend(Class<T> var1, Encoder<T> var2) {
      synchronized(this){}

      try {
         List var4 = this.encoders;
         Entry var3 = new Entry(var1, var2);
         var4.add(0, var3);
      } finally {
         ;
      }

   }

   private static final class Entry<T> {
      private final Class<T> dataClass;
      final Encoder<T> encoder;

      Entry(Class<T> var1, Encoder<T> var2) {
         this.dataClass = var1;
         this.encoder = var2;
      }

      boolean handles(Class<?> var1) {
         return this.dataClass.isAssignableFrom(var1);
      }
   }
}
