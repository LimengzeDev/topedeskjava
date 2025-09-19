package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class MultiModelLoaderFactory {
   private static final Factory DEFAULT_FACTORY = new Factory();
   private static final ModelLoader<Object, Object> EMPTY_MODEL_LOADER = new EmptyModelLoader();
   private final Set<Entry<?, ?>> alreadyUsedEntries;
   private final List<Entry<?, ?>> entries;
   private final Factory factory;
   private final Pools.Pool<List<Throwable>> throwableListPool;

   public MultiModelLoaderFactory(Pools.Pool<List<Throwable>> var1) {
      this(var1, DEFAULT_FACTORY);
   }

   MultiModelLoaderFactory(Pools.Pool<List<Throwable>> var1, Factory var2) {
      this.entries = new ArrayList();
      this.alreadyUsedEntries = new HashSet();
      this.throwableListPool = var1;
      this.factory = var2;
   }

   private <Model, Data> void add(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3, boolean var4) {
      Entry var6 = new Entry(var1, var2, var3);
      List var7 = this.entries;
      int var5;
      if (var4) {
         var5 = var7.size();
      } else {
         var5 = 0;
      }

      var7.add(var5, var6);
   }

   private <Model, Data> ModelLoader<Model, Data> build(Entry<?, ?> var1) {
      return (ModelLoader)Preconditions.checkNotNull(var1.factory.build(this));
   }

   private static <Model, Data> ModelLoader<Model, Data> emptyModelLoader() {
      return EMPTY_MODEL_LOADER;
   }

   private <Model, Data> ModelLoaderFactory<Model, Data> getFactory(Entry<?, ?> var1) {
      return var1.factory;
   }

   <Model, Data> void append(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized(this){}

      try {
         this.add(var1, var2, var3, true);
      } finally {
         ;
      }

   }

   public <Model, Data> ModelLoader<Model, Data> build(Class<Model> var1, Class<Data> var2) {
      synchronized(this){}

      Throwable var10000;
      label690: {
         ArrayList var4;
         Iterator var5;
         boolean var10001;
         try {
            var4 = new ArrayList();
            var5 = this.entries.iterator();
         } catch (Throwable var75) {
            var10000 = var75;
            var10001 = false;
            break label690;
         }

         boolean var3 = false;

         label684:
         while(true) {
            Entry var6;
            while(true) {
               try {
                  if (!var5.hasNext()) {
                     break label684;
                  }

                  var6 = (Entry)var5.next();
                  if (!this.alreadyUsedEntries.contains(var6)) {
                     break;
                  }
               } catch (Throwable var78) {
                  var10000 = var78;
                  var10001 = false;
                  break label690;
               }

               var3 = true;
            }

            try {
               if (var6.handles(var1, var2)) {
                  this.alreadyUsedEntries.add(var6);
                  var4.add(this.build(var6));
                  this.alreadyUsedEntries.remove(var6);
               }
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label690;
            }
         }

         label673: {
            MultiModelLoader var79;
            try {
               if (var4.size() <= 1) {
                  break label673;
               }

               var79 = this.factory.build(var4, this.throwableListPool);
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label690;
            }

            return var79;
         }

         ModelLoader var80;
         label666: {
            try {
               if (var4.size() != 1) {
                  break label666;
               }

               var80 = (ModelLoader)var4.get(0);
            } catch (Throwable var76) {
               var10000 = var76;
               var10001 = false;
               break label690;
            }

            return var80;
         }

         if (var3) {
            label653: {
               try {
                  var80 = emptyModelLoader();
               } catch (Throwable var72) {
                  var10000 = var72;
                  var10001 = false;
                  break label653;
               }

               return var80;
            }
         } else {
            label655:
            try {
               Registry.NoModelLoaderAvailableException var82 = new Registry.NoModelLoaderAvailableException(var1, var2);
               throw var82;
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label655;
            }
         }
      }

      Throwable var81 = var10000;

      try {
         this.alreadyUsedEntries.clear();
         throw var81;
      } finally {
         ;
      }
   }

   <Model> List<ModelLoader<Model, ?>> build(Class<Model> var1) {
      synchronized(this){}

      Throwable var10000;
      label204: {
         boolean var10001;
         ArrayList var3;
         Iterator var4;
         try {
            var3 = new ArrayList();
            var4 = this.entries.iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label204;
         }

         label201:
         while(true) {
            Entry var2;
            while(true) {
               try {
                  if (!var4.hasNext()) {
                     return var3;
                  }

                  var2 = (Entry)var4.next();
                  if (!this.alreadyUsedEntries.contains(var2)) {
                     break;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label201;
               }
            }

            try {
               if (var2.handles(var1)) {
                  this.alreadyUsedEntries.add(var2);
                  var3.add(this.build(var2));
                  this.alreadyUsedEntries.remove(var2);
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var25 = var10000;

      try {
         this.alreadyUsedEntries.clear();
         throw var25;
      } finally {
         ;
      }
   }

   List<Class<?>> getDataClasses(Class<?> var1) {
      synchronized(this){}

      Throwable var10000;
      label107: {
         boolean var10001;
         ArrayList var2;
         Iterator var3;
         try {
            var2 = new ArrayList();
            var3 = this.entries.iterator();
         } catch (Throwable var10) {
            var10000 = var10;
            var10001 = false;
            break label107;
         }

         while(true) {
            try {
               Entry var4;
               do {
                  do {
                     if (!var3.hasNext()) {
                        return var2;
                     }

                     var4 = (Entry)var3.next();
                  } while(var2.contains(var4.dataClass));
               } while(!var4.handles(var1));

               var2.add(var4.dataClass);
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var11 = var10000;
      throw var11;
   }

   <Model, Data> void prepend(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized(this){}

      try {
         this.add(var1, var2, var3, false);
      } finally {
         ;
      }

   }

   <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> remove(Class<Model> var1, Class<Data> var2) {
      synchronized(this){}

      Throwable var10000;
      label92: {
         boolean var10001;
         Iterator var3;
         ArrayList var4;
         try {
            var4 = new ArrayList();
            var3 = this.entries.iterator();
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            break label92;
         }

         while(true) {
            try {
               Entry var5;
               do {
                  if (!var3.hasNext()) {
                     return var4;
                  }

                  var5 = (Entry)var3.next();
               } while(!var5.handles(var1, var2));

               var3.remove();
               var4.add(this.getFactory(var5));
            } catch (Throwable var10) {
               var10000 = var10;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var12 = var10000;
      throw var12;
   }

   <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> replace(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized(this){}

      List var4;
      try {
         var4 = this.remove(var1, var2);
         this.append(var1, var2, var3);
      } finally {
         ;
      }

      return var4;
   }

   private static class EmptyModelLoader implements ModelLoader<Object, Object> {
      EmptyModelLoader() {
      }

      public ModelLoader.LoadData<Object> buildLoadData(Object var1, int var2, int var3, Options var4) {
         return null;
      }

      public boolean handles(Object var1) {
         return false;
      }
   }

   private static class Entry<Model, Data> {
      final Class<Data> dataClass;
      final ModelLoaderFactory<? extends Model, ? extends Data> factory;
      private final Class<Model> modelClass;

      public Entry(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
         this.modelClass = var1;
         this.dataClass = var2;
         this.factory = var3;
      }

      public boolean handles(Class<?> var1) {
         return this.modelClass.isAssignableFrom(var1);
      }

      public boolean handles(Class<?> var1, Class<?> var2) {
         boolean var3;
         if (this.handles(var1) && this.dataClass.isAssignableFrom(var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   static class Factory {
      public <Model, Data> MultiModelLoader<Model, Data> build(List<ModelLoader<Model, Data>> var1, Pools.Pool<List<Throwable>> var2) {
         return new MultiModelLoader(var1, var2);
      }
   }
}
