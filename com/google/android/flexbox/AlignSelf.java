package com.google.android.flexbox;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AlignSelf {
   int AUTO = -1;
   int BASELINE = 3;
   int CENTER = 2;
   int FLEX_END = 1;
   int FLEX_START = 0;
   int STRETCH = 4;
}
