package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"},
   d2 = {"Lcom/opensource/svgaplayer/bitmap/SVGABitmapByteArrayDecoder;", "Lcom/opensource/svgaplayer/bitmap/SVGABitmapDecoder;", "", "()V", "onDecode", "Landroid/graphics/Bitmap;", "data", "ops", "Landroid/graphics/BitmapFactory$Options;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGABitmapByteArrayDecoder extends SVGABitmapDecoder<byte[]> {
   public static final SVGABitmapByteArrayDecoder INSTANCE = new SVGABitmapByteArrayDecoder();

   private SVGABitmapByteArrayDecoder() {
   }

   public Bitmap onDecode(byte[] var1, BitmapFactory.Options var2) {
      Intrinsics.checkNotNullParameter(var1, "data");
      Intrinsics.checkNotNullParameter(var2, "ops");
      return BitmapFactory.decodeByteArray(var1, 0, var1.length, var2);
   }
}
