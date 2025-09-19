package androidx.databinding;

import androidx.lifecycle.LifecycleOwner;

interface ObservableReference<T> {
   void addListener(T var1);

   WeakListener<T> getListener();

   void removeListener(T var1);

   void setLifecycleOwner(LifecycleOwner var1);
}
