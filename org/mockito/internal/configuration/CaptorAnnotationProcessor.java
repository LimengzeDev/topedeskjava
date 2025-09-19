package org.mockito.internal.configuration;

import java.lang.reflect.Field;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.util.reflection.GenericMaster;

public class CaptorAnnotationProcessor implements FieldAnnotationProcessor<Captor> {
   public Object process(Captor var1, Field var2) {
      if (ArgumentCaptor.class.isAssignableFrom(var2.getType())) {
         return ArgumentCaptor.forClass((new GenericMaster()).getGenericType(var2));
      } else {
         String var3 = var2.getName();
         StringBuilder var4 = new StringBuilder();
         var4.append("@Captor field must be of the type ArgumentCaptor.\nField: '");
         var4.append(var3);
         var4.append("' has wrong type\nFor info how to use @Captor annotations see examples in javadoc for MockitoAnnotations class.");
         throw new MockitoException(var4.toString());
      }
   }
}
