package com.sensorsdata.analytics.android.sdk;

enum EventType {
   private static final EventType[] $VALUES;
   ITEM_DELETE,
   ITEM_SET,
   PROFILE_APPEND,
   PROFILE_DELETE,
   PROFILE_INCREMENT,
   PROFILE_SET,
   PROFILE_SET_ONCE,
   PROFILE_UNSET,
   REGISTER_SUPER_PROPERTIES,
   TRACK,
   TRACK_SIGNUP;

   private String eventType;
   private boolean profile;
   private boolean track;

   static {
      EventType var10 = new EventType("TRACK", 0, "track", true, false);
      TRACK = var10;
      EventType var7 = new EventType("TRACK_SIGNUP", 1, "track_signup", true, false);
      TRACK_SIGNUP = var7;
      EventType var4 = new EventType("PROFILE_SET", 2, "profile_set", false, true);
      PROFILE_SET = var4;
      EventType var8 = new EventType("PROFILE_SET_ONCE", 3, "profile_set_once", false, true);
      PROFILE_SET_ONCE = var8;
      EventType var2 = new EventType("PROFILE_UNSET", 4, "profile_unset", false, true);
      PROFILE_UNSET = var2;
      EventType var0 = new EventType("PROFILE_INCREMENT", 5, "profile_increment", false, true);
      PROFILE_INCREMENT = var0;
      EventType var3 = new EventType("PROFILE_APPEND", 6, "profile_append", false, true);
      PROFILE_APPEND = var3;
      EventType var9 = new EventType("PROFILE_DELETE", 7, "profile_delete", false, true);
      PROFILE_DELETE = var9;
      EventType var1 = new EventType("REGISTER_SUPER_PROPERTIES", 8, "register_super_properties", false, false);
      REGISTER_SUPER_PROPERTIES = var1;
      EventType var5 = new EventType("ITEM_SET", 9, "item_set", false, false);
      ITEM_SET = var5;
      EventType var6 = new EventType("ITEM_DELETE", 10, "item_delete", false, false);
      ITEM_DELETE = var6;
      $VALUES = new EventType[]{var10, var7, var4, var8, var2, var0, var3, var9, var1, var5, var6};
   }

   private EventType(String var3, boolean var4, boolean var5) {
      this.eventType = var3;
      this.track = var4;
      this.profile = var5;
   }

   public String getEventType() {
      return this.eventType;
   }

   public boolean isProfile() {
      return this.profile;
   }

   public boolean isTrack() {
      return this.track;
   }
}
