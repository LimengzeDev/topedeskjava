package com.tpln.view.widget.note;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.R;
import com.tpln.view.databinding.PersonalDaythinkDetailItemDetailHeaderBinding;
import com.tpln.view.databinding.PersonalLetterItemWriteRecordBinding;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J$\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0007H\u0002J\u001a\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011H\u0002J\u0006\u0010\u001c\u001a\u00020\u000fJ\u0010\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/tpln/view/widget/note/RichTextScrollView;", "Landroid/widget/ScrollView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "allLayout", "Landroid/widget/LinearLayout;", "inflater", "Landroid/view/LayoutInflater;", "viewTag", "clearRecordPlay", "", "path", "", "createHeaderTitle", "title", "createTime", "wordNum", "createRecordLayout", "recordPath", "totalTime", "", "createTextView", "text", "onPause", "setData", "o", "", "Companion", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class RichTextScrollView extends ScrollView {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final int RECORD_TYPE_BEFORE = 10;
   private static final int RECORD_TYPE_ING = 11;
   private static final int RECORD_TYPE_PAUSE = 12;
   private static final String TAG = "RichTextScrollView";
   public Map<Integer, View> _$_findViewCache;
   private final LinearLayout allLayout;
   private final LayoutInflater inflater;
   private int viewTag;

   // $FF: synthetic method
   public static void $r8$lambda$K_oSmcakLY7ijVL0XQ8iW_W3VDo/* $FF was: $r8$lambda$K_oSmcakLY7ijVL0XQ8iW-W3VDo*/(PersonalLetterItemWriteRecordBinding var0, RichTextScrollView var1, View var2) {
      createRecordLayout$lambda-2(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$bMlx_z4Ynd6luIuM_DIDa_MTIgY/* $FF was: $r8$lambda$bMlx_z4Ynd6luIuM-DIDa-MTIgY*/(PersonalLetterItemWriteRecordBinding var0, int var1, Chronometer var2) {
      createRecordLayout$lambda-1(var0, var1, var2);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$jdMLkBIWetr8uC_TjoUSUgUXqxI/* $FF was: $r8$lambda$jdMLkBIWetr8uC-TjoUSUgUXqxI*/(View var0, MotionEvent var1) {
      return createRecordLayout$lambda-0(var0, var1);
   }

   public RichTextScrollView(Context var1) {
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public RichTextScrollView(Context var1, AttributeSet var2) {
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public RichTextScrollView(Context var1, AttributeSet var2, int var3) {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      LayoutInflater var5 = LayoutInflater.from(var1);
      Intrinsics.checkNotNullExpressionValue(var5, "from(context)");
      this.inflater = var5;
      LinearLayout var4 = new LinearLayout(var1);
      this.allLayout = var4;
      var4.setOrientation(1);
      FrameLayout.LayoutParams var6 = new FrameLayout.LayoutParams(-1, -2);
      this.addView((View)var4, (ViewGroup.LayoutParams)var6);
   }

   // $FF: synthetic method
   public RichTextScrollView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void clearRecordPlay(String var1) {
      int var3 = this.allLayout.getChildCount();

      for(int var2 = 0; var2 < var3; ++var2) {
         View var4 = this.allLayout.getChildAt(var2);
         Object var5 = var4.getTag(R.id.type);
         Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Int");
         if ((Integer)var5 == 2) {
            var5 = var4.getTag(R.id.path);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.String");
            if (!Intrinsics.areEqual((Object)((String)var5), (Object)var1)) {
               PersonalLetterItemWriteRecordBinding var6 = (PersonalLetterItemWriteRecordBinding)DataBindingUtil.findBinding(var4);
               if (var6 != null) {
                  var6.tvStartTime.stop();
                  var6.llRecordControl.setTag(R.id.type, 10);
                  var6.llRecordControl.setSelected(false);
                  var6.ivRecordControl.setSelected(false);
                  var6.tvStartTime.setTag(0);
                  var6.seekBar.setProgress(0);
               }
            }
         }
      }

   }

   private final void createHeaderTitle(String var1, String var2, int var3) {
      ViewDataBinding var4 = DataBindingUtil.inflate(this.inflater, R.layout.personal_daythink_detail_item_detail_header, (ViewGroup)null, false);
      Intrinsics.checkNotNullExpressionValue(var4, "inflate(\n            inf…          false\n        )");
      PersonalDaythinkDetailItemDetailHeaderBinding var7 = (PersonalDaythinkDetailItemDetailHeaderBinding)var4;
      CharSequence var5 = (CharSequence)var1;
      if (TextUtils.isEmpty(var5)) {
         var7.tvTitle.setVisibility(8);
      } else {
         var7.tvTitle.setVisibility(0);
         var7.tvTitle.setText(var5);
      }

      var7.modifyTimeTv.setText((CharSequence)this.getContext().getString(R.string.personal_daythink_recent_changes, new Object[]{var2}));
      View var6 = var7.getRoot();
      Intrinsics.checkNotNullExpressionValue(var6, "binding.getRoot()");
      var6.setTag(R.id.type, 4);
      this.allLayout.addView(var6);
   }

   private final void createRecordLayout(String var1, long var2) {
      ViewDataBinding var6 = DataBindingUtil.inflate(this.inflater, R.layout.personal_letter_item_write_record, (ViewGroup)null, false);
      Intrinsics.checkNotNullExpressionValue(var6, "inflate(\n            inf…          false\n        )");
      PersonalLetterItemWriteRecordBinding var9 = (PersonalLetterItemWriteRecordBinding)var6;
      var9.tvEndTime.setBase(SystemClock.elapsedRealtime() - var2);
      var9.relRecordContent.setTag(R.id.type, 2);
      var9.relRecordContent.setTag(R.id.tv_end_time, var2);
      var9.relRecordContent.setTag(R.id.path, var1);
      var9.llRecordControl.setTag(R.id.type, 10);
      var9.llRecordDelete.setVisibility(8);
      RelativeLayout var7 = var9.relRecordContent;
      int var5 = R.id.bean;
      int var4 = this.viewTag + 1;
      this.viewTag = var4;
      var7.setTag(var5, var4);
      var4 = (int)var2;
      var9.seekBar.setMax(var4);
      var9.seekBar.setOnTouchListener(RichTextScrollView$$ExternalSyntheticLambda1.INSTANCE);
      var9.tvStartTime.setOnChronometerTickListener(new RichTextScrollView$$ExternalSyntheticLambda2(var9, var4));
      var9.setListener(new RichTextScrollView$$ExternalSyntheticLambda0(var9, this));
      ViewGroup.MarginLayoutParams var8 = new ViewGroup.MarginLayoutParams(-2, -2);
      var8.setMargins(0, 14, 0, 0);
      this.allLayout.addView(var9.getRoot(), (ViewGroup.LayoutParams)var8);
   }

   private static final boolean createRecordLayout$lambda_0/* $FF was: createRecordLayout$lambda-0*/(View var0, MotionEvent var1) {
      return true;
   }

   private static final void createRecordLayout$lambda_1/* $FF was: createRecordLayout$lambda-1*/(PersonalLetterItemWriteRecordBinding var0, int var1, Chronometer var2) {
      Intrinsics.checkNotNullParameter(var0, "$recordBinding");
      int var3 = (int)(SystemClock.elapsedRealtime() - var2.getBase());
      var0.seekBar.setProgress(var3);
      if (var3 >= var1) {
         var2.stop();
         var0.llRecordControl.setTag(R.id.type, 10);
         var0.llRecordControl.setSelected(false);
         var0.ivRecordControl.setSelected(false);
         var0.seekBar.setProgress(0);
         var0.tvStartTime.setTag(0);
         var0.tvStartTime.setBase(SystemClock.elapsedRealtime());
      }

   }

   private static final void createRecordLayout$lambda_2/* $FF was: createRecordLayout$lambda-2*/(PersonalLetterItemWriteRecordBinding var0, RichTextScrollView var1, View var2) {
      Intrinsics.checkNotNullParameter(var0, "$recordBinding");
      Intrinsics.checkNotNullParameter(var1, "this$0");
      int var3 = var2.getId();
      Object var10 = var0.relRecordContent.getTag(R.id.path);
      NullPointerException var12;
      if (var10 != null) {
         String var11 = (String)var10;
         if (var3 == R.id.ll_record_control) {
            var1.clearRecordPlay(var11);
            Object var13 = var2.getTag(R.id.type);
            if (var13 == null) {
               var12 = new NullPointerException("null cannot be cast to non-null type kotlin.Int");
               SensorsDataAutoTrackHelper.trackViewOnClick(var2);
               throw var12;
            }

            int var4 = (Integer)var13;
            byte var14 = 11;
            if (var4 != 10) {
               long var5;
               if (var4 != 11) {
                  var13 = var0.tvStartTime.getTag();
                  if (var13 == null) {
                     var12 = new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                     SensorsDataAutoTrackHelper.trackViewOnClick(var2);
                     throw var12;
                  }

                  var5 = (Long)var13;
                  var0.tvStartTime.setBase(SystemClock.elapsedRealtime() - var5);
                  var0.tvStartTime.start();
                  MediaPlayerHelper.INSTANCE.continueMediaPlayer();
               } else {
                  long var7 = SystemClock.elapsedRealtime();
                  var5 = var0.tvStartTime.getBase();
                  var0.tvStartTime.setTag(var7 - var5);
                  var0.tvStartTime.stop();
                  MediaPlayerHelper.INSTANCE.pauseMediaediaPlayer();
                  var14 = 12;
               }
            } else {
               var0.tvStartTime.setBase(SystemClock.elapsedRealtime());
               var0.tvStartTime.start();
               MediaPlayerHelper.INSTANCE.startMediaPlayer((String)var11, (Object)null);
            }

            var2.setTag(R.id.type, Integer.valueOf(var14));
            boolean var9 = var2.isSelected() ^ true;
            var0.ivRecordControl.setSelected(var9);
            var2.setSelected(var9);
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
      } else {
         var12 = new NullPointerException("null cannot be cast to non-null type kotlin.String");
         SensorsDataAutoTrackHelper.trackViewOnClick(var2);
         throw var12;
      }
   }

   private final void createTextView(String var1) {
      View var2 = this.inflater.inflate(R.layout.personal_daythink_detail_rich_text, (ViewGroup)null);
      Objects.requireNonNull(var2, "null cannot be cast to non-null type android.widget.TextView");
      TextView var4 = (TextView)var2;
      StringCompanionObject var3 = StringCompanionObject.INSTANCE;
      var1 = String.format(" %s", Arrays.copyOf(new Object[]{var1}, 1));
      Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
      var4.setText((CharSequence)var1);
      var4.setTag(R.id.type, 0);
      this.allLayout.addView((View)var4);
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

   public final void onPause() {
      int var2 = this.allLayout.getChildCount();

      for(int var1 = 0; var1 < var2; ++var1) {
         View var8 = this.allLayout.getChildAt(var1);
         Object var7 = var8.getTag(R.id.type);
         Objects.requireNonNull(var7, "null cannot be cast to non-null type kotlin.Int");
         if ((Integer)var7 == 2) {
            PersonalLetterItemWriteRecordBinding var9 = (PersonalLetterItemWriteRecordBinding)DataBindingUtil.findBinding(var8);
            if (var9 != null) {
               Object var10 = var9.llRecordControl.getTag(R.id.type);
               Objects.requireNonNull(var10, "null cannot be cast to non-null type kotlin.Int");
               if ((Integer)var10 == 11) {
                  long var3 = SystemClock.elapsedRealtime();
                  long var5 = var9.tvStartTime.getBase();
                  var9.tvStartTime.setTag(var3 - var5);
                  var9.tvStartTime.stop();
                  MediaPlayerHelper.INSTANCE.pauseMediaediaPlayer();
                  var9.ivRecordControl.setSelected(false);
                  var9.llRecordControl.setTag(R.id.type, 12);
               }
            }
         }
      }

   }

   public final void setData(Object var1) {
      boolean var5 = var1 instanceof NoteDetailBean;
      if (var5) {
         NoteDetailBean var7;
         if (var5) {
            var7 = (NoteDetailBean)var1;
         } else {
            var7 = null;
         }

         if (var7 != null) {
            this.allLayout.removeAllViews();
            this.invalidate();
            this.createHeaderTitle(var7.getTitle(), var7.getUpdateTime(), var7.getWordNum());
            List var6 = var7.getContent();
            if (var6 != null) {
               int var2 = 0;

               for(int var3 = var6.size(); var2 < var3; ++var2) {
                  NoteDetailBean.ContentBean var8 = (NoteDetailBean.ContentBean)var6.get(var2);
                  int var4 = var8.getType();
                  if (var4 != 0) {
                     if (var4 == 2) {
                        this.createRecordLayout(var8.getContent(), var8.getSecond());
                     }
                  } else {
                     this.createTextView(var8.getContent());
                  }
               }
            }
         }
      }

   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"},
      d2 = {"Lcom/tpln/view/widget/note/RichTextScrollView$Companion;", "", "()V", "RECORD_TYPE_BEFORE", "", "RECORD_TYPE_ING", "RECORD_TYPE_PAUSE", "TAG", "", "kotlin.jvm.PlatformType", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
