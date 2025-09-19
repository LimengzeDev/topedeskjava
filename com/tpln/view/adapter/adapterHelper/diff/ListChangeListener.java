package com.tpln.view.adapter.adapterHelper.diff;

import java.util.List;

public interface ListChangeListener<T> {
   void onCurrentListChanged(List<T> var1, List<T> var2);
}
