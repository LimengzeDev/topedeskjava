package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
   public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new zaa();
   private final int mType;
   private final int zalf;
   private ParcelFileDescriptor zalg;
   private Bitmap zalh;
   private boolean zali;
   private File zalj;

   BitmapTeleporter(int var1, ParcelFileDescriptor var2, int var3) {
      this.zalf = var1;
      this.zalg = var2;
      this.mType = var3;
      this.zalh = null;
      this.zali = false;
   }

   public BitmapTeleporter(Bitmap var1) {
      this.zalf = 1;
      this.zalg = null;
      this.mType = 0;
      this.zalh = var1;
      this.zali = true;
   }

   private static void zaa(Closeable var0) {
      try {
         var0.close();
      } catch (IOException var1) {
         Log.w("BitmapTeleporter", "Could not close stream", var1);
      }
   }

   private final FileOutputStream zabz() {
      File var1 = this.zalj;
      if (var1 != null) {
         try {
            var1 = File.createTempFile("teleporter", ".tmp", var1);
         } catch (IOException var4) {
            throw new IllegalStateException("Could not create temporary file", var4);
         }

         FileOutputStream var2;
         try {
            var2 = new FileOutputStream(var1);
            this.zalg = ParcelFileDescriptor.open(var1, 268435456);
         } catch (FileNotFoundException var3) {
            throw new IllegalStateException("Temporary file is somehow already deleted");
         }

         var1.delete();
         return var2;
      } else {
         throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
      }
   }

   public Bitmap get() {
      if (!this.zali) {
         DataInputStream var3 = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.zalg));

         int var1;
         int var2;
         byte[] var5;
         Bitmap.Config var11;
         try {
            var5 = new byte[var3.readInt()];
            var2 = var3.readInt();
            var1 = var3.readInt();
            var11 = Config.valueOf(var3.readUTF());
            var3.read(var5);
         } catch (IOException var8) {
            IllegalStateException var4 = new IllegalStateException("Could not read from parcel file descriptor", var8);
            throw var4;
         } finally {
            zaa(var3);
         }

         ByteBuffer var10 = ByteBuffer.wrap(var5);
         Bitmap var12 = Bitmap.createBitmap(var2, var1, var11);
         var12.copyPixelsFromBuffer(var10);
         this.zalh = var12;
         this.zali = true;
      }

      return this.zalh;
   }

   public void release() {
      if (!this.zali) {
         try {
            this.zalg.close();
            return;
         } catch (IOException var2) {
            Log.w("BitmapTeleporter", "Could not close PFD", var2);
         }
      }

   }

   public void setTempDir(File var1) {
      Objects.requireNonNull(var1, "Cannot set null temp directory");
      this.zalj = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      if (this.zalg == null) {
         Bitmap var5 = this.zalh;
         ByteBuffer var4 = ByteBuffer.allocate(var5.getRowBytes() * var5.getHeight());
         var5.copyPixelsToBuffer(var4);
         byte[] var6 = var4.array();
         DataOutputStream var11 = new DataOutputStream(new BufferedOutputStream(this.zabz()));

         try {
            var11.writeInt(var6.length);
            var11.writeInt(var5.getWidth());
            var11.writeInt(var5.getHeight());
            var11.writeUTF(var5.getConfig().toString());
            var11.write(var6);
         } catch (IOException var9) {
            IllegalStateException var12 = new IllegalStateException("Could not write into unlinked file", var9);
            throw var12;
         } finally {
            zaa(var11);
         }
      }

      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeParcelable(var1, 2, this.zalg, var2 | 1, false);
      SafeParcelWriter.writeInt(var1, 3, this.mType);
      SafeParcelWriter.finishObjectHeader(var1, var3);
      this.zalg = null;
   }
}
