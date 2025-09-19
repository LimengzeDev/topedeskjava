package com.tpln.view.widget.xrecyclerview;

interface BaseRefreshHeader {
   int STATE_DONE = 3;
   int STATE_NORMAL = 0;
   int STATE_REFRESHING = 2;
   int STATE_RELEASE_TO_REFRESH = 1;

   void onMove(float var1);

   void refreshComplete();

   boolean releaseAction();
}
