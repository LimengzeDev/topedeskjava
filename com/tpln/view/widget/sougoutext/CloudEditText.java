package com.tpln.view.widget.sougoutext;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.CharacterStyle;
import android.text.style.ImageSpan;
import android.text.style.UpdateAppearance;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatEditText;
import com.readapp.aidl.SoGouInputService;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.ToastUtils;
import com.tpln.view.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class CloudEditText extends AppCompatEditText {
   private Context context;
   private int drawablePadding;
   private int itemPadding;
   private final int maxTag = 5;
   private OnCloudChangeListener onCloudChangeListener;
   private Drawable rightDrawable;
   private int rightDrawableWidth;

   public CloudEditText(Context var1) {
      super(var1);
      this.context = var1;
      this.init();
   }

   public CloudEditText(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.context = var1;
      this.init();
   }

   public CloudEditText(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   private void generateOneSpan(Spannable var1, UnSpanText var2) {
      BitmapDrawable var5 = (BitmapDrawable)this.convertViewToDrawable(this.getSpanView(this.getContext(), var2, this.getMeasuredWidth()));
      var5.setBounds(0, 0, var5.getIntrinsicWidth(), var5.getIntrinsicHeight());
      MyImageSpan var6 = new MyImageSpan(this, var5, var2.showText.toString(), var2.returnText, var2.isShowDel);
      int var4 = Math.max(var2.start, 0);
      int var3 = var2.end;
      var1.setSpan(var6, var4, var3, 33);
      var1.setSpan(new TouchableSpan(this, var2, var6, var2) {
         final CloudEditText this$0;
         final UnSpanText val$unSpanText;
         final MyImageSpan val$what;

         {
            this.this$0 = var1;
            this.val$what = var3;
            this.val$unSpanText = var4;
         }

         public boolean onTouchItem(View var1, MotionEvent var2, float var3, float var4) {
            if (this.getUnSpanText().isShowDel) {
               Editable var5 = this.this$0.getText();
               if (var5 != null) {
                  var5.replace(var5.getSpanStart(this.val$what), var5.getSpanEnd(this.val$what), "");
                  var5.removeSpan(this);
                  StringBuilder var6 = new StringBuilder();
                  var6.append("删除--onCloudChangeListener.onChange-------");
                  var6.append(this.val$unSpanText);
                  L.el("MainRequest", var6.toString());
                  if (this.this$0.onCloudChangeListener != null) {
                     this.this$0.onCloudChangeListener.onChange(false, this.this$0.getAllReturnStringList());
                  }
               }
            } else {
               this.getUnSpanText().isShowDel = true;
               this.val$what.isShowDel = true;
               this.this$0.flushSpans(true);
            }

            return true;
         }

         public void updateDrawState(TextPaint var1) {
         }
      }, var4, var3, 33);
   }

   private void init() {
      this.setMovementMethod(new LinkTouchMovementMethod(this));
      this.rightDrawable = this.getResources().getDrawable(R.drawable.personal_ic_lable_edit_close);
      this.drawablePadding = ScreenUtils.dp2px(20.0F);
      this.itemPadding = ScreenUtils.dp2px(3.0F);
      this.rightDrawableWidth = this.rightDrawable.getIntrinsicWidth() + 20 + this.drawablePadding;
      this.setCustomSelectionActionModeCallback(new ActionMode.Callback(this) {
         final CloudEditText this$0;

         {
            this.this$0 = var1;
         }

         public boolean onActionItemClicked(ActionMode var1, MenuItem var2) {
            if (var2 != null && var2.getItemId() == 16908341) {
               var1.finish();
               return true;
            } else {
               return false;
            }
         }

         public boolean onCreateActionMode(ActionMode var1, Menu var2) {
            return true;
         }

         public void onDestroyActionMode(ActionMode var1) {
         }

         public boolean onPrepareActionMode(ActionMode var1, Menu var2) {
            if (VERSION.SDK_INT >= 23) {
               var2.removeItem(16908341);
            }

            return false;
         }
      });
      SoGouInputService.setEmojiAndAlternativeCloudSwitch(true);
   }

   private MyImageSpan[] spanSorts(Spannable var1, MyImageSpan[] var2) {
      ArrayList var6 = new ArrayList();
      int var5 = var2.length;
      byte var4 = 0;

      int var3;
      for(var3 = 0; var3 < var5; ++var3) {
         MyImageSpan var7 = var2[var3];
         var7.setIndex(var1.toString().indexOf(var7.showText));
         var6.add(var7);
      }

      Collections.sort(var6);
      MyImageSpan[] var8 = new MyImageSpan[var6.size()];

      for(var3 = var4; var3 < var6.size(); ++var3) {
         var8[var3] = (MyImageSpan)var6.get(var3);
      }

      return var8;
   }

   public void addSpan(String var1, boolean var2) {
      if (TextUtils.isEmpty(var1)) {
         ToastUtils.show(this.getContext(), ResourceUtils.getString(R.string.add_text_no_empty));
      } else {
         Editable var5 = this.getText();
         if (var5 != null) {
            MyImageSpan[] var8 = (MyImageSpan[])var5.getSpans(0, var5.length(), MyImageSpan.class);
            ArrayList var6 = new ArrayList();
            int var4 = var8.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               String var7 = var8[var3].getReturnText();
               if (var7.equals(var1)) {
                  ToastUtils.show(this.getContext(), ResourceUtils.getString(R.string.added));
                  return;
               }

               var6.add(var7);
            }

            Iterator var10 = this.getAllTexts(var8, var5, false).iterator();

            while(var10.hasNext()) {
               var6.add(((UnSpanText)var10.next()).returnText);
            }

            if (var6.size() >= 5) {
               ToastUtils.show(this.getContext(), ResourceUtils.getString(R.string.error_max_tag));
               return;
            }

            var5.append(var1);
            SpannableString var9 = new SpannableString(this.getText());
            this.generateOneSpan(var9, new UnSpanText(this, var9.length() - var1.length(), var9.length(), var1, var1, var2));
            this.setText(var9);
            this.setSelection(var9.length());
         }

      }
   }

   public void clearFastSpans() {
      Editable var2 = this.getText();
      if (var2 != null) {
         ArrayList var1 = this.getAllSpans();
         if (var1 != null && var1.size() > 0) {
            var1.remove(var1.get(var1.size() - 1));
         }

         var2.clearSpans();
         this.setText("");
         if (var1 != null && var1.size() > 0) {
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               UnSpanText var5 = (UnSpanText)var3.next();
               StringBuilder var4 = new StringBuilder();
               var4.append(var5.showText);
               var4.append("");
               this.addSpan(var4.toString(), var5.isShowDel);
            }
         }
      }

   }

   public Drawable convertViewToDrawable(View var1) {
      int var2 = MeasureSpec.makeMeasureSpec(0, 0);
      var1.measure(var2, var2);
      var1.layout(0, 0, var1.getMeasuredWidth(), var1.getMeasuredHeight());
      Canvas var3 = new Canvas(Bitmap.createBitmap(var1.getMeasuredWidth(), var1.getMeasuredHeight(), Config.ARGB_8888));
      var3.translate((float)(-var1.getScrollX()), (float)(-var1.getScrollY()));
      var1.draw(var3);
      var1.setDrawingCacheEnabled(true);
      Bitmap var4 = var1.getDrawingCache();
      Bitmap var5;
      if (var4 != null) {
         var5 = var4.copy(Config.ARGB_8888, true);
         var4.recycle();
      } else {
         var5 = Bitmap.createBitmap(var1.getWidth(), var1.getHeight(), Config.RGB_565);
      }

      var1.destroyDrawingCache();
      return new BitmapDrawable(var5);
   }

   public void flushSpans(boolean var1) {
      Editable var4 = this.getText();
      if (var4 != null) {
         SpannableString var2 = new SpannableString(var4);
         ArrayList var3 = this.getAllTexts(this.spanSorts(var2, (MyImageSpan[])var2.getSpans(0, var4.length(), MyImageSpan.class)), var4, var1);
         if (var1) {
            var4.clearSpans();
            this.setText("");
         }

         Iterator var6 = var3.iterator();

         while(var6.hasNext()) {
            UnSpanText var7 = (UnSpanText)var6.next();
            if (var1) {
               StringBuilder var5 = new StringBuilder();
               var5.append(var7.showText);
               var5.append("");
               this.addSpan(var5.toString(), var7.isShowDel);
            } else {
               this.generateOneSpan(var2, var7);
            }
         }

         if (!var1) {
            this.setText(var2);
            this.setSelection(var2.length());
         }
      }

   }

   public List<String> getAllReturnStringList() {
      Editable var4 = this.getText();
      ArrayList var3 = new ArrayList();
      if (var4 != null) {
         MyImageSpan[] var5 = (MyImageSpan[])var4.getSpans(0, var4.length(), MyImageSpan.class);
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.add(var5[var1].getReturnText());
         }

         Iterator var6 = this.getAllTexts(var5, var4, false).iterator();

         while(var6.hasNext()) {
            var3.add(((UnSpanText)var6.next()).returnText);
         }
      }

      return var3;
   }

   public ArrayList<UnSpanText> getAllSpans() {
      Editable var2 = this.getText();
      ArrayList var1 = new ArrayList();
      if (var2 != null) {
         SpannableString var3 = new SpannableString(var2);
         var1 = this.getAllTexts(this.spanSorts(var3, (MyImageSpan[])var3.getSpans(0, var2.length(), MyImageSpan.class)), var2, true);
      }

      return var1;
   }

   public ArrayList<UnSpanText> getAllTexts(MyImageSpan[] var1, Editable var2, boolean var3) {
      ArrayList var12 = new ArrayList();
      ArrayList var11 = new ArrayList();
      int var5 = 0;
      var11.add(0);
      int var6 = var1.length;

      int var4;
      MyImageSpan var10;
      for(var4 = 0; var4 < var6; ++var4) {
         var10 = var1[var4];
         var11.add(var2.getSpanStart(var10));
         var11.add(var2.getSpanEnd(var10));
      }

      var11.add(var2.length());
      Collections.sort(var11);
      var6 = var11.size();

      for(var4 = var5; var4 < var6; var4 += 2) {
         var5 = (Integer)var11.get(var4);
         int var7 = var4 + 1;
         int var8 = (Integer)var11.get(var7);
         CharSequence var13 = var2.subSequence(var5, var8);
         if (!TextUtils.isEmpty(var13)) {
            var12.add(new UnSpanText(this, var5, var8, var13, var13.toString(), false));
         } else if (var3 && var5 == var8) {
            int var9 = var11.size();
            var8 = var4 + 2;
            if (var9 <= var8) {
               (Integer)var11.get(var7);
            } else {
               var7 = (Integer)var11.get(var8);
               if (var4 != 0) {
                  var10 = var1[var4 / 2];
               } else {
                  var10 = var1[var4];
               }

               var12.add(new UnSpanText(this, var5, var7, var10.showText, var10.showText, var10.isShowDel()));
            }
         }
      }

      return var12;
   }

   public View getSpanView(Context var1, UnSpanText var2, int var3) {
      TextView var4 = new TextView(var1);
      if (var2.isShowDel) {
         var4.setCompoundDrawablePadding(0);
         var4.setBackgroundResource(R.drawable.cloud_edittext_en_shape);
         var4.setCompoundDrawablesWithIntrinsicBounds((Drawable)null, (Drawable)null, this.rightDrawable, (Drawable)null);
         var4.setTextColor(-1);
         var4.setPadding(20, 10, 5, 10);
      } else {
         var4.setPadding(20, 10, 20, 10);
         var4.setTextColor(Color.parseColor("#5DBAFF"));
         var4.setBackgroundResource(R.drawable.cloud_edittext_un_shape);
      }

      var4.setText(var2.showText.toString());
      var4.setSingleLine(true);
      var4.setTextSize(this.getTextSize());
      FrameLayout var5 = new FrameLayout(var1);
      var3 = this.itemPadding;
      var5.setPadding(var3, var3, var3, var3);
      var5.addView(var4);
      return var5;
   }

   public void initData(List<String> var1) {
      if (var1.size() > 0) {
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            String var3 = (String)var2.next();
            if (!TextUtils.isEmpty(var3)) {
               this.addSpan(var3, false);
            }
         }
      }

   }

   public boolean isHave() {
      Editable var8 = this.getText();
      SpannableString var6 = new SpannableString(var8);
      MyImageSpan[] var7 = (MyImageSpan[])var6.getSpans(0, var8.length(), MyImageSpan.class);
      int var1 = var7.length;
      boolean var4 = true;
      if (var1 >= 5) {
         Toast.makeText(this.context.getApplicationContext(), this.context.getString(R.string.error_max_tag), 0).show();
      } else {
         ArrayList var10 = this.getAllTexts(this.spanSorts(var6, var7), var8, false);
         boolean var9;
         if (var10 != null && var10.size() > 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         String var11;
         if (var9) {
            var11 = ((UnSpanText)var10.get(0)).returnText;
         } else {
            var11 = "";
         }

         int var3 = var7.length;
         int var2 = 0;

         boolean var5;
         for(var4 = false; var2 < var3; var4 = var5) {
            MyImageSpan var12 = var7[var2];
            var5 = var4;
            if (var9) {
               var5 = var4;
               if (TextUtils.equals(var11, var12.returnText)) {
                  var5 = true;
               }
            }

            ++var2;
         }

         if (var4) {
            Toast.makeText(this.context.getApplicationContext(), this.context.getString(R.string.error_same_data), 0).show();
         }
      }

      return var4;
   }

   public String lastStr() {
      ArrayList var1 = this.getAllSpans();
      return var1 != null && var1.size() > 0 ? ((UnSpanText)var1.get(var1.size() - 1)).returnText : "";
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      OnCloudChangeListener var3;
      if (var1 == 66 && var2.getAction() == 0) {
         if (!this.isHave()) {
            var3 = this.onCloudChangeListener;
            if (var3 != null) {
               var3.onChange(true, this.getAllReturnStringList());
            }

            this.flushSpans(false);
         }

         return true;
      } else {
         super.onKeyDown(var1, var2);
         if (var1 == 67 && var2.getAction() == 0) {
            var3 = this.onCloudChangeListener;
            if (var3 != null) {
               var3.onChange(false, this.getAllReturnStringList());
            }
         }

         return false;
      }
   }

   protected void onSelectionChanged(int var1, int var2) {
      Editable var5 = this.getText();
      if (var5 != null) {
         int var4 = var5.length();
         int var3 = 0;
         MyImageSpan[] var6 = (MyImageSpan[])var5.getSpans(0, var4, MyImageSpan.class);

         for(var4 = var6.length; var3 < var4; ++var3) {
            if (var5.getSpanEnd(var6[var3]) - 1 == var1) {
               var3 = var1 + 1;
               if (var5.length() > var3) {
                  this.setSelection(var3);
               }
               break;
            }
         }
      }

      super.onSelectionChanged(var1, var2);
   }

   public void setOnCloudChangeListener(OnCloudChangeListener var1) {
      this.onCloudChangeListener = var1;
   }

   public class LinkTouchMovementMethod extends LinkMovementMethod {
      final CloudEditText this$0;

      public LinkTouchMovementMethod(CloudEditText var1) {
         this.this$0 = var1;
      }

      private LeftRight getLeftWidth(Spannable var1, Layout var2, int var3, TouchableSpan var4) {
         MyImageSpan[] var10 = (MyImageSpan[])var1.getSpans(var2.getOffsetForHorizontal(var3, 0.0F), var1.getSpanEnd(var4), MyImageSpan.class);
         int var8 = var10.length;
         var3 = 0;
         int var6 = 0;

         int var5;
         int var7;
         for(var5 = 0; var3 < var8; var6 = var7) {
            MyImageSpan var11 = var10[var3];
            int var9 = var11.getDrawable().getIntrinsicWidth();
            var7 = var6;
            if (!var11.getShowText().equals(var4.getUnSpanText().showText.toString())) {
               var7 = var6 + var9;
            }

            var5 += var9;
            ++var3;
         }

         return new LeftRight(this, var6, var5);
      }

      public boolean onTouchEvent(TextView var1, Spannable var2, MotionEvent var3) {
         int var5 = var3.getAction();
         if (var5 == 1 || var5 == 0) {
            int var7 = (int)var3.getX();
            int var6 = (int)var3.getY();
            int var9 = var1.getTotalPaddingLeft();
            int var8 = var1.getTotalPaddingTop();
            var7 = var7 - var9 + var1.getScrollX();
            var9 = var1.getScrollY();
            Layout var11 = var1.getLayout();
            var6 = var11.getLineForVertical(var6 - var8 + var9);
            float var4 = (float)var7;
            var8 = var11.getOffsetForHorizontal(var6, var4);
            TouchableSpan[] var10 = (TouchableSpan[])var2.getSpans(var8, var8, TouchableSpan.class);
            if (var10.length != 0) {
               if (var5 == 1) {
                  if (var11.getLineWidth(var6) > var4 && var7 > 0) {
                     LeftRight var12 = this.getLeftWidth(var2, var11, var6, var10[0]);
                     var10[0].onTouchItem(var1, var3, (float)var12.left, (float)var12.right);
                  }
               } else {
                  Selection.setSelection(var2, var2.getSpanStart(var10[0]), var2.getSpanEnd(var10[0]));
               }

               return true;
            }

            Selection.removeSelection(var2);
         }

         return super.onTouchEvent(var1, var2, var3);
      }

      private class LeftRight {
         private final int left;
         private final int right;
         final LinkTouchMovementMethod this$1;

         public LeftRight(LinkTouchMovementMethod var1, int var2, int var3) {
            this.this$1 = var1;
            this.left = var2;
            this.right = var3;
         }
      }
   }

   public class MyImageSpan extends ImageSpan implements Comparable {
      private int index;
      private boolean isShowDel;
      private String returnText;
      private String showText;
      final CloudEditText this$0;

      public MyImageSpan(CloudEditText var1, Drawable var2, String var3, String var4, boolean var5) {
         super(var2);
         this.this$0 = var1;
         this.showText = var3;
         this.returnText = var4;
         this.isShowDel = var5;
      }

      public int compareTo(Object var1) {
         MyImageSpan var2 = (MyImageSpan)var1;
         return this.index - var2.getIndex();
      }

      public int getIndex() {
         return this.index;
      }

      public String getReturnText() {
         return this.returnText;
      }

      public String getShowText() {
         return this.showText;
      }

      public boolean isShowDel() {
         return this.isShowDel;
      }

      public void setIndex(int var1) {
         this.index = var1;
      }
   }

   public interface OnCloudChangeListener {
      void onChange(boolean var1, List<String> var2);
   }

   public abstract class TouchableSpan extends CharacterStyle implements UpdateAppearance {
      final CloudEditText this$0;
      private UnSpanText unSpanText;

      public TouchableSpan(CloudEditText var1, UnSpanText var2) {
         this.this$0 = var1;
         this.unSpanText = var2;
      }

      public UnSpanText getUnSpanText() {
         return this.unSpanText;
      }

      public abstract boolean onTouchItem(View var1, MotionEvent var2, float var3, float var4);

      public abstract void updateDrawState(TextPaint var1);
   }

   public class UnSpanText {
      public int end;
      public boolean isShowDel;
      public String returnText;
      public CharSequence showText;
      public int start;
      final CloudEditText this$0;

      public UnSpanText(CloudEditText var1, int var2, int var3, CharSequence var4, String var5, boolean var6) {
         this.this$0 = var1;
         this.start = var2;
         this.end = var3;
         this.showText = var4;
         this.returnText = var5;
         this.isShowDel = var6;
      }
   }
}
