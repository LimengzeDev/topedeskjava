package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.util.Pair;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;
import java.util.Calendar;
import java.util.Iterator;

final class MaterialCalendarGridView extends GridView {
   private final Calendar dayCompute;
   private final boolean nestedScrollable;

   public MaterialCalendarGridView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public MaterialCalendarGridView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public MaterialCalendarGridView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.dayCompute = UtcDates.getUtcCalendar();
      if (MaterialDatePicker.isFullscreen(this.getContext())) {
         this.setNextFocusLeftId(R.id.cancel_button);
         this.setNextFocusRightId(R.id.confirm_button);
      }

      this.nestedScrollable = MaterialDatePicker.isNestedScrollable(this.getContext());
      ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat(this) {
         final MaterialCalendarGridView this$0;

         {
            this.this$0 = var1;
         }

         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            var2.setCollectionInfo((Object)null);
         }
      });
   }

   private void gainFocus(int var1, Rect var2) {
      if (var1 == 33) {
         this.setSelection(this.getAdapter().lastPositionInMonth());
      } else if (var1 == 130) {
         this.setSelection(this.getAdapter().firstPositionInMonth());
      } else {
         super.onFocusChanged(true, var1, var2);
      }

   }

   private static int horizontalMidPoint(View var0) {
      return var0.getLeft() + var0.getWidth() / 2;
   }

   private static boolean skipMonth(Long var0, Long var1, Long var2, Long var3) {
      boolean var5 = true;
      boolean var4 = var5;
      if (var0 != null) {
         var4 = var5;
         if (var1 != null) {
            var4 = var5;
            if (var2 != null) {
               if (var3 == null) {
                  var4 = var5;
               } else {
                  var4 = var5;
                  if (var2 <= var1) {
                     if (var3 < var0) {
                        var4 = var5;
                     } else {
                        var4 = false;
                     }
                  }
               }
            }
         }
      }

      return var4;
   }

   public MonthAdapter getAdapter() {
      return (MonthAdapter)super.getAdapter();
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.getAdapter().notifyDataSetChanged();
   }

   protected final void onDraw(Canvas var1) {
      super.onDraw(var1);
      MonthAdapter var20 = this.getAdapter();
      DateSelector var21 = var20.dateSelector;
      CalendarStyle var22 = var20.calendarStyle;
      Long var24 = var20.getItem(var20.firstPositionInMonth());
      Long var23 = var20.getItem(var20.lastPositionInMonth());
      Iterator var25 = var21.getSelectedRanges().iterator();

      while(true) {
         MonthAdapter var27;
         label74:
         while(true) {
            if (!var25.hasNext()) {
               return;
            }

            Pair var26 = (Pair)var25.next();
            var27 = var20;
            if (var26.first == null) {
               break;
            }

            if (var26.second != null) {
               long var17 = (Long)var26.first;
               long var15 = (Long)var26.second;
               if (!skipMonth(var24, var23, var17, var15)) {
                  boolean var19 = ViewUtils.isLayoutRtl(this);
                  int var2;
                  int var6;
                  if (var17 < var24) {
                     var6 = var20.firstPositionInMonth();
                     if (var20.isFirstInRow(var6)) {
                        var2 = 0;
                     } else if (!var19) {
                        var2 = this.getChildAt(var6 - 1).getRight();
                     } else {
                        var2 = this.getChildAt(var6 - 1).getLeft();
                     }
                  } else {
                     this.dayCompute.setTimeInMillis(var17);
                     var6 = var20.dayToPosition(this.dayCompute.get(5));
                     var2 = horizontalMidPoint(this.getChildAt(var6));
                  }

                  int var3;
                  int var7;
                  if (var15 > var23) {
                     var7 = Math.min(var20.lastPositionInMonth(), this.getChildCount() - 1);
                     if (var20.isLastInRow(var7)) {
                        var3 = this.getWidth();
                     } else if (!var19) {
                        var3 = this.getChildAt(var7).getRight();
                     } else {
                        var3 = this.getChildAt(var7).getLeft();
                     }
                  } else {
                     this.dayCompute.setTimeInMillis(var15);
                     var7 = var20.dayToPosition(this.dayCompute.get(5));
                     var3 = horizontalMidPoint(this.getChildAt(var7));
                  }

                  int var8 = (int)var20.getItemId(var6);
                  int var10 = (int)var20.getItemId(var7);

                  while(true) {
                     var27 = var20;
                     if (var8 > var10) {
                        break label74;
                     }

                     int var5 = this.getNumColumns() * var8;
                     int var9 = this.getNumColumns() + var5 - 1;
                     View var28 = this.getChildAt(var5);
                     int var14 = var28.getTop();
                     int var11 = var22.day.getTopInset();
                     int var13 = var28.getBottom();
                     int var12 = var22.day.getBottomInset();
                     int var4;
                     if (!var19) {
                        if (var5 > var6) {
                           var4 = 0;
                        } else {
                           var4 = var2;
                        }

                        if (var7 > var9) {
                           var9 = this.getWidth();
                           var5 = var4;
                           var4 = var9;
                        } else {
                           var5 = var4;
                           var4 = var3;
                        }
                     } else {
                        if (var7 > var9) {
                           var4 = 0;
                        } else {
                           var4 = var3;
                        }

                        if (var5 > var6) {
                           var5 = this.getWidth();
                        } else {
                           var5 = var2;
                        }

                        var9 = var4;
                        var4 = var5;
                        var5 = var9;
                     }

                     var1.drawRect((float)var5, (float)(var14 + var11), (float)var4, (float)(var13 - var12), var22.rangeFill);
                     ++var8;
                  }
               }
            }
         }

         var20 = var27;
      }
   }

   protected void onFocusChanged(boolean var1, int var2, Rect var3) {
      if (var1) {
         this.gainFocus(var2, var3);
      } else {
         super.onFocusChanged(false, var2, var3);
      }

   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      if (!super.onKeyDown(var1, var2)) {
         return false;
      } else if (this.getSelectedItemPosition() != -1 && this.getSelectedItemPosition() < this.getAdapter().firstPositionInMonth()) {
         if (19 == var1) {
            this.setSelection(this.getAdapter().firstPositionInMonth());
            return true;
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   public void onMeasure(int var1, int var2) {
      if (this.nestedScrollable) {
         super.onMeasure(var1, MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
         this.getLayoutParams().height = this.getMeasuredHeight();
      } else {
         super.onMeasure(var1, var2);
      }

   }

   public final void setAdapter(ListAdapter var1) {
      if (var1 instanceof MonthAdapter) {
         super.setAdapter(var1);
      } else {
         throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName()));
      }
   }

   public void setSelection(int var1) {
      if (var1 < this.getAdapter().firstPositionInMonth()) {
         super.setSelection(this.getAdapter().firstPositionInMonth());
      } else {
         super.setSelection(var1);
      }

   }
}
