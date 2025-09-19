package com.github.gzuliyujiang.wheelpicker.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AddressMode {
   int CITY_COUNTY = 2;
   int PROVINCE_CITY = 1;
   int PROVINCE_CITY_COUNTY = 0;
}
