package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.util.Util;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class LifecycleRequestManagerRetriever {
   private final RequestManagerRetriever.RequestManagerFactory factory;
   final Map<androidx.lifecycle.Lifecycle, RequestManager> lifecycleToRequestManager = new HashMap();

   LifecycleRequestManagerRetriever(RequestManagerRetriever.RequestManagerFactory var1) {
      this.factory = var1;
   }

   RequestManager getOnly(androidx.lifecycle.Lifecycle var1) {
      Util.assertMainThread();
      return (RequestManager)this.lifecycleToRequestManager.get(var1);
   }

   RequestManager getOrCreate(Context var1, Glide var2, androidx.lifecycle.Lifecycle var3, FragmentManager var4, boolean var5) {
      Util.assertMainThread();
      RequestManager var7 = this.getOnly(var3);
      RequestManager var6 = var7;
      if (var7 == null) {
         LifecycleLifecycle var8 = new LifecycleLifecycle(var3);
         var6 = this.factory.build(var2, var8, new SupportRequestManagerTreeNode(this, var4), var1);
         this.lifecycleToRequestManager.put(var3, var6);
         var8.addListener(new LifecycleListener(this, var3) {
            final LifecycleRequestManagerRetriever this$0;
            final androidx.lifecycle.Lifecycle val$lifecycle;

            {
               this.this$0 = var1;
               this.val$lifecycle = var2;
            }

            public void onDestroy() {
               this.this$0.lifecycleToRequestManager.remove(this.val$lifecycle);
            }

            public void onStart() {
            }

            public void onStop() {
            }
         });
         if (var5) {
            var6.onStart();
         }
      }

      return var6;
   }

   private final class SupportRequestManagerTreeNode implements RequestManagerTreeNode {
      private final FragmentManager childFragmentManager;
      final LifecycleRequestManagerRetriever this$0;

      SupportRequestManagerTreeNode(LifecycleRequestManagerRetriever var1, FragmentManager var2) {
         this.this$0 = var1;
         this.childFragmentManager = var2;
      }

      private void getChildFragmentsRecursive(FragmentManager var1, Set<RequestManager> var2) {
         List var7 = var1.getFragments();
         int var4 = var7.size();

         for(int var3 = 0; var3 < var4; ++var3) {
            Fragment var5 = (Fragment)var7.get(var3);
            this.getChildFragmentsRecursive(var5.getChildFragmentManager(), var2);
            RequestManager var6 = this.this$0.getOnly(var5.getLifecycle());
            if (var6 != null) {
               var2.add(var6);
            }
         }

      }

      public Set<RequestManager> getDescendants() {
         HashSet var1 = new HashSet();
         this.getChildFragmentsRecursive(this.childFragmentManager, var1);
         return var1;
      }
   }
}
