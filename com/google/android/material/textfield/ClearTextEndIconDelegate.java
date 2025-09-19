package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.content.res.AppCompatResources;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;

class ClearTextEndIconDelegate extends EndIconDelegate {
   private static final int ANIMATION_FADE_DURATION = 100;
   private static final int ANIMATION_SCALE_DURATION = 150;
   private static final float ANIMATION_SCALE_FROM_VALUE = 0.8F;
   private final TextWatcher clearTextEndIconTextWatcher = new TextWatcher(this) {
      final ClearTextEndIconDelegate this$0;

      {
         this.this$0 = var1;
      }

      public void afterTextChanged(Editable var1) {
         if (this.this$0.textInputLayout.getSuffixText() == null) {
            this.this$0.animateIcon(ClearTextEndIconDelegate.hasText(var1));
         }
      }

      public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
      }

      public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
      }
   };
   private final TextInputLayout.OnEditTextAttachedListener clearTextOnEditTextAttachedListener = new TextInputLayout.OnEditTextAttachedListener(this) {
      final ClearTextEndIconDelegate this$0;

      {
         this.this$0 = var1;
      }

      public void onEditTextAttached(TextInputLayout var1) {
         EditText var3 = var1.getEditText();
         boolean var2;
         if (var3.hasFocus() && ClearTextEndIconDelegate.hasText(var3.getText())) {
            var2 = true;
         } else {
            var2 = false;
         }

         var1.setEndIconVisible(var2);
         var1.setEndIconCheckable(false);
         var3.setOnFocusChangeListener(this.this$0.onFocusChangeListener);
         var3.removeTextChangedListener(this.this$0.clearTextEndIconTextWatcher);
         var3.addTextChangedListener(this.this$0.clearTextEndIconTextWatcher);
      }
   };
   private final TextInputLayout.OnEndIconChangedListener endIconChangedListener = new TextInputLayout.OnEndIconChangedListener(this) {
      final ClearTextEndIconDelegate this$0;

      {
         this.this$0 = var1;
      }

      public void onEndIconChanged(TextInputLayout var1, int var2) {
         EditText var3 = var1.getEditText();
         if (var3 != null && var2 == 2) {
            var3.post(new Runnable(this, var3) {
               final <undefinedtype> this$1;
               final EditText val$editText;

               {
                  this.this$1 = var1;
                  this.val$editText = var2;
               }

               public void run() {
                  this.val$editText.removeTextChangedListener(this.this$1.this$0.clearTextEndIconTextWatcher);
               }
            });
            if (var3.getOnFocusChangeListener() == this.this$0.onFocusChangeListener) {
               var3.setOnFocusChangeListener((View.OnFocusChangeListener)null);
            }
         }

      }
   };
   private AnimatorSet iconInAnim;
   private ValueAnimator iconOutAnim;
   private final View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener(this) {
      final ClearTextEndIconDelegate this$0;

      {
         this.this$0 = var1;
      }

      public void onFocusChange(View var1, boolean var2) {
         boolean var4 = TextUtils.isEmpty(((EditText)var1).getText());
         boolean var3 = true;
         ClearTextEndIconDelegate var5 = this.this$0;
         if (var4 ^ true && var2) {
            var2 = var3;
         } else {
            var2 = false;
         }

         var5.animateIcon(var2);
      }
   };

   ClearTextEndIconDelegate(TextInputLayout var1) {
      super(var1);
   }

   private void animateIcon(boolean var1) {
      boolean var2;
      if (this.textInputLayout.isEndIconVisible() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var1 && !this.iconInAnim.isRunning()) {
         this.iconOutAnim.cancel();
         this.iconInAnim.start();
         if (var2) {
            this.iconInAnim.end();
         }
      } else if (!var1) {
         this.iconInAnim.cancel();
         this.iconOutAnim.start();
         if (var2) {
            this.iconOutAnim.end();
         }
      }

   }

   private ValueAnimator getAlphaAnimator(float... var1) {
      ValueAnimator var2 = ValueAnimator.ofFloat(var1);
      var2.setInterpolator(AnimationUtils.LINEAR_INTERPOLATOR);
      var2.setDuration(100L);
      var2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
         final ClearTextEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            float var2 = (Float)var1.getAnimatedValue();
            this.this$0.endIconView.setAlpha(var2);
         }
      });
      return var2;
   }

   private ValueAnimator getScaleAnimator() {
      ValueAnimator var1 = ValueAnimator.ofFloat(new float[]{0.8F, 1.0F});
      var1.setInterpolator(AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR);
      var1.setDuration(150L);
      var1.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
         final ClearTextEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            float var2 = (Float)var1.getAnimatedValue();
            this.this$0.endIconView.setScaleX(var2);
            this.this$0.endIconView.setScaleY(var2);
         }
      });
      return var1;
   }

   private static boolean hasText(Editable var0) {
      boolean var1;
      if (var0.length() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void initAnimators() {
      ValueAnimator var2 = this.getScaleAnimator();
      ValueAnimator var1 = this.getAlphaAnimator(0.0F, 1.0F);
      AnimatorSet var3 = new AnimatorSet();
      this.iconInAnim = var3;
      var3.playTogether(new Animator[]{var2, var1});
      this.iconInAnim.addListener(new AnimatorListenerAdapter(this) {
         final ClearTextEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationStart(Animator var1) {
            this.this$0.textInputLayout.setEndIconVisible(true);
         }
      });
      var1 = this.getAlphaAnimator(1.0F, 0.0F);
      this.iconOutAnim = var1;
      var1.addListener(new AnimatorListenerAdapter(this) {
         final ClearTextEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.textInputLayout.setEndIconVisible(false);
         }
      });
   }

   void initialize() {
      this.textInputLayout.setEndIconDrawable(AppCompatResources.getDrawable(this.context, R.drawable.mtrl_ic_cancel));
      this.textInputLayout.setEndIconContentDescription(this.textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
      this.textInputLayout.setEndIconOnClickListener(new View.OnClickListener(this) {
         final ClearTextEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            Editable var2 = this.this$0.textInputLayout.getEditText().getText();
            if (var2 != null) {
               var2.clear();
            }

            this.this$0.textInputLayout.refreshEndIconDrawableState();
         }
      });
      this.textInputLayout.addOnEditTextAttachedListener(this.clearTextOnEditTextAttachedListener);
      this.textInputLayout.addOnEndIconChangedListener(this.endIconChangedListener);
      this.initAnimators();
   }

   void onSuffixVisibilityChanged(boolean var1) {
      if (this.textInputLayout.getSuffixText() != null) {
         this.animateIcon(var1);
      }
   }
}
