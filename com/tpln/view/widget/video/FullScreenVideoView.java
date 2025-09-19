package com.tpln.view.widget.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.VideoView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0014R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0015"},
   d2 = {"Lcom/tpln/view/widget/video/FullScreenVideoView;", "Landroid/widget/VideoView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoHeight", "getVideoHeight", "()I", "setVideoHeight", "(I)V", "videoWidth", "getVideoWidth", "setVideoWidth", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FullScreenVideoView extends VideoView {
   public Map<Integer, View> _$_findViewCache;
   private int videoHeight;
   private int videoWidth;

   public FullScreenVideoView(Context var1) {
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public FullScreenVideoView(Context var1, AttributeSet var2) {
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public FullScreenVideoView(Context var1, AttributeSet var2, int var3) {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
   }

   // $FF: synthetic method
   public FullScreenVideoView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public final int getVideoHeight() {
      return this.videoHeight;
   }

   public final int getVideoWidth() {
      return this.videoWidth;
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = VideoView.getDefaultSize(this.videoWidth, var1);
      int var4 = VideoView.getDefaultSize(this.videoHeight, var2);
      int var5 = this.videoWidth;
      var2 = var3;
      var1 = var4;
      if (var5 > 0) {
         int var6 = this.videoHeight;
         var2 = var3;
         var1 = var4;
         if (var6 > 0) {
            if (var5 * var4 > var3 * var6) {
               var1 = var6 * var3 / var5;
               var2 = var3;
            } else {
               var2 = var3;
               var1 = var4;
               if (var5 * var4 < var3 * var6) {
                  var2 = var5 * var4 / var6;
                  var1 = var4;
               }
            }
         }
      }

      this.setMeasuredDimension(var2, var1);
   }

   public final void setVideoHeight(int var1) {
      this.videoHeight = var1;
   }

   public final void setVideoWidth(int var1) {
      this.videoWidth = var1;
   }
}
