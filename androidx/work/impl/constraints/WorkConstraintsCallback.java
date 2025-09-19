package androidx.work.impl.constraints;

import java.util.List;

public interface WorkConstraintsCallback {
   void onAllConstraintsMet(List<String> var1);

   void onAllConstraintsNotMet(List<String> var1);
}
