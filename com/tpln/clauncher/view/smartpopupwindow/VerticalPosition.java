package com.tpln.clauncher.view.smartpopupwindow;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface VerticalPosition {
   int ABOVE = 1;
   int ALIGN_BOTTOM = 4;
   int ALIGN_TOP = 3;
   int BELOW = 2;
   int CENTER = 0;
}
