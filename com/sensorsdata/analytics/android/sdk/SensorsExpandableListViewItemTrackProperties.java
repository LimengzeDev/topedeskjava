package com.sensorsdata.analytics.android.sdk;

import org.json.JSONException;
import org.json.JSONObject;

public interface SensorsExpandableListViewItemTrackProperties {
   JSONObject getSensorsChildItemTrackProperties(int var1, int var2) throws JSONException;

   JSONObject getSensorsGroupItemTrackProperties(int var1) throws JSONException;
}
