package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0005J\u0014\u0010>\u001a\u00020=2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@JF\u0010A\u001a\u00020=26\u0010B\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010C\u001a\u00020\u0005Jp\u0010D\u001a\u00020=2`\u0010B\u001a\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010E\u001a\u00020=2\u0006\u0010F\u001a\u00020%2\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010E\u001a\u00020=2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010H\u001a\u00020=2\u0006\u0010I\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010H\u001a\u00020=2\u0006\u0010I\u001a\u00020)2\u0006\u0010C\u001a\u00020\u0005J\u001e\u0010H\u001a\u00020=2\u0006\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u0002002\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010L\u001a\u00020=2\u0006\u0010M\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u0005R6\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0096\u0001\u0010\f\u001a~\u0012\u0004\u0012\u00020\u0005\u00124\u00122\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r0\u0004j>\u0012\u0004\u0012\u00020\u0005\u00124\u00122\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\r`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\t\"\u0004\b\u0016\u0010\u000bRë\u0001\u0010\u0017\u001aÒ\u0001\u0012\u0004\u0012\u00020\u0005\u0012^\u0012\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u00180\u0004jh\u0012\u0004\u0012\u00020\u0005\u0012^\u0012\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00140\u0018`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u000bR6\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0014`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u000bR6\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR6\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR6\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\t\"\u0004\b+\u0010\u000bR6\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u000bR6\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002000\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000200`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010\u000bR\u001a\u00103\u001a\u00020\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R6\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002090\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000209`\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\t\"\u0004\b;\u0010\u000b¨\u0006N"},
   d2 = {"Lcom/opensource/svgaplayer/SVGADynamicEntity;", "", "()V", "dynamicBoringLayoutText", "Ljava/util/HashMap;", "", "Landroid/text/BoringLayout;", "Lkotlin/collections/HashMap;", "getDynamicBoringLayoutText$view_release", "()Ljava/util/HashMap;", "setDynamicBoringLayoutText$view_release", "(Ljava/util/HashMap;)V", "dynamicDrawer", "Lkotlin/Function2;", "Landroid/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "", "frameIndex", "", "getDynamicDrawer$view_release", "setDynamicDrawer$view_release", "dynamicDrawerSized", "Lkotlin/Function4;", "width", "height", "getDynamicDrawerSized$view_release", "setDynamicDrawerSized$view_release", "dynamicHidden", "getDynamicHidden$view_release", "setDynamicHidden$view_release", "dynamicIClickArea", "Lcom/opensource/svgaplayer/IClickAreaListener;", "getDynamicIClickArea$view_release", "setDynamicIClickArea$view_release", "dynamicImage", "Landroid/graphics/Bitmap;", "getDynamicImage$view_release", "setDynamicImage$view_release", "dynamicStaticLayoutText", "Landroid/text/StaticLayout;", "getDynamicStaticLayoutText$view_release", "setDynamicStaticLayoutText$view_release", "dynamicText", "getDynamicText$view_release", "setDynamicText$view_release", "dynamicTextPaint", "Landroid/text/TextPaint;", "getDynamicTextPaint$view_release", "setDynamicTextPaint$view_release", "isTextDirty", "isTextDirty$view_release", "()Z", "setTextDirty$view_release", "(Z)V", "mClickMap", "", "getMClickMap$view_release", "setMClickMap$view_release", "clearDynamicObjects", "", "setClickArea", "clickKey", "", "setDynamicDrawer", "drawer", "forKey", "setDynamicDrawerSized", "setDynamicImage", "bitmap", "url", "setDynamicText", "layoutText", "text", "textPaint", "setHidden", "value", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGADynamicEntity {
   private HashMap<String, BoringLayout> dynamicBoringLayoutText = new HashMap();
   private HashMap<String, Function2<Canvas, Integer, Boolean>> dynamicDrawer = new HashMap();
   private HashMap<String, Function4<Canvas, Integer, Integer, Integer, Boolean>> dynamicDrawerSized = new HashMap();
   private HashMap<String, Boolean> dynamicHidden = new HashMap();
   private HashMap<String, IClickAreaListener> dynamicIClickArea = new HashMap();
   private HashMap<String, Bitmap> dynamicImage = new HashMap();
   private HashMap<String, StaticLayout> dynamicStaticLayoutText = new HashMap();
   private HashMap<String, String> dynamicText = new HashMap();
   private HashMap<String, TextPaint> dynamicTextPaint = new HashMap();
   private boolean isTextDirty;
   private HashMap<String, int[]> mClickMap = new HashMap();

   // $FF: synthetic method
   public static void $r8$lambda$UAXCkcrRQnZadOw3CHoMDzav2cw(SVGADynamicEntity var0, Bitmap var1, String var2) {
      setDynamicImage$lambda-4$lambda-3$lambda-2$lambda-1$lambda-0(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$xRw6eyT_4uzNY3neSXmz7kROV3I/* $FF was: $r8$lambda$xRw6eyT-4uzNY3neSXmz7kROV3I*/(String var0, Handler var1, SVGADynamicEntity var2, String var3) {
      setDynamicImage$lambda-4(var0, var1, var2, var3);
   }

   private static final void setDynamicImage$lambda_4/* $FF was: setDynamicImage$lambda-4*/(String param0, Handler param1, SVGADynamicEntity param2, String param3) {
      // $FF: Couldn't be decompiled
   }

   private static final void setDynamicImage$lambda_4$lambda_3$lambda_2$lambda_1$lambda_0/* $FF was: setDynamicImage$lambda-4$lambda-3$lambda-2$lambda-1$lambda-0*/(SVGADynamicEntity var0, Bitmap var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$it");
      Intrinsics.checkNotNullParameter(var2, "$forKey");
      var0.setDynamicImage(var1, var2);
   }

   public final void clearDynamicObjects() {
      this.isTextDirty = true;
      this.dynamicHidden.clear();
      this.dynamicImage.clear();
      this.dynamicText.clear();
      this.dynamicTextPaint.clear();
      this.dynamicStaticLayoutText.clear();
      this.dynamicBoringLayoutText.clear();
      this.dynamicDrawer.clear();
      this.dynamicIClickArea.clear();
      this.mClickMap.clear();
      this.dynamicDrawerSized.clear();
   }

   public final HashMap<String, BoringLayout> getDynamicBoringLayoutText$view_release() {
      return this.dynamicBoringLayoutText;
   }

   public final HashMap<String, Function2<Canvas, Integer, Boolean>> getDynamicDrawer$view_release() {
      return this.dynamicDrawer;
   }

   public final HashMap<String, Function4<Canvas, Integer, Integer, Integer, Boolean>> getDynamicDrawerSized$view_release() {
      return this.dynamicDrawerSized;
   }

   public final HashMap<String, Boolean> getDynamicHidden$view_release() {
      return this.dynamicHidden;
   }

   public final HashMap<String, IClickAreaListener> getDynamicIClickArea$view_release() {
      return this.dynamicIClickArea;
   }

   public final HashMap<String, Bitmap> getDynamicImage$view_release() {
      return this.dynamicImage;
   }

   public final HashMap<String, StaticLayout> getDynamicStaticLayoutText$view_release() {
      return this.dynamicStaticLayoutText;
   }

   public final HashMap<String, String> getDynamicText$view_release() {
      return this.dynamicText;
   }

   public final HashMap<String, TextPaint> getDynamicTextPaint$view_release() {
      return this.dynamicTextPaint;
   }

   public final HashMap<String, int[]> getMClickMap$view_release() {
      return this.mClickMap;
   }

   public final boolean isTextDirty$view_release() {
      return this.isTextDirty;
   }

   public final void setClickArea(String var1) {
      Intrinsics.checkNotNullParameter(var1, "clickKey");
      this.dynamicIClickArea.put(var1, new IClickAreaListener(this) {
         final SVGADynamicEntity this$0;

         {
            this.this$0 = var1;
         }

         public void onResponseArea(String var1, int var2, int var3, int var4, int var5) {
            Intrinsics.checkNotNullParameter(var1, "key");
            HashMap var6 = this.this$0.getMClickMap$view_release();
            if (var6.get(var1) == null) {
               var6.put(var1, new int[]{var2, var3, var4, var5});
            } else {
               int[] var7 = (int[])var6.get(var1);
               if (var7 != null) {
                  var7[0] = var2;
                  var7[1] = var3;
                  var7[2] = var4;
                  var7[3] = var5;
               }
            }

         }
      });
   }

   public final void setClickArea(List<String> var1) {
      Intrinsics.checkNotNullParameter(var1, "clickKey");
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         String var2 = (String)var3.next();
         this.dynamicIClickArea.put(var2, new IClickAreaListener(this) {
            final SVGADynamicEntity this$0;

            {
               this.this$0 = var1;
            }

            public void onResponseArea(String var1, int var2, int var3, int var4, int var5) {
               Intrinsics.checkNotNullParameter(var1, "key");
               HashMap var6 = this.this$0.getMClickMap$view_release();
               if (var6.get(var1) == null) {
                  var6.put(var1, new int[]{var2, var3, var4, var5});
               } else {
                  int[] var7 = (int[])var6.get(var1);
                  if (var7 != null) {
                     var7[0] = var2;
                     var7[1] = var3;
                     var7[2] = var4;
                     var7[3] = var5;
                  }
               }

            }
         });
      }

   }

   public final void setDynamicBoringLayoutText$view_release(HashMap<String, BoringLayout> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicBoringLayoutText = var1;
   }

   public final void setDynamicDrawer(Function2<? super Canvas, ? super Integer, Boolean> var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "drawer");
      Intrinsics.checkNotNullParameter(var2, "forKey");
      this.dynamicDrawer.put(var2, var1);
   }

   public final void setDynamicDrawer$view_release(HashMap<String, Function2<Canvas, Integer, Boolean>> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicDrawer = var1;
   }

   public final void setDynamicDrawerSized(Function4<? super Canvas, ? super Integer, ? super Integer, ? super Integer, Boolean> var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "drawer");
      Intrinsics.checkNotNullParameter(var2, "forKey");
      this.dynamicDrawerSized.put(var2, var1);
   }

   public final void setDynamicDrawerSized$view_release(HashMap<String, Function4<Canvas, Integer, Integer, Integer, Boolean>> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicDrawerSized = var1;
   }

   public final void setDynamicHidden$view_release(HashMap<String, Boolean> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicHidden = var1;
   }

   public final void setDynamicIClickArea$view_release(HashMap<String, IClickAreaListener> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicIClickArea = var1;
   }

   public final void setDynamicImage(Bitmap var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "bitmap");
      Intrinsics.checkNotNullParameter(var2, "forKey");
      this.dynamicImage.put(var2, var1);
   }

   public final void setDynamicImage(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "forKey");
      Handler var3 = new Handler();
      SVGAParser.Companion.getThreadPoolExecutor$view_release().execute(new SVGADynamicEntity$$ExternalSyntheticLambda1(var1, var3, this, var2));
   }

   public final void setDynamicImage$view_release(HashMap<String, Bitmap> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicImage = var1;
   }

   public final void setDynamicStaticLayoutText$view_release(HashMap<String, StaticLayout> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicStaticLayoutText = var1;
   }

   public final void setDynamicText(BoringLayout var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "layoutText");
      Intrinsics.checkNotNullParameter(var2, "forKey");
      this.isTextDirty = true;
      if (BoringLayout.isBoring(var1.getText(), var1.getPaint()) != null) {
         var1 = (BoringLayout)this.dynamicBoringLayoutText.put(var2, var1);
      }

   }

   public final void setDynamicText(StaticLayout var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "layoutText");
      Intrinsics.checkNotNullParameter(var2, "forKey");
      this.isTextDirty = true;
      this.dynamicStaticLayoutText.put(var2, var1);
   }

   public final void setDynamicText(String var1, TextPaint var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "text");
      Intrinsics.checkNotNullParameter(var2, "textPaint");
      Intrinsics.checkNotNullParameter(var3, "forKey");
      this.isTextDirty = true;
      this.dynamicText.put(var3, var1);
      this.dynamicTextPaint.put(var3, var2);
   }

   public final void setDynamicText$view_release(HashMap<String, String> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicText = var1;
   }

   public final void setDynamicTextPaint$view_release(HashMap<String, TextPaint> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dynamicTextPaint = var1;
   }

   public final void setHidden(boolean var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "forKey");
      this.dynamicHidden.put(var2, var1);
   }

   public final void setMClickMap$view_release(HashMap<String, int[]> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.mClickMap = var1;
   }

   public final void setTextDirty$view_release(boolean var1) {
      this.isTextDirty = var1;
   }
}
