package org.mockito.internal.configuration.injection.filter;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.List;

public interface MockCandidateFilter {
   OngoingInjector filterCandidate(Collection<Object> var1, Field var2, List<Field> var3, Object var4, Field var5);
}
