package com.tpln.view.widget.sougoutext;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import com.readapp.aidl.SoGouInputService;
import com.tpln.view.R;

public class QuestionEditText extends AppCompatEditText implements View.OnTouchListener {
   private int MAX_INPUT;
   private Context context;
   private int curInput = 0;
   private int hanziCount = 2;
   private boolean isShowTips;
   private TextBackListener listener;
   private String tipsContent;

   public QuestionEditText(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.context = var1;
      TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.QuestionEditText);
      this.MAX_INPUT = var3.getInteger(R.styleable.QuestionEditText_maxInput, 100);
      this.isShowTips = var3.getBoolean(R.styleable.QuestionEditText_isShowTips, false);
      this.tipsContent = var3.getString(R.styleable.QuestionEditText_tipsContent);
      this.hanziCount = var3.getInteger(R.styleable.QuestionEditText_chineseCount, 2);
      var3.recycle();
      this.init();
   }

   private boolean canVerticalScroll(EditText var1) {
      int var2 = var1.getScrollY();
      int var3 = var1.getLayout().getHeight() - (var1.getHeight() - var1.getCompoundPaddingTop() - var1.getCompoundPaddingBottom());
      boolean var4 = false;
      if (var3 == 0) {
         return false;
      } else {
         if (var2 > 0 || var2 < var3 - 1) {
            var4 = true;
         }

         return var4;
      }
   }

   private void init() {
      this.setCustomSelectionActionModeCallback(new ActionMode.Callback(this) {
         final QuestionEditText this$0;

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
            var2.removeItem(16908341);
            return false;
         }
      });
      this.addTextChangedListener(new TextWatcher(this) {
         final QuestionEditText this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            String var3;
            if (var1 != null && var1.length() != 0) {
               String var2 = var1.toString();
               this.this$0.curInput = var2.length();
               var3 = var2;
               if (this.this$0.curInput > this.this$0.MAX_INPUT) {
                  this.this$0.curInput = 100;
                  var3 = var2;
               }
            } else {
               this.this$0.curInput = 0;
               var3 = "";
            }

            this.this$0.listener.onTextBack(var3, this.this$0.curInput);
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }
      });
      SoGouInputService.setEmojiAndAlternativeCloudSwitch(true);
      this.setOnTouchListener(this);
   }

   private int judgeTextLength(CharSequence var1) {
      boolean var4 = TextUtils.isEmpty(var1);
      int var3 = 0;
      if (var4) {
         return 0;
      } else {
         int var2;
         for(var2 = 0; var3 < var1.length(); ++var3) {
            if (var1.charAt(var3) < 128) {
               ++var2;
            } else {
               var2 += this.hanziCount;
            }
         }

         return var2;
      }
   }

   public int getMAX_INPUT() {
      return this.MAX_INPUT;
   }

   public boolean onTouch(View var1, MotionEvent var2) {
      if (var1.getId() == this.getId() && this.canVerticalScroll(this)) {
         var1.getParent().requestDisallowInterceptTouchEvent(true);
         if (var2.getAction() == 1) {
            var1.getParent().requestDisallowInterceptTouchEvent(false);
         }
      }

      return false;
   }

   public void setOnTextBackListener(TextBackListener var1) {
      this.listener = var1;
   }

   public interface TextBackListener {
      void onTextBack(String var1, int var2);
   }
}
