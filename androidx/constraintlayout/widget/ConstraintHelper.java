package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.util.Arrays;
import java.util.HashMap;

public abstract class ConstraintHelper extends View {
   protected int mCount;
   protected Helper mHelperWidget;
   protected int[] mIds = new int[32];
   private HashMap<Integer, String> mMap = new HashMap();
   protected String mReferenceIds;
   protected String mReferenceTags;
   protected boolean mUseViewMeasure = false;
   private View[] mViews = null;
   protected Context myContext;

   public ConstraintHelper(Context var1) {
      super(var1);
      this.myContext = var1;
      this.init((AttributeSet)null);
   }

   public ConstraintHelper(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.myContext = var1;
      this.init(var2);
   }

   public ConstraintHelper(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.myContext = var1;
      this.init(var2);
   }

   private void addID(String var1) {
      if (var1 != null && var1.length() != 0) {
         if (this.myContext == null) {
            return;
         }

         var1 = var1.trim();
         if (this.getParent() instanceof ConstraintLayout) {
            ConstraintLayout var3 = (ConstraintLayout)this.getParent();
         }

         int var2 = this.findId(var1);
         if (var2 != 0) {
            this.mMap.put(var2, var1);
            this.addRscID(var2);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Could not find id of \"");
            var4.append(var1);
            var4.append("\"");
            Log.w("ConstraintHelper", var4.toString());
         }
      }

   }

   private void addRscID(int var1) {
      if (var1 != this.getId()) {
         int var2 = this.mCount;
         int[] var3 = this.mIds;
         if (var2 + 1 > var3.length) {
            this.mIds = Arrays.copyOf(var3, var3.length * 2);
         }

         var3 = this.mIds;
         var2 = this.mCount;
         var3[var2] = var1;
         this.mCount = var2 + 1;
      }
   }

   private void addTag(String var1) {
      if (var1 != null && var1.length() != 0) {
         if (this.myContext == null) {
            return;
         }

         String var4 = var1.trim();
         ConstraintLayout var7 = null;
         if (this.getParent() instanceof ConstraintLayout) {
            var7 = (ConstraintLayout)this.getParent();
         }

         if (var7 == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
         }

         int var3 = var7.getChildCount();

         for(int var2 = 0; var2 < var3; ++var2) {
            View var5 = var7.getChildAt(var2);
            ViewGroup.LayoutParams var6 = var5.getLayoutParams();
            if (var6 instanceof ConstraintLayout.LayoutParams && var4.equals(((ConstraintLayout.LayoutParams)var6).constraintTag)) {
               if (var5.getId() == -1) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("to use ConstraintTag view ");
                  var8.append(var5.getClass().getSimpleName());
                  var8.append(" must have an ID");
                  Log.w("ConstraintHelper", var8.toString());
               } else {
                  this.addRscID(var5.getId());
               }
            }
         }
      }

   }

   private int[] convertReferenceString(View var1, String var2) {
      String[] var7 = var2.split(",");
      var1.getContext();
      int[] var9 = new int[var7.length];
      int var4 = 0;

      int var3;
      int var5;
      for(var3 = 0; var4 < var7.length; var3 = var5) {
         int var6 = this.findId(var7[var4].trim());
         var5 = var3;
         if (var6 != 0) {
            var9[var3] = var6;
            var5 = var3 + 1;
         }

         ++var4;
      }

      int[] var8 = var9;
      if (var3 != var7.length) {
         var8 = Arrays.copyOf(var9, var3);
      }

      return var8;
   }

   private int findId(ConstraintLayout var1, String var2) {
      if (var2 != null && var1 != null) {
         Resources var8 = this.myContext.getResources();
         if (var8 == null) {
            return 0;
         }

         int var4 = var1.getChildCount();

         for(int var3 = 0; var3 < var4; ++var3) {
            View var7 = var1.getChildAt(var3);
            if (var7.getId() != -1) {
               String var5 = null;

               label33: {
                  String var6;
                  try {
                     var6 = var8.getResourceEntryName(var7.getId());
                  } catch (Resources.NotFoundException var9) {
                     break label33;
                  }

                  var5 = var6;
               }

               if (var2.equals(var5)) {
                  return var7.getId();
               }
            }
         }
      }

      return 0;
   }

   private int findId(String var1) {
      ConstraintLayout var5;
      if (this.getParent() instanceof ConstraintLayout) {
         var5 = (ConstraintLayout)this.getParent();
      } else {
         var5 = null;
      }

      boolean var4 = this.isInEditMode();
      int var2 = 0;
      int var3 = var2;
      if (var4) {
         var3 = var2;
         if (var5 != null) {
            Object var6 = var5.getDesignInformation(0, var1);
            var3 = var2;
            if (var6 instanceof Integer) {
               var3 = (Integer)var6;
            }
         }
      }

      var2 = var3;
      if (var3 == 0) {
         var2 = var3;
         if (var5 != null) {
            var2 = this.findId(var5, var1);
         }
      }

      var3 = var2;
      if (var2 == 0) {
         try {
            var3 = R.id.class.getField(var1).getInt((Object)null);
         } catch (Exception var7) {
            var3 = var2;
         }
      }

      var2 = var3;
      if (var3 == 0) {
         var2 = this.myContext.getResources().getIdentifier(var1, "id", this.myContext.getPackageName());
      }

      return var2;
   }

   public void addView(View var1) {
      if (var1 != this) {
         if (var1.getId() == -1) {
            Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
         } else if (var1.getParent() == null) {
            Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
         } else {
            this.mReferenceIds = null;
            this.addRscID(var1.getId());
            this.requestLayout();
         }
      }
   }

   protected void applyLayoutFeatures() {
      ViewParent var1 = this.getParent();
      if (var1 != null && var1 instanceof ConstraintLayout) {
         this.applyLayoutFeatures((ConstraintLayout)var1);
      }

   }

   protected void applyLayoutFeatures(ConstraintLayout var1) {
      int var4 = this.getVisibility();
      float var2;
      if (VERSION.SDK_INT >= 21) {
         var2 = this.getElevation();
      } else {
         var2 = 0.0F;
      }

      for(int var3 = 0; var3 < this.mCount; ++var3) {
         View var5 = var1.getViewById(this.mIds[var3]);
         if (var5 != null) {
            var5.setVisibility(var4);
            if (var2 > 0.0F && VERSION.SDK_INT >= 21) {
               var5.setTranslationZ(var5.getTranslationZ() + var2);
            }
         }
      }

   }

   public int[] getReferencedIds() {
      return Arrays.copyOf(this.mIds, this.mCount);
   }

   protected View[] getViews(ConstraintLayout var1) {
      View[] var4 = this.mViews;
      if (var4 == null || var4.length != this.mCount) {
         this.mViews = new View[this.mCount];
      }

      for(int var2 = 0; var2 < this.mCount; ++var2) {
         int var3 = this.mIds[var2];
         this.mViews[var2] = var1.getViewById(var3);
      }

      return this.mViews;
   }

   protected void init(AttributeSet var1) {
      if (var1 != null) {
         TypedArray var6 = this.getContext().obtainStyledAttributes(var1, R.styleable.ConstraintLayout_Layout);
         int var3 = var6.getIndexCount();

         for(int var2 = 0; var2 < var3; ++var2) {
            int var4 = var6.getIndex(var2);
            String var5;
            if (var4 == R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
               var5 = var6.getString(var4);
               this.mReferenceIds = var5;
               this.setIds(var5);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
               var5 = var6.getString(var4);
               this.mReferenceTags = var5;
               this.setReferenceTags(var5);
            }
         }

         var6.recycle();
      }

   }

   public void loadParameters(ConstraintSet.Constraint var1, HelperWidget var2, ConstraintLayout.LayoutParams var3, SparseArray<ConstraintWidget> var4) {
      if (var1.layout.mReferenceIds != null) {
         this.setReferencedIds(var1.layout.mReferenceIds);
      } else if (var1.layout.mReferenceIdString != null && var1.layout.mReferenceIdString.length() > 0) {
         var1.layout.mReferenceIds = this.convertReferenceString(this, var1.layout.mReferenceIdString);
      }

      var2.removeAllIds();
      if (var1.layout.mReferenceIds != null) {
         for(int var5 = 0; var5 < var1.layout.mReferenceIds.length; ++var5) {
            ConstraintWidget var6 = (ConstraintWidget)var4.get(var1.layout.mReferenceIds[var5]);
            if (var6 != null) {
               var2.add(var6);
            }
         }
      }

   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      String var1 = this.mReferenceIds;
      if (var1 != null) {
         this.setIds(var1);
      }

      var1 = this.mReferenceTags;
      if (var1 != null) {
         this.setReferenceTags(var1);
      }

   }

   public void onDraw(Canvas var1) {
   }

   protected void onMeasure(int var1, int var2) {
      if (this.mUseViewMeasure) {
         super.onMeasure(var1, var2);
      } else {
         this.setMeasuredDimension(0, 0);
      }

   }

   public void removeView(View var1) {
      int var3 = var1.getId();
      if (var3 != -1) {
         this.mReferenceIds = null;

         label26:
         for(int var2 = 0; var2 < this.mCount; ++var2) {
            if (this.mIds[var2] == var3) {
               while(true) {
                  var3 = this.mCount;
                  if (var2 >= var3 - 1) {
                     this.mIds[var3 - 1] = 0;
                     this.mCount = var3 - 1;
                     break label26;
                  }

                  int[] var4 = this.mIds;
                  var3 = var2 + 1;
                  var4[var2] = var4[var3];
                  var2 = var3;
               }
            }
         }

         this.requestLayout();
      }
   }

   public void resolveRtl(ConstraintWidget var1, boolean var2) {
   }

   protected void setIds(String var1) {
      this.mReferenceIds = var1;
      if (var1 != null) {
         int var2 = 0;
         this.mCount = 0;

         while(true) {
            int var3 = var1.indexOf(44, var2);
            if (var3 == -1) {
               this.addID(var1.substring(var2));
               return;
            }

            this.addID(var1.substring(var2, var3));
            var2 = var3 + 1;
         }
      }
   }

   protected void setReferenceTags(String var1) {
      this.mReferenceTags = var1;
      if (var1 != null) {
         int var2 = 0;
         this.mCount = 0;

         while(true) {
            int var3 = var1.indexOf(44, var2);
            if (var3 == -1) {
               this.addTag(var1.substring(var2));
               return;
            }

            this.addTag(var1.substring(var2, var3));
            var2 = var3 + 1;
         }
      }
   }

   public void setReferencedIds(int[] var1) {
      this.mReferenceIds = null;
      int var2 = 0;

      for(this.mCount = 0; var2 < var1.length; ++var2) {
         this.addRscID(var1[var2]);
      }

   }

   public void setTag(int var1, Object var2) {
      super.setTag(var1, var2);
      if (var2 == null && this.mReferenceIds == null) {
         this.addRscID(var1);
      }

   }

   public void updatePostConstraints(ConstraintLayout var1) {
   }

   public void updatePostLayout(ConstraintLayout var1) {
   }

   public void updatePostMeasure(ConstraintLayout var1) {
   }

   public void updatePreDraw(ConstraintLayout var1) {
   }

   public void updatePreLayout(ConstraintWidgetContainer var1, Helper var2, SparseArray<ConstraintWidget> var3) {
      var2.removeAllIds();

      for(int var4 = 0; var4 < this.mCount; ++var4) {
         var2.add((ConstraintWidget)var3.get(this.mIds[var4]));
      }

   }

   public void updatePreLayout(ConstraintLayout var1) {
      if (this.isInEditMode()) {
         this.setIds(this.mReferenceIds);
      }

      Helper var4 = this.mHelperWidget;
      if (var4 != null) {
         var4.removeAllIds();

         for(int var2 = 0; var2 < this.mCount; ++var2) {
            int var3 = this.mIds[var2];
            View var5 = var1.getViewById(var3);
            View var7 = var5;
            if (var5 == null) {
               String var6 = (String)this.mMap.get(var3);
               var3 = this.findId(var1, var6);
               var7 = var5;
               if (var3 != 0) {
                  this.mIds[var2] = var3;
                  this.mMap.put(var3, var6);
                  var7 = var1.getViewById(var3);
               }
            }

            if (var7 != null) {
               this.mHelperWidget.add(var1.getViewWidget(var7));
            }
         }

         this.mHelperWidget.updateConstraints(var1.mLayoutWidget);
      }
   }

   public void validateParams() {
      if (this.mHelperWidget != null) {
         ViewGroup.LayoutParams var1 = this.getLayoutParams();
         if (var1 instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams)var1).widget = (ConstraintWidget)this.mHelperWidget;
         }

      }
   }
}
