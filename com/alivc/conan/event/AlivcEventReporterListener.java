package com.alivc.conan.event;

import java.util.Map;

public abstract class AlivcEventReporterListener {
   public abstract void OnStsExpired(AlivcEventReporter var1);

   public void onEventReport(AlivcEventReporter var1, Map<String, String> var2) {
   }

   public abstract void onEventReportErrorOccur(AlivcEventReporter var1, int var2);

   public abstract void onStsWillExpireSoon(AlivcEventReporter var1, long var2);
}
