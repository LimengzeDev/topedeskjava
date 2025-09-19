package ren.yale.android.cachewebviewlib;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;

class AssetsLoader {
   private static volatile AssetsLoader assetsLoader;
   private CopyOnWriteArraySet<String> mAssetResSet;
   private boolean mCleared = false;
   private Context mContext;
   private String mDir = "";
   private boolean mIsSuffixMod = false;

   private void addAssetsFile(String var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append(this.mDir);
      var3.append(File.separator);
      String var4 = var3.toString();
      String var5 = var1;
      if (!TextUtils.isEmpty(this.mDir)) {
         int var2 = var1.indexOf(var4);
         var5 = var1;
         if (var2 >= 0) {
            var5 = var1.substring(var2 + var4.length());
         }
      }

      this.mAssetResSet.add(var5);
   }

   public static AssetsLoader getInstance() {
      if (assetsLoader == null) {
         Class var0 = AssetsLoader.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (assetsLoader == null) {
                  AssetsLoader var1 = new AssetsLoader();
                  assetsLoader = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return assetsLoader;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return assetsLoader;
      }
   }

   private String getUrlPath(String var1) {
      String var3 = "";
      String var2 = var3;

      MalformedURLException var10000;
      label62: {
         URL var4;
         boolean var10001;
         try {
            var4 = new URL;
         } catch (MalformedURLException var9) {
            var10000 = var9;
            var10001 = false;
            break label62;
         }

         var2 = var3;

         try {
            var4.<init>(var1);
         } catch (MalformedURLException var8) {
            var10000 = var8;
            var10001 = false;
            break label62;
         }

         var2 = var3;

         try {
            var3 = var4.getPath();
         } catch (MalformedURLException var7) {
            var10000 = var7;
            var10001 = false;
            break label62;
         }

         var2 = var3;
         var1 = var3;

         try {
            if (!var3.startsWith("/")) {
               return var1;
            }
         } catch (MalformedURLException var6) {
            var10000 = var6;
            var10001 = false;
            break label62;
         }

         var2 = var3;

         try {
            if (var3.length() == 1) {
               return var3;
            }
         } catch (MalformedURLException var10) {
            var10000 = var10;
            var10001 = false;
            break label62;
         }

         var2 = var3;

         try {
            var1 = var3.substring(1);
            return var1;
         } catch (MalformedURLException var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      MalformedURLException var11 = var10000;
      var11.printStackTrace();
      var1 = var2;
      return var1;
   }

   private AssetsLoader initResourceNoneRecursion(String var1) {
      boolean var10001;
      int var3;
      LinkedList var4;
      String[] var5;
      try {
         var4 = new LinkedList();
         var5 = this.mContext.getAssets().list(var1);
         var3 = var5.length;
      } catch (IOException var16) {
         var10001 = false;
         return this;
      }

      int var2;
      String var6;
      StringBuilder var7;
      for(var2 = 0; var2 < var3; ++var2) {
         var6 = var5[var2];

         try {
            var7 = new StringBuilder();
            var7.append(var1);
            var7.append(File.separator);
            var7.append(var6);
            var6 = var7.toString();
            if (this.mContext.getAssets().list(var6).length == 0) {
               this.addAssetsFile(var6);
               continue;
            }
         } catch (IOException var15) {
            var10001 = false;
            return this;
         }

         try {
            var4.add(var6);
         } catch (IOException var14) {
            var10001 = false;
            return this;
         }
      }

      while(true) {
         try {
            if (var4.isEmpty() || this.mCleared) {
               break;
            }
         } catch (IOException var11) {
            var10001 = false;
            break;
         }

         try {
            var1 = (String)var4.removeFirst();
            var5 = this.mContext.getAssets().list(var1);
            if (var5.length == 0) {
               this.addAssetsFile(var1);
               continue;
            }
         } catch (IOException var13) {
            var10001 = false;
            break;
         }

         try {
            var3 = var5.length;
         } catch (IOException var10) {
            var10001 = false;
            break;
         }

         for(var2 = 0; var2 < var3; ++var2) {
            var6 = var5[var2];

            try {
               AssetManager var17 = this.mContext.getAssets();
               StringBuilder var8 = new StringBuilder();
               var8.append(var1);
               var8.append(File.separator);
               var8.append(var6);
               if (var17.list(var8.toString()).length == 0) {
                  var7 = new StringBuilder();
                  var7.append(var1);
                  var7.append(File.separator);
                  var7.append(var6);
                  this.addAssetsFile(var7.toString());
                  continue;
               }
            } catch (IOException var12) {
               var10001 = false;
               return this;
            }

            try {
               var7 = new StringBuilder();
               var7.append(var1);
               var7.append(File.separator);
               var7.append(var6);
               var4.add(var7.toString());
            } catch (IOException var9) {
               var10001 = false;
               return this;
            }
         }
      }

      return this;
   }

   public void clear() {
      this.mCleared = true;
      CopyOnWriteArraySet var1 = this.mAssetResSet;
      if (var1 != null && var1.size() > 0) {
         this.mAssetResSet.clear();
      }

   }

   public InputStream getAssetFileStream(String var1) {
      try {
         InputStream var3 = this.mContext.getAssets().open(var1);
         return var3;
      } catch (IOException var2) {
         return null;
      }
   }

   public InputStream getResByUrl(String var1) {
      var1 = this.getUrlPath(var1);
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else if (!this.mIsSuffixMod) {
         if (TextUtils.isEmpty(this.mDir)) {
            return this.getAssetFileStream(var1);
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(this.mDir);
            var6.append(File.separator);
            var6.append(var1);
            return this.getAssetFileStream(var6.toString());
         }
      } else {
         CopyOnWriteArraySet var2 = this.mAssetResSet;
         if (var2 != null) {
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               String var5 = (String)var3.next();
               if (var1.endsWith(var5)) {
                  if (TextUtils.isEmpty(this.mDir)) {
                     return this.getAssetFileStream(var5);
                  }

                  StringBuilder var4 = new StringBuilder();
                  var4.append(this.mDir);
                  var4.append(File.separator);
                  var4.append(var5);
                  return this.getAssetFileStream(var4.toString());
               }
            }
         }

         return null;
      }
   }

   public AssetsLoader init(Context var1) {
      this.mContext = var1;
      this.mAssetResSet = new CopyOnWriteArraySet();
      this.mCleared = false;
      return this;
   }

   public AssetsLoader initData() {
      if (!this.mIsSuffixMod) {
         return this;
      } else {
         if (this.mAssetResSet.size() == 0) {
            (new Thread(new Runnable(this) {
               final AssetsLoader this$0;

               {
                  this.this$0 = var1;
               }

               public void run() {
                  AssetsLoader var1 = this.this$0;
                  var1.initResourceNoneRecursion(var1.mDir);
               }
            })).start();
         }

         return this;
      }
   }

   public AssetsLoader isAssetsSuffixMod(boolean var1) {
      this.mIsSuffixMod = var1;
      return this;
   }

   public AssetsLoader setDir(String var1) {
      this.mDir = var1;
      return this;
   }
}
