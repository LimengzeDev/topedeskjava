package androidx.work.impl.model;

import androidx.lifecycle.LiveData;
import androidx.work.Data;
import androidx.work.WorkInfo;
import java.util.List;

public interface WorkSpecDao {
   void delete(String var1);

   List<String> getAllUnfinishedWork();

   List<String> getAllWorkSpecIds();

   List<WorkSpec> getEligibleWorkForScheduling(int var1);

   List<Data> getInputsFromPrerequisites(String var1);

   List<WorkSpec> getRunningWork();

   List<WorkSpec> getScheduledWork();

   WorkInfo.State getState(String var1);

   List<String> getUnfinishedWorkWithName(String var1);

   List<String> getUnfinishedWorkWithTag(String var1);

   WorkSpec getWorkSpec(String var1);

   List<WorkSpec.IdAndState> getWorkSpecIdAndStatesForName(String var1);

   WorkSpec[] getWorkSpecs(List<String> var1);

   WorkSpec.WorkInfoPojo getWorkStatusPojoForId(String var1);

   List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForIds(List<String> var1);

   List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForName(String var1);

   List<WorkSpec.WorkInfoPojo> getWorkStatusPojoForTag(String var1);

   LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForIds(List<String> var1);

   LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForName(String var1);

   LiveData<List<WorkSpec.WorkInfoPojo>> getWorkStatusPojoLiveDataForTag(String var1);

   int incrementWorkSpecRunAttemptCount(String var1);

   void insertWorkSpec(WorkSpec var1);

   int markWorkSpecScheduled(String var1, long var2);

   void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();

   int resetScheduledState();

   int resetWorkSpecRunAttemptCount(String var1);

   void setOutput(String var1, Data var2);

   void setPeriodStartTime(String var1, long var2);

   int setState(WorkInfo.State var1, String... var2);
}
