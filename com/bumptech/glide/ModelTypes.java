package com.bumptech.glide;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.net.URL;

interface ModelTypes<T> {
   T load(Bitmap var1);

   T load(Drawable var1);

   T load(Uri var1);

   T load(File var1);

   T load(Integer var1);

   T load(Object var1);

   T load(String var1);

   @Deprecated
   T load(URL var1);

   T load(byte[] var1);
}
