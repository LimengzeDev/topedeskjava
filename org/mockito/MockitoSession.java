package org.mockito;

import org.mockito.quality.Strictness;

@NotExtensible
public interface MockitoSession {
   void finishMocking();

   void finishMocking(Throwable var1);

   void setStrictness(Strictness var1);
}
