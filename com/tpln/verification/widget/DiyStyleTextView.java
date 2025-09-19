package com.tpln.verification.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/tpln/verification/widget/DiyStyleTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "color", "", "colorRegex", "", "indexArr", "", "strArr", "setColorRegex", "setText", "", "text", "", "type", "Landroid/widget/TextView$BufferType;", "setTextStyle", "flag", "", "TextViewClickSpan", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class DiyStyleTextView extends AppCompatTextView {
   private int color;
   private String colorRegex;
   private final List<Integer> indexArr;
   private final List<String> strArr;

   public DiyStyleTextView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super(var1);
      this.colorRegex = "";
      this.indexArr = (List)(new ArrayList());
      this.strArr = (List)(new ArrayList());
   }

   public DiyStyleTextView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "attrs");
      super(var1, var2);
      this.colorRegex = "";
      this.indexArr = (List)(new ArrayList());
      this.strArr = (List)(new ArrayList());
   }

   public void _$_clearFindViewByIdCache() {
   }

   public final DiyStyleTextView setColorRegex(String var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "colorRegex");
      this.setMovementMethod(LinkMovementMethod.getInstance());
      this.colorRegex = var1;
      this.color = var2;
      return this;
   }

   public void setText(CharSequence var1, TextView.BufferType var2) {
      Intrinsics.checkNotNullParameter(var1, "text");
      Intrinsics.checkNotNullParameter(var2, "type");
      super.setText(this.setTextStyle(var1, false), var2);
   }

   public final CharSequence setTextStyle(CharSequence var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "text");
      if (TextUtils.isEmpty(var1)) {
         if (var2) {
            super.setText(var1);
         }

         return var1;
      } else {
         SpannableStringBuilder var7 = new SpannableStringBuilder(var1);
         if (!TextUtils.isEmpty((CharSequence)this.colorRegex)) {
            this.indexArr.clear();
            this.strArr.clear();
            String var8 = this.colorRegex;
            Intrinsics.checkNotNull(var8);
            Matcher var10 = Pattern.compile(var8).matcher(var1);

            while(var10.find()) {
               List var9 = this.strArr;
               var8 = var10.group();
               Intrinsics.checkNotNullExpressionValue(var8, "m.group()");
               var9.add(var8);
               this.indexArr.add(var10.start());
            }

            int var3 = 0;
            int var5 = this.indexArr.size() - 1;
            if (var5 >= 0) {
               while(true) {
                  int var4 = var3 + 1;
                  int var6 = ((Number)this.indexArr.get(var3)).intValue();
                  String var11 = (String)this.strArr.get(var3);
                  var7.setSpan(new TextViewClickSpan(this, var11), var6, var11.length() + var6, 33);
                  if (var4 > var5) {
                     break;
                  }

                  var3 = var4;
               }
            }
         }

         if (var2) {
            super.setText((CharSequence)var7);
         }

         return (CharSequence)var7;
      }
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lcom/tpln/verification/widget/DiyStyleTextView$TextViewClickSpan;", "Landroid/text/style/ClickableSpan;", "clickText", "", "(Lcom/tpln/verification/widget/DiyStyleTextView;Ljava/lang/String;)V", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "verification_release"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   private final class TextViewClickSpan extends ClickableSpan {
      private final String clickText;
      final DiyStyleTextView this$0;

      public TextViewClickSpan(DiyStyleTextView var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "this$0");
         Intrinsics.checkNotNullParameter(var2, "clickText");
         this.this$0 = var1;
         super();
         this.clickText = var2;
      }

      public void onClick(View var1) {
         Intrinsics.checkNotNullParameter(var1, "widget");
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }

      public void updateDrawState(TextPaint var1) {
         Intrinsics.checkNotNullParameter(var1, "ds");
         var1.setColor(this.this$0.color);
      }
   }
}
