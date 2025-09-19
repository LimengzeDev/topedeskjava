package com.tpln.clauncher.view.smartpopupwindow;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface HorizontalPosition {
   int ALIGN_LEFT = 3;
   int ALIGN_RIGHT = 4;
   int CENTER = 0;
   int LEFT = 1;
   int RIGHT = 2;
}
