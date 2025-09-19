package com.google.android.flexbox;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface FlexWrap {
   int NOWRAP = 0;
   int WRAP = 1;
   int WRAP_REVERSE = 2;
}
