package com.tpln.verification.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.Gson;
import com.tpln.core.utils.L;
import com.tpln.verification.R;
import com.tpln.verification.model.Point;
import com.tpln.verification.utils.DisplayUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001*B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u001aJ\b\u0010\u001e\u001a\u00020\u001aH\u0002J\b\u0010\u001f\u001a\u00020\u001aH\u0002J\u0006\u0010 \u001a\u00020\u001aJ\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0006\u0010#\u001a\u00020\u001aJ\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&H\u0002J\u000e\u0010'\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\tJ\u000e\u0010(\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010)\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0013R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"},
   d2 = {"Lcom/tpln/verification/widget/WordImageView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cover", "Landroid/graphics/Bitmap;", "flashTime", "mList", "", "Lcom/tpln/verification/model/Point;", "size", "wordListenner", "Lcom/tpln/verification/widget/WordImageView$WordListenner;", "word_fl_content", "word_iv_cover", "Landroid/widget/ImageView;", "word_v_flash", "Landroid/view/View;", "addTextView", "", "event", "Landroid/view/MotionEvent;", "fail", "flashShowAnime", "init", "ok", "onTouchEvent", "", "reset", "setLocation", "cover_wph", "", "setSize", "setUp", "setWordListenner", "WordListenner", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class WordImageView extends FrameLayout {
   private Bitmap cover;
   private final int flashTime;
   private final List<Point> mList;
   private int size;
   private WordListenner wordListenner;
   private FrameLayout word_fl_content;
   private ImageView word_iv_cover;
   private View word_v_flash;

   // $FF: synthetic method
   public static void $r8$lambda$2IV_VC_G_v2EAlu5Q4OLJFjV6Hw/* $FF was: $r8$lambda$2IV-VC_G_v2EAlu5Q4OLJFjV6Hw*/(WordImageView var0, float var1) {
      setLocation$lambda-0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$F0g91i3j9ln21Je_XBdFhFjHyF0(WordImageView var0) {
      ok$lambda-1(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$m7aAT9WzDC9RW7QciEheWbxl_JY(WordImageView var0) {
      fail$lambda-2(var0);
   }

   public WordImageView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.flashTime = 800;
      this.mList = (List)(new ArrayList());
      this.init();
   }

   public WordImageView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      super(var1, var2);
      this.flashTime = 800;
      this.mList = (List)(new ArrayList());
      this.init();
   }

   public WordImageView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      super(var1, var2, var3);
      this.flashTime = 800;
      this.mList = (List)(new ArrayList());
      this.init();
   }

   private final void addTextView(MotionEvent var1) {
      TextView var3 = new TextView(this.getContext());
      DisplayUtil var4 = DisplayUtil.INSTANCE;
      Context var5 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var5, "context");
      int var2 = var4.dip2px(var5, 20.0F);
      DisplayUtil var10 = DisplayUtil.INSTANCE;
      Context var7 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var7, "context");
      var3.setLayoutParams((ViewGroup.LayoutParams)(new FrameLayout.LayoutParams(var2, var10.dip2px(var7, 20.0F))));
      var3.setGravity(17);
      var3.setText((CharSequence)String.valueOf(this.mList.size()));
      var3.setTextColor(-1);
      var3.setBackground(this.getResources().getDrawable(R.drawable.shape_dot_bg));
      ViewGroup.LayoutParams var8 = var3.getLayoutParams();
      Objects.requireNonNull(var8, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
      ViewGroup.MarginLayoutParams var9 = (ViewGroup.MarginLayoutParams)var8;
      var9.leftMargin = (int)var1.getX() - 10;
      var9.topMargin = (int)var1.getY() - 10;
      FrameLayout var6 = this.word_fl_content;
      Intrinsics.checkNotNull(var6);
      var6.addView((View)var3);
   }

   private static final void fail$lambda_2/* $FF was: fail$lambda-2*/(WordImageView var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.reset();
   }

   private final void flashShowAnime() {
      TranslateAnimation var1 = new TranslateAnimation(1, 1.0F, 1, -1.0F, 1, 0.0F, 1, 0.0F);
      var1.setDuration((long)this.flashTime);
      View var2 = this.word_v_flash;
      Intrinsics.checkNotNull(var2);
      var2.setAnimation((Animation)var1);
      var2 = this.word_v_flash;
      Intrinsics.checkNotNull(var2);
      var2.setVisibility(0);
      var1.setAnimationListener((Animation.AnimationListener)(new Animation.AnimationListener(this) {
         final WordImageView this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animation var1) {
            Intrinsics.checkNotNullParameter(var1, "animation");
            View var2 = this.this$0.word_v_flash;
            Intrinsics.checkNotNull(var2);
            var2.setVisibility(8);
         }

         public void onAnimationRepeat(Animation var1) {
            Intrinsics.checkNotNullParameter(var1, "animation");
         }

         public void onAnimationStart(Animation var1) {
            Intrinsics.checkNotNullParameter(var1, "animation");
         }
      }));
   }

   private final void init() {
      View var1 = View.inflate(this.getContext(), R.layout.word_view, (ViewGroup)this);
      this.word_fl_content = (FrameLayout)var1.findViewById(R.id.word_fl_content);
      this.word_iv_cover = (ImageView)var1.findViewById(R.id.word_iv_cover);
      this.word_v_flash = var1.findViewById(R.id.word_v_flash);
   }

   private static final void ok$lambda_1/* $FF was: ok$lambda-1*/(WordImageView var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.reset();
   }

   private final void setLocation(float var1) {
      this.post(new WordImageView$$ExternalSyntheticLambda2(this, var1));
   }

   private static final void setLocation$lambda_0/* $FF was: setLocation$lambda-0*/(WordImageView var0, float var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      FrameLayout var4 = var0.word_fl_content;
      Intrinsics.checkNotNull(var4);
      int var2 = var4.getMeasuredWidth();
      int var3 = (int)((float)var2 / var1);
      var4 = var0.word_fl_content;
      Intrinsics.checkNotNull(var4);
      ViewGroup.LayoutParams var6 = var4.getLayoutParams();
      var6.width = var2;
      var6.height = var3;
      FrameLayout var5 = var0.word_fl_content;
      Intrinsics.checkNotNull(var5);
      var5.setLayoutParams(var6);
   }

   public void _$_clearFindViewByIdCache() {
   }

   public final void fail() {
      Handler var1 = this.getHandler();
      if (var1 != null) {
         var1.postDelayed(new WordImageView$$ExternalSyntheticLambda1(this), 1000L);
      }

   }

   public final void ok() {
      this.flashShowAnime();
      Handler var1 = this.getHandler();
      if (var1 != null) {
         var1.postDelayed(new WordImageView$$ExternalSyntheticLambda0(this), 1000L);
      }

   }

   public boolean onTouchEvent(MotionEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      if (var1.getAction() == 0) {
         --this.size;
         List var5 = this.mList;
         DisplayUtil var7 = DisplayUtil.INSTANCE;
         Context var6 = this.getContext();
         Intrinsics.checkNotNullExpressionValue(var6, "context");
         double var2 = (double)var7.px2dip(var6, var1.getX());
         DisplayUtil var10 = DisplayUtil.INSTANCE;
         Context var11 = this.getContext();
         Intrinsics.checkNotNullExpressionValue(var11, "context");
         var5.add(new Point(var2, (double)var10.px2dip(var11, var1.getY())));
         int var4 = this.size;
         if (var4 > 0) {
            this.addTextView(var1);
         } else if (var4 == 0) {
            this.addTextView(var1);
            WordListenner var9 = this.wordListenner;
            if (var9 != null) {
               Intrinsics.checkNotNull(var9);
               String var8 = (new Gson()).toJson(this.mList);
               Intrinsics.checkNotNullExpressionValue(var8, "Gson().toJson(mList)");
               var9.onWordClick(var8);
            }

            L.d(Intrinsics.stringPlus("Gson().toJson(mList)", (new Gson()).toJson(this.mList)));
         }
      }

      return true;
   }

   public final void reset() {
      View var1 = this.word_v_flash;
      Intrinsics.checkNotNull(var1);
      var1.setVisibility(8);
      this.mList.clear();
      FrameLayout var2 = this.word_fl_content;
      Intrinsics.checkNotNull(var2);
      var2.removeAllViews();
      var2 = this.word_fl_content;
      Intrinsics.checkNotNull(var2);
      var2.addView((View)this.word_iv_cover);
      var2 = this.word_fl_content;
      Intrinsics.checkNotNull(var2);
      var2.addView(this.word_v_flash);
   }

   public final void setSize(int var1) {
      this.size = var1;
   }

   public final void setUp(Bitmap var1) {
      Intrinsics.checkNotNullParameter(var1, "cover");
      this.cover = var1;
      int var2 = var1.getWidth();
      int var3 = var1.getHeight();
      ImageView var4 = this.word_iv_cover;
      Intrinsics.checkNotNull(var4);
      ViewGroup.LayoutParams var10 = var4.getLayoutParams();
      DisplayUtil var6 = DisplayUtil.INSTANCE;
      Context var5 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var5, "context");
      var10.width = var6.dip2px(var5, (float)var2);
      DisplayUtil var7 = DisplayUtil.INSTANCE;
      Context var9 = this.getContext();
      Intrinsics.checkNotNullExpressionValue(var9, "context");
      var10.height = var7.dip2px(var9, (float)var3);
      ImageView var8 = this.word_iv_cover;
      Intrinsics.checkNotNull(var8);
      var8.setLayoutParams(var10);
      var4 = this.word_iv_cover;
      Intrinsics.checkNotNull(var4);
      var4.setImageBitmap(var1);
      this.setLocation((float)var1.getWidth() * 1.0F / (float)var1.getHeight());
   }

   public final void setWordListenner(WordListenner var1) {
      Intrinsics.checkNotNullParameter(var1, "wordListenner");
      this.wordListenner = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"},
      d2 = {"Lcom/tpln/verification/widget/WordImageView$WordListenner;", "", "onWordClick", "", "cryptedStr", "", "verification_release"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   public interface WordListenner {
      void onWordClick(String var1);
   }
}
