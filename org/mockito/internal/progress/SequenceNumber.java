package org.mockito.internal.progress;

public final class SequenceNumber {
   private static int sequenceNumber;

   private SequenceNumber() {
   }

   public static int next() {
      Class var1 = SequenceNumber.class;
      synchronized(var1){}

      int var0;
      try {
         var0 = sequenceNumber++;
      } finally {
         ;
      }

      return var0;
   }
}
