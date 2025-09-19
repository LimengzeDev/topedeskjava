package com.google.zxing.oned.rss.expanded.decoders;

final class CurrentParsingState {
   private State encoding;
   private int position = 0;

   CurrentParsingState() {
      this.encoding = CurrentParsingState.State.NUMERIC;
   }

   int getPosition() {
      return this.position;
   }

   void incrementPosition(int var1) {
      this.position += var1;
   }

   boolean isAlpha() {
      return this.encoding == CurrentParsingState.State.ALPHA;
   }

   boolean isIsoIec646() {
      return this.encoding == CurrentParsingState.State.ISO_IEC_646;
   }

   boolean isNumeric() {
      return this.encoding == CurrentParsingState.State.NUMERIC;
   }

   void setAlpha() {
      this.encoding = CurrentParsingState.State.ALPHA;
   }

   void setIsoIec646() {
      this.encoding = CurrentParsingState.State.ISO_IEC_646;
   }

   void setNumeric() {
      this.encoding = CurrentParsingState.State.NUMERIC;
   }

   void setPosition(int var1) {
      this.position = var1;
   }

   private static enum State {
      private static final State[] $VALUES;
      ALPHA,
      ISO_IEC_646,
      NUMERIC;

      static {
         State var2 = new State("NUMERIC", 0);
         NUMERIC = var2;
         State var1 = new State("ALPHA", 1);
         ALPHA = var1;
         State var0 = new State("ISO_IEC_646", 2);
         ISO_IEC_646 = var0;
         $VALUES = new State[]{var2, var1, var0};
      }
   }
}
