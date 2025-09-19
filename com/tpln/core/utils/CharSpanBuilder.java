package com.tpln.core.utils;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BulletSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\nH\u0002J\u0016\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020\u0000J\u0006\u0010 \u001a\u00020\u0000J!\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\n2\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0018J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010(\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010)\u001a\u00020\u0000J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010+\u001a\u00020\u0000J$\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u000e\b\u0004\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0086\bø\u0001\u0000J\u0016\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\nJ \u00105\u001a\u00020\u00002\u0018\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\bJ\u000e\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u00020\nJ\u000e\u00108\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\nJ\u0006\u00109\u001a\u00020\u0000J\u0006\u0010:\u001a\u00020\u0000J\u0006\u0010;\u001a\u00020\u0000J\u0010\u0010\u0015\u001a\u00020\u00002\b\b\u0001\u0010#\u001a\u00020\nJ\u0006\u0010<\u001a\u00020\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R3\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\u00020\n8\u0000X\u0081D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006="},
   d2 = {"Lcom/tpln/core/utils/CharSpanBuilder;", "Landroid/text/SpannableString;", "context", "Landroid/content/Context;", "text", "", "(Landroid/content/Context;Ljava/lang/CharSequence;)V", "rangeList", "", "Lkotlin/Pair;", "", "getRangeList$annotations", "()V", "getRangeList", "()Ljava/util/List;", "rangeList$delegate", "Lkotlin/Lazy;", "spanMode", "getSpanMode$annotations", "getSpanMode", "()I", "textColor", "all", "target", "", "applySpan", "span", "", "between", "startText", "endText", "bold", "boldItalic", "bullet", "dp", "colorRes", "(ILjava/lang/Integer;)Lcom/tpln/core/utils/CharSpanBuilder;", "first", "font", "indexesOf", "src", "italic", "last", "normal", "onClick", "textView", "Landroid/widget/TextView;", "onTextClickListener", "Lkotlin/Function0;", "", "range", "from", "to", "ranges", "scaleSize", "proportion", "size", "strikethrough", "subscript", "superscript", "underline", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CharSpanBuilder extends SpannableString {
   private final Context context;
   private final Lazy rangeList$delegate;
   private final int spanMode;
   private int textColor;

   public CharSpanBuilder(Context var1, CharSequence var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "text");
      super(var2);
      this.context = var1;
      this.spanMode = 33;
      this.rangeList$delegate = LazyKt.lazy((Function0)(new Function0<List<Pair<? extends Integer, ? extends Integer>>>(var2) {
         final CharSequence $text;

         {
            this.$text = var1;
         }

         public final List<Pair<Integer, Integer>> invoke() {
            return CollectionsKt.mutableListOf(new Pair[]{new Pair(0, this.$text.length())});
         }
      }));
   }

   private final CharSpanBuilder applySpan(int var1) {
      CharSpanBuilder var2 = (CharSpanBuilder)this;
      Iterable var3 = (Iterable)this.getRangeList();
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));

      for(Iterator var4 = var3.iterator(); var4.hasNext(); var5.add(Unit.INSTANCE)) {
         Pair var7 = (Pair)var4.next();
         if (((Number)var7.getFirst()).intValue() != -1) {
            this.setSpan(new StyleSpan(var1), ((Number)var7.getFirst()).intValue(), ((Number)var7.getSecond()).intValue(), this.spanMode);
         }
      }

      List var6 = (List)var5;
      return this;
   }

   // $FF: synthetic method
   public static void getRangeList$annotations() {
   }

   // $FF: synthetic method
   public static void getSpanMode$annotations() {
   }

   private final List<Integer> indexesOf(String var1, String var2) {
      List var4 = (List)(new ArrayList());
      CharSequence var5 = (CharSequence)var1;

      for(int var3 = StringsKt.indexOf$default(var5, var2, 0, false, 6, (Object)null); var3 >= 0; var3 = StringsKt.indexOf$default(var5, var2, var3 + 1, false, 4, (Object)null)) {
         var4.add(var3);
      }

      return var4;
   }

   public final CharSpanBuilder all(String var1) {
      Intrinsics.checkNotNullParameter(var1, "target");
      CharSpanBuilder var3 = (CharSpanBuilder)this;
      this.getRangeList().clear();
      String var6 = this.toString();
      Intrinsics.checkNotNullExpressionValue(var6, "toString()");
      Iterable var4 = (Iterable)this.indexesOf(var6, var1);
      Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
      Iterator var8 = var4.iterator();

      while(var8.hasNext()) {
         int var2 = ((Number)var8.next()).intValue();
         var7.add(this.getRangeList().add(new Pair(var2, var2 + var1.length())));
      }

      List var5 = (List)var7;
      return this;
   }

   public final CharSpanBuilder applySpan(Object var1) {
      Intrinsics.checkNotNullParameter(var1, "span");
      CharSpanBuilder var2 = (CharSpanBuilder)this;
      Iterable var3 = (Iterable)this.getRangeList();
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));

      for(Iterator var7 = var3.iterator(); var7.hasNext(); var6.add(Unit.INSTANCE)) {
         Pair var4 = (Pair)var7.next();
         if (((Number)var4.getFirst()).intValue() != -1) {
            this.setSpan(var1, ((Number)var4.getFirst()).intValue(), ((Number)var4.getSecond()).intValue(), this.spanMode);
         }
      }

      List var5 = (List)var6;
      return this;
   }

   public final CharSpanBuilder between(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "startText");
      Intrinsics.checkNotNullParameter(var2, "endText");
      CharSpanBuilder var5 = (CharSpanBuilder)this;
      this.getRangeList().clear();
      String var7 = this.toString();
      Intrinsics.checkNotNullExpressionValue(var7, "toString()");
      int var3 = StringsKt.indexOf$default((CharSequence)var7, var1, 0, false, 6, (Object)null);
      int var4 = var1.length();
      var1 = this.toString();
      Intrinsics.checkNotNullExpressionValue(var1, "toString()");
      Pair var6 = new Pair(var3 + var4 + 1, StringsKt.lastIndexOf$default((CharSequence)var1, var2, 0, false, 6, (Object)null) - 1);
      this.getRangeList().add(var6);
      return this;
   }

   public final CharSpanBuilder bold() {
      return this.applySpan(1);
   }

   public final CharSpanBuilder boldItalic() {
      return this.applySpan(3);
   }

   public final CharSpanBuilder bullet(int var1, Integer var2) {
      int var3;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = this.textColor;
      }

      return this.applySpan(new BulletSpan(var1, var3));
   }

   public final CharSpanBuilder first(String var1) {
      Intrinsics.checkNotNullParameter(var1, "target");
      CharSpanBuilder var3 = (CharSpanBuilder)this;
      this.getRangeList().clear();
      String var5 = this.toString();
      Intrinsics.checkNotNullExpressionValue(var5, "toString()");
      int var2 = StringsKt.indexOf$default((CharSequence)var5, var1, 0, false, 6, (Object)null);
      Pair var4 = new Pair(var2, var2 + var1.length());
      this.getRangeList().add(var4);
      return this;
   }

   public final CharSpanBuilder font(String var1) {
      Intrinsics.checkNotNullParameter(var1, "font");
      return this.applySpan(new TypefaceSpan(var1));
   }

   public final List<Pair<Integer, Integer>> getRangeList() {
      return (List)this.rangeList$delegate.getValue();
   }

   public final int getSpanMode() {
      return this.spanMode;
   }

   public final CharSpanBuilder italic() {
      return this.applySpan(2);
   }

   public final CharSpanBuilder last(String var1) {
      Intrinsics.checkNotNullParameter(var1, "target");
      CharSpanBuilder var3 = (CharSpanBuilder)this;
      this.getRangeList().clear();
      String var5 = this.toString();
      Intrinsics.checkNotNullExpressionValue(var5, "toString()");
      int var2 = StringsKt.lastIndexOf$default((CharSequence)var5, var1, 0, false, 6, (Object)null);
      Pair var4 = new Pair(var2, var2 + var1.length());
      this.getRangeList().add(var4);
      return this;
   }

   public final CharSpanBuilder normal() {
      return this.applySpan(0);
   }

   public final CharSpanBuilder onClick(TextView var1, Function0<Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "textView");
      Intrinsics.checkNotNullParameter(var2, "onTextClickListener");
      CharSpanBuilder var3 = (CharSpanBuilder)this;
      this.applySpan(new ClickableSpan(var2) {
         final Function0<Unit> $onTextClickListener;

         public {
            this.$onTextClickListener = var1;
         }

         public void onClick(View var1) {
            Intrinsics.checkNotNullParameter(var1, "widget");
            this.$onTextClickListener.invoke();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }
      });
      var1.setHighlightColor(0);
      var1.setMovementMethod(LinkMovementMethod.getInstance());
      return this;
   }

   public final CharSpanBuilder range(int var1, int var2) {
      CharSpanBuilder var3 = (CharSpanBuilder)this;
      this.getRangeList().clear();
      Pair var4 = new Pair(var1, var2 + 1);
      this.getRangeList().add(var4);
      return this;
   }

   public final CharSpanBuilder ranges(List<Pair<Integer, Integer>> var1) {
      Intrinsics.checkNotNullParameter(var1, "ranges");
      CharSpanBuilder var2 = (CharSpanBuilder)this;
      this.getRangeList().clear();
      this.getRangeList().addAll((Collection)var1);
      return this;
   }

   public final CharSpanBuilder scaleSize(int var1) {
      return this.applySpan(new RelativeSizeSpan((float)var1));
   }

   public final CharSpanBuilder size(int var1) {
      return this.applySpan(new AbsoluteSizeSpan(var1, true));
   }

   public final CharSpanBuilder strikethrough() {
      return this.applySpan(new StrikethroughSpan());
   }

   public final CharSpanBuilder subscript() {
      return this.applySpan(new SubscriptSpan());
   }

   public final CharSpanBuilder superscript() {
      return this.applySpan(new SuperscriptSpan());
   }

   public final CharSpanBuilder textColor(int var1) {
      return this.applySpan(new ForegroundColorSpan(ContextCompat.getColor(this.context, var1)));
   }

   public final CharSpanBuilder underline() {
      return this.applySpan(new UnderlineSpan());
   }
}
