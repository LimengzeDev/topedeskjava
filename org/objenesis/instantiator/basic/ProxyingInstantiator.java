package org.objenesis.instantiator.basic;

import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.STANDARD)
public class ProxyingInstantiator<T> extends DelegatingToExoticInstantiator<T> {
   public ProxyingInstantiator(Class<T> var1) {
      super("org.objenesis.instantiator.exotic.ProxyingInstantiator", var1);
   }
}
