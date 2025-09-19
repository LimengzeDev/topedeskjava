package org.chromium.net;

public abstract class UploadDataSink {
   public abstract void onReadError(Exception var1);

   public abstract void onReadSucceeded(boolean var1);

   public abstract void onRewindError(Exception var1);

   public abstract void onRewindSucceeded();
}
