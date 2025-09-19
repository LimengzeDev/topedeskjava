package com.sensorsdata.analytics.android.sdk.internal.api;

import java.util.List;

public interface IFragmentAPI {
   void enableAutoTrackFragment(Class<?> var1);

   void enableAutoTrackFragments(List<Class<?>> var1);

   void ignoreAutoTrackFragment(Class<?> var1);

   void ignoreAutoTrackFragments(List<Class<?>> var1);

   boolean isFragmentAutoTrackAppViewScreen(Class<?> var1);

   boolean isTrackFragmentAppViewScreenEnabled();

   void resumeIgnoredAutoTrackFragment(Class<?> var1);

   void resumeIgnoredAutoTrackFragments(List<Class<?>> var1);

   void trackFragmentAppViewScreen();
}
