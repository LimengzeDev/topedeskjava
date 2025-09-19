package org.mockito.exceptions.misusing;

import org.mockito.exceptions.base.MockitoException;

public class WrongTypeOfReturnValue extends MockitoException {
   private static final long serialVersionUID = 1L;

   public WrongTypeOfReturnValue(String var1) {
      super(var1);
   }
}
