package org.jsoup;

import java.io.IOException;

public class UncheckedIOException extends RuntimeException {
   public UncheckedIOException(IOException var1) {
      super(var1);
   }

   public IOException ioException() {
      return (IOException)this.getCause();
   }
}
