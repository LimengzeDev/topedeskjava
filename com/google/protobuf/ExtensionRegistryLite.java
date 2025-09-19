package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ExtensionRegistryLite {
   static final ExtensionRegistryLite EMPTY_REGISTRY_LITE = new ExtensionRegistryLite(true);
   static final String EXTENSION_CLASS_NAME = "com.google.protobuf.Extension";
   private static boolean doFullRuntimeInheritanceCheck;
   private static volatile boolean eagerlyParseMessageSets;
   private static volatile ExtensionRegistryLite emptyRegistry;
   private final Map<ObjectIntPair, GeneratedMessageLite.GeneratedExtension<?, ?>> extensionsByNumber;

   ExtensionRegistryLite() {
      this.extensionsByNumber = new HashMap();
   }

   ExtensionRegistryLite(ExtensionRegistryLite var1) {
      if (var1 == EMPTY_REGISTRY_LITE) {
         this.extensionsByNumber = Collections.emptyMap();
      } else {
         this.extensionsByNumber = Collections.unmodifiableMap(var1.extensionsByNumber);
      }

   }

   ExtensionRegistryLite(boolean var1) {
      this.extensionsByNumber = Collections.emptyMap();
   }

   public static ExtensionRegistryLite getEmptyRegistry() {
      ExtensionRegistryLite var1 = emptyRegistry;
      ExtensionRegistryLite var0 = var1;
      if (var1 == null) {
         Class var2 = ExtensionRegistryLite.class;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label397: {
            try {
               var1 = emptyRegistry;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label397;
            }

            var0 = var1;
            if (var1 == null) {
               label384: {
                  try {
                     if (doFullRuntimeInheritanceCheck) {
                        var0 = ExtensionRegistryFactory.createEmpty();
                        break label384;
                     }
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label397;
                  }

                  try {
                     var0 = EMPTY_REGISTRY_LITE;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label397;
                  }
               }

               try {
                  emptyRegistry = var0;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label397;
               }
            }

            label374:
            try {
               return var0;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               break label374;
            }
         }

         while(true) {
            Throwable var45 = var10000;

            try {
               throw var45;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               continue;
            }
         }
      } else {
         return var0;
      }
   }

   public static boolean isEagerlyParseMessageSets() {
      return eagerlyParseMessageSets;
   }

   public static ExtensionRegistryLite newInstance() {
      ExtensionRegistryLite var0;
      if (doFullRuntimeInheritanceCheck) {
         var0 = ExtensionRegistryFactory.create();
      } else {
         var0 = new ExtensionRegistryLite();
      }

      return var0;
   }

   public static void setEagerlyParseMessageSets(boolean var0) {
      eagerlyParseMessageSets = var0;
   }

   public final void add(ExtensionLite<?, ?> var1) {
      if (GeneratedMessageLite.GeneratedExtension.class.isAssignableFrom(var1.getClass())) {
         this.add((GeneratedMessageLite.GeneratedExtension)var1);
      }

      if (doFullRuntimeInheritanceCheck && ExtensionRegistryFactory.isFullRegistry(this)) {
         try {
            this.getClass().getMethod("add", ExtensionRegistryLite.ExtensionClassHolder.INSTANCE).invoke(this, var1);
         } catch (Exception var3) {
            throw new IllegalArgumentException(String.format("Could not invoke ExtensionRegistry#add for %s", var1), var3);
         }
      }

   }

   public final void add(GeneratedMessageLite.GeneratedExtension<?, ?> var1) {
      this.extensionsByNumber.put(new ObjectIntPair(var1.getContainingTypeDefaultInstance(), var1.getNumber()), var1);
   }

   public <ContainingType extends MessageLite> GeneratedMessageLite.GeneratedExtension<ContainingType, ?> findLiteExtensionByNumber(ContainingType var1, int var2) {
      return (GeneratedMessageLite.GeneratedExtension)this.extensionsByNumber.get(new ObjectIntPair(var1, var2));
   }

   public ExtensionRegistryLite getUnmodifiable() {
      return new ExtensionRegistryLite(this);
   }

   private static class ExtensionClassHolder {
      static final Class<?> INSTANCE = resolveExtensionClass();

      static Class<?> resolveExtensionClass() {
         try {
            Class var0 = Class.forName("com.google.protobuf.Extension");
            return var0;
         } catch (ClassNotFoundException var1) {
            return null;
         }
      }
   }

   private static final class ObjectIntPair {
      private final int number;
      private final Object object;

      ObjectIntPair(Object var1, int var2) {
         this.object = var1;
         this.number = var2;
      }

      public boolean equals(Object var1) {
         boolean var2 = var1 instanceof ObjectIntPair;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            ObjectIntPair var4 = (ObjectIntPair)var1;
            var2 = var3;
            if (this.object == var4.object) {
               var2 = var3;
               if (this.number == var4.number) {
                  var2 = true;
               }
            }

            return var2;
         }
      }

      public int hashCode() {
         return System.identityHashCode(this.object) * '\uffff' + this.number;
      }
   }
}
