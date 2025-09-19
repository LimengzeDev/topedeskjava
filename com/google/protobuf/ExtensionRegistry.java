package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class ExtensionRegistry extends ExtensionRegistryLite {
   static final ExtensionRegistry EMPTY_REGISTRY = new ExtensionRegistry(true);
   private final Map<String, ExtensionInfo> immutableExtensionsByName;
   private final Map<DescriptorIntPair, ExtensionInfo> immutableExtensionsByNumber;
   private final Map<String, ExtensionInfo> mutableExtensionsByName;
   private final Map<DescriptorIntPair, ExtensionInfo> mutableExtensionsByNumber;

   private ExtensionRegistry() {
      this.immutableExtensionsByName = new HashMap();
      this.mutableExtensionsByName = new HashMap();
      this.immutableExtensionsByNumber = new HashMap();
      this.mutableExtensionsByNumber = new HashMap();
   }

   private ExtensionRegistry(ExtensionRegistry var1) {
      super(var1);
      this.immutableExtensionsByName = Collections.unmodifiableMap(var1.immutableExtensionsByName);
      this.mutableExtensionsByName = Collections.unmodifiableMap(var1.mutableExtensionsByName);
      this.immutableExtensionsByNumber = Collections.unmodifiableMap(var1.immutableExtensionsByNumber);
      this.mutableExtensionsByNumber = Collections.unmodifiableMap(var1.mutableExtensionsByNumber);
   }

   ExtensionRegistry(boolean var1) {
      super(EMPTY_REGISTRY_LITE);
      this.immutableExtensionsByName = Collections.emptyMap();
      this.mutableExtensionsByName = Collections.emptyMap();
      this.immutableExtensionsByNumber = Collections.emptyMap();
      this.mutableExtensionsByNumber = Collections.emptyMap();
   }

   private void add(ExtensionInfo var1, Extension.ExtensionType var2) {
      if (var1.descriptor.isExtension()) {
         int var3 = null.$SwitchMap$com$google$protobuf$Extension$ExtensionType[var2.ordinal()];
         Map var4;
         Map var6;
         if (var3 != 1) {
            if (var3 != 2) {
               return;
            }

            var6 = this.mutableExtensionsByName;
            var4 = this.mutableExtensionsByNumber;
         } else {
            var6 = this.immutableExtensionsByName;
            var4 = this.immutableExtensionsByNumber;
         }

         var6.put(var1.descriptor.getFullName(), var1);
         var4.put(new DescriptorIntPair(var1.descriptor.getContainingType(), var1.descriptor.getNumber()), var1);
         Descriptors.FieldDescriptor var5 = var1.descriptor;
         if (var5.getContainingType().getOptions().getMessageSetWireFormat() && var5.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && var5.isOptional() && var5.getExtensionScope() == var5.getMessageType()) {
            var6.put(var5.getMessageType().getFullName(), var1);
         }

      } else {
         throw new IllegalArgumentException("ExtensionRegistry.add() was given a FieldDescriptor for a regular (non-extension) field.");
      }
   }

   public static ExtensionRegistry getEmptyRegistry() {
      return EMPTY_REGISTRY;
   }

   static ExtensionInfo newExtensionInfo(Extension<?, ?> var0) {
      if (var0.getDescriptor().getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
         if (var0.getMessageDefaultInstance() != null) {
            return new ExtensionInfo(var0.getDescriptor(), var0.getMessageDefaultInstance());
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Registered message-type extension had null default instance: ");
            var1.append(var0.getDescriptor().getFullName());
            throw new IllegalStateException(var1.toString());
         }
      } else {
         return new ExtensionInfo(var0.getDescriptor(), (Message)null);
      }
   }

   public static ExtensionRegistry newInstance() {
      return new ExtensionRegistry();
   }

   public void add(Descriptors.FieldDescriptor var1) {
      if (var1.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
         ExtensionInfo var2 = new ExtensionInfo(var1, (Message)null);
         this.add(var2, Extension.ExtensionType.IMMUTABLE);
         this.add(var2, Extension.ExtensionType.MUTABLE);
      } else {
         throw new IllegalArgumentException("ExtensionRegistry.add() must be provided a default instance when adding an embedded message extension.");
      }
   }

   public void add(Descriptors.FieldDescriptor var1, Message var2) {
      if (var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
         this.add(new ExtensionInfo(var1, var2), Extension.ExtensionType.IMMUTABLE);
      } else {
         throw new IllegalArgumentException("ExtensionRegistry.add() provided a default instance for a non-message extension.");
      }
   }

   public void add(Extension<?, ?> var1) {
      if (var1.getExtensionType() == Extension.ExtensionType.IMMUTABLE || var1.getExtensionType() == Extension.ExtensionType.MUTABLE) {
         this.add(newExtensionInfo(var1), var1.getExtensionType());
      }
   }

   public void add(GeneratedMessage.GeneratedExtension<?, ?> var1) {
      this.add((Extension)var1);
   }

   @Deprecated
   public ExtensionInfo findExtensionByName(String var1) {
      return this.findImmutableExtensionByName(var1);
   }

   @Deprecated
   public ExtensionInfo findExtensionByNumber(Descriptors.Descriptor var1, int var2) {
      return this.findImmutableExtensionByNumber(var1, var2);
   }

   public ExtensionInfo findImmutableExtensionByName(String var1) {
      return (ExtensionInfo)this.immutableExtensionsByName.get(var1);
   }

   public ExtensionInfo findImmutableExtensionByNumber(Descriptors.Descriptor var1, int var2) {
      return (ExtensionInfo)this.immutableExtensionsByNumber.get(new DescriptorIntPair(var1, var2));
   }

   public ExtensionInfo findMutableExtensionByName(String var1) {
      return (ExtensionInfo)this.mutableExtensionsByName.get(var1);
   }

   public ExtensionInfo findMutableExtensionByNumber(Descriptors.Descriptor var1, int var2) {
      return (ExtensionInfo)this.mutableExtensionsByNumber.get(new DescriptorIntPair(var1, var2));
   }

   public Set<ExtensionInfo> getAllImmutableExtensionsByExtendedType(String var1) {
      HashSet var2 = new HashSet();
      Iterator var4 = this.immutableExtensionsByNumber.keySet().iterator();

      while(var4.hasNext()) {
         DescriptorIntPair var3 = (DescriptorIntPair)var4.next();
         if (var3.descriptor.getFullName().equals(var1)) {
            var2.add(this.immutableExtensionsByNumber.get(var3));
         }
      }

      return var2;
   }

   public Set<ExtensionInfo> getAllMutableExtensionsByExtendedType(String var1) {
      HashSet var4 = new HashSet();
      Iterator var2 = this.mutableExtensionsByNumber.keySet().iterator();

      while(var2.hasNext()) {
         DescriptorIntPair var3 = (DescriptorIntPair)var2.next();
         if (var3.descriptor.getFullName().equals(var1)) {
            var4.add(this.mutableExtensionsByNumber.get(var3));
         }
      }

      return var4;
   }

   public ExtensionRegistry getUnmodifiable() {
      return new ExtensionRegistry(this);
   }

   private static final class DescriptorIntPair {
      private final Descriptors.Descriptor descriptor;
      private final int number;

      DescriptorIntPair(Descriptors.Descriptor var1, int var2) {
         this.descriptor = var1;
         this.number = var2;
      }

      public boolean equals(Object var1) {
         boolean var2 = var1 instanceof DescriptorIntPair;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            DescriptorIntPair var4 = (DescriptorIntPair)var1;
            var2 = var3;
            if (this.descriptor == var4.descriptor) {
               var2 = var3;
               if (this.number == var4.number) {
                  var2 = true;
               }
            }

            return var2;
         }
      }

      public int hashCode() {
         return this.descriptor.hashCode() * '\uffff' + this.number;
      }
   }

   public static final class ExtensionInfo {
      public final Message defaultInstance;
      public final Descriptors.FieldDescriptor descriptor;

      private ExtensionInfo(Descriptors.FieldDescriptor var1) {
         this.descriptor = var1;
         this.defaultInstance = null;
      }

      private ExtensionInfo(Descriptors.FieldDescriptor var1, Message var2) {
         this.descriptor = var1;
         this.defaultInstance = var2;
      }

      // $FF: synthetic method
      ExtensionInfo(Descriptors.FieldDescriptor var1, Message var2, Object var3) {
         this(var1, var2);
      }
   }
}
