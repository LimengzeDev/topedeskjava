package com.lzy.okgo.convert;

import android.os.Environment;
import android.text.TextUtils;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.utils.HttpUtils;
import com.lzy.okgo.utils.IOUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class FileConvert implements Converter<File> {
   public static final String DM_TARGET_FOLDER;
   private Callback<File> callback;
   private String fileName;
   private String folder;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(File.separator);
      var0.append("download");
      var0.append(File.separator);
      DM_TARGET_FOLDER = var0.toString();
   }

   public FileConvert() {
      this((String)null);
   }

   public FileConvert(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(Environment.getExternalStorageDirectory());
      var2.append(DM_TARGET_FOLDER);
      this(var2.toString(), var1);
   }

   public FileConvert(String var1, String var2) {
      this.folder = var1;
      this.fileName = var2;
   }

   private void onProgress(Progress var1) {
      HttpUtils.runOnUiThread(new Runnable(this, var1) {
         final FileConvert this$0;
         final Progress val$progress;

         {
            this.this$0 = var1;
            this.val$progress = var2;
         }

         public void run() {
            this.this$0.callback.downloadProgress(this.val$progress);
         }
      });
   }

   public File convertResponse(Response var1) throws Throwable {
      String var9 = var1.request().url().toString();
      if (TextUtils.isEmpty(this.folder)) {
         StringBuilder var5 = new StringBuilder();
         var5.append(Environment.getExternalStorageDirectory());
         var5.append(DM_TARGET_FOLDER);
         this.folder = var5.toString();
      }

      if (TextUtils.isEmpty(this.fileName)) {
         this.fileName = HttpUtils.getNetFileName(var1, var9);
      }

      File var69 = new File(this.folder);
      IOUtils.createFolder(var69);
      File var7 = new File(var69, this.fileName);
      IOUtils.delFileOrFolder(var7);
      byte[] var8 = new byte[8192];
      InputStream var70 = null;

      FileOutputStream var6;
      Throwable var74;
      label637: {
         ResponseBody var66;
         InputStream var72;
         Throwable var10000;
         boolean var10001;
         label628: {
            label638: {
               try {
                  var66 = var1.body();
               } catch (Throwable var65) {
                  var10000 = var65;
                  var10001 = false;
                  break label638;
               }

               if (var66 == null) {
                  IOUtils.closeQuietly((Closeable)null);
                  IOUtils.closeQuietly((Closeable)null);
                  return null;
               }

               label623:
               try {
                  var72 = var66.byteStream();
                  break label628;
               } catch (Throwable var64) {
                  var10000 = var64;
                  var10001 = false;
                  break label623;
               }
            }

            Throwable var67 = var10000;
            var6 = null;
            var74 = var67;
            break label637;
         }

         FileOutputStream var68;
         Progress var71;
         try {
            var71 = new Progress();
            var71.totalSize = var66.contentLength();
            var71.fileName = this.fileName;
            var71.filePath = var7.getAbsolutePath();
            var71.status = 2;
            var71.url = var9;
            var71.tag = var9;
            var68 = new FileOutputStream(var7);
         } finally {
            ;
         }

         label615:
         while(true) {
            int var2;
            while(true) {
               try {
                  var2 = var72.read(var8);
               } catch (Throwable var62) {
                  var10000 = var62;
                  var10001 = false;
                  break label615;
               }

               if (var2 == -1) {
                  try {
                     var68.flush();
                  } catch (Throwable var60) {
                     var10000 = var60;
                     var10001 = false;
                     break label615;
                  }

                  IOUtils.closeQuietly(var72);
                  IOUtils.closeQuietly(var68);
                  return var7;
               }

               try {
                  var68.write(var8, 0, var2);
                  if (this.callback == null) {
                     continue;
                  }
                  break;
               } catch (Throwable var63) {
                  var10000 = var63;
                  var10001 = false;
                  break label615;
               }
            }

            long var3 = (long)var2;

            try {
               Progress.Action var75 = new Progress.Action(this) {
                  final FileConvert this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void call(Progress var1) {
                     this.this$0.onProgress(var1);
                  }
               };
               Progress.changeProgress(var71, var3, var75);
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break;
            }
         }

         Throwable var73 = var10000;
         var74 = var73;
         var70 = var72;
         var6 = var68;
      }

      IOUtils.closeQuietly(var70);
      IOUtils.closeQuietly(var6);
      throw var74;
   }

   public void setCallback(Callback<File> var1) {
      this.callback = var1;
   }
}
