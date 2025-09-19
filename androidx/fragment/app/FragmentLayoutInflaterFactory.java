package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R;

class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {
   private static final String TAG = "FragmentManager";
   final FragmentManager mFragmentManager;

   FragmentLayoutInflaterFactory(FragmentManager var1) {
      this.mFragmentManager = var1;
   }

   public View onCreateView(View var1, String var2, Context var3, AttributeSet var4) {
      if (FragmentContainerView.class.getName().equals(var2)) {
         return new FragmentContainerView(var3, var4, this.mFragmentManager);
      } else {
         boolean var8 = "fragment".equals(var2);
         Fragment var14 = null;
         if (!var8) {
            return null;
         } else {
            String var9 = var4.getAttributeValue((String)null, "class");
            TypedArray var12 = var3.obtainStyledAttributes(var4, R.styleable.Fragment);
            String var10 = var9;
            if (var9 == null) {
               var10 = var12.getString(R.styleable.Fragment_android_name);
            }

            int var7 = var12.getResourceId(R.styleable.Fragment_android_id, -1);
            String var11 = var12.getString(R.styleable.Fragment_android_tag);
            var12.recycle();
            if (var10 != null && FragmentFactory.isFragmentClass(var3.getClassLoader(), var10)) {
               int var5;
               if (var1 != null) {
                  var5 = var1.getId();
               } else {
                  var5 = 0;
               }

               StringBuilder var13;
               if (var5 == -1 && var7 == -1 && var11 == null) {
                  var13 = new StringBuilder();
                  var13.append(var4.getPositionDescription());
                  var13.append(": Must specify unique android:id, android:tag, or have a parent with an id for ");
                  var13.append(var10);
                  throw new IllegalArgumentException(var13.toString());
               } else {
                  if (var7 != -1) {
                     var14 = this.mFragmentManager.findFragmentById(var7);
                  }

                  Fragment var18 = var14;
                  if (var14 == null) {
                     var18 = var14;
                     if (var11 != null) {
                        var18 = this.mFragmentManager.findFragmentByTag(var11);
                     }
                  }

                  var14 = var18;
                  if (var18 == null) {
                     var14 = var18;
                     if (var5 != -1) {
                        var14 = this.mFragmentManager.findFragmentById(var5);
                     }
                  }

                  Fragment var15;
                  StringBuilder var16;
                  FragmentStateManager var17;
                  FragmentStateManager var19;
                  if (var14 == null) {
                     var14 = this.mFragmentManager.getFragmentFactory().instantiate(var3.getClassLoader(), var10);
                     var14.mFromLayout = true;
                     int var6;
                     if (var7 != 0) {
                        var6 = var7;
                     } else {
                        var6 = var5;
                     }

                     var14.mFragmentId = var6;
                     var14.mContainerId = var5;
                     var14.mTag = var11;
                     var14.mInLayout = true;
                     var14.mFragmentManager = this.mFragmentManager;
                     var14.mHost = this.mFragmentManager.getHost();
                     var14.onInflate(this.mFragmentManager.getHost().getContext(), var4, var14.mSavedFragmentState);
                     var19 = this.mFragmentManager.addFragment(var14);
                     var15 = var14;
                     var17 = var19;
                     if (FragmentManager.isLoggingEnabled(2)) {
                        var16 = new StringBuilder();
                        var16.append("Fragment ");
                        var16.append(var14);
                        var16.append(" has been inflated via the <fragment> tag: id=0x");
                        var16.append(Integer.toHexString(var7));
                        Log.v("FragmentManager", var16.toString());
                        var15 = var14;
                        var17 = var19;
                     }
                  } else {
                     if (var14.mInLayout) {
                        var13 = new StringBuilder();
                        var13.append(var4.getPositionDescription());
                        var13.append(": Duplicate id 0x");
                        var13.append(Integer.toHexString(var7));
                        var13.append(", tag ");
                        var13.append(var11);
                        var13.append(", or parent id 0x");
                        var13.append(Integer.toHexString(var5));
                        var13.append(" with another fragment for ");
                        var13.append(var10);
                        throw new IllegalArgumentException(var13.toString());
                     }

                     var14.mInLayout = true;
                     var14.mFragmentManager = this.mFragmentManager;
                     var14.mHost = this.mFragmentManager.getHost();
                     var14.onInflate(this.mFragmentManager.getHost().getContext(), var4, var14.mSavedFragmentState);
                     var19 = this.mFragmentManager.createOrGetFragmentStateManager(var14);
                     var15 = var14;
                     var17 = var19;
                     if (FragmentManager.isLoggingEnabled(2)) {
                        var16 = new StringBuilder();
                        var16.append("Retained Fragment ");
                        var16.append(var14);
                        var16.append(" has been re-attached via the <fragment> tag: id=0x");
                        var16.append(Integer.toHexString(var7));
                        Log.v("FragmentManager", var16.toString());
                        var17 = var19;
                        var15 = var14;
                     }
                  }

                  var15.mContainer = (ViewGroup)var1;
                  var17.moveToExpectedState();
                  var17.ensureInflatedView();
                  if (var15.mView != null) {
                     if (var7 != 0) {
                        var15.mView.setId(var7);
                     }

                     if (var15.mView.getTag() == null) {
                        var15.mView.setTag(var11);
                     }

                     var15.mView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(this, var17) {
                        final FragmentLayoutInflaterFactory this$0;
                        final FragmentStateManager val$fragmentStateManager;

                        {
                           this.this$0 = var1;
                           this.val$fragmentStateManager = var2;
                        }

                        public void onViewAttachedToWindow(View var1) {
                           Fragment var2 = this.val$fragmentStateManager.getFragment();
                           this.val$fragmentStateManager.moveToExpectedState();
                           SpecialEffectsController.getOrCreateController((ViewGroup)var2.mView.getParent(), this.this$0.mFragmentManager).forceCompleteAllOperations();
                        }

                        public void onViewDetachedFromWindow(View var1) {
                        }
                     });
                     return var15.mView;
                  } else {
                     var13 = new StringBuilder();
                     var13.append("Fragment ");
                     var13.append(var10);
                     var13.append(" did not create a view.");
                     throw new IllegalStateException(var13.toString());
                  }
               }
            } else {
               return null;
            }
         }
      }
   }

   public View onCreateView(String var1, Context var2, AttributeSet var3) {
      return this.onCreateView((View)null, var1, var2, var3);
   }
}
