package com.liulishuo.filedownloader;

public interface IDownloadSpeed {
   public interface Lookup {
      int getSpeed();

      void setMinIntervalUpdateSpeed(int var1);
   }

   public interface Monitor {
      void end(long var1);

      void reset();

      void start(long var1);

      void update(long var1);
   }
}
