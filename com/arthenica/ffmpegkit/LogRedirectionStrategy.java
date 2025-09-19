package com.arthenica.ffmpegkit;

public enum LogRedirectionStrategy {
   private static final LogRedirectionStrategy[] $VALUES = $values();
   ALWAYS_PRINT_LOGS,
   NEVER_PRINT_LOGS,
   PRINT_LOGS_WHEN_GLOBAL_CALLBACK_NOT_DEFINED,
   PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED,
   PRINT_LOGS_WHEN_SESSION_CALLBACK_NOT_DEFINED;

   // $FF: synthetic method
   private static LogRedirectionStrategy[] $values() {
      return new LogRedirectionStrategy[]{ALWAYS_PRINT_LOGS, PRINT_LOGS_WHEN_NO_CALLBACKS_DEFINED, PRINT_LOGS_WHEN_GLOBAL_CALLBACK_NOT_DEFINED, PRINT_LOGS_WHEN_SESSION_CALLBACK_NOT_DEFINED, NEVER_PRINT_LOGS};
   }
}
