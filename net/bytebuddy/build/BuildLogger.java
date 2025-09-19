package net.bytebuddy.build;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface BuildLogger {
   void debug(String var1);

   void debug(String var1, Throwable var2);

   void error(String var1);

   void error(String var1, Throwable var2);

   void info(String var1);

   void info(String var1, Throwable var2);

   boolean isDebugEnabled();

   boolean isErrorEnabled();

   boolean isInfoEnabled();

   boolean isWarnEnabled();

   void warn(String var1);

   void warn(String var1, Throwable var2);

   public abstract static class Adapter implements BuildLogger {
      public void debug(String var1) {
      }

      public void debug(String var1, Throwable var2) {
      }

      public void error(String var1) {
      }

      public void error(String var1, Throwable var2) {
      }

      public void info(String var1) {
      }

      public void info(String var1, Throwable var2) {
      }

      public boolean isDebugEnabled() {
         return false;
      }

      public boolean isErrorEnabled() {
         return false;
      }

      public boolean isInfoEnabled() {
         return false;
      }

      public boolean isWarnEnabled() {
         return false;
      }

      public void warn(String var1) {
      }

      public void warn(String var1, Throwable var2) {
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements BuildLogger {
      private final List<BuildLogger> buildLoggers;

      public Compound(List<? extends BuildLogger> var1) {
         this.buildLoggers = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            BuildLogger var3 = (BuildLogger)var2.next();
            if (var3 instanceof Compound) {
               this.buildLoggers.addAll(((Compound)var3).buildLoggers);
            } else if (!(var3 instanceof NoOp)) {
               this.buildLoggers.add(var3);
            }
         }

      }

      public Compound(BuildLogger... var1) {
         this(Arrays.asList(var1));
      }

      public void debug(String var1) {
         Iterator var3 = this.buildLoggers.iterator();

         while(var3.hasNext()) {
            BuildLogger var2 = (BuildLogger)var3.next();
            if (var2.isDebugEnabled()) {
               var2.debug(var1);
            }
         }

      }

      public void debug(String var1, Throwable var2) {
         Iterator var3 = this.buildLoggers.iterator();

         while(var3.hasNext()) {
            BuildLogger var4 = (BuildLogger)var3.next();
            if (var4.isDebugEnabled()) {
               var4.debug(var1, var2);
            }
         }

      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.buildLoggers.equals(((Compound)var1).buildLoggers);
         }
      }

      public void error(String var1) {
         Iterator var3 = this.buildLoggers.iterator();

         while(var3.hasNext()) {
            BuildLogger var2 = (BuildLogger)var3.next();
            if (var2.isErrorEnabled()) {
               var2.error(var1);
            }
         }

      }

      public void error(String var1, Throwable var2) {
         Iterator var4 = this.buildLoggers.iterator();

         while(var4.hasNext()) {
            BuildLogger var3 = (BuildLogger)var4.next();
            if (var3.isErrorEnabled()) {
               var3.error(var1, var2);
            }
         }

      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.buildLoggers.hashCode();
      }

      public void info(String var1) {
         Iterator var2 = this.buildLoggers.iterator();

         while(var2.hasNext()) {
            BuildLogger var3 = (BuildLogger)var2.next();
            if (var3.isInfoEnabled()) {
               var3.info(var1);
            }
         }

      }

      public void info(String var1, Throwable var2) {
         Iterator var3 = this.buildLoggers.iterator();

         while(var3.hasNext()) {
            BuildLogger var4 = (BuildLogger)var3.next();
            if (var4.isInfoEnabled()) {
               var4.info(var1, var2);
            }
         }

      }

      public boolean isDebugEnabled() {
         Iterator var1 = this.buildLoggers.iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!((BuildLogger)var1.next()).isDebugEnabled());

         return true;
      }

      public boolean isErrorEnabled() {
         Iterator var1 = this.buildLoggers.iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!((BuildLogger)var1.next()).isErrorEnabled());

         return true;
      }

      public boolean isInfoEnabled() {
         Iterator var1 = this.buildLoggers.iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!((BuildLogger)var1.next()).isInfoEnabled());

         return true;
      }

      public boolean isWarnEnabled() {
         Iterator var1 = this.buildLoggers.iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!((BuildLogger)var1.next()).isWarnEnabled());

         return true;
      }

      public void warn(String var1) {
         Iterator var2 = this.buildLoggers.iterator();

         while(var2.hasNext()) {
            BuildLogger var3 = (BuildLogger)var2.next();
            if (var3.isWarnEnabled()) {
               var3.warn(var1);
            }
         }

      }

      public void warn(String var1, Throwable var2) {
         Iterator var3 = this.buildLoggers.iterator();

         while(var3.hasNext()) {
            BuildLogger var4 = (BuildLogger)var3.next();
            if (var4.isWarnEnabled()) {
               var4.warn(var1, var2);
            }
         }

      }
   }

   public static enum NoOp implements BuildLogger {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public void debug(String var1) {
      }

      public void debug(String var1, Throwable var2) {
      }

      public void error(String var1) {
      }

      public void error(String var1, Throwable var2) {
      }

      public void info(String var1) {
      }

      public void info(String var1, Throwable var2) {
      }

      public boolean isDebugEnabled() {
         return false;
      }

      public boolean isErrorEnabled() {
         return false;
      }

      public boolean isInfoEnabled() {
         return false;
      }

      public boolean isWarnEnabled() {
         return false;
      }

      public void warn(String var1) {
      }

      public void warn(String var1, Throwable var2) {
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class StreamWriting implements BuildLogger {
      private final PrintStream printStream;

      public StreamWriting(PrintStream var1) {
         this.printStream = var1;
      }

      public static BuildLogger toSystemError() {
         return new StreamWriting(System.err);
      }

      public static BuildLogger toSystemOut() {
         return new StreamWriting(System.out);
      }

      public void debug(String var1) {
         this.printStream.print(var1);
      }

      public void debug(String param1, Throwable param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.printStream.equals(((StreamWriting)var1).printStream);
         }
      }

      public void error(String var1) {
         this.printStream.print(var1);
      }

      public void error(String param1, Throwable param2) {
         // $FF: Couldn't be decompiled
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.printStream.hashCode();
      }

      public void info(String var1) {
         this.printStream.print(var1);
      }

      public void info(String param1, Throwable param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean isDebugEnabled() {
         return true;
      }

      public boolean isErrorEnabled() {
         return true;
      }

      public boolean isInfoEnabled() {
         return true;
      }

      public boolean isWarnEnabled() {
         return true;
      }

      public void warn(String var1) {
         this.printStream.print(var1);
      }

      public void warn(String param1, Throwable param2) {
         // $FF: Couldn't be decompiled
      }
   }
}
