package io.reactivex.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

public final class CompositeException extends RuntimeException {
   private static final long serialVersionUID = 3026362227162912146L;
   private Throwable cause;
   private final List<Throwable> exceptions;
   private final String message;

   public CompositeException(Iterable<? extends Throwable> var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      ArrayList var3 = new ArrayList();
      if (var1 != null) {
         Iterator var5 = var1.iterator();

         while(var5.hasNext()) {
            Throwable var4 = (Throwable)var5.next();
            if (var4 instanceof CompositeException) {
               var2.addAll(((CompositeException)var4).getExceptions());
            } else if (var4 != null) {
               var2.add(var4);
            } else {
               var2.add(new NullPointerException("Throwable was null!"));
            }
         }
      } else {
         var2.add(new NullPointerException("errors was null"));
      }

      if (!var2.isEmpty()) {
         var3.addAll(var2);
         List var6 = Collections.unmodifiableList(var3);
         this.exceptions = var6;
         StringBuilder var7 = new StringBuilder();
         var7.append(var6.size());
         var7.append(" exceptions occurred. ");
         this.message = var7.toString();
      } else {
         throw new IllegalArgumentException("errors is empty");
      }
   }

   public CompositeException(Throwable... var1) {
      List var2;
      if (var1 == null) {
         var2 = Collections.singletonList(new NullPointerException("exceptions was null"));
      } else {
         var2 = Arrays.asList(var1);
      }

      this((Iterable)var2);
   }

   private void appendStackTrace(StringBuilder var1, Throwable var2, String var3) {
      var1.append(var3);
      var1.append(var2);
      var1.append('\n');
      StackTraceElement[] var7 = var2.getStackTrace();
      int var5 = var7.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         StackTraceElement var6 = var7[var4];
         var1.append("\t\tat ");
         var1.append(var6);
         var1.append('\n');
      }

      if (var2.getCause() != null) {
         var1.append("\tCaused by: ");
         this.appendStackTrace(var1, var2.getCause(), "");
      }

   }

   private List<Throwable> getListOfCauses(Throwable var1) {
      ArrayList var4 = new ArrayList();
      Throwable var3 = var1.getCause();
      if (var3 != null) {
         Throwable var2 = var3;
         if (var3 != var1) {
            while(true) {
               var4.add(var2);
               var1 = var2.getCause();
               if (var1 == null || var1 == var2) {
                  break;
               }

               var2 = var1;
            }
         }
      }

      return var4;
   }

   private void printStackTrace(PrintStreamOrWriter var1) {
      StringBuilder var4 = new StringBuilder(128);
      var4.append(this);
      var4.append('\n');
      StackTraceElement[] var6 = this.getStackTrace();
      int var3 = var6.length;

      int var2;
      for(var2 = 0; var2 < var3; ++var2) {
         StackTraceElement var5 = var6[var2];
         var4.append("\tat ");
         var4.append(var5);
         var4.append('\n');
      }

      Iterator var7 = this.exceptions.iterator();

      for(var2 = 1; var7.hasNext(); ++var2) {
         Throwable var8 = (Throwable)var7.next();
         var4.append("  ComposedException ");
         var4.append(var2);
         var4.append(" :\n");
         this.appendStackTrace(var4, var8, "\t");
      }

      var1.println(var4.toString());
   }

   public Throwable getCause() {
      synchronized(this){}

      Throwable var98;
      Throwable var10000;
      label829: {
         boolean var10001;
         label834: {
            CompositeExceptionCausalChain var3;
            HashSet var4;
            Iterator var5;
            try {
               if (this.cause != null) {
                  break label834;
               }

               var3 = new CompositeExceptionCausalChain();
               var4 = new HashSet();
               var5 = this.exceptions.iterator();
            } catch (Throwable var94) {
               var10000 = var94;
               var10001 = false;
               break label829;
            }

            Object var1 = var3;

            while(true) {
               Object var2;
               label825: {
                  while(true) {
                     try {
                        if (!var5.hasNext()) {
                           break;
                        }

                        var2 = (Throwable)var5.next();
                        if (!var4.contains(var2)) {
                           break label825;
                        }
                     } catch (Throwable var97) {
                        var10000 = var97;
                        var10001 = false;
                        break label829;
                     }
                  }

                  try {
                     this.cause = var3;
                     break;
                  } catch (Throwable var90) {
                     var10000 = var90;
                     var10001 = false;
                     break label829;
                  }
               }

               Iterator var6;
               try {
                  var4.add(var2);
                  var6 = this.getListOfCauses((Throwable)var2).iterator();
               } catch (Throwable var93) {
                  var10000 = var93;
                  var10001 = false;
                  break label829;
               }

               label814:
               while(true) {
                  Throwable var7;
                  while(true) {
                     try {
                        if (!var6.hasNext()) {
                           break label814;
                        }

                        var7 = (Throwable)var6.next();
                        if (!var4.contains(var7)) {
                           break;
                        }

                        var2 = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                     } catch (Throwable var96) {
                        var10000 = var96;
                        var10001 = false;
                        break label829;
                     }
                  }

                  try {
                     var4.add(var7);
                  } catch (Throwable var92) {
                     var10000 = var92;
                     var10001 = false;
                     break label829;
                  }
               }

               label802:
               try {
                  ((Throwable)var1).initCause((Throwable)var2);
               } finally {
                  break label802;
               }

               try {
                  var1 = this.getRootCause((Throwable)var1);
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label829;
               }
            }
         }

         label789:
         try {
            var98 = this.cause;
            return var98;
         } catch (Throwable var89) {
            var10000 = var89;
            var10001 = false;
            break label789;
         }
      }

      var98 = var10000;
      throw var98;
   }

   public List<Throwable> getExceptions() {
      return this.exceptions;
   }

   public String getMessage() {
      return this.message;
   }

   Throwable getRootCause(Throwable var1) {
      Throwable var3 = var1.getCause();
      if (var3 != null) {
         Throwable var2 = var3;
         if (var1 != var3) {
            while(true) {
               var1 = var2.getCause();
               if (var1 == null || var1 == var2) {
                  return var2;
               }

               var2 = var1;
            }
         }
      }

      return var1;
   }

   public void printStackTrace() {
      this.printStackTrace(System.err);
   }

   public void printStackTrace(PrintStream var1) {
      this.printStackTrace((PrintStreamOrWriter)(new WrappedPrintStream(var1)));
   }

   public void printStackTrace(PrintWriter var1) {
      this.printStackTrace((PrintStreamOrWriter)(new WrappedPrintWriter(var1)));
   }

   public int size() {
      return this.exceptions.size();
   }

   static final class CompositeExceptionCausalChain extends RuntimeException {
      static final String MESSAGE = "Chain of Causes for CompositeException In Order Received =>";
      private static final long serialVersionUID = 3875212506787802066L;

      public String getMessage() {
         return "Chain of Causes for CompositeException In Order Received =>";
      }
   }

   abstract static class PrintStreamOrWriter {
      abstract void println(Object var1);
   }

   static final class WrappedPrintStream extends PrintStreamOrWriter {
      private final PrintStream printStream;

      WrappedPrintStream(PrintStream var1) {
         this.printStream = var1;
      }

      void println(Object var1) {
         this.printStream.println(var1);
      }
   }

   static final class WrappedPrintWriter extends PrintStreamOrWriter {
      private final PrintWriter printWriter;

      WrappedPrintWriter(PrintWriter var1) {
         this.printWriter = var1;
      }

      void println(Object var1) {
         this.printWriter.println(var1);
      }
   }
}
