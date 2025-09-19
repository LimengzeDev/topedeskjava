package androidx.work.impl.model;

import androidx.work.BackoffPolicy;
import androidx.work.ContentUriTriggers;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;

public class WorkTypeConverters {
   private WorkTypeConverters() {
   }

   public static int backoffPolicyToInt(BackoffPolicy var0) {
      int var1 = null.$SwitchMap$androidx$work$BackoffPolicy[var0.ordinal()];
      if (var1 != 1) {
         if (var1 == 2) {
            return 1;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Could not convert ");
            var2.append(var0);
            var2.append(" to int");
            throw new IllegalArgumentException(var2.toString());
         }
      } else {
         return 0;
      }
   }

   public static ContentUriTriggers byteArrayToContentUriTriggers(byte[] param0) {
      // $FF: Couldn't be decompiled
   }

   public static byte[] contentUriTriggersToByteArray(ContentUriTriggers param0) {
      // $FF: Couldn't be decompiled
   }

   public static BackoffPolicy intToBackoffPolicy(int var0) {
      if (var0 != 0) {
         if (var0 == 1) {
            return BackoffPolicy.LINEAR;
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Could not convert ");
            var1.append(var0);
            var1.append(" to BackoffPolicy");
            throw new IllegalArgumentException(var1.toString());
         }
      } else {
         return BackoffPolicy.EXPONENTIAL;
      }
   }

   public static NetworkType intToNetworkType(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 == 4) {
                     return NetworkType.METERED;
                  } else {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Could not convert ");
                     var1.append(var0);
                     var1.append(" to NetworkType");
                     throw new IllegalArgumentException(var1.toString());
                  }
               } else {
                  return NetworkType.NOT_ROAMING;
               }
            } else {
               return NetworkType.UNMETERED;
            }
         } else {
            return NetworkType.CONNECTED;
         }
      } else {
         return NetworkType.NOT_REQUIRED;
      }
   }

   public static WorkInfo.State intToState(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     if (var0 == 5) {
                        return WorkInfo.State.CANCELLED;
                     } else {
                        StringBuilder var1 = new StringBuilder();
                        var1.append("Could not convert ");
                        var1.append(var0);
                        var1.append(" to State");
                        throw new IllegalArgumentException(var1.toString());
                     }
                  } else {
                     return WorkInfo.State.BLOCKED;
                  }
               } else {
                  return WorkInfo.State.FAILED;
               }
            } else {
               return WorkInfo.State.SUCCEEDED;
            }
         } else {
            return WorkInfo.State.RUNNING;
         }
      } else {
         return WorkInfo.State.ENQUEUED;
      }
   }

   public static int networkTypeToInt(NetworkType var0) {
      int var1 = null.$SwitchMap$androidx$work$NetworkType[var0.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  if (var1 == 5) {
                     return 4;
                  } else {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Could not convert ");
                     var2.append(var0);
                     var2.append(" to int");
                     throw new IllegalArgumentException(var2.toString());
                  }
               } else {
                  return 3;
               }
            } else {
               return 2;
            }
         } else {
            return 1;
         }
      } else {
         return 0;
      }
   }

   public static int stateToInt(WorkInfo.State var0) {
      switch (null.$SwitchMap$androidx$work$WorkInfo$State[var0.ordinal()]) {
         case 1:
            return 0;
         case 2:
            return 1;
         case 3:
            return 2;
         case 4:
            return 3;
         case 5:
            return 4;
         case 6:
            return 5;
         default:
            StringBuilder var1 = new StringBuilder();
            var1.append("Could not convert ");
            var1.append(var0);
            var1.append(" to int");
            throw new IllegalArgumentException(var1.toString());
      }
   }

   public interface BackoffPolicyIds {
      int EXPONENTIAL = 0;
      int LINEAR = 1;
   }

   public interface NetworkTypeIds {
      int CONNECTED = 1;
      int METERED = 4;
      int NOT_REQUIRED = 0;
      int NOT_ROAMING = 3;
      int UNMETERED = 2;
   }

   public interface StateIds {
      int BLOCKED = 4;
      int CANCELLED = 5;
      String COMPLETED_STATES = "(2, 3, 5)";
      int ENQUEUED = 0;
      int FAILED = 3;
      int RUNNING = 1;
      int SUCCEEDED = 2;
   }
}
