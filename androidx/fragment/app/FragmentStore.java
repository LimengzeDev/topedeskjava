package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

class FragmentStore {
   private static final String TAG = "FragmentManager";
   private final HashMap<String, FragmentStateManager> mActive = new HashMap();
   private final ArrayList<Fragment> mAdded = new ArrayList();
   private FragmentManagerViewModel mNonConfig;

   void addFragment(Fragment param1) {
      // $FF: Couldn't be decompiled
   }

   void burpActive() {
      this.mActive.values().removeAll(Collections.singleton((Object)null));
   }

   boolean containsActiveFragment(String var1) {
      boolean var2;
      if (this.mActive.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   void dispatchStateChange(int var1) {
      Iterator var2 = this.mActive.values().iterator();

      while(var2.hasNext()) {
         FragmentStateManager var3 = (FragmentStateManager)var2.next();
         if (var3 != null) {
            var3.setFragmentManagerState(var1);
         }
      }

   }

   void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      StringBuilder var7 = new StringBuilder();
      var7.append(var1);
      var7.append("    ");
      String var8 = var7.toString();
      if (!this.mActive.isEmpty()) {
         var3.print(var1);
         var3.println("Active Fragments:");
         Iterator var11 = this.mActive.values().iterator();

         while(var11.hasNext()) {
            FragmentStateManager var9 = (FragmentStateManager)var11.next();
            var3.print(var1);
            if (var9 != null) {
               Fragment var12 = var9.getFragment();
               var3.println(var12);
               var12.dump(var8, var2, var3, var4);
            } else {
               var3.println("null");
            }
         }
      }

      int var6 = this.mAdded.size();
      if (var6 > 0) {
         var3.print(var1);
         var3.println("Added Fragments:");

         for(int var5 = 0; var5 < var6; ++var5) {
            Fragment var10 = (Fragment)this.mAdded.get(var5);
            var3.print(var1);
            var3.print("  #");
            var3.print(var5);
            var3.print(": ");
            var3.println(var10.toString());
         }
      }

   }

   Fragment findActiveFragment(String var1) {
      FragmentStateManager var2 = (FragmentStateManager)this.mActive.get(var1);
      return var2 != null ? var2.getFragment() : null;
   }

   Fragment findFragmentById(int var1) {
      for(int var2 = this.mAdded.size() - 1; var2 >= 0; --var2) {
         Fragment var3 = (Fragment)this.mAdded.get(var2);
         if (var3 != null && var3.mFragmentId == var1) {
            return var3;
         }
      }

      Iterator var5 = this.mActive.values().iterator();

      while(var5.hasNext()) {
         FragmentStateManager var4 = (FragmentStateManager)var5.next();
         if (var4 != null) {
            Fragment var6 = var4.getFragment();
            if (var6.mFragmentId == var1) {
               return var6;
            }
         }
      }

      return null;
   }

   Fragment findFragmentByTag(String var1) {
      if (var1 != null) {
         for(int var2 = this.mAdded.size() - 1; var2 >= 0; --var2) {
            Fragment var3 = (Fragment)this.mAdded.get(var2);
            if (var3 != null && var1.equals(var3.mTag)) {
               return var3;
            }
         }
      }

      if (var1 != null) {
         Iterator var5 = this.mActive.values().iterator();

         while(var5.hasNext()) {
            FragmentStateManager var4 = (FragmentStateManager)var5.next();
            if (var4 != null) {
               Fragment var6 = var4.getFragment();
               if (var1.equals(var6.mTag)) {
                  return var6;
               }
            }
         }
      }

      return null;
   }

   Fragment findFragmentByWho(String var1) {
      Iterator var2 = this.mActive.values().iterator();

      while(var2.hasNext()) {
         FragmentStateManager var3 = (FragmentStateManager)var2.next();
         if (var3 != null) {
            Fragment var4 = var3.getFragment().findFragmentByWho(var1);
            if (var4 != null) {
               return var4;
            }
         }
      }

      return null;
   }

   int findFragmentIndexInContainer(Fragment var1) {
      ViewGroup var5 = var1.mContainer;
      if (var5 == null) {
         return -1;
      } else {
         int var4 = this.mAdded.indexOf(var1);
         int var3 = var4 - 1;

         while(true) {
            int var2 = var4;
            if (var3 < 0) {
               do {
                  ++var2;
                  if (var2 >= this.mAdded.size()) {
                     return -1;
                  }

                  var1 = (Fragment)this.mAdded.get(var2);
               } while(var1.mContainer != var5 || var1.mView == null);

               return var5.indexOfChild(var1.mView);
            }

            var1 = (Fragment)this.mAdded.get(var3);
            if (var1.mContainer == var5 && var1.mView != null) {
               return var5.indexOfChild(var1.mView) + 1;
            }

            --var3;
         }
      }
   }

   int getActiveFragmentCount() {
      return this.mActive.size();
   }

   List<FragmentStateManager> getActiveFragmentStateManagers() {
      ArrayList var1 = new ArrayList();
      Iterator var2 = this.mActive.values().iterator();

      while(var2.hasNext()) {
         FragmentStateManager var3 = (FragmentStateManager)var2.next();
         if (var3 != null) {
            var1.add(var3);
         }
      }

      return var1;
   }

   List<Fragment> getActiveFragments() {
      ArrayList var3 = new ArrayList();
      Iterator var1 = this.mActive.values().iterator();

      while(var1.hasNext()) {
         FragmentStateManager var2 = (FragmentStateManager)var1.next();
         if (var2 != null) {
            var3.add(var2.getFragment());
         } else {
            var3.add((Object)null);
         }
      }

      return var3;
   }

   FragmentStateManager getFragmentStateManager(String var1) {
      return (FragmentStateManager)this.mActive.get(var1);
   }

   List<Fragment> getFragments() {
      // $FF: Couldn't be decompiled
   }

   FragmentManagerViewModel getNonConfig() {
      return this.mNonConfig;
   }

   void makeActive(FragmentStateManager var1) {
      Fragment var2 = var1.getFragment();
      if (!this.containsActiveFragment(var2.mWho)) {
         this.mActive.put(var2.mWho, var1);
         if (var2.mRetainInstanceChangedWhileDetached) {
            if (var2.mRetainInstance) {
               this.mNonConfig.addRetainedFragment(var2);
            } else {
               this.mNonConfig.removeRetainedFragment(var2);
            }

            var2.mRetainInstanceChangedWhileDetached = false;
         }

         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Added fragment to active set ");
            var3.append(var2);
            Log.v("FragmentManager", var3.toString());
         }

      }
   }

   void makeInactive(FragmentStateManager var1) {
      Fragment var3 = var1.getFragment();
      if (var3.mRetainInstance) {
         this.mNonConfig.removeRetainedFragment(var3);
      }

      if ((FragmentStateManager)this.mActive.put(var3.mWho, (Object)null) != null) {
         if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Removed fragment from active set ");
            var2.append(var3);
            Log.v("FragmentManager", var2.toString());
         }

      }
   }

   void moveToExpectedState() {
      Iterator var2 = this.mAdded.iterator();

      Fragment var3;
      while(var2.hasNext()) {
         var3 = (Fragment)var2.next();
         FragmentStateManager var5 = (FragmentStateManager)this.mActive.get(var3.mWho);
         if (var5 != null) {
            var5.moveToExpectedState();
         }
      }

      var2 = this.mActive.values().iterator();

      while(true) {
         FragmentStateManager var4;
         do {
            if (!var2.hasNext()) {
               return;
            }

            var4 = (FragmentStateManager)var2.next();
         } while(var4 == null);

         var4.moveToExpectedState();
         var3 = var4.getFragment();
         boolean var1;
         if (var3.mRemoving && !var3.isInBackStack()) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            this.makeInactive(var4);
         }
      }
   }

   void removeFragment(Fragment param1) {
      // $FF: Couldn't be decompiled
   }

   void resetActiveFragments() {
      this.mActive.clear();
   }

   void restoreAddedFragments(List<String> var1) {
      this.mAdded.clear();
      Fragment var2;
      if (var1 != null) {
         for(Iterator var4 = var1.iterator(); var4.hasNext(); this.addFragment(var2)) {
            String var5 = (String)var4.next();
            var2 = this.findActiveFragment(var5);
            if (var2 == null) {
               StringBuilder var6 = new StringBuilder();
               var6.append("No instantiated fragment for (");
               var6.append(var5);
               var6.append(")");
               throw new IllegalStateException(var6.toString());
            }

            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("restoreSaveState: added (");
               var3.append(var5);
               var3.append("): ");
               var3.append(var2);
               Log.v("FragmentManager", var3.toString());
            }
         }
      }

   }

   ArrayList<FragmentState> saveActiveFragments() {
      ArrayList var3 = new ArrayList(this.mActive.size());
      Iterator var2 = this.mActive.values().iterator();

      while(var2.hasNext()) {
         FragmentStateManager var4 = (FragmentStateManager)var2.next();
         if (var4 != null) {
            Fragment var1 = var4.getFragment();
            FragmentState var5 = var4.saveState();
            var3.add(var5);
            if (FragmentManager.isLoggingEnabled(2)) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Saved state of ");
               var6.append(var1);
               var6.append(": ");
               var6.append(var5.mSavedFragmentState);
               Log.v("FragmentManager", var6.toString());
            }
         }
      }

      return var3;
   }

   ArrayList<String> saveAddedFragments() {
      ArrayList var1 = this.mAdded;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label313: {
         try {
            if (this.mAdded.isEmpty()) {
               return null;
            }
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label313;
         }

         Iterator var4;
         ArrayList var5;
         try {
            var5 = new ArrayList(this.mAdded.size());
            var4 = this.mAdded.iterator();
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label313;
         }

         while(true) {
            try {
               if (!var4.hasNext()) {
                  break;
               }

               Fragment var2 = (Fragment)var4.next();
               var5.add(var2.mWho);
               if (FragmentManager.isLoggingEnabled(2)) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("saveAllState: adding fragment (");
                  var3.append(var2.mWho);
                  var3.append("): ");
                  var3.append(var2);
                  Log.v("FragmentManager", var3.toString());
               }
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label313;
            }
         }

         label291:
         try {
            return var5;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label291;
         }
      }

      while(true) {
         Throwable var36 = var10000;

         try {
            throw var36;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            continue;
         }
      }
   }

   void setNonConfig(FragmentManagerViewModel var1) {
      this.mNonConfig = var1;
   }
}
