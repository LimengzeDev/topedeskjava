package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.prefill.BitmapPreFiller;
import com.bumptech.glide.load.engine.prefill.PreFillType;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.module.AppGlideModule;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.module.ManifestParser;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Glide implements ComponentCallbacks2 {
   private static final String DEFAULT_DISK_CACHE_DIR = "image_manager_disk_cache";
   private static final String DESTROYED_ACTIVITY_WARNING = "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).";
   private static final String TAG = "Glide";
   private static volatile Glide glide;
   private static volatile boolean isInitializing;
   private final ArrayPool arrayPool;
   private final BitmapPool bitmapPool;
   private BitmapPreFiller bitmapPreFiller;
   private final ConnectivityMonitorFactory connectivityMonitorFactory;
   private final RequestOptionsFactory defaultRequestOptionsFactory;
   private final Engine engine;
   private final GlideContext glideContext;
   private final List<RequestManager> managers = new ArrayList();
   private final MemoryCache memoryCache;
   private MemoryCategory memoryCategory;
   private final RequestManagerRetriever requestManagerRetriever;

   Glide(Context var1, Engine var2, MemoryCache var3, BitmapPool var4, ArrayPool var5, RequestManagerRetriever var6, ConnectivityMonitorFactory var7, int var8, RequestOptionsFactory var9, Map<Class<?>, TransitionOptions<?, ?>> var10, List<RequestListener<Object>> var11, List<GlideModule> var12, AppGlideModule var13, GlideExperiments var14) {
      this.memoryCategory = MemoryCategory.NORMAL;
      this.engine = var2;
      this.bitmapPool = var4;
      this.arrayPool = var5;
      this.memoryCache = var3;
      this.requestManagerRetriever = var6;
      this.connectivityMonitorFactory = var7;
      this.defaultRequestOptionsFactory = var9;
      this.glideContext = new GlideContext(var1, var5, RegistryFactory.lazilyCreateAndInitializeRegistry(this, var12, var13), new ImageViewTargetFactory(), var9, var10, var11, var2, var14, var8);
   }

   static void checkAndInitializeGlide(Context var0, GeneratedAppGlideModule var1) {
      if (!isInitializing) {
         isInitializing = true;

         try {
            initializeGlide(var0, var1);
         } finally {
            isInitializing = false;
         }

      } else {
         throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
      }
   }

   public static void enableHardwareBitmaps() {
      HardwareConfigState.getInstance().unblockHardwareBitmaps();
   }

   public static Glide get(Context var0) {
      if (glide == null) {
         GeneratedAppGlideModule var2 = getAnnotationGeneratedGlideModules(var0.getApplicationContext());
         Class var1 = Glide.class;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (glide == null) {
                  checkAndInitializeGlide(var0, var2);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return glide;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      } else {
         return glide;
      }
   }

   private static GeneratedAppGlideModule getAnnotationGeneratedGlideModules(Context var0) {
      GeneratedAppGlideModule var6;
      try {
         var6 = (GeneratedAppGlideModule)Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(var0.getApplicationContext());
         return var6;
      } catch (ClassNotFoundException var1) {
         if (Log.isLoggable("Glide", 5)) {
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
         }
      } catch (InstantiationException var2) {
         throwIncorrectGlideModule(var2);
      } catch (IllegalAccessException var3) {
         throwIncorrectGlideModule(var3);
      } catch (NoSuchMethodException var4) {
         throwIncorrectGlideModule(var4);
      } catch (InvocationTargetException var5) {
         throwIncorrectGlideModule(var5);
      }

      var6 = null;
      return var6;
   }

   public static File getPhotoCacheDir(Context var0) {
      return getPhotoCacheDir(var0, "image_manager_disk_cache");
   }

   public static File getPhotoCacheDir(Context var0, String var1) {
      File var2 = var0.getCacheDir();
      if (var2 != null) {
         var2 = new File(var2, var1);
         return !var2.isDirectory() && !var2.mkdirs() ? null : var2;
      } else {
         if (Log.isLoggable("Glide", 6)) {
            Log.e("Glide", "default disk cache dir is null");
         }

         return null;
      }
   }

   private static RequestManagerRetriever getRetriever(Context var0) {
      Preconditions.checkNotNull(var0, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
      return get(var0).getRequestManagerRetriever();
   }

   public static void init(Context var0, GlideBuilder var1) {
      GeneratedAppGlideModule var3 = getAnnotationGeneratedGlideModules(var0);
      Class var2 = Glide.class;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (glide != null) {
               tearDown();
            }
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            initializeGlide(var0, var1, var3);
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   @Deprecated
   public static void init(Glide var0) {
      Class var1 = Glide.class;
      synchronized(var1){}

      try {
         if (glide != null) {
            tearDown();
         }

         glide = var0;
      } finally {
         ;
      }

   }

   private static void initializeGlide(Context var0, GeneratedAppGlideModule var1) {
      initializeGlide(var0, new GlideBuilder(), var1);
   }

   private static void initializeGlide(Context var0, GlideBuilder var1, GeneratedAppGlideModule var2) {
      Context var4 = var0.getApplicationContext();
      List var8 = Collections.emptyList();
      if (var2 == null || var2.isManifestParsingEnabled()) {
         var8 = (new ManifestParser(var4)).parse();
      }

      Iterator var3;
      StringBuilder var5;
      GlideModule var6;
      if (var2 != null && !var2.getExcludedModuleClasses().isEmpty()) {
         Set var7 = var2.getExcludedModuleClasses();
         var3 = var8.iterator();

         while(var3.hasNext()) {
            var6 = (GlideModule)var3.next();
            if (var7.contains(var6.getClass())) {
               if (Log.isLoggable("Glide", 3)) {
                  var5 = new StringBuilder();
                  var5.append("AppGlideModule excludes manifest GlideModule: ");
                  var5.append(var6);
                  Log.d("Glide", var5.toString());
               }

               var3.remove();
            }
         }
      }

      if (Log.isLoggable("Glide", 3)) {
         var3 = var8.iterator();

         while(var3.hasNext()) {
            var6 = (GlideModule)var3.next();
            var5 = new StringBuilder();
            var5.append("Discovered GlideModule from manifest: ");
            var5.append(var6.getClass());
            Log.d("Glide", var5.toString());
         }
      }

      RequestManagerRetriever.RequestManagerFactory var10;
      if (var2 != null) {
         var10 = var2.getRequestManagerFactory();
      } else {
         var10 = null;
      }

      var1.setRequestManagerFactory(var10);
      var3 = var8.iterator();

      while(var3.hasNext()) {
         ((GlideModule)var3.next()).applyOptions(var4, var1);
      }

      if (var2 != null) {
         var2.applyOptions(var4, var1);
      }

      Glide var9 = var1.build(var4, var8, var2);
      var4.registerComponentCallbacks(var9);
      glide = var9;
   }

   public static boolean isInitialized() {
      Class var1 = Glide.class;
      synchronized(var1){}
      boolean var4 = false;

      Glide var2;
      try {
         var4 = true;
         var2 = glide;
         var4 = false;
      } finally {
         if (var4) {
            ;
         }
      }

      boolean var0;
      if (var2 != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static void tearDown() {
      Class var1 = Glide.class;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (glide != null) {
               glide.getContext().getApplicationContext().unregisterComponentCallbacks(glide);
               glide.engine.shutdown();
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            glide = null;
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var0 = var10000;

         try {
            throw var0;
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            continue;
         }
      }
   }

   private static void throwIncorrectGlideModule(Exception var0) {
      throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", var0);
   }

   @Deprecated
   public static RequestManager with(Activity var0) {
      return with(var0.getApplicationContext());
   }

   @Deprecated
   public static RequestManager with(Fragment var0) {
      Activity var1 = var0.getActivity();
      Preconditions.checkNotNull(var1, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
      return with(var1.getApplicationContext());
   }

   public static RequestManager with(Context var0) {
      return getRetriever(var0).get(var0);
   }

   public static RequestManager with(View var0) {
      return getRetriever(var0.getContext()).get(var0);
   }

   public static RequestManager with(androidx.fragment.app.Fragment var0) {
      return getRetriever(var0.getContext()).get(var0);
   }

   public static RequestManager with(FragmentActivity var0) {
      return getRetriever(var0).get(var0);
   }

   public void clearDiskCache() {
      Util.assertBackgroundThread();
      this.engine.clearDiskCache();
   }

   public void clearMemory() {
      Util.assertMainThread();
      this.memoryCache.clearMemory();
      this.bitmapPool.clearMemory();
      this.arrayPool.clearMemory();
   }

   public ArrayPool getArrayPool() {
      return this.arrayPool;
   }

   public BitmapPool getBitmapPool() {
      return this.bitmapPool;
   }

   ConnectivityMonitorFactory getConnectivityMonitorFactory() {
      return this.connectivityMonitorFactory;
   }

   public Context getContext() {
      return this.glideContext.getBaseContext();
   }

   GlideContext getGlideContext() {
      return this.glideContext;
   }

   public Registry getRegistry() {
      return this.glideContext.getRegistry();
   }

   public RequestManagerRetriever getRequestManagerRetriever() {
      return this.requestManagerRetriever;
   }

   public void onConfigurationChanged(Configuration var1) {
   }

   public void onLowMemory() {
      this.clearMemory();
   }

   public void onTrimMemory(int var1) {
      this.trimMemory(var1);
   }

   public void preFillBitmapPool(PreFillType.Builder... var1) {
      synchronized(this){}

      try {
         if (this.bitmapPreFiller == null) {
            DecodeFormat var2 = (DecodeFormat)this.defaultRequestOptionsFactory.build().getOptions().get(Downsampler.DECODE_FORMAT);
            BitmapPreFiller var3 = new BitmapPreFiller(this.memoryCache, this.bitmapPool, var2);
            this.bitmapPreFiller = var3;
         }

         this.bitmapPreFiller.preFill(var1);
      } finally {
         ;
      }

   }

   void registerRequestManager(RequestManager var1) {
      List var2 = this.managers;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.managers.contains(var1)) {
               this.managers.add(var1);
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label116:
         try {
            IllegalStateException var16 = new IllegalStateException("Cannot register already registered manager");
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label116;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   boolean removeFromManagers(Target<?> var1) {
      List var2 = this.managers;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label202: {
         Iterator var3;
         try {
            var3 = this.managers.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label202;
         }

         try {
            while(var3.hasNext()) {
               if (((RequestManager)var3.next()).untrack(var1)) {
                  return true;
               }
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label202;
         }

         label192:
         try {
            return false;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label192;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public MemoryCategory setMemoryCategory(MemoryCategory var1) {
      Util.assertMainThread();
      this.memoryCache.setSizeMultiplier(var1.getMultiplier());
      this.bitmapPool.setSizeMultiplier(var1.getMultiplier());
      MemoryCategory var2 = this.memoryCategory;
      this.memoryCategory = var1;
      return var2;
   }

   public void trimMemory(int var1) {
      Util.assertMainThread();
      List var2 = this.managers;
      synchronized(var2){}

      label215: {
         Throwable var10000;
         boolean var10001;
         label210: {
            Iterator var3;
            try {
               var3 = this.managers.iterator();
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label210;
            }

            while(true) {
               try {
                  if (var3.hasNext()) {
                     ((RequestManager)var3.next()).onTrimMemory(var1);
                     continue;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break;
               }

               try {
                  break label215;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break;
               }
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               continue;
            }
         }
      }

      this.memoryCache.trimMemory(var1);
      this.bitmapPool.trimMemory(var1);
      this.arrayPool.trimMemory(var1);
   }

   void unregisterRequestManager(RequestManager var1) {
      List var2 = this.managers;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.managers.contains(var1)) {
               this.managers.remove(var1);
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label116:
         try {
            IllegalStateException var16 = new IllegalStateException("Cannot unregister not yet registered manager");
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label116;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public interface RequestOptionsFactory {
      RequestOptions build();
   }
}
