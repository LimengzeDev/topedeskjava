package com.tpln.view.widget.sougoutext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.readapp.aidl.SoGouInputService;
import com.tpln.core.utils.L;
import com.tpln.view.R;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.regex.Pattern;

public class CodeEditView extends FrameLayout {
   private static final int MAX = 4;
   private static final int TYPE_BOX = 200;
   private static final int TYPE_LINE = 100;
   private EditText editText;
   private String inputContent;
   private TextWatcher mTextWatcher;
   private View[] mTvLines;
   private MyEditText[] textViews;
   private final TextWatcher textWatcher;
   private int type;

   public CodeEditView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public CodeEditView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public CodeEditView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.textWatcher = new TextWatcher(this) {
         final CodeEditView this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            CodeEditView var4 = this.this$0;
            var4.inputContent = var4.editText.getText().toString();
            boolean var3 = TextUtils.isEmpty(this.this$0.inputContent);
            int var2 = 0;
            Boolean var5 = false;
            if (var3) {
               this.this$0.showOrHideLine(var5);
               this.this$0.editText.setCursorVisible(true);
            } else {
               if (this.this$0.type == 100) {
                  this.this$0.showOrHideLine(true);
               } else {
                  this.this$0.showOrHideLine(var5);
               }

               this.this$0.editText.setCursorVisible(false);
            }

            for(; var2 < 4; ++var2) {
               if (var2 < this.this$0.inputContent.length()) {
                  this.this$0.textViews[var2].setText(String.valueOf(this.this$0.inputContent.charAt(var2)));
               } else {
                  this.this$0.textViews[var2].setText("");
               }
            }

            if (this.this$0.mTextWatcher != null) {
               this.this$0.mTextWatcher.afterTextChanged(var1);
            }

         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            if (this.this$0.mTextWatcher != null) {
               this.this$0.mTextWatcher.beforeTextChanged(var1, var2, var3, var4);
            }

         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            L.e("onTextChanged");
            String var6 = var1.toString();
            String var5 = Pattern.compile("[^a-zA-Z0-9]").matcher(var6).replaceAll("").trim();
            if (!var6.equals(var5)) {
               this.this$0.editText.setText(var5);
               this.this$0.editText.setSelection(var5.length());
            }

            if (this.this$0.mTextWatcher != null) {
               this.this$0.mTextWatcher.onTextChanged(var1, var2, var3, var4);
            }

         }
      };
      View.inflate(var1, R.layout.security_view_edit_code, this);
      TypedArray var9 = var1.obtainStyledAttributes(var2, R.styleable.codeEditView);
      this.type = var9.getInteger(R.styleable.codeEditView_type_codeeditview, 100);
      MyEditText[] var8 = new MyEditText[4];
      this.textViews = var8;
      this.mTvLines = new View[4];
      MyEditText var7 = (MyEditText)this.findViewById(R.id.tv_security_view_edit_code_0);
      Boolean var10 = false;
      var8[0] = var7;
      this.textViews[1] = (MyEditText)this.findViewById(R.id.tv_security_view_edit_code_1);
      this.textViews[2] = (MyEditText)this.findViewById(R.id.tv_security_view_edit_code_2);
      this.textViews[3] = (MyEditText)this.findViewById(R.id.tv_security_view_edit_code_3);
      this.mTvLines[0] = this.findViewById(R.id.v_security_view_edit_code_line_0);
      this.mTvLines[1] = this.findViewById(R.id.v_security_view_edit_code_line_1);
      this.mTvLines[2] = this.findViewById(R.id.v_security_view_edit_code_line_2);
      this.mTvLines[3] = this.findViewById(R.id.v_security_view_edit_code_line_3);
      EditText var11 = (EditText)this.findViewById(R.id.edit_text_view);
      this.editText = var11;
      String var12 = var11.getText().toString().trim();
      this.inputContent = var12;
      if (TextUtils.isEmpty(var12)) {
         this.showOrHideLine(var10);
         this.editText.setCursorVisible(true);
      } else {
         this.editText.setCursorVisible(false);
      }

      int var4 = Color.parseColor("#49A9F1");
      var3 = this.type;
      int var5;
      if (var3 == 100) {
         this.editText.setHintTextColor(var9.getColor(R.styleable.codeEditView_hint_color, 0));
         this.editText.setHint(var9.getString(R.styleable.codeEditView_hint_codeeditview));
         var5 = this.getResources().getDimensionPixelSize(R.dimen.dp_17);

         for(var3 = 0; var3 < 4; ++var3) {
            this.textViews[var3].setTextColor(var4);
            this.textViews[var3].setTextSize(0, (float)var5);
            this.textViews[var3].setIncludeFontPadding(false);
            this.textViews[var3].setBackgroundResource(R.color.transparent);
         }
      } else if (var3 == 200) {
         this.editText.setHint("");
         int var6 = this.getResources().getDimensionPixelOffset(R.dimen.dp_60);
         var5 = this.getResources().getDimensionPixelSize(R.dimen.dp_38);

         for(var3 = 0; var3 < 4; ++var3) {
            var7 = this.textViews[var3];
            LinearLayout.LayoutParams var13 = (LinearLayout.LayoutParams)var7.getLayoutParams();
            var13.height = var6;
            var13.gravity = 17;
            var7.setLayoutParams(var13);
            var7.setTextColor(var4);
            var7.setTextSize(0, (float)var5);
            var7.setIncludeFontPadding(false);
            var7.setBackgroundResource(R.drawable.security_shape_edit_box);
         }

         this.showOrHideLine(var10);
      }

      this.editText.addTextChangedListener(this.textWatcher);
      var9.recycle();
      SoGouInputService.setEmojiAndAlternativeCloudSwitch(false);
   }

   private void showOrHideLine(Boolean var1) {
      View[] var4 = this.mTvLines;
      if (var4 != null && var4.length > 0) {
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            View var5 = var4[var2];
            if (var1) {
               var5.setVisibility(0);
            } else {
               var5.setVisibility(4);
            }
         }
      }

   }

   public void addTextChangedListener(TextWatcher var1) {
      this.mTextWatcher = var1;
   }

   public String getInputContent() {
      return this.inputContent;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      var2 = this.getWidth();
      this.editText.setPadding(var2 / 8, 0, 0, 0);
   }

   public void requestEditFocus() {
      this.editText.requestFocus();
   }

   public void setLineColor(int var1) {
      View[] var4 = this.mTvLines;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2].setBackgroundColor(var1);
      }

   }

   public void setText(String var1) {
      this.editText.setText(var1);
   }

   public void setTextColor(int var1) {
      MyEditText[] var4 = this.textViews;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2].setTextColor(var1);
      }

   }

   public void setThemeCursorDrawableColor(int var1, String var2) {
      ThemeExpandKt.setViewThemeCursorDrawableColor(this.editText, var1, var2);
   }
}
