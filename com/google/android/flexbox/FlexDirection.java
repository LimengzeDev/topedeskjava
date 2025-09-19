package com.google.android.flexbox;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface FlexDirection {
   int COLUMN = 2;
   int COLUMN_REVERSE = 3;
   int ROW = 0;
   int ROW_REVERSE = 1;
}
