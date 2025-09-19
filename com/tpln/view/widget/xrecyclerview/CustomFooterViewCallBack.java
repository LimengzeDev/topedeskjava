package com.tpln.view.widget.xrecyclerview;

import android.view.View;

public interface CustomFooterViewCallBack {
   void onLoadMoreComplete(View var1);

   void onLoadingMore(View var1);

   void onSetNoMore(View var1, boolean var2);
}
