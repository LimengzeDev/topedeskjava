package com.google.zxing.datamatrix.encoder;

import com.google.zxing.Dimension;
import java.nio.charset.StandardCharsets;

final class EncoderContext {
   private final StringBuilder codewords;
   private Dimension maxSize;
   private Dimension minSize;
   private final String msg;
   private int newEncoding;
   int pos;
   private SymbolShapeHint shape;
   private int skipAtEnd;
   private SymbolInfo symbolInfo;

   EncoderContext(String var1) {
      byte[] var6 = var1.getBytes(StandardCharsets.ISO_8859_1);
      StringBuilder var5 = new StringBuilder(var6.length);
      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         char var2 = (char)(var6[var3] & 255);
         if (var2 == '?' && var1.charAt(var3) != '?') {
            throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
         }

         var5.append(var2);
      }

      this.msg = var5.toString();
      this.shape = SymbolShapeHint.FORCE_NONE;
      this.codewords = new StringBuilder(var1.length());
      this.newEncoding = -1;
   }

   private int getTotalMessageCharCount() {
      return this.msg.length() - this.skipAtEnd;
   }

   public int getCodewordCount() {
      return this.codewords.length();
   }

   public StringBuilder getCodewords() {
      return this.codewords;
   }

   public char getCurrent() {
      return this.msg.charAt(this.pos);
   }

   public char getCurrentChar() {
      return this.msg.charAt(this.pos);
   }

   public String getMessage() {
      return this.msg;
   }

   public int getNewEncoding() {
      return this.newEncoding;
   }

   public int getRemainingCharacters() {
      return this.getTotalMessageCharCount() - this.pos;
   }

   public SymbolInfo getSymbolInfo() {
      return this.symbolInfo;
   }

   public boolean hasMoreCharacters() {
      return this.pos < this.getTotalMessageCharCount();
   }

   public void resetEncoderSignal() {
      this.newEncoding = -1;
   }

   public void resetSymbolInfo() {
      this.symbolInfo = null;
   }

   public void setSizeConstraints(Dimension var1, Dimension var2) {
      this.minSize = var1;
      this.maxSize = var2;
   }

   public void setSkipAtEnd(int var1) {
      this.skipAtEnd = var1;
   }

   public void setSymbolShape(SymbolShapeHint var1) {
      this.shape = var1;
   }

   public void signalEncoderChange(int var1) {
      this.newEncoding = var1;
   }

   public void updateSymbolInfo() {
      this.updateSymbolInfo(this.getCodewordCount());
   }

   public void updateSymbolInfo(int var1) {
      SymbolInfo var2 = this.symbolInfo;
      if (var2 == null || var1 > var2.getDataCapacity()) {
         this.symbolInfo = SymbolInfo.lookup(var1, this.shape, this.minSize, this.maxSize, true);
      }

   }

   public void writeCodeword(char var1) {
      this.codewords.append(var1);
   }

   public void writeCodewords(String var1) {
      this.codewords.append(var1);
   }
}
