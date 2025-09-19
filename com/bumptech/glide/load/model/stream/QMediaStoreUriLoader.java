package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

public final class QMediaStoreUriLoader<DataT> implements ModelLoader<Uri, DataT> {
   private final Context context;
   private final Class<DataT> dataClass;
   private final ModelLoader<File, DataT> fileDelegate;
   private final ModelLoader<Uri, DataT> uriDelegate;

   QMediaStoreUriLoader(Context var1, ModelLoader<File, DataT> var2, ModelLoader<Uri, DataT> var3, Class<DataT> var4) {
      this.context = var1.getApplicationContext();
      this.fileDelegate = var2;
      this.uriDelegate = var3;
      this.dataClass = var4;
   }

   public ModelLoader.LoadData<DataT> buildLoadData(Uri var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData(new ObjectKey(var1), new QMediaStoreUriFetcher(this.context, this.fileDelegate, this.uriDelegate, var1, var2, var3, var4, this.dataClass));
   }

   public boolean handles(Uri var1) {
      boolean var2;
      if (VERSION.SDK_INT >= 29 && MediaStoreUtil.isMediaStoreUri(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private abstract static class Factory<DataT> implements ModelLoaderFactory<Uri, DataT> {
      private final Context context;
      private final Class<DataT> dataClass;

      Factory(Context var1, Class<DataT> var2) {
         this.context = var1;
         this.dataClass = var2;
      }

      public final ModelLoader<Uri, DataT> build(MultiModelLoaderFactory var1) {
         return new QMediaStoreUriLoader(this.context, var1.build(File.class, this.dataClass), var1.build(Uri.class, this.dataClass), this.dataClass);
      }

      public final void teardown() {
      }
   }

   public static final class FileDescriptorFactory extends Factory<ParcelFileDescriptor> {
      public FileDescriptorFactory(Context var1) {
         super(var1, ParcelFileDescriptor.class);
      }
   }

   public static final class InputStreamFactory extends Factory<InputStream> {
      public InputStreamFactory(Context var1) {
         super(var1, InputStream.class);
      }
   }

   private static final class QMediaStoreUriFetcher<DataT> implements DataFetcher<DataT> {
      private static final String[] PROJECTION = new String[]{"_data"};
      private final Context context;
      private final Class<DataT> dataClass;
      private volatile DataFetcher<DataT> delegate;
      private final ModelLoader<File, DataT> fileDelegate;
      private final int height;
      private volatile boolean isCancelled;
      private final Options options;
      private final Uri uri;
      private final ModelLoader<Uri, DataT> uriDelegate;
      private final int width;

      QMediaStoreUriFetcher(Context var1, ModelLoader<File, DataT> var2, ModelLoader<Uri, DataT> var3, Uri var4, int var5, int var6, Options var7, Class<DataT> var8) {
         this.context = var1.getApplicationContext();
         this.fileDelegate = var2;
         this.uriDelegate = var3;
         this.uri = var4;
         this.width = var5;
         this.height = var6;
         this.options = var7;
         this.dataClass = var8;
      }

      private ModelLoader.LoadData<DataT> buildDelegateData() throws FileNotFoundException {
         if (Environment.isExternalStorageLegacy()) {
            return this.fileDelegate.buildLoadData(this.queryForFilePath(this.uri), this.width, this.height, this.options);
         } else if (MediaStoreUtil.isAndroidPickerUri(this.uri)) {
            return this.uriDelegate.buildLoadData(this.uri, this.width, this.height, this.options);
         } else {
            Uri var1;
            if (this.isAccessMediaLocationGranted()) {
               var1 = MediaStore.setRequireOriginal(this.uri);
            } else {
               var1 = this.uri;
            }

            return this.uriDelegate.buildLoadData(var1, this.width, this.height, this.options);
         }
      }

      private DataFetcher<DataT> buildDelegateFetcher() throws FileNotFoundException {
         ModelLoader.LoadData var1 = this.buildDelegateData();
         DataFetcher var2;
         if (var1 != null) {
            var2 = var1.fetcher;
         } else {
            var2 = null;
         }

         return var2;
      }

      private boolean isAccessMediaLocationGranted() {
         boolean var1;
         if (this.context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private File queryForFilePath(Uri var1) throws FileNotFoundException {
         Cursor var2 = null;

         Throwable var10000;
         label3196: {
            Cursor var3;
            boolean var10001;
            try {
               var3 = this.context.getContentResolver().query(var1, PROJECTION, (String)null, (String[])null, (String)null);
            } catch (Throwable var385) {
               var10000 = var385;
               var10001 = false;
               break label3196;
            }

            if (var3 != null) {
               label3195: {
                  var2 = var3;

                  try {
                     if (!var3.moveToFirst()) {
                        break label3195;
                     }
                  } catch (Throwable var384) {
                     var10000 = var384;
                     var10001 = false;
                     break label3196;
                  }

                  var2 = var3;

                  String var4;
                  try {
                     var4 = var3.getString(var3.getColumnIndexOrThrow("_data"));
                  } catch (Throwable var376) {
                     var10000 = var376;
                     var10001 = false;
                     break label3196;
                  }

                  var2 = var3;

                  label3194: {
                     try {
                        if (TextUtils.isEmpty(var4)) {
                           break label3194;
                        }
                     } catch (Throwable var375) {
                        var10000 = var375;
                        var10001 = false;
                        break label3196;
                     }

                     var2 = var3;

                     File var386;
                     try {
                        var386 = new File(var4);
                     } catch (Throwable var367) {
                        var10000 = var367;
                        var10001 = false;
                        break label3196;
                     }

                     if (var3 != null) {
                        var3.close();
                     }

                     return var386;
                  }

                  var2 = var3;

                  FileNotFoundException var388;
                  try {
                     var388 = new FileNotFoundException;
                  } catch (Throwable var374) {
                     var10000 = var374;
                     var10001 = false;
                     break label3196;
                  }

                  var2 = var3;

                  StringBuilder var5;
                  try {
                     var5 = new StringBuilder;
                  } catch (Throwable var373) {
                     var10000 = var373;
                     var10001 = false;
                     break label3196;
                  }

                  var2 = var3;

                  try {
                     var5.<init>();
                  } catch (Throwable var372) {
                     var10000 = var372;
                     var10001 = false;
                     break label3196;
                  }

                  var2 = var3;

                  try {
                     var5.append("File path was empty in media store for: ");
                  } catch (Throwable var371) {
                     var10000 = var371;
                     var10001 = false;
                     break label3196;
                  }

                  var2 = var3;

                  try {
                     var5.append(var1);
                  } catch (Throwable var370) {
                     var10000 = var370;
                     var10001 = false;
                     break label3196;
                  }

                  var2 = var3;

                  try {
                     var388.<init>(var5.toString());
                  } catch (Throwable var369) {
                     var10000 = var369;
                     var10001 = false;
                     break label3196;
                  }

                  var2 = var3;

                  try {
                     throw var388;
                  } catch (Throwable var368) {
                     var10000 = var368;
                     var10001 = false;
                     break label3196;
                  }
               }
            }

            var2 = var3;

            FileNotFoundException var390;
            try {
               var390 = new FileNotFoundException;
            } catch (Throwable var383) {
               var10000 = var383;
               var10001 = false;
               break label3196;
            }

            var2 = var3;

            StringBuilder var389;
            try {
               var389 = new StringBuilder;
            } catch (Throwable var382) {
               var10000 = var382;
               var10001 = false;
               break label3196;
            }

            var2 = var3;

            try {
               var389.<init>();
            } catch (Throwable var381) {
               var10000 = var381;
               var10001 = false;
               break label3196;
            }

            var2 = var3;

            try {
               var389.append("Failed to media store entry for: ");
            } catch (Throwable var380) {
               var10000 = var380;
               var10001 = false;
               break label3196;
            }

            var2 = var3;

            try {
               var389.append(var1);
            } catch (Throwable var379) {
               var10000 = var379;
               var10001 = false;
               break label3196;
            }

            var2 = var3;

            try {
               var390.<init>(var389.toString());
            } catch (Throwable var378) {
               var10000 = var378;
               var10001 = false;
               break label3196;
            }

            var2 = var3;

            label3151:
            try {
               throw var390;
            } catch (Throwable var377) {
               var10000 = var377;
               var10001 = false;
               break label3151;
            }
         }

         Throwable var387 = var10000;
         if (var2 != null) {
            var2.close();
         }

         throw var387;
      }

      public void cancel() {
         this.isCancelled = true;
         DataFetcher var1 = this.delegate;
         if (var1 != null) {
            var1.cancel();
         }

      }

      public void cleanup() {
         DataFetcher var1 = this.delegate;
         if (var1 != null) {
            var1.cleanup();
         }

      }

      public Class<DataT> getDataClass() {
         return this.dataClass;
      }

      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      public void loadData(Priority var1, DataFetcher.DataCallback<? super DataT> var2) {
         FileNotFoundException var10000;
         label42: {
            DataFetcher var3;
            boolean var10001;
            try {
               var3 = this.buildDelegateFetcher();
            } catch (FileNotFoundException var6) {
               var10000 = var6;
               var10001 = false;
               break label42;
            }

            if (var3 == null) {
               try {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("Failed to build fetcher for: ");
                  var9.append(this.uri);
                  IllegalArgumentException var10 = new IllegalArgumentException(var9.toString());
                  var2.onLoadFailed(var10);
                  return;
               } catch (FileNotFoundException var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            } else {
               label43: {
                  try {
                     this.delegate = var3;
                     if (this.isCancelled) {
                        this.cancel();
                        return;
                     }
                  } catch (FileNotFoundException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label43;
                  }

                  try {
                     var3.loadData(var1, var2);
                     return;
                  } catch (FileNotFoundException var5) {
                     var10000 = var5;
                     var10001 = false;
                  }
               }
            }
         }

         FileNotFoundException var8 = var10000;
         var2.onLoadFailed(var8);
      }
   }
}
