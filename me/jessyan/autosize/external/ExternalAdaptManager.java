package me.jessyan.autosize.external;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import me.jessyan.autosize.utils.Preconditions;

public class ExternalAdaptManager {
   private boolean isRun;
   private List<String> mCancelAdaptList;
   private Map<String, ExternalAdaptInfo> mExternalAdaptInfos;

   public ExternalAdaptManager addCancelAdaptOfActivity(Class<?> var1) {
      synchronized(this){}

      try {
         Preconditions.checkNotNull(var1, "targetClass == null");
         if (!this.isRun) {
            this.isRun = true;
         }

         if (this.mCancelAdaptList == null) {
            ArrayList var2 = new ArrayList();
            this.mCancelAdaptList = var2;
         }

         this.mCancelAdaptList.add(var1.getCanonicalName());
      } finally {
         ;
      }

      return this;
   }

   public ExternalAdaptManager addExternalAdaptInfoOfActivity(Class<?> var1, ExternalAdaptInfo var2) {
      synchronized(this){}

      try {
         Preconditions.checkNotNull(var1, "targetClass == null");
         if (!this.isRun) {
            this.isRun = true;
         }

         if (this.mExternalAdaptInfos == null) {
            HashMap var3 = new HashMap(16);
            this.mExternalAdaptInfos = var3;
         }

         this.mExternalAdaptInfos.put(var1.getCanonicalName(), var2);
      } finally {
         ;
      }

      return this;
   }

   public ExternalAdaptInfo getExternalAdaptInfoOfActivity(Class<?> var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         Map var2;
         try {
            Preconditions.checkNotNull(var1, "targetClass == null");
            var2 = this.mExternalAdaptInfos;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         if (var2 == null) {
            return null;
         }

         ExternalAdaptInfo var10;
         try {
            var10 = (ExternalAdaptInfo)var2.get(var1.getCanonicalName());
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         return var10;
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public boolean isCancelAdapt(Class<?> var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         List var3;
         try {
            Preconditions.checkNotNull(var1, "targetClass == null");
            var3 = this.mCancelAdaptList;
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label78;
         }

         if (var3 == null) {
            return false;
         }

         boolean var2;
         try {
            var2 = var3.contains(var1.getCanonicalName());
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         return var2;
      }

      Throwable var10 = var10000;
      throw var10;
   }

   public boolean isRun() {
      return this.isRun;
   }

   public ExternalAdaptManager setRun(boolean var1) {
      this.isRun = var1;
      return this;
   }
}
