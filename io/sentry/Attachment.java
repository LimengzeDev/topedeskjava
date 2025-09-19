package io.sentry;

import java.io.File;

public final class Attachment {
   private static final String DEFAULT_ATTACHMENT_TYPE = "event.attachment";
   private final boolean addToTransactions;
   private String attachmentType;
   private byte[] bytes;
   private final String contentType;
   private final String filename;
   private String pathname;

   public Attachment(String var1) {
      this(var1, (new File(var1)).getName());
   }

   public Attachment(String var1, String var2) {
      this((String)var1, var2, (String)null);
   }

   public Attachment(String var1, String var2, String var3) {
      this(var1, var2, var3, false);
   }

   public Attachment(String var1, String var2, String var3, boolean var4) {
      this.attachmentType = "event.attachment";
      this.pathname = var1;
      this.filename = var2;
      this.contentType = var3;
      this.addToTransactions = var4;
   }

   public Attachment(String var1, String var2, String var3, boolean var4, String var5) {
      this.attachmentType = "event.attachment";
      this.pathname = var1;
      this.filename = var2;
      this.contentType = var3;
      this.addToTransactions = var4;
      this.attachmentType = var5;
   }

   public Attachment(byte[] var1, String var2) {
      this((byte[])var1, var2, (String)null);
   }

   public Attachment(byte[] var1, String var2, String var3) {
      this(var1, var2, var3, false);
   }

   public Attachment(byte[] var1, String var2, String var3, boolean var4) {
      this.attachmentType = "event.attachment";
      this.bytes = var1;
      this.filename = var2;
      this.contentType = var3;
      this.addToTransactions = var4;
   }

   public static Attachment fromScreenshot(byte[] var0) {
      return new Attachment(var0, "screenshot.png", "image/png", false);
   }

   public String getAttachmentType() {
      return this.attachmentType;
   }

   public byte[] getBytes() {
      return this.bytes;
   }

   public String getContentType() {
      return this.contentType;
   }

   public String getFilename() {
      return this.filename;
   }

   public String getPathname() {
      return this.pathname;
   }

   boolean isAddToTransactions() {
      return this.addToTransactions;
   }
}
