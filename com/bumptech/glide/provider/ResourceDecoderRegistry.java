package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ResourceDecoderRegistry {
   private final List<String> bucketPriorityList = new ArrayList();
   private final Map<String, List<Entry<?, ?>>> decoders = new HashMap();

   private List<Entry<?, ?>> getOrAddEntryList(String var1) {
      synchronized(this){}

      Throwable var10000;
      label136: {
         boolean var10001;
         try {
            if (!this.bucketPriorityList.contains(var1)) {
               this.bucketPriorityList.add(var1);
            }
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label136;
         }

         List var3;
         try {
            var3 = (List)this.decoders.get(var1);
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label136;
         }

         Object var2 = var3;
         if (var3 != null) {
            return (List)var2;
         }

         label124:
         try {
            var2 = new ArrayList();
            this.decoders.put(var1, var2);
            return (List)var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label124;
         }
      }

      Throwable var16 = var10000;
      throw var16;
   }

   public <T, R> void append(String var1, ResourceDecoder<T, R> var2, Class<T> var3, Class<R> var4) {
      synchronized(this){}

      try {
         List var5 = this.getOrAddEntryList(var1);
         Entry var8 = new Entry(var3, var4, var2);
         var5.add(var8);
      } finally {
         ;
      }

   }

   public <T, R> List<ResourceDecoder<T, R>> getDecoders(Class<T> var1, Class<R> var2) {
      synchronized(this){}

      Throwable var10000;
      label236: {
         ArrayList var3;
         Iterator var4;
         boolean var10001;
         try {
            var3 = new ArrayList();
            var4 = this.bucketPriorityList.iterator();
         } catch (Throwable var26) {
            var10000 = var26;
            var10001 = false;
            break label236;
         }

         label233:
         while(true) {
            List var28;
            try {
               if (!var4.hasNext()) {
                  return var3;
               }

               String var5 = (String)var4.next();
               var28 = (List)this.decoders.get(var5);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            if (var28 != null) {
               Iterator var29;
               try {
                  var29 = var28.iterator();
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break;
               }

               while(true) {
                  try {
                     Entry var6;
                     do {
                        if (!var29.hasNext()) {
                           continue label233;
                        }

                        var6 = (Entry)var29.next();
                     } while(!var6.handles(var1, var2));

                     var3.add(var6.decoder);
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label233;
                  }
               }
            }
         }
      }

      Throwable var27 = var10000;
      throw var27;
   }

   public <T, R> List<Class<R>> getResourceClasses(Class<T> var1, Class<R> var2) {
      synchronized(this){}

      Throwable var10000;
      label261: {
         ArrayList var3;
         Iterator var4;
         boolean var10001;
         try {
            var3 = new ArrayList();
            var4 = this.bucketPriorityList.iterator();
         } catch (Throwable var26) {
            var10000 = var26;
            var10001 = false;
            break label261;
         }

         label258:
         while(true) {
            List var28;
            try {
               if (!var4.hasNext()) {
                  return var3;
               }

               String var5 = (String)var4.next();
               var28 = (List)this.decoders.get(var5);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            if (var28 != null) {
               Iterator var29;
               try {
                  var29 = var28.iterator();
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break;
               }

               while(true) {
                  try {
                     Entry var6;
                     do {
                        do {
                           if (!var29.hasNext()) {
                              continue label258;
                           }

                           var6 = (Entry)var29.next();
                        } while(!var6.handles(var1, var2));
                     } while(var3.contains(var6.resourceClass));

                     var3.add(var6.resourceClass);
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label258;
                  }
               }
            }
         }
      }

      Throwable var27 = var10000;
      throw var27;
   }

   public <T, R> void prepend(String var1, ResourceDecoder<T, R> var2, Class<T> var3, Class<R> var4) {
      synchronized(this){}

      try {
         List var8 = this.getOrAddEntryList(var1);
         Entry var5 = new Entry(var3, var4, var2);
         var8.add(0, var5);
      } finally {
         ;
      }

   }

   public void setBucketPriorityList(List<String> var1) {
      synchronized(this){}

      Throwable var10000;
      label250: {
         ArrayList var2;
         Iterator var3;
         boolean var10001;
         try {
            var2 = new ArrayList(this.bucketPriorityList);
            this.bucketPriorityList.clear();
            var3 = var1.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label250;
         }

         label249:
         while(true) {
            try {
               if (var3.hasNext()) {
                  String var4 = (String)var3.next();
                  this.bucketPriorityList.add(var4);
                  continue;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            Iterator var26;
            try {
               var26 = var2.iterator();
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }

            while(true) {
               try {
                  String var27;
                  do {
                     if (!var26.hasNext()) {
                        return;
                     }

                     var27 = (String)var26.next();
                  } while(var1.contains(var27));

                  this.bucketPriorityList.add(var27);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label249;
               }
            }
         }
      }

      Throwable var25 = var10000;
      throw var25;
   }

   private static class Entry<T, R> {
      private final Class<T> dataClass;
      final ResourceDecoder<T, R> decoder;
      final Class<R> resourceClass;

      public Entry(Class<T> var1, Class<R> var2, ResourceDecoder<T, R> var3) {
         this.dataClass = var1;
         this.resourceClass = var2;
         this.decoder = var3;
      }

      public boolean handles(Class<?> var1, Class<?> var2) {
         boolean var3;
         if (this.dataClass.isAssignableFrom(var1) && var2.isAssignableFrom(this.resourceClass)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }
}
