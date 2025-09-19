package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import android.widget.TextView;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;

final class AppCompatReceiveContentHelper {
   private static final String EXTRA_INPUT_CONTENT_INFO = "androidx.core.view.extra.INPUT_CONTENT_INFO";
   private static final String LOG_TAG = "ReceiveContent";

   private AppCompatReceiveContentHelper() {
   }

   static InputConnectionCompat.OnCommitContentListener createOnCommitContentListener(View var0) {
      return new InputConnectionCompat.OnCommitContentListener(var0) {
         final View val$view;

         {
            this.val$view = var1;
         }

         public boolean onCommitContent(InputContentInfoCompat var1, int var2, Bundle var3) {
            int var4 = VERSION.SDK_INT;
            boolean var5 = false;
            Bundle var6 = var3;
            if (var4 >= 25) {
               var6 = var3;
               if ((var2 & 1) != 0) {
                  try {
                     var1.requestPermission();
                  } catch (Exception var7) {
                     Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", var7);
                     return false;
                  }

                  InputContentInfo var9 = (InputContentInfo)var1.unwrap();
                  if (var3 == null) {
                     var3 = new Bundle();
                  } else {
                     var3 = new Bundle(var3);
                  }

                  var3.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", var9);
                  var6 = var3;
               }
            }

            ContentInfoCompat var8 = (new ContentInfoCompat.Builder(new ClipData(var1.getDescription(), new ClipData.Item(var1.getContentUri())), 2)).setLinkUri(var1.getLinkUri()).setExtras(var6).build();
            if (ViewCompat.performReceiveContent(this.val$view, var8) == null) {
               var5 = true;
            }

            return var5;
         }
      };
   }

   static boolean maybeHandleDragEventViaPerformReceiveContent(View var0, DragEvent var1) {
      if (VERSION.SDK_INT >= 24 && var1.getLocalState() == null && ViewCompat.getOnReceiveContentMimeTypes(var0) != null) {
         Activity var3 = tryGetActivity(var0);
         if (var3 == null) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Can't handle drop: no activity: view=");
            var4.append(var0);
            Log.i("ReceiveContent", var4.toString());
            return false;
         }

         if (var1.getAction() == 1) {
            return var0 instanceof TextView ^ true;
         }

         if (var1.getAction() == 3) {
            boolean var2;
            if (var0 instanceof TextView) {
               var2 = AppCompatReceiveContentHelper.OnDropApi24Impl.onDropForTextView(var1, (TextView)var0, var3);
            } else {
               var2 = AppCompatReceiveContentHelper.OnDropApi24Impl.onDropForView(var1, var0, var3);
            }

            return var2;
         }
      }

      return false;
   }

   static boolean maybeHandleMenuActionViaPerformReceiveContent(TextView var0, int var1) {
      byte var2 = 0;
      if ((var1 == 16908322 || var1 == 16908337) && ViewCompat.getOnReceiveContentMimeTypes(var0) != null) {
         ClipboardManager var3 = (ClipboardManager)var0.getContext().getSystemService("clipboard");
         ClipData var5;
         if (var3 == null) {
            var5 = null;
         } else {
            var5 = var3.getPrimaryClip();
         }

         if (var5 != null && var5.getItemCount() > 0) {
            ContentInfoCompat.Builder var6 = new ContentInfoCompat.Builder(var5, 1);
            byte var4;
            if (var1 == 16908322) {
               var4 = var2;
            } else {
               var4 = 1;
            }

            ViewCompat.performReceiveContent(var0, var6.setFlags(var4).build());
         }

         return true;
      } else {
         return false;
      }
   }

   static Activity tryGetActivity(View var0) {
      for(Context var1 = var0.getContext(); var1 instanceof ContextWrapper; var1 = ((ContextWrapper)var1).getBaseContext()) {
         if (var1 instanceof Activity) {
            return (Activity)var1;
         }
      }

      return null;
   }

   private static final class OnDropApi24Impl {
      static boolean onDropForTextView(DragEvent var0, TextView var1, Activity var2) {
         var2.requestDragAndDropPermissions(var0);
         int var3 = var1.getOffsetForPosition(var0.getX(), var0.getY());
         var1.beginBatchEdit();

         try {
            Selection.setSelection((Spannable)var1.getText(), var3);
            ContentInfoCompat.Builder var6 = new ContentInfoCompat.Builder(var0.getClipData(), 3);
            ViewCompat.performReceiveContent(var1, var6.build());
         } finally {
            var1.endBatchEdit();
         }

         return true;
      }

      static boolean onDropForView(DragEvent var0, View var1, Activity var2) {
         var2.requestDragAndDropPermissions(var0);
         ViewCompat.performReceiveContent(var1, (new ContentInfoCompat.Builder(var0.getClipData(), 3)).build());
         return true;
      }
   }
}
