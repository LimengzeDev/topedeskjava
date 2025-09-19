package com.android.volley;

public abstract class AsyncCache {
   public abstract void clear(OnWriteCompleteCallback var1);

   public abstract void get(String var1, OnGetCompleteCallback var2);

   public abstract void initialize(OnWriteCompleteCallback var1);

   public abstract void invalidate(String var1, boolean var2, OnWriteCompleteCallback var3);

   public abstract void put(String var1, Cache.Entry var2, OnWriteCompleteCallback var3);

   public abstract void remove(String var1, OnWriteCompleteCallback var2);

   public interface OnGetCompleteCallback {
      void onGetComplete(Cache.Entry var1);
   }

   public interface OnWriteCompleteCallback {
      void onWriteComplete();
   }
}
