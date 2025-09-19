package io.sentry;

import java.io.File;

// $FF: synthetic class
public final class SendCachedEnvelopeFireAndForgetIntegration$SendFireAndForgetFactory$-CC {
   public static boolean $default$hasValidPath(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetFactory var0, String var1, ILogger var2) {
      if (var1 == null) {
         var2.log(SentryLevel.INFO, "No cached dir path is defined in options.");
         return false;
      } else {
         return true;
      }
   }

   public static SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForget $default$processDir(SendCachedEnvelopeFireAndForgetIntegration.SendFireAndForgetFactory var0, DirectoryProcessor var1, String var2, ILogger var3) {
      return new SendCachedEnvelopeFireAndForgetIntegration$SendFireAndForgetFactory$$ExternalSyntheticLambda0(var3, var2, var1, new File(var2));
   }

   // $FF: synthetic method
   public static void lambda$processDir$0(ILogger var0, String var1, DirectoryProcessor var2, File var3) {
      var0.log(SentryLevel.DEBUG, "Started processing cached files from %s", var1);
      var2.processDirectory(var3);
      var0.log(SentryLevel.DEBUG, "Finished processing cached files from %s", var1);
   }
}
