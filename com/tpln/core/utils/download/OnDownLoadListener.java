package com.tpln.core.utils.download;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"},
   d2 = {"Lcom/tpln/core/utils/download/OnDownLoadListener;", "", "completed", "", "error", "e", "", "onPause", "progress", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface OnDownLoadListener {
   void completed();

   void error(Throwable var1);

   void onPause();

   void progress(int var1);
}
