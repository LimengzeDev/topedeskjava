package com.image.crop.widget;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.tpln.view.R.string;

public class Crop {
   public static final int REQUEST_CROP = 6709;
   public static final int REQUEST_PICK = 9162;
   public static final int RESULT_ERROR = 404;
   private Intent cropIntent;

   private Crop(Uri var1, Uri var2) {
      Intent var3 = new Intent();
      this.cropIntent = var3;
      var3.setData(var1);
      this.cropIntent.putExtra("output", var2);
   }

   public static Throwable getError(Intent var0) {
      return (Throwable)var0.getSerializableExtra("error");
   }

   private static Intent getImagePicker() {
      return (new Intent("android.intent.action.GET_CONTENT")).setType("image/*");
   }

   public static Uri getOutput(Intent var0) {
      return (Uri)var0.getParcelableExtra("output");
   }

   public static Crop of(Uri var0, Uri var1) {
      return new Crop(var0, var1);
   }

   public static void pickImage(Activity var0) {
      pickImage(var0, 9162);
   }

   public static void pickImage(Activity var0, int var1) {
      try {
         var0.startActivityForResult(getImagePicker(), var1);
      } catch (ActivityNotFoundException var3) {
         showImagePickerError(var0);
      }

   }

   public static void pickImage(Context var0, Fragment var1) {
      pickImage(var0, var1, 9162);
   }

   public static void pickImage(Context var0, Fragment var1, int var2) {
      try {
         var1.startActivityForResult(getImagePicker(), var2);
      } catch (ActivityNotFoundException var3) {
         showImagePickerError(var0);
      }

   }

   private static void showImagePickerError(Context var0) {
      Toast.makeText(var0.getApplicationContext(), string.crop__pick_error, 0).show();
   }

   public Crop asPng(boolean var1) {
      this.cropIntent.putExtra("as_png", var1);
      return this;
   }

   public Crop asSquare() {
      this.cropIntent.putExtra("aspect_x", 1);
      this.cropIntent.putExtra("aspect_y", 1);
      return this;
   }

   public Intent getIntent(Context var1) {
      this.cropIntent.setClass(var1, CropImageActivity.class);
      return this.cropIntent;
   }

   public void start(Activity var1) {
      this.start(var1, 6709);
   }

   public void start(Activity var1, int var2) {
      var1.startActivityForResult(this.getIntent(var1), var2);
   }

   public void start(Context var1, Fragment var2) {
      this.start(var1, var2, 6709);
   }

   public void start(Context var1, Fragment var2, int var3) {
      var2.startActivityForResult(this.getIntent(var1), var3);
   }

   public Crop withAspect(int var1, int var2) {
      this.cropIntent.putExtra("aspect_x", var1);
      this.cropIntent.putExtra("aspect_y", var2);
      return this;
   }

   public Crop withMaxSize(int var1, int var2) {
      this.cropIntent.putExtra("max_x", var1);
      this.cropIntent.putExtra("max_y", var2);
      return this;
   }

   interface Extra {
      String ASPECT_X = "aspect_x";
      String ASPECT_Y = "aspect_y";
      String AS_PNG = "as_png";
      String ERROR = "error";
      String MAX_X = "max_x";
      String MAX_Y = "max_y";
   }
}
