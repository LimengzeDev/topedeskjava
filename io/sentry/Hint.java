package io.sentry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Hint {
   private static final Map<String, Class<?>> PRIMITIVE_MAPPINGS;
   private final List<Attachment> attachments = new ArrayList();
   private final Map<String, Object> internalStorage = new HashMap();
   private Attachment screenshot = null;

   static {
      HashMap var0 = new HashMap();
      PRIMITIVE_MAPPINGS = var0;
      var0.put("boolean", Boolean.class);
      var0.put("char", Character.class);
      var0.put("byte", Byte.class);
      var0.put("short", Short.class);
      var0.put("int", Integer.class);
      var0.put("long", Long.class);
      var0.put("float", Float.class);
      var0.put("double", Double.class);
   }

   private boolean isCastablePrimitive(Object var1, Class<?> var2) {
      Class var4 = (Class)PRIMITIVE_MAPPINGS.get(var2.getCanonicalName());
      boolean var3;
      if (var1 != null && var2.isPrimitive() && var4 != null && var4.isInstance(var1)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static Hint withAttachment(Attachment var0) {
      Hint var1 = new Hint();
      var1.addAttachment(var0);
      return var1;
   }

   public static Hint withAttachments(List<Attachment> var0) {
      Hint var1 = new Hint();
      var1.addAttachments(var0);
      return var1;
   }

   public void addAttachment(Attachment var1) {
      if (var1 != null) {
         this.attachments.add(var1);
      }

   }

   public void addAttachments(List<Attachment> var1) {
      if (var1 != null) {
         this.attachments.addAll(var1);
      }

   }

   public void clearAttachments() {
      this.attachments.clear();
   }

   public Object get(String var1) {
      return this.internalStorage.get(var1);
   }

   public <T> T getAs(String var1, Class<T> var2) {
      Object var3 = this.internalStorage.get(var1);
      if (var2.isInstance(var3)) {
         return var3;
      } else {
         return this.isCastablePrimitive(var3, var2) ? var3 : null;
      }
   }

   public List<Attachment> getAttachments() {
      return new ArrayList(this.attachments);
   }

   public Attachment getScreenshot() {
      return this.screenshot;
   }

   public void remove(String var1) {
      this.internalStorage.remove(var1);
   }

   public void replaceAttachments(List<Attachment> var1) {
      this.clearAttachments();
      this.addAttachments(var1);
   }

   public void set(String var1, Object var2) {
      this.internalStorage.put(var1, var2);
   }

   public void setScreenshot(Attachment var1) {
      this.screenshot = var1;
   }
}
