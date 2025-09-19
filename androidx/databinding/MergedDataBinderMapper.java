package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class MergedDataBinderMapper extends DataBinderMapper {
   private static final String TAG = "MergedDataBinderMapper";
   private Set<Class<? extends DataBinderMapper>> mExistingMappers = new HashSet();
   private List<String> mFeatureBindingMappers = new CopyOnWriteArrayList();
   private List<DataBinderMapper> mMappers = new CopyOnWriteArrayList();

   private boolean loadFeatures() {
      Iterator var2 = this.mFeatureBindingMappers.iterator();
      boolean var1 = false;

      while(var2.hasNext()) {
         String var3 = (String)var2.next();

         StringBuilder var4;
         try {
            Class var9 = Class.forName(var3);
            if (!DataBinderMapper.class.isAssignableFrom(var9)) {
               continue;
            }

            this.addMapper((DataBinderMapper)var9.newInstance());
            this.mFeatureBindingMappers.remove(var3);
         } catch (ClassNotFoundException var6) {
            continue;
         } catch (IllegalAccessException var7) {
            var4 = new StringBuilder();
            var4.append("unable to add feature mapper for ");
            var4.append(var3);
            Log.e("MergedDataBinderMapper", var4.toString(), var7);
            continue;
         } catch (InstantiationException var8) {
            var4 = new StringBuilder();
            var4.append("unable to add feature mapper for ");
            var4.append(var3);
            Log.e("MergedDataBinderMapper", var4.toString(), var8);
            continue;
         }

         var1 = true;
      }

      return var1;
   }

   public void addMapper(DataBinderMapper var1) {
      Class var2 = var1.getClass();
      if (this.mExistingMappers.add(var2)) {
         this.mMappers.add(var1);
         Iterator var3 = var1.collectDependencies().iterator();

         while(var3.hasNext()) {
            this.addMapper((DataBinderMapper)var3.next());
         }
      }

   }

   protected void addMapper(String var1) {
      List var3 = this.mFeatureBindingMappers;
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append(".DataBinderMapperImpl");
      var3.add(var2.toString());
   }

   public String convertBrIdToString(int var1) {
      Iterator var3 = this.mMappers.iterator();

      String var2;
      do {
         if (!var3.hasNext()) {
            if (this.loadFeatures()) {
               return this.convertBrIdToString(var1);
            }

            return null;
         }

         var2 = ((DataBinderMapper)var3.next()).convertBrIdToString(var1);
      } while(var2 == null);

      return var2;
   }

   public ViewDataBinding getDataBinder(DataBindingComponent var1, View var2, int var3) {
      Iterator var5 = this.mMappers.iterator();

      ViewDataBinding var4;
      do {
         if (!var5.hasNext()) {
            if (this.loadFeatures()) {
               return this.getDataBinder(var1, var2, var3);
            }

            return null;
         }

         var4 = ((DataBinderMapper)var5.next()).getDataBinder(var1, var2, var3);
      } while(var4 == null);

      return var4;
   }

   public ViewDataBinding getDataBinder(DataBindingComponent var1, View[] var2, int var3) {
      Iterator var4 = this.mMappers.iterator();

      ViewDataBinding var5;
      do {
         if (!var4.hasNext()) {
            if (this.loadFeatures()) {
               return this.getDataBinder(var1, var2, var3);
            }

            return null;
         }

         var5 = ((DataBinderMapper)var4.next()).getDataBinder(var1, var2, var3);
      } while(var5 == null);

      return var5;
   }

   public int getLayoutId(String var1) {
      Iterator var3 = this.mMappers.iterator();

      int var2;
      do {
         if (!var3.hasNext()) {
            if (this.loadFeatures()) {
               return this.getLayoutId(var1);
            }

            return 0;
         }

         var2 = ((DataBinderMapper)var3.next()).getLayoutId(var1);
      } while(var2 == 0);

      return var2;
   }
}
