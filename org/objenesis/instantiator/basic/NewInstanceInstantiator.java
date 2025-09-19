package org.objenesis.instantiator.basic;

import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;
import org.objenesis.instantiator.util.ClassUtils;

@Instantiator(Typology.NOT_COMPLIANT)
public class NewInstanceInstantiator<T> implements ObjectInstantiator<T> {
   private final Class<T> type;

   public NewInstanceInstantiator(Class<T> var1) {
      this.type = var1;
   }

   public T newInstance() {
      return ClassUtils.newInstance(this.type);
   }
}
