package com.tpln.view.widget.guideview;

import android.view.LayoutInflater;
import android.view.View;

public interface Component {
   int ANCHOR_BOTTOM = 4;
   int ANCHOR_LEFT = 1;
   int ANCHOR_OVER = 5;
   int ANCHOR_RIGHT = 3;
   int ANCHOR_TOP = 2;
   int CIRCLE = 1;
   int FIT_CENTER = 32;
   int FIT_END = 48;
   int FIT_START = 16;
   int ROUNDRECT = 0;

   int getAnchor();

   int getFitPosition();

   View getView(LayoutInflater var1);

   int getXOffset();

   int getYOffset();
}
