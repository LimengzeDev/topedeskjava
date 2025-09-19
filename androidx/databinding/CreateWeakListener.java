package androidx.databinding;

import java.lang.ref.ReferenceQueue;

interface CreateWeakListener {
   WeakListener create(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3);
}
