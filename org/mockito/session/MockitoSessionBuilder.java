package org.mockito.session;

import org.mockito.MockitoSession;
import org.mockito.NotExtensible;
import org.mockito.exceptions.misusing.UnfinishedMockingSessionException;
import org.mockito.quality.Strictness;

@NotExtensible
public interface MockitoSessionBuilder {
   MockitoSessionBuilder initMocks(Object var1);

   MockitoSessionBuilder initMocks(Object... var1);

   MockitoSessionBuilder logger(MockitoSessionLogger var1);

   MockitoSessionBuilder name(String var1);

   MockitoSession startMocking() throws UnfinishedMockingSessionException;

   MockitoSessionBuilder strictness(Strictness var1);
}
