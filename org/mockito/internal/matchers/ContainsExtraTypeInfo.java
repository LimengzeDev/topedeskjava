package org.mockito.internal.matchers;

public interface ContainsExtraTypeInfo {
   Object getWanted();

   String toStringWithType(String var1);

   boolean typeMatches(Object var1);
}
