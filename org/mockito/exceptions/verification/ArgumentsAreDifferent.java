package org.mockito.exceptions.verification;

import org.mockito.exceptions.base.MockitoAssertionError;
import org.mockito.internal.util.StringUtil;

public class ArgumentsAreDifferent extends MockitoAssertionError {
   private static final long serialVersionUID = 1L;

   public ArgumentsAreDifferent(String var1) {
      super(var1);
   }

   public ArgumentsAreDifferent(String var1, String var2, String var3) {
      this(var1);
   }

   public String getMessage() {
      return StringUtil.removeFirstLine(super.getMessage());
   }
}
