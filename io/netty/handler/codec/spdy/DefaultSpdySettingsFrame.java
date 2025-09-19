package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class DefaultSpdySettingsFrame implements SpdySettingsFrame {
   private boolean clear;
   private final Map<Integer, Setting> settingsMap = new TreeMap();

   private void appendSettings(StringBuilder var1) {
      Iterator var3 = this.getSettings().iterator();

      while(var3.hasNext()) {
         Map.Entry var2 = (Map.Entry)var3.next();
         Setting var4 = (Setting)var2.getValue();
         var1.append("--> ");
         var1.append(var2.getKey());
         var1.append(':');
         var1.append(var4.getValue());
         var1.append(" (persist value: ");
         var1.append(var4.isPersist());
         var1.append("; persisted: ");
         var1.append(var4.isPersisted());
         var1.append(')');
         var1.append(StringUtil.NEWLINE);
      }

   }

   private Set<Map.Entry<Integer, Setting>> getSettings() {
      return this.settingsMap.entrySet();
   }

   public boolean clearPreviouslyPersistedSettings() {
      return this.clear;
   }

   public int getValue(int var1) {
      Setting var2 = (Setting)this.settingsMap.get(var1);
      if (var2 != null) {
         var1 = var2.getValue();
      } else {
         var1 = -1;
      }

      return var1;
   }

   public Set<Integer> ids() {
      return this.settingsMap.keySet();
   }

   public boolean isPersistValue(int var1) {
      Setting var3 = (Setting)this.settingsMap.get(var1);
      boolean var2;
      if (var3 != null && var3.isPersist()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isPersisted(int var1) {
      Setting var3 = (Setting)this.settingsMap.get(var1);
      boolean var2;
      if (var3 != null && var3.isPersisted()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isSet(int var1) {
      return this.settingsMap.containsKey(var1);
   }

   public SpdySettingsFrame removeValue(int var1) {
      this.settingsMap.remove(var1);
      return this;
   }

   public SpdySettingsFrame setClearPreviouslyPersistedSettings(boolean var1) {
      this.clear = var1;
      return this;
   }

   public SpdySettingsFrame setPersistValue(int var1, boolean var2) {
      Setting var3 = (Setting)this.settingsMap.get(var1);
      if (var3 != null) {
         var3.setPersist(var2);
      }

      return this;
   }

   public SpdySettingsFrame setPersisted(int var1, boolean var2) {
      Setting var3 = (Setting)this.settingsMap.get(var1);
      if (var3 != null) {
         var3.setPersisted(var2);
      }

      return this;
   }

   public SpdySettingsFrame setValue(int var1, int var2) {
      return this.setValue(var1, var2, false, false);
   }

   public SpdySettingsFrame setValue(int var1, int var2, boolean var3, boolean var4) {
      if (var1 >= 0 && var1 <= 16777215) {
         Integer var7 = var1;
         Setting var6 = (Setting)this.settingsMap.get(var7);
         if (var6 != null) {
            var6.setValue(var2);
            var6.setPersist(var3);
            var6.setPersisted(var4);
         } else {
            this.settingsMap.put(var7, new Setting(var2, var3, var4));
         }

         return this;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Setting ID is not valid: ");
         var5.append(var1);
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append(StringUtil.NEWLINE);
      this.appendSettings(var1);
      var1.setLength(var1.length() - StringUtil.NEWLINE.length());
      return var1.toString();
   }

   private static final class Setting {
      private boolean persist;
      private boolean persisted;
      private int value;

      Setting(int var1, boolean var2, boolean var3) {
         this.value = var1;
         this.persist = var2;
         this.persisted = var3;
      }

      int getValue() {
         return this.value;
      }

      boolean isPersist() {
         return this.persist;
      }

      boolean isPersisted() {
         return this.persisted;
      }

      void setPersist(boolean var1) {
         this.persist = var1;
      }

      void setPersisted(boolean var1) {
         this.persisted = var1;
      }

      void setValue(int var1) {
         this.value = var1;
      }
   }
}
