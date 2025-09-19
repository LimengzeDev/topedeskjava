package com.google.android.flexbox;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface JustifyContent {
   int CENTER = 2;
   int FLEX_END = 1;
   int FLEX_START = 0;
   int SPACE_AROUND = 4;
   int SPACE_BETWEEN = 3;
   int SPACE_EVENLY = 5;
}
