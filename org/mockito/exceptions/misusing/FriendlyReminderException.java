package org.mockito.exceptions.misusing;

import org.mockito.exceptions.base.MockitoException;

public class FriendlyReminderException extends MockitoException {
   private static final long serialVersionUID = 1L;

   public FriendlyReminderException(String var1) {
      super(var1);
   }
}
