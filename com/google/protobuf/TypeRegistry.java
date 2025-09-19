package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;

public class TypeRegistry {
   private static final Logger logger = Logger.getLogger(TypeRegistry.class.getName());
   private final Map<String, Descriptors.Descriptor> types;

   TypeRegistry(Map<String, Descriptors.Descriptor> var1) {
      this.types = var1;
   }

   public static TypeRegistry getEmptyTypeRegistry() {
      return TypeRegistry.EmptyTypeRegistryHolder.EMPTY;
   }

   private static String getTypeName(String var0) throws InvalidProtocolBufferException {
      String[] var1 = var0.split("/");
      if (var1.length != 1) {
         return var1[var1.length - 1];
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid type url found: ");
         var2.append(var0);
         throw new InvalidProtocolBufferException(var2.toString());
      }
   }

   public static Builder newBuilder() {
      return new Builder();
   }

   public Descriptors.Descriptor find(String var1) {
      return (Descriptors.Descriptor)this.types.get(var1);
   }

   public final Descriptors.Descriptor getDescriptorForTypeUrl(String var1) throws InvalidProtocolBufferException {
      return this.find(getTypeName(var1));
   }

   public static final class Builder {
      private final Set<String> files;
      private Map<String, Descriptors.Descriptor> types;

      private Builder() {
         this.files = new HashSet();
         this.types = new HashMap();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private void addFile(Descriptors.FileDescriptor var1) {
         if (this.files.add(var1.getFullName())) {
            Iterator var2 = var1.getDependencies().iterator();

            while(var2.hasNext()) {
               this.addFile((Descriptors.FileDescriptor)var2.next());
            }

            Iterator var3 = var1.getMessageTypes().iterator();

            while(var3.hasNext()) {
               this.addMessage((Descriptors.Descriptor)var3.next());
            }

         }
      }

      private void addMessage(Descriptors.Descriptor var1) {
         Iterator var2 = var1.getNestedTypes().iterator();

         while(var2.hasNext()) {
            this.addMessage((Descriptors.Descriptor)var2.next());
         }

         if (this.types.containsKey(var1.getFullName())) {
            Logger var4 = TypeRegistry.logger;
            StringBuilder var3 = new StringBuilder();
            var3.append("Type ");
            var3.append(var1.getFullName());
            var3.append(" is added multiple times.");
            var4.warning(var3.toString());
         } else {
            this.types.put(var1.getFullName(), var1);
         }
      }

      public Builder add(Descriptors.Descriptor var1) {
         if (this.types != null) {
            this.addFile(var1.getFile());
            return this;
         } else {
            throw new IllegalStateException("A TypeRegistry.Builder can only be used once.");
         }
      }

      public Builder add(Iterable<Descriptors.Descriptor> var1) {
         if (this.types == null) {
            throw new IllegalStateException("A TypeRegistry.Builder can only be used once.");
         } else {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               this.addFile(((Descriptors.Descriptor)var2.next()).getFile());
            }

            return this;
         }
      }

      public TypeRegistry build() {
         TypeRegistry var1 = new TypeRegistry(this.types);
         this.types = null;
         return var1;
      }
   }

   private static class EmptyTypeRegistryHolder {
      private static final TypeRegistry EMPTY = new TypeRegistry(Collections.emptyMap());
   }
}
