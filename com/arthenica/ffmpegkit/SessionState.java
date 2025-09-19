package com.arthenica.ffmpegkit;

public enum SessionState {
   private static final SessionState[] $VALUES = $values();
   COMPLETED,
   CREATED,
   FAILED,
   RUNNING;

   // $FF: synthetic method
   private static SessionState[] $values() {
      return new SessionState[]{CREATED, RUNNING, FAILED, COMPLETED};
   }
}
