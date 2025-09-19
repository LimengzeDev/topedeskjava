package org.mp4parser.aspectj.lang.reflect;

public class NoSuchPointcutException extends Exception {
   private static final long serialVersionUID = 3256444698657634352L;
   private String name;

   public NoSuchPointcutException(String var1) {
      this.name = var1;
   }

   public String getName() {
      return this.name;
   }
}
