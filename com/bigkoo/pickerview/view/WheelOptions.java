package com.bigkoo.pickerview.view;

import android.graphics.Typeface;
import android.view.View;
import com.bigkoo.pickerview.adapter.ArrayWheelAdapter;
import com.bigkoo.pickerview.listener.OnOptionsSelectChangeListener;
import com.contrarywind.listener.OnItemSelectedListener;
import com.contrarywind.view.WheelView;
import com.tpln.view.R.id;
import java.util.List;

public class WheelOptions<T> {
   private boolean isRestoreItem;
   private boolean linkage = true;
   private List<T> mOptions1Items;
   private List<List<T>> mOptions2Items;
   private List<List<List<T>>> mOptions3Items;
   private OnOptionsSelectChangeListener optionsSelectChangeListener;
   private View view;
   private OnItemSelectedListener wheelListener_option1;
   private OnItemSelectedListener wheelListener_option2;
   private WheelView wv_option1;
   private WheelView wv_option2;
   private WheelView wv_option3;

   public WheelOptions(View var1, boolean var2) {
      this.isRestoreItem = var2;
      this.view = var1;
      this.wv_option1 = (WheelView)var1.findViewById(id.options1);
      this.wv_option2 = (WheelView)var1.findViewById(id.options2);
      this.wv_option3 = (WheelView)var1.findViewById(id.options3);
   }

   private void itemSelected(int var1, int var2, int var3) {
      if (this.mOptions1Items != null) {
         this.wv_option1.setCurrentItem(var1);
      }

      if (this.mOptions2Items != null) {
         this.wv_option2.setAdapter(new ArrayWheelAdapter((List)this.mOptions2Items.get(var1)));
         this.wv_option2.setCurrentItem(var2);
      }

      if (this.mOptions3Items != null) {
         this.wv_option3.setAdapter(new ArrayWheelAdapter((List)((List)this.mOptions3Items.get(var1)).get(var2)));
         this.wv_option3.setCurrentItem(var3);
      }

   }

   private void setLineSpacingMultiplier() {
   }

   public int[] getCurrentItems() {
      int[] var3 = new int[3];
      int var1 = this.wv_option1.getCurrentItem();
      byte var2 = 0;
      var3[0] = var1;
      List var4 = this.mOptions2Items;
      if (var4 != null && var4.size() > 0) {
         if (this.wv_option2.getCurrentItem() > ((List)this.mOptions2Items.get(var3[0])).size() - 1) {
            var1 = 0;
         } else {
            var1 = this.wv_option2.getCurrentItem();
         }

         var3[1] = var1;
      } else {
         var3[1] = this.wv_option2.getCurrentItem();
      }

      var4 = this.mOptions3Items;
      if (var4 != null && var4.size() > 0) {
         if (this.wv_option3.getCurrentItem() > ((List)((List)this.mOptions3Items.get(var3[0])).get(var3[1])).size() - 1) {
            var1 = var2;
         } else {
            var1 = this.wv_option3.getCurrentItem();
         }

         var3[2] = var1;
      } else {
         var3[2] = this.wv_option3.getCurrentItem();
      }

      return var3;
   }

   public View getView() {
      return this.view;
   }

   public void isCenterLabel(boolean var1) {
      this.wv_option1.isCenterLabel(var1);
      this.wv_option2.isCenterLabel(var1);
      this.wv_option3.isCenterLabel(var1);
   }

   public void setAlphaGradient(boolean var1) {
      this.wv_option1.setAlphaGradient(var1);
      this.wv_option2.setAlphaGradient(var1);
      this.wv_option3.setAlphaGradient(var1);
   }

   public void setCurrentItems(int var1, int var2, int var3) {
      if (this.linkage) {
         this.itemSelected(var1, var2, var3);
      } else {
         this.wv_option1.setCurrentItem(var1);
         this.wv_option2.setCurrentItem(var2);
         this.wv_option3.setCurrentItem(var3);
      }

   }

   public void setCyclic(boolean var1) {
      this.wv_option1.setCyclic(var1);
      this.wv_option2.setCyclic(var1);
      this.wv_option3.setCyclic(var1);
   }

   public void setCyclic(boolean var1, boolean var2, boolean var3) {
      this.wv_option1.setCyclic(var1);
      this.wv_option2.setCyclic(var2);
      this.wv_option3.setCyclic(var3);
   }

   public void setDividerColor(int var1) {
      this.wv_option1.setDividerColor(var1);
      this.wv_option2.setDividerColor(var1);
      this.wv_option3.setDividerColor(var1);
   }

   public void setDividerType(WheelView.DividerType var1) {
      this.wv_option1.setDividerType(var1);
      this.wv_option2.setDividerType(var1);
      this.wv_option3.setDividerType(var1);
   }

   public void setItemsVisible(int var1) {
      this.wv_option1.setItemsVisibleCount(var1);
      this.wv_option2.setItemsVisibleCount(var1);
      this.wv_option3.setItemsVisibleCount(var1);
   }

   public void setLabels(String var1, String var2, String var3) {
      if (var1 != null) {
         this.wv_option1.setLabel(var1);
      }

      if (var2 != null) {
         this.wv_option2.setLabel(var2);
      }

      if (var3 != null) {
         this.wv_option3.setLabel(var3);
      }

   }

   public void setLineSpacingMultiplier(float var1) {
      this.wv_option1.setLineSpacingMultiplier(var1);
      this.wv_option2.setLineSpacingMultiplier(var1);
      this.wv_option3.setLineSpacingMultiplier(var1);
   }

   public void setLinkage(boolean var1) {
      this.linkage = var1;
   }

   public void setNPicker(List<T> var1, List<T> var2, List<T> var3) {
      this.wv_option1.setAdapter(new ArrayWheelAdapter(var1));
      this.wv_option1.setCurrentItem(0);
      if (var2 != null) {
         this.wv_option2.setAdapter(new ArrayWheelAdapter(var2));
      }

      WheelView var4 = this.wv_option2;
      var4.setCurrentItem(var4.getCurrentItem());
      if (var3 != null) {
         this.wv_option3.setAdapter(new ArrayWheelAdapter(var3));
      }

      var4 = this.wv_option3;
      var4.setCurrentItem(var4.getCurrentItem());
      this.wv_option1.setIsOptions(true);
      this.wv_option2.setIsOptions(true);
      this.wv_option3.setIsOptions(true);
      if (this.optionsSelectChangeListener != null) {
         this.wv_option1.setOnItemSelectedListener(new OnItemSelectedListener(this) {
            final WheelOptions this$0;

            {
               this.this$0 = var1;
            }

            public void onItemSelected(int var1) {
               this.this$0.optionsSelectChangeListener.onOptionsSelectChanged(var1, this.this$0.wv_option2.getCurrentItem(), this.this$0.wv_option3.getCurrentItem());
            }
         });
      }

      if (var2 == null) {
         this.wv_option2.setVisibility(8);
      } else {
         this.wv_option2.setVisibility(0);
         if (this.optionsSelectChangeListener != null) {
            this.wv_option2.setOnItemSelectedListener(new OnItemSelectedListener(this) {
               final WheelOptions this$0;

               {
                  this.this$0 = var1;
               }

               public void onItemSelected(int var1) {
                  this.this$0.optionsSelectChangeListener.onOptionsSelectChanged(this.this$0.wv_option1.getCurrentItem(), var1, this.this$0.wv_option3.getCurrentItem());
               }
            });
         }
      }

      if (var3 == null) {
         this.wv_option3.setVisibility(8);
      } else {
         this.wv_option3.setVisibility(0);
         if (this.optionsSelectChangeListener != null) {
            this.wv_option3.setOnItemSelectedListener(new OnItemSelectedListener(this) {
               final WheelOptions this$0;

               {
                  this.this$0 = var1;
               }

               public void onItemSelected(int var1) {
                  this.this$0.optionsSelectChangeListener.onOptionsSelectChanged(this.this$0.wv_option1.getCurrentItem(), this.this$0.wv_option2.getCurrentItem(), var1);
               }
            });
         }
      }

   }

   public void setOptionsSelectChangeListener(OnOptionsSelectChangeListener var1) {
      this.optionsSelectChangeListener = var1;
   }

   public void setPicker(List<T> var1, List<List<T>> var2, List<List<List<T>>> var3) {
      this.mOptions1Items = var1;
      this.mOptions2Items = var2;
      this.mOptions3Items = var3;
      this.wv_option1.setAdapter(new ArrayWheelAdapter(this.mOptions1Items));
      this.wv_option1.setCurrentItem(0);
      if (this.mOptions2Items != null) {
         this.wv_option2.setAdapter(new ArrayWheelAdapter((List)this.mOptions2Items.get(0)));
      }

      WheelView var4 = this.wv_option2;
      var4.setCurrentItem(var4.getCurrentItem());
      if (this.mOptions3Items != null) {
         this.wv_option3.setAdapter(new ArrayWheelAdapter((List)((List)this.mOptions3Items.get(0)).get(0)));
      }

      var4 = this.wv_option3;
      var4.setCurrentItem(var4.getCurrentItem());
      this.wv_option1.setIsOptions(true);
      this.wv_option2.setIsOptions(true);
      this.wv_option3.setIsOptions(true);
      if (this.mOptions2Items == null) {
         this.wv_option2.setVisibility(8);
      } else {
         this.wv_option2.setVisibility(0);
      }

      if (this.mOptions3Items == null) {
         this.wv_option3.setVisibility(8);
      } else {
         this.wv_option3.setVisibility(0);
      }

      this.wheelListener_option1 = new OnItemSelectedListener(this) {
         final WheelOptions this$0;

         {
            this.this$0 = var1;
         }

         public void onItemSelected(int var1) {
            if (this.this$0.mOptions2Items == null) {
               if (this.this$0.optionsSelectChangeListener != null) {
                  this.this$0.optionsSelectChangeListener.onOptionsSelectChanged(this.this$0.wv_option1.getCurrentItem(), 0, 0);
               }
            } else {
               int var2;
               if (!this.this$0.isRestoreItem) {
                  int var3 = this.this$0.wv_option2.getCurrentItem();
                  var2 = var3;
                  if (var3 >= ((List)this.this$0.mOptions2Items.get(var1)).size() - 1) {
                     var2 = ((List)this.this$0.mOptions2Items.get(var1)).size() - 1;
                  }
               } else {
                  var2 = 0;
               }

               this.this$0.wv_option2.setAdapter(new ArrayWheelAdapter((List)this.this$0.mOptions2Items.get(var1)));
               this.this$0.wv_option2.setCurrentItem(var2);
               if (this.this$0.mOptions3Items != null) {
                  this.this$0.wheelListener_option2.onItemSelected(var2);
               } else if (this.this$0.optionsSelectChangeListener != null) {
                  this.this$0.optionsSelectChangeListener.onOptionsSelectChanged(var1, var2, 0);
               }
            }

         }
      };
      this.wheelListener_option2 = new OnItemSelectedListener(this) {
         final WheelOptions this$0;

         {
            this.this$0 = var1;
         }

         public void onItemSelected(int var1) {
            List var5 = this.this$0.mOptions3Items;
            byte var4 = 0;
            if (var5 != null) {
               int var2 = this.this$0.wv_option1.getCurrentItem();
               int var3 = var2;
               if (var2 >= this.this$0.mOptions3Items.size() - 1) {
                  var3 = this.this$0.mOptions3Items.size() - 1;
               }

               var2 = var1;
               if (var1 >= ((List)this.this$0.mOptions2Items.get(var3)).size() - 1) {
                  var2 = ((List)this.this$0.mOptions2Items.get(var3)).size() - 1;
               }

               var1 = var4;
               if (!this.this$0.isRestoreItem) {
                  if (this.this$0.wv_option3.getCurrentItem() >= ((List)((List)this.this$0.mOptions3Items.get(var3)).get(var2)).size() - 1) {
                     var1 = ((List)((List)this.this$0.mOptions3Items.get(var3)).get(var2)).size() - 1;
                  } else {
                     var1 = this.this$0.wv_option3.getCurrentItem();
                  }
               }

               this.this$0.wv_option3.setAdapter(new ArrayWheelAdapter((List)((List)this.this$0.mOptions3Items.get(this.this$0.wv_option1.getCurrentItem())).get(var2)));
               this.this$0.wv_option3.setCurrentItem(var1);
               if (this.this$0.optionsSelectChangeListener != null) {
                  this.this$0.optionsSelectChangeListener.onOptionsSelectChanged(this.this$0.wv_option1.getCurrentItem(), var2, var1);
               }
            } else if (this.this$0.optionsSelectChangeListener != null) {
               this.this$0.optionsSelectChangeListener.onOptionsSelectChanged(this.this$0.wv_option1.getCurrentItem(), var1, 0);
            }

         }
      };
      if (var1 != null && this.linkage) {
         this.wv_option1.setOnItemSelectedListener(this.wheelListener_option1);
      }

      if (var2 != null && this.linkage) {
         this.wv_option2.setOnItemSelectedListener(this.wheelListener_option2);
      }

      if (var3 != null && this.linkage && this.optionsSelectChangeListener != null) {
         this.wv_option3.setOnItemSelectedListener(new OnItemSelectedListener(this) {
            final WheelOptions this$0;

            {
               this.this$0 = var1;
            }

            public void onItemSelected(int var1) {
               this.this$0.optionsSelectChangeListener.onOptionsSelectChanged(this.this$0.wv_option1.getCurrentItem(), this.this$0.wv_option2.getCurrentItem(), var1);
            }
         });
      }

   }

   public void setTextColorCenter(int var1) {
      this.wv_option1.setTextColorCenter(var1);
      this.wv_option2.setTextColorCenter(var1);
      this.wv_option3.setTextColorCenter(var1);
   }

   public void setTextColorOut(int var1) {
      this.wv_option1.setTextColorOut(var1);
      this.wv_option2.setTextColorOut(var1);
      this.wv_option3.setTextColorOut(var1);
   }

   public void setTextContentSize(int var1) {
      WheelView var3 = this.wv_option1;
      float var2 = (float)var1;
      var3.setTextSize(var2);
      this.wv_option2.setTextSize(var2);
      this.wv_option3.setTextSize(var2);
   }

   public void setTextXOffset(int var1, int var2, int var3) {
      this.wv_option1.setTextXOffset(var1);
      this.wv_option2.setTextXOffset(var2);
      this.wv_option3.setTextXOffset(var3);
   }

   public void setTypeface(Typeface var1) {
      this.wv_option1.setTypeface(var1);
      this.wv_option2.setTypeface(var1);
      this.wv_option3.setTypeface(var1);
   }

   public void setView(View var1) {
      this.view = var1;
   }
}
