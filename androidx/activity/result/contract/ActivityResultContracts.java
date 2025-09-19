package androidx.activity.result.contract;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build.VERSION;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.collection.ArrayMap;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public final class ActivityResultContracts {
   private ActivityResultContracts() {
   }

   public static class CreateDocument extends ActivityResultContract<String, Uri> {
      public Intent createIntent(Context var1, String var2) {
         return (new Intent("android.intent.action.CREATE_DOCUMENT")).setType("*/*").putExtra("android.intent.extra.TITLE", var2);
      }

      public final ActivityResultContract.SynchronousResult<Uri> getSynchronousResult(Context var1, String var2) {
         return null;
      }

      public final Uri parseResult(int var1, Intent var2) {
         return var2 != null && var1 == -1 ? var2.getData() : null;
      }
   }

   public static class GetContent extends ActivityResultContract<String, Uri> {
      public Intent createIntent(Context var1, String var2) {
         return (new Intent("android.intent.action.GET_CONTENT")).addCategory("android.intent.category.OPENABLE").setType(var2);
      }

      public final ActivityResultContract.SynchronousResult<Uri> getSynchronousResult(Context var1, String var2) {
         return null;
      }

      public final Uri parseResult(int var1, Intent var2) {
         return var2 != null && var1 == -1 ? var2.getData() : null;
      }
   }

   public static class GetMultipleContents extends ActivityResultContract<String, List<Uri>> {
      static List<Uri> getClipDataUris(Intent var0) {
         LinkedHashSet var2 = new LinkedHashSet();
         if (var0.getData() != null) {
            var2.add(var0.getData());
         }

         ClipData var3 = var0.getClipData();
         if (var3 == null && var2.isEmpty()) {
            return Collections.emptyList();
         } else {
            if (var3 != null) {
               for(int var1 = 0; var1 < var3.getItemCount(); ++var1) {
                  Uri var4 = var3.getItemAt(var1).getUri();
                  if (var4 != null) {
                     var2.add(var4);
                  }
               }
            }

            return new ArrayList(var2);
         }
      }

      public Intent createIntent(Context var1, String var2) {
         return (new Intent("android.intent.action.GET_CONTENT")).addCategory("android.intent.category.OPENABLE").setType(var2).putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
      }

      public final ActivityResultContract.SynchronousResult<List<Uri>> getSynchronousResult(Context var1, String var2) {
         return null;
      }

      public final List<Uri> parseResult(int var1, Intent var2) {
         return var2 != null && var1 == -1 ? getClipDataUris(var2) : Collections.emptyList();
      }
   }

   public static class OpenDocument extends ActivityResultContract<String[], Uri> {
      public Intent createIntent(Context var1, String[] var2) {
         return (new Intent("android.intent.action.OPEN_DOCUMENT")).putExtra("android.intent.extra.MIME_TYPES", var2).setType("*/*");
      }

      public final ActivityResultContract.SynchronousResult<Uri> getSynchronousResult(Context var1, String[] var2) {
         return null;
      }

      public final Uri parseResult(int var1, Intent var2) {
         return var2 != null && var1 == -1 ? var2.getData() : null;
      }
   }

   public static class OpenDocumentTree extends ActivityResultContract<Uri, Uri> {
      public Intent createIntent(Context var1, Uri var2) {
         Intent var3 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
         if (VERSION.SDK_INT >= 26 && var2 != null) {
            var3.putExtra("android.provider.extra.INITIAL_URI", var2);
         }

         return var3;
      }

      public final ActivityResultContract.SynchronousResult<Uri> getSynchronousResult(Context var1, Uri var2) {
         return null;
      }

      public final Uri parseResult(int var1, Intent var2) {
         return var2 != null && var1 == -1 ? var2.getData() : null;
      }
   }

   public static class OpenMultipleDocuments extends ActivityResultContract<String[], List<Uri>> {
      public Intent createIntent(Context var1, String[] var2) {
         return (new Intent("android.intent.action.OPEN_DOCUMENT")).putExtra("android.intent.extra.MIME_TYPES", var2).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
      }

      public final ActivityResultContract.SynchronousResult<List<Uri>> getSynchronousResult(Context var1, String[] var2) {
         return null;
      }

      public final List<Uri> parseResult(int var1, Intent var2) {
         return var1 == -1 && var2 != null ? ActivityResultContracts.GetMultipleContents.getClipDataUris(var2) : Collections.emptyList();
      }
   }

   public static final class PickContact extends ActivityResultContract<Void, Uri> {
      public Intent createIntent(Context var1, Void var2) {
         return (new Intent("android.intent.action.PICK")).setType("vnd.android.cursor.dir/contact");
      }

      public Uri parseResult(int var1, Intent var2) {
         return var2 != null && var1 == -1 ? var2.getData() : null;
      }
   }

   public static final class RequestMultiplePermissions extends ActivityResultContract<String[], Map<String, Boolean>> {
      public static final String ACTION_REQUEST_PERMISSIONS = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS";
      public static final String EXTRA_PERMISSIONS = "androidx.activity.result.contract.extra.PERMISSIONS";
      public static final String EXTRA_PERMISSION_GRANT_RESULTS = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";

      static Intent createIntent(String[] var0) {
         return (new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS")).putExtra("androidx.activity.result.contract.extra.PERMISSIONS", var0);
      }

      public Intent createIntent(Context var1, String[] var2) {
         return createIntent(var2);
      }

      public ActivityResultContract.SynchronousResult<Map<String, Boolean>> getSynchronousResult(Context var1, String[] var2) {
         if (var2 != null && var2.length != 0) {
            ArrayMap var7 = new ArrayMap();
            int var5 = var2.length;
            int var3 = 0;

            boolean var4;
            for(var4 = true; var3 < var5; ++var3) {
               String var8 = var2[var3];
               boolean var6;
               if (ContextCompat.checkSelfPermission(var1, var8) == 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               var7.put(var8, var6);
               if (!var6) {
                  var4 = false;
               }
            }

            if (var4) {
               return new ActivityResultContract.SynchronousResult(var7);
            } else {
               return null;
            }
         } else {
            return new ActivityResultContract.SynchronousResult(Collections.emptyMap());
         }
      }

      public Map<String, Boolean> parseResult(int var1, Intent var2) {
         if (var1 != -1) {
            return Collections.emptyMap();
         } else if (var2 == null) {
            return Collections.emptyMap();
         } else {
            String[] var5 = var2.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] var7 = var2.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (var7 != null && var5 != null) {
               HashMap var8 = new HashMap();
               int var3 = var5.length;

               for(var1 = 0; var1 < var3; ++var1) {
                  String var6 = var5[var1];
                  boolean var4;
                  if (var7[var1] == 0) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  var8.put(var6, var4);
               }

               return var8;
            } else {
               return Collections.emptyMap();
            }
         }
      }
   }

   public static final class RequestPermission extends ActivityResultContract<String, Boolean> {
      public Intent createIntent(Context var1, String var2) {
         return ActivityResultContracts.RequestMultiplePermissions.createIntent(new String[]{var2});
      }

      public ActivityResultContract.SynchronousResult<Boolean> getSynchronousResult(Context var1, String var2) {
         if (var2 == null) {
            return new ActivityResultContract.SynchronousResult(false);
         } else {
            return ContextCompat.checkSelfPermission(var1, var2) == 0 ? new ActivityResultContract.SynchronousResult(true) : null;
         }
      }

      public Boolean parseResult(int var1, Intent var2) {
         boolean var3 = false;
         if (var2 != null && var1 == -1) {
            int[] var4 = var2.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (var4 != null && var4.length != 0) {
               if (var4[0] == 0) {
                  var3 = true;
               }

               return var3;
            }
         }

         return false;
      }
   }

   public static final class StartActivityForResult extends ActivityResultContract<Intent, ActivityResult> {
      public static final String EXTRA_ACTIVITY_OPTIONS_BUNDLE = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";

      public Intent createIntent(Context var1, Intent var2) {
         return var2;
      }

      public ActivityResult parseResult(int var1, Intent var2) {
         return new ActivityResult(var1, var2);
      }
   }

   public static final class StartIntentSenderForResult extends ActivityResultContract<IntentSenderRequest, ActivityResult> {
      public static final String ACTION_INTENT_SENDER_REQUEST = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST";
      public static final String EXTRA_INTENT_SENDER_REQUEST = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST";
      public static final String EXTRA_SEND_INTENT_EXCEPTION = "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION";

      public Intent createIntent(Context var1, IntentSenderRequest var2) {
         return (new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST")).putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", var2);
      }

      public ActivityResult parseResult(int var1, Intent var2) {
         return new ActivityResult(var1, var2);
      }
   }

   public static class TakePicture extends ActivityResultContract<Uri, Boolean> {
      public Intent createIntent(Context var1, Uri var2) {
         return (new Intent("android.media.action.IMAGE_CAPTURE")).putExtra("output", var2);
      }

      public final ActivityResultContract.SynchronousResult<Boolean> getSynchronousResult(Context var1, Uri var2) {
         return null;
      }

      public final Boolean parseResult(int var1, Intent var2) {
         boolean var3;
         if (var1 == -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   public static class TakePicturePreview extends ActivityResultContract<Void, Bitmap> {
      public Intent createIntent(Context var1, Void var2) {
         return new Intent("android.media.action.IMAGE_CAPTURE");
      }

      public final ActivityResultContract.SynchronousResult<Bitmap> getSynchronousResult(Context var1, Void var2) {
         return null;
      }

      public final Bitmap parseResult(int var1, Intent var2) {
         return var2 != null && var1 == -1 ? (Bitmap)var2.getParcelableExtra("data") : null;
      }
   }

   public static class TakeVideo extends ActivityResultContract<Uri, Bitmap> {
      public Intent createIntent(Context var1, Uri var2) {
         return (new Intent("android.media.action.VIDEO_CAPTURE")).putExtra("output", var2);
      }

      public final ActivityResultContract.SynchronousResult<Bitmap> getSynchronousResult(Context var1, Uri var2) {
         return null;
      }

      public final Bitmap parseResult(int var1, Intent var2) {
         return var2 != null && var1 == -1 ? (Bitmap)var2.getParcelableExtra("data") : null;
      }
   }
}
