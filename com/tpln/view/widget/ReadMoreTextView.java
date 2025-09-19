package com.tpln.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.R;

public class ReadMoreTextView extends AppCompatTextView {
   private static final boolean DEFAULT_SHOW_TRIM_EXPANDED_TEXT = true;
   private static final int DEFAULT_TRIM_LENGTH = 240;
   private static final int DEFAULT_TRIM_LINES = 2;
   private static final String ELLIPSIZE = "... ";
   private static final int INVALID_END_INDEX = -1;
   private static final String TAG = "ReadMoreTextView";
   private static final int TRIM_MODE_LENGTH = 1;
   private static final int TRIM_MODE_LINES = 0;
   private TextView.BufferType bufferType;
   private int colorClickableText;
   private Bitmap down;
   private boolean hasDrawObserver;
   private int lineEndIndex;
   private View.OnClickListener onClickListener;
   private boolean readMore;
   private boolean showTrimExpandedText;
   private boolean showTrimIcon;
   private CharSequence text;
   private CharSequence trimCollapsedText;
   private CharSequence trimExpandedText;
   private int trimLength;
   private int trimLines;
   private int trimMode;
   private Bitmap up;
   private ReadMoreClickableSpan viewMoreSpan;

   public ReadMoreTextView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public ReadMoreTextView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.readMore = true;
      this.showTrimIcon = true;
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.ReadMoreTextView);
      this.trimLength = var5.getInt(R.styleable.ReadMoreTextView_trimLength, 240);
      int var4 = var5.getResourceId(R.styleable.ReadMoreTextView_trimCollapsedText, R.string.expand);
      int var3 = var5.getResourceId(R.styleable.ReadMoreTextView_trimExpandedText, R.string.fold);
      this.showTrimIcon = var5.getBoolean(R.styleable.ReadMoreTextView_showTrimIcon, false);
      this.trimCollapsedText = this.getResources().getString(var4);
      this.trimExpandedText = this.getResources().getString(var3);
      this.trimLines = var5.getInt(R.styleable.ReadMoreTextView_trimLines, 2);
      this.colorClickableText = var5.getColor(R.styleable.ReadMoreTextView_colorClickableText, ContextCompat.getColor(var1, R.color.color2782D7));
      this.showTrimExpandedText = var5.getBoolean(R.styleable.ReadMoreTextView_showTrimExpandedText, true);
      this.trimMode = var5.getInt(R.styleable.ReadMoreTextView_trimMode, 0);
      var5.recycle();
      this.viewMoreSpan = new ReadMoreClickableSpan(this);
      this.onGlobalLayoutLineEndIndex();
   }

   private CharSequence addClickableSpan(boolean var1, SpannableStringBuilder var2, CharSequence var3) {
      if (this.showTrimIcon) {
         var2.setSpan(this.viewMoreSpan, var2.length() - var3.length(), var2.length(), 33);
         var2.append("\t");
         Context var5 = this.getContext();
         int var4;
         if (var1) {
            var4 = R.drawable.top;
         } else {
            var4 = R.drawable.bottom;
         }

         var2.setSpan(new CenterImageSpan(var5, var4), var2.length() - 1, var2.length(), 17);
         return var2;
      } else {
         var2.setSpan(this.viewMoreSpan, var2.length() - var3.length(), var2.length(), 33);
         return var2;
      }
   }

   private CharSequence getDisplayableText() {
      return this.getTrimmedText(this.text);
   }

   private CharSequence getTrimmedText(CharSequence var1) {
      if (this.trimMode == 1 && var1 != null && var1.length() > this.trimLength) {
         return this.readMore ? this.updateCollapsedText() : this.updateExpandedText();
      } else {
         CharSequence var2 = var1;
         if (this.trimMode == 0) {
            var2 = var1;
            if (var1 != null) {
               var2 = var1;
               if (this.lineEndIndex > 0) {
                  if (this.readMore) {
                     return this.updateCollapsedText();
                  }

                  var2 = this.updateExpandedText();
               }
            }
         }

         return var2;
      }
   }

   private void onGlobalLayoutLineEndIndex() {
      if (this.trimMode == 0) {
         this.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener(this) {
            final ReadMoreTextView this$0;

            {
               this.this$0 = var1;
            }

            public void onGlobalLayout() {
               if (!this.this$0.hasDrawObserver && this.this$0.getLineCount() > 1) {
                  this.this$0.refreshLineEndIndex();
                  this.this$0.setText();
                  this.this$0.hasDrawObserver = true;
                  this.this$0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
               }

            }
         });
      }

   }

   private void refreshLineEndIndex() {
      Exception var10000;
      label53: {
         int var1;
         boolean var10001;
         try {
            var1 = this.trimLines;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label53;
         }

         if (var1 == 0) {
            try {
               this.lineEndIndex = this.getLayout().getLineEnd(0);
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         } else {
            label54: {
               label48: {
                  if (var1 > 0) {
                     try {
                        if (this.getLineCount() >= this.trimLines) {
                           if (this.getLineCount() <= this.trimLines) {
                              break label48;
                           }

                           this.lineEndIndex = this.getLayout().getLineEnd(this.trimLines - 1);
                           return;
                        }
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label54;
                     }
                  }

                  try {
                     this.lineEndIndex = -1;
                     return;
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label54;
                  }
               }

               try {
                  this.lineEndIndex = this.getText().length();
                  return;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }
         }
      }

      Exception var2 = var10000;
      var2.printStackTrace();
   }

   private void setText() {
      super.setText(this.getDisplayableText(), this.bufferType);
      this.setMovementMethod(LinkMovementMethod.getInstance());
      this.setHighlightColor(0);
   }

   private CharSequence updateCollapsedText() {
      int var1;
      int var2;
      label25: {
         var1 = this.text.length();
         var2 = this.trimMode;
         if (var2 != 0) {
            if (var2 != 1) {
               break label25;
            }

            var1 = this.trimLength;
         } else {
            var2 = this.lineEndIndex - (4 + this.trimCollapsedText.length() + 1);
            if (var2 >= 0) {
               var1 = var2;
               if (var2 > this.text.length()) {
                  var1 = this.text.length();
               }
               break label25;
            }

            var1 = this.trimLength;
         }

         ++var1;
      }

      var2 = var1;
      if (this.text.length() < var1) {
         var2 = this.text.length();
      }

      return this.addClickableSpan(false, (new SpannableStringBuilder(this.text, 0, var2)).append("... ").append(this.trimCollapsedText), this.trimCollapsedText);
   }

   private CharSequence updateExpandedText() {
      if (this.showTrimExpandedText) {
         CharSequence var1 = this.text;
         return this.addClickableSpan(true, (new SpannableStringBuilder(var1, 0, var1.length())).append(this.trimExpandedText), this.trimExpandedText);
      } else {
         return this.text;
      }
   }

   public void setColorClickableText(int var1) {
      this.colorClickableText = var1;
   }

   public void setInfoClick(View.OnClickListener var1) {
      this.onClickListener = var1;
   }

   public void setText(CharSequence var1, TextView.BufferType var2) {
      this.text = var1;
      this.bufferType = var2;
      this.hasDrawObserver = false;
      this.setText();
   }

   public void setTrimCollapsedText(CharSequence var1) {
      this.trimCollapsedText = var1;
   }

   public void setTrimExpandedText(CharSequence var1) {
      this.trimExpandedText = var1;
   }

   public void setTrimLength(int var1) {
      this.trimLength = var1;
      this.setText();
   }

   public void setTrimLines(int var1) {
      this.trimLines = var1;
   }

   public void setTrimMode(int var1) {
      this.trimMode = var1;
   }

   private class ReadMoreClickableSpan extends ClickableSpan {
      final ReadMoreTextView this$0;

      private ReadMoreClickableSpan(ReadMoreTextView var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ReadMoreClickableSpan(ReadMoreTextView var1, Object var2) {
         this(var1);
      }

      public void onClick(View var1) {
         if (this.this$0.onClickListener != null) {
            this.this$0.onClickListener.onClick((View)null);
         }

         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }

      public void updateDrawState(TextPaint var1) {
         var1.setColor(this.this$0.colorClickableText);
      }
   }
}
