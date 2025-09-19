package com.google.protobuf;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Logger;

public final class Descriptors {
   private static final Logger logger = Logger.getLogger(Descriptors.class.getName());

   private static String computeFullName(FileDescriptor var0, Descriptor var1, String var2) {
      if (var1 != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1.getFullName());
         var4.append('.');
         var4.append(var2);
         return var4.toString();
      } else {
         String var3 = var0.getPackage();
         if (!var3.isEmpty()) {
            StringBuilder var5 = new StringBuilder();
            var5.append(var3);
            var5.append('.');
            var5.append(var2);
            return var5.toString();
         } else {
            return var2;
         }
      }
   }

   public static final class Descriptor extends GenericDescriptor {
      private final Descriptor containingType;
      private final EnumDescriptor[] enumTypes;
      private final int[] extensionRangeLowerBounds;
      private final int[] extensionRangeUpperBounds;
      private final FieldDescriptor[] extensions;
      private final FieldDescriptor[] fields;
      private final FileDescriptor file;
      private final String fullName;
      private final int index;
      private final Descriptor[] nestedTypes;
      private final OneofDescriptor[] oneofs;
      private DescriptorProtos.DescriptorProto proto;
      private final int realOneofCount;

      private Descriptor(DescriptorProtos.DescriptorProto var1, FileDescriptor var2, Descriptor var3, int var4) throws DescriptorValidationException {
         super(null);
         this.index = var4;
         this.proto = var1;
         this.fullName = Descriptors.computeFullName(var2, var3, var1.getName());
         this.file = var2;
         this.containingType = var3;
         this.oneofs = new OneofDescriptor[var1.getOneofDeclCount()];
         byte var6 = 0;

         for(var4 = 0; var4 < var1.getOneofDeclCount(); ++var4) {
            this.oneofs[var4] = new OneofDescriptor(var1.getOneofDecl(var4), var2, this, var4);
         }

         this.nestedTypes = new Descriptor[var1.getNestedTypeCount()];

         for(var4 = 0; var4 < var1.getNestedTypeCount(); ++var4) {
            this.nestedTypes[var4] = new Descriptor(var1.getNestedType(var4), var2, this, var4);
         }

         this.enumTypes = new EnumDescriptor[var1.getEnumTypeCount()];

         for(var4 = 0; var4 < var1.getEnumTypeCount(); ++var4) {
            this.enumTypes[var4] = new EnumDescriptor(var1.getEnumType(var4), var2, this, var4);
         }

         this.fields = new FieldDescriptor[var1.getFieldCount()];

         for(var4 = 0; var4 < var1.getFieldCount(); ++var4) {
            this.fields[var4] = new FieldDescriptor(var1.getField(var4), var2, this, var4, false);
         }

         this.extensions = new FieldDescriptor[var1.getExtensionCount()];

         for(var4 = 0; var4 < var1.getExtensionCount(); ++var4) {
            this.extensions[var4] = new FieldDescriptor(var1.getExtension(var4), var2, this, var4, true);
         }

         OneofDescriptor[] var10;
         for(var4 = 0; var4 < var1.getOneofDeclCount(); ++var4) {
            var10 = this.oneofs;
            var10[var4].fields = new FieldDescriptor[var10[var4].getFieldCount()];
            this.oneofs[var4].fieldCount = 0;
         }

         for(var4 = 0; var4 < var1.getFieldCount(); ++var4) {
            OneofDescriptor var11 = this.fields[var4].getContainingOneof();
            if (var11 != null) {
               var11.fields[Descriptors.OneofDescriptor.access$2008(var11)] = this.fields[var4];
            }
         }

         var10 = this.oneofs;
         int var7 = var10.length;
         var4 = 0;

         int var5;
         for(var5 = 0; var4 < var7; ++var4) {
            if (var10[var4].isSynthetic()) {
               ++var5;
            } else if (var5 > 0) {
               throw new DescriptorValidationException(this, "Synthetic oneofs must come last.");
            }
         }

         this.realOneofCount = this.oneofs.length - var5;
         var2.pool.addSymbol(this);
         this.extensionRangeLowerBounds = new int[var1.getExtensionRangeCount()];
         this.extensionRangeUpperBounds = new int[var1.getExtensionRangeCount()];
         Iterator var8 = var1.getExtensionRangeList().iterator();

         for(var4 = var6; var8.hasNext(); ++var4) {
            DescriptorProtos.DescriptorProto.ExtensionRange var9 = (DescriptorProtos.DescriptorProto.ExtensionRange)var8.next();
            this.extensionRangeLowerBounds[var4] = var9.getStart();
            this.extensionRangeUpperBounds[var4] = var9.getEnd();
         }

         Arrays.sort(this.extensionRangeLowerBounds);
         Arrays.sort(this.extensionRangeUpperBounds);
      }

      // $FF: synthetic method
      Descriptor(DescriptorProtos.DescriptorProto var1, FileDescriptor var2, Descriptor var3, int var4, Object var5) throws DescriptorValidationException {
         this(var1, var2, var3, var4);
      }

      Descriptor(String var1) throws DescriptorValidationException {
         super(null);
         int var2 = var1.lastIndexOf(46);
         String var3;
         String var4;
         if (var2 != -1) {
            var4 = var1.substring(var2 + 1);
            var3 = var1.substring(0, var2);
         } else {
            var3 = "";
            var4 = var1;
         }

         this.index = 0;
         this.proto = DescriptorProtos.DescriptorProto.newBuilder().setName(var4).addExtensionRange(DescriptorProtos.DescriptorProto.ExtensionRange.newBuilder().setStart(1).setEnd(536870912).build()).build();
         this.fullName = var1;
         this.containingType = null;
         this.nestedTypes = new Descriptor[0];
         this.enumTypes = new EnumDescriptor[0];
         this.fields = new FieldDescriptor[0];
         this.extensions = new FieldDescriptor[0];
         this.oneofs = new OneofDescriptor[0];
         this.realOneofCount = 0;
         this.file = new FileDescriptor(var3, this);
         this.extensionRangeLowerBounds = new int[]{1};
         this.extensionRangeUpperBounds = new int[]{536870912};
      }

      private void crossLink() throws DescriptorValidationException {
         Descriptor[] var4 = this.nestedTypes;
         int var3 = var4.length;
         byte var2 = 0;

         int var1;
         for(var1 = 0; var1 < var3; ++var1) {
            var4[var1].crossLink();
         }

         FieldDescriptor[] var5 = this.fields;
         var3 = var5.length;

         for(var1 = 0; var1 < var3; ++var1) {
            var5[var1].crossLink();
         }

         var5 = this.extensions;
         var3 = var5.length;

         for(var1 = var2; var1 < var3; ++var1) {
            var5[var1].crossLink();
         }

      }

      private void setProto(DescriptorProtos.DescriptorProto var1) {
         this.proto = var1;
         byte var4 = 0;
         int var2 = 0;

         while(true) {
            Descriptor[] var5 = this.nestedTypes;
            if (var2 >= var5.length) {
               var2 = 0;

               while(true) {
                  OneofDescriptor[] var6 = this.oneofs;
                  if (var2 >= var6.length) {
                     var2 = 0;

                     while(true) {
                        EnumDescriptor[] var7 = this.enumTypes;
                        if (var2 >= var7.length) {
                           var2 = 0;

                           while(true) {
                              FieldDescriptor[] var8 = this.fields;
                              int var3 = var4;
                              if (var2 >= var8.length) {
                                 while(true) {
                                    var8 = this.extensions;
                                    if (var3 >= var8.length) {
                                       return;
                                    }

                                    var8[var3].setProto(var1.getExtension(var3));
                                    ++var3;
                                 }
                              }

                              var8[var2].setProto(var1.getField(var2));
                              ++var2;
                           }
                        }

                        var7[var2].setProto(var1.getEnumType(var2));
                        ++var2;
                     }
                  }

                  var6[var2].setProto(var1.getOneofDecl(var2));
                  ++var2;
               }
            }

            var5[var2].setProto(var1.getNestedType(var2));
            ++var2;
         }
      }

      public EnumDescriptor findEnumTypeByName(String var1) {
         DescriptorPool var2 = this.file.pool;
         StringBuilder var3 = new StringBuilder();
         var3.append(this.fullName);
         var3.append('.');
         var3.append(var1);
         GenericDescriptor var4 = var2.findSymbol(var3.toString());
         return var4 instanceof EnumDescriptor ? (EnumDescriptor)var4 : null;
      }

      public FieldDescriptor findFieldByName(String var1) {
         DescriptorPool var3 = this.file.pool;
         StringBuilder var2 = new StringBuilder();
         var2.append(this.fullName);
         var2.append('.');
         var2.append(var1);
         GenericDescriptor var4 = var3.findSymbol(var2.toString());
         return var4 instanceof FieldDescriptor ? (FieldDescriptor)var4 : null;
      }

      public FieldDescriptor findFieldByNumber(int var1) {
         return (FieldDescriptor)this.file.pool.fieldsByNumber.get(new DescriptorPool.DescriptorIntPair(this, var1));
      }

      public Descriptor findNestedTypeByName(String var1) {
         DescriptorPool var2 = this.file.pool;
         StringBuilder var3 = new StringBuilder();
         var3.append(this.fullName);
         var3.append('.');
         var3.append(var1);
         GenericDescriptor var4 = var2.findSymbol(var3.toString());
         return var4 instanceof Descriptor ? (Descriptor)var4 : null;
      }

      public Descriptor getContainingType() {
         return this.containingType;
      }

      public List<EnumDescriptor> getEnumTypes() {
         return Collections.unmodifiableList(Arrays.asList(this.enumTypes));
      }

      public List<FieldDescriptor> getExtensions() {
         return Collections.unmodifiableList(Arrays.asList(this.extensions));
      }

      public List<FieldDescriptor> getFields() {
         return Collections.unmodifiableList(Arrays.asList(this.fields));
      }

      public FileDescriptor getFile() {
         return this.file;
      }

      public String getFullName() {
         return this.fullName;
      }

      public int getIndex() {
         return this.index;
      }

      public String getName() {
         return this.proto.getName();
      }

      public List<Descriptor> getNestedTypes() {
         return Collections.unmodifiableList(Arrays.asList(this.nestedTypes));
      }

      public List<OneofDescriptor> getOneofs() {
         return Collections.unmodifiableList(Arrays.asList(this.oneofs));
      }

      public DescriptorProtos.MessageOptions getOptions() {
         return this.proto.getOptions();
      }

      public List<OneofDescriptor> getRealOneofs() {
         return Collections.unmodifiableList(Arrays.asList(this.oneofs).subList(0, this.realOneofCount));
      }

      public boolean isExtendable() {
         return this.proto.getExtensionRangeList().isEmpty() ^ true;
      }

      public boolean isExtensionNumber(int var1) {
         int var3 = Arrays.binarySearch(this.extensionRangeLowerBounds, var1);
         boolean var4 = true;
         int var2 = var3;
         if (var3 < 0) {
            var2 = ~var3 - 1;
         }

         if (var2 < 0 || var1 >= this.extensionRangeUpperBounds[var2]) {
            var4 = false;
         }

         return var4;
      }

      public boolean isReservedName(String var1) {
         Internal.checkNotNull(var1);
         Iterator var2 = this.proto.getReservedNameList().iterator();

         do {
            if (!var2.hasNext()) {
               return false;
            }
         } while(!((String)var2.next()).equals(var1));

         return true;
      }

      public boolean isReservedNumber(int var1) {
         Iterator var3 = this.proto.getReservedRangeList().iterator();

         DescriptorProtos.DescriptorProto.ReservedRange var2;
         do {
            if (!var3.hasNext()) {
               return false;
            }

            var2 = (DescriptorProtos.DescriptorProto.ReservedRange)var3.next();
         } while(var2.getStart() > var1 || var1 >= var2.getEnd());

         return true;
      }

      public DescriptorProtos.DescriptorProto toProto() {
         return this.proto;
      }
   }

   private static final class DescriptorPool {
      private boolean allowUnknownDependencies;
      private final Set<FileDescriptor> dependencies = new HashSet();
      private final Map<String, GenericDescriptor> descriptorsByName = new HashMap();
      private final Map<DescriptorIntPair, EnumValueDescriptor> enumValuesByNumber = new HashMap();
      private final Map<DescriptorIntPair, FieldDescriptor> fieldsByNumber = new HashMap();

      DescriptorPool(FileDescriptor[] var1, boolean var2) {
         this.allowUnknownDependencies = var2;
         int var4 = var1.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            FileDescriptor var5 = var1[var3];
            this.dependencies.add(var5);
            this.importPublicDependencies(var5);
         }

         Iterator var7 = this.dependencies.iterator();

         while(var7.hasNext()) {
            FileDescriptor var8 = (FileDescriptor)var7.next();

            try {
               this.addPackage(var8.getPackage(), var8);
            } catch (DescriptorValidationException var6) {
               throw new AssertionError(var6);
            }
         }

      }

      private void importPublicDependencies(FileDescriptor var1) {
         Iterator var2 = var1.getPublicDependencies().iterator();

         while(var2.hasNext()) {
            var1 = (FileDescriptor)var2.next();
            if (this.dependencies.add(var1)) {
               this.importPublicDependencies(var1);
            }
         }

      }

      static void validateSymbolName(GenericDescriptor var0) throws DescriptorValidationException {
         String var4 = var0.getName();
         if (var4.length() == 0) {
            throw new DescriptorValidationException(var0, "Missing name.");
         } else {
            for(int var1 = 0; var1 < var4.length(); ++var1) {
               char var2 = var4.charAt(var1);
               if (('a' > var2 || var2 > 'z') && ('A' > var2 || var2 > 'Z') && var2 != '_' && ('0' > var2 || var2 > '9' || var1 <= 0)) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append('"');
                  var3.append(var4);
                  var3.append("\" is not a valid identifier.");
                  throw new DescriptorValidationException(var0, var3.toString());
               }
            }

         }
      }

      void addEnumValueByNumber(EnumValueDescriptor var1) {
         DescriptorIntPair var2 = new DescriptorIntPair(var1.getType(), var1.getNumber());
         var1 = (EnumValueDescriptor)this.enumValuesByNumber.put(var2, var1);
         if (var1 != null) {
            this.enumValuesByNumber.put(var2, var1);
         }

      }

      void addFieldByNumber(FieldDescriptor var1) throws DescriptorValidationException {
         DescriptorIntPair var3 = new DescriptorIntPair(var1.getContainingType(), var1.getNumber());
         FieldDescriptor var2 = (FieldDescriptor)this.fieldsByNumber.put(var3, var1);
         if (var2 != null) {
            this.fieldsByNumber.put(var3, var2);
            StringBuilder var4 = new StringBuilder();
            var4.append("Field number ");
            var4.append(var1.getNumber());
            var4.append(" has already been used in \"");
            var4.append(var1.getContainingType().getFullName());
            var4.append("\" by field \"");
            var4.append(var2.getName());
            var4.append("\".");
            throw new DescriptorValidationException(var1, var4.toString());
         }
      }

      void addPackage(String var1, FileDescriptor var2) throws DescriptorValidationException {
         int var3 = var1.lastIndexOf(46);
         String var4;
         if (var3 == -1) {
            var4 = var1;
         } else {
            this.addPackage(var1.substring(0, var3), var2);
            var4 = var1.substring(var3 + 1);
         }

         GenericDescriptor var5 = (GenericDescriptor)this.descriptorsByName.put(var1, new PackageDescriptor(var4, var1, var2));
         if (var5 != null) {
            this.descriptorsByName.put(var1, var5);
            if (!(var5 instanceof PackageDescriptor)) {
               StringBuilder var6 = new StringBuilder();
               var6.append('"');
               var6.append(var4);
               var6.append("\" is already defined (as something other than a package) in file \"");
               var6.append(var5.getFile().getName());
               var6.append("\".");
               throw new DescriptorValidationException(var2, var6.toString());
            }
         }

      }

      void addSymbol(GenericDescriptor var1) throws DescriptorValidationException {
         validateSymbolName(var1);
         String var3 = var1.getFullName();
         GenericDescriptor var5 = (GenericDescriptor)this.descriptorsByName.put(var3, var1);
         if (var5 != null) {
            this.descriptorsByName.put(var3, var5);
            StringBuilder var4;
            if (var1.getFile() == var5.getFile()) {
               int var2 = var3.lastIndexOf(46);
               if (var2 == -1) {
                  var4 = new StringBuilder();
                  var4.append('"');
                  var4.append(var3);
                  var4.append("\" is already defined.");
                  throw new DescriptorValidationException(var1, var4.toString());
               } else {
                  var4 = new StringBuilder();
                  var4.append('"');
                  var4.append(var3.substring(var2 + 1));
                  var4.append("\" is already defined in \"");
                  var4.append(var3.substring(0, var2));
                  var4.append("\".");
                  throw new DescriptorValidationException(var1, var4.toString());
               }
            } else {
               var4 = new StringBuilder();
               var4.append('"');
               var4.append(var3);
               var4.append("\" is already defined in file \"");
               var4.append(var5.getFile().getName());
               var4.append("\".");
               throw new DescriptorValidationException(var1, var4.toString());
            }
         }
      }

      GenericDescriptor findSymbol(String var1) {
         return this.findSymbol(var1, Descriptors.DescriptorPool.SearchFilter.ALL_SYMBOLS);
      }

      GenericDescriptor findSymbol(String var1, SearchFilter var2) {
         GenericDescriptor var3 = (GenericDescriptor)this.descriptorsByName.get(var1);
         if (var3 != null && (var2 == Descriptors.DescriptorPool.SearchFilter.ALL_SYMBOLS || var2 == Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY && this.isType(var3) || var2 == Descriptors.DescriptorPool.SearchFilter.AGGREGATES_ONLY && this.isAggregate(var3))) {
            return var3;
         } else {
            Iterator var4 = this.dependencies.iterator();

            do {
               do {
                  if (!var4.hasNext()) {
                     return null;
                  }

                  var3 = (GenericDescriptor)((FileDescriptor)var4.next()).pool.descriptorsByName.get(var1);
               } while(var3 == null);
            } while(var2 != Descriptors.DescriptorPool.SearchFilter.ALL_SYMBOLS && (var2 != Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY || !this.isType(var3)) && (var2 != Descriptors.DescriptorPool.SearchFilter.AGGREGATES_ONLY || !this.isAggregate(var3)));

            return var3;
         }
      }

      boolean isAggregate(GenericDescriptor var1) {
         boolean var2;
         if (!(var1 instanceof Descriptor) && !(var1 instanceof EnumDescriptor) && !(var1 instanceof PackageDescriptor) && !(var1 instanceof ServiceDescriptor)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      boolean isType(GenericDescriptor var1) {
         boolean var2;
         if (!(var1 instanceof Descriptor) && !(var1 instanceof EnumDescriptor)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      GenericDescriptor lookupSymbol(String var1, GenericDescriptor var2, SearchFilter var3) throws DescriptorValidationException {
         String var7;
         GenericDescriptor var8;
         if (var1.startsWith(".")) {
            var7 = var1.substring(1);
            var8 = this.findSymbol(var7, var3);
         } else {
            int var6 = var1.indexOf(46);
            if (var6 == -1) {
               var7 = var1;
            } else {
               var7 = var1.substring(0, var6);
            }

            StringBuilder var9 = new StringBuilder(var2.getFullName());

            while(true) {
               int var5 = var9.lastIndexOf(".");
               if (var5 == -1) {
                  var8 = this.findSymbol(var1, var3);
                  var7 = var1;
                  break;
               }

               int var4 = var5 + 1;
               var9.setLength(var4);
               var9.append(var7);
               var8 = this.findSymbol(var9.toString(), Descriptors.DescriptorPool.SearchFilter.AGGREGATES_ONLY);
               if (var8 != null) {
                  if (var6 != -1) {
                     var9.setLength(var4);
                     var9.append(var1);
                     var8 = this.findSymbol(var9.toString(), var3);
                  }

                  var7 = var9.toString();
                  break;
               }

               var9.setLength(var5);
            }
         }

         if (var8 == null) {
            StringBuilder var12;
            if (this.allowUnknownDependencies && var3 == Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY) {
               Logger var11 = Descriptors.logger;
               var12 = new StringBuilder();
               var12.append("The descriptor for message type \"");
               var12.append(var1);
               var12.append("\" can not be found and a placeholder is created for it");
               var11.warning(var12.toString());
               Descriptor var10 = new Descriptor(var7);
               this.dependencies.add(var10.getFile());
               return var10;
            } else {
               var12 = new StringBuilder();
               var12.append('"');
               var12.append(var1);
               var12.append("\" is not defined.");
               throw new DescriptorValidationException(var2, var12.toString());
            }
         } else {
            return var8;
         }
      }

      private static final class DescriptorIntPair {
         private final GenericDescriptor descriptor;
         private final int number;

         DescriptorIntPair(GenericDescriptor var1, int var2) {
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

      private static final class PackageDescriptor extends GenericDescriptor {
         private final FileDescriptor file;
         private final String fullName;
         private final String name;

         PackageDescriptor(String var1, String var2, FileDescriptor var3) {
            super(null);
            this.file = var3;
            this.fullName = var2;
            this.name = var1;
         }

         public FileDescriptor getFile() {
            return this.file;
         }

         public String getFullName() {
            return this.fullName;
         }

         public String getName() {
            return this.name;
         }

         public Message toProto() {
            return this.file.toProto();
         }
      }

      static enum SearchFilter {
         private static final SearchFilter[] $VALUES;
         AGGREGATES_ONLY,
         ALL_SYMBOLS,
         TYPES_ONLY;

         static {
            SearchFilter var2 = new SearchFilter("TYPES_ONLY", 0);
            TYPES_ONLY = var2;
            SearchFilter var1 = new SearchFilter("AGGREGATES_ONLY", 1);
            AGGREGATES_ONLY = var1;
            SearchFilter var0 = new SearchFilter("ALL_SYMBOLS", 2);
            ALL_SYMBOLS = var0;
            $VALUES = new SearchFilter[]{var2, var1, var0};
         }
      }
   }

   public static class DescriptorValidationException extends Exception {
      private static final long serialVersionUID = 5750205775490483148L;
      private final String description;
      private final String name;
      private final Message proto;

      private DescriptorValidationException(FileDescriptor var1, String var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1.getName());
         var3.append(": ");
         var3.append(var2);
         super(var3.toString());
         this.name = var1.getName();
         this.proto = var1.toProto();
         this.description = var2;
      }

      // $FF: synthetic method
      DescriptorValidationException(FileDescriptor var1, String var2, Object var3) {
         this(var1, var2);
      }

      private DescriptorValidationException(GenericDescriptor var1, String var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1.getFullName());
         var3.append(": ");
         var3.append(var2);
         super(var3.toString());
         this.name = var1.getFullName();
         this.proto = var1.toProto();
         this.description = var2;
      }

      // $FF: synthetic method
      DescriptorValidationException(GenericDescriptor var1, String var2, Object var3) {
         this(var1, var2);
      }

      private DescriptorValidationException(GenericDescriptor var1, String var2, Throwable var3) {
         this(var1, var2);
         this.initCause(var3);
      }

      // $FF: synthetic method
      DescriptorValidationException(GenericDescriptor var1, String var2, Throwable var3, Object var4) {
         this(var1, var2, var3);
      }

      public String getDescription() {
         return this.description;
      }

      public Message getProblemProto() {
         return this.proto;
      }

      public String getProblemSymbolName() {
         return this.name;
      }
   }

   public static final class EnumDescriptor extends GenericDescriptor implements Internal.EnumLiteMap<EnumValueDescriptor> {
      private final Descriptor containingType;
      private final FileDescriptor file;
      private final String fullName;
      private final int index;
      private DescriptorProtos.EnumDescriptorProto proto;
      private final WeakHashMap<Integer, WeakReference<EnumValueDescriptor>> unknownValues;
      private EnumValueDescriptor[] values;

      private EnumDescriptor(DescriptorProtos.EnumDescriptorProto var1, FileDescriptor var2, Descriptor var3, int var4) throws DescriptorValidationException {
         super(null);
         this.unknownValues = new WeakHashMap();
         this.index = var4;
         this.proto = var1;
         this.fullName = Descriptors.computeFullName(var2, var3, var1.getName());
         this.file = var2;
         this.containingType = var3;
         if (var1.getValueCount() == 0) {
            throw new DescriptorValidationException(this, "Enums must contain at least one value.");
         } else {
            this.values = new EnumValueDescriptor[var1.getValueCount()];

            for(var4 = 0; var4 < var1.getValueCount(); ++var4) {
               this.values[var4] = new EnumValueDescriptor(var1.getValue(var4), var2, this, var4);
            }

            var2.pool.addSymbol(this);
         }
      }

      // $FF: synthetic method
      EnumDescriptor(DescriptorProtos.EnumDescriptorProto var1, FileDescriptor var2, Descriptor var3, int var4, Object var5) throws DescriptorValidationException {
         this(var1, var2, var3, var4);
      }

      private void setProto(DescriptorProtos.EnumDescriptorProto var1) {
         this.proto = var1;
         int var2 = 0;

         while(true) {
            EnumValueDescriptor[] var3 = this.values;
            if (var2 >= var3.length) {
               return;
            }

            var3[var2].setProto(var1.getValue(var2));
            ++var2;
         }
      }

      public EnumValueDescriptor findValueByName(String var1) {
         DescriptorPool var2 = this.file.pool;
         StringBuilder var3 = new StringBuilder();
         var3.append(this.fullName);
         var3.append('.');
         var3.append(var1);
         GenericDescriptor var4 = var2.findSymbol(var3.toString());
         return var4 instanceof EnumValueDescriptor ? (EnumValueDescriptor)var4 : null;
      }

      public EnumValueDescriptor findValueByNumber(int var1) {
         return (EnumValueDescriptor)this.file.pool.enumValuesByNumber.get(new DescriptorPool.DescriptorIntPair(this, var1));
      }

      public EnumValueDescriptor findValueByNumberCreatingIfUnknown(int var1) {
         EnumValueDescriptor var2 = this.findValueByNumber(var1);
         if (var2 != null) {
            return var2;
         } else {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label277: {
               WeakReference var3;
               Integer var4;
               try {
                  var4 = new Integer(var1);
                  var3 = (WeakReference)this.unknownValues.get(var4);
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label277;
               }

               if (var3 != null) {
                  try {
                     var2 = (EnumValueDescriptor)var3.get();
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label277;
                  }
               }

               EnumValueDescriptor var38 = var2;
               if (var2 == null) {
                  try {
                     var38 = new EnumValueDescriptor(this.file, this, var4);
                     WeakHashMap var5 = this.unknownValues;
                     WeakReference var36 = new WeakReference(var38);
                     var5.put(var4, var36);
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label277;
                  }
               }

               label260:
               try {
                  return var38;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label260;
               }
            }

            while(true) {
               Throwable var37 = var10000;

               try {
                  throw var37;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      public Descriptor getContainingType() {
         return this.containingType;
      }

      public FileDescriptor getFile() {
         return this.file;
      }

      public String getFullName() {
         return this.fullName;
      }

      public int getIndex() {
         return this.index;
      }

      public String getName() {
         return this.proto.getName();
      }

      public DescriptorProtos.EnumOptions getOptions() {
         return this.proto.getOptions();
      }

      int getUnknownEnumValueDescriptorCount() {
         return this.unknownValues.size();
      }

      public List<EnumValueDescriptor> getValues() {
         return Collections.unmodifiableList(Arrays.asList(this.values));
      }

      public DescriptorProtos.EnumDescriptorProto toProto() {
         return this.proto;
      }
   }

   public static final class EnumValueDescriptor extends GenericDescriptor implements Internal.EnumLite {
      private final FileDescriptor file;
      private final String fullName;
      private final int index;
      private DescriptorProtos.EnumValueDescriptorProto proto;
      private final EnumDescriptor type;

      private EnumValueDescriptor(DescriptorProtos.EnumValueDescriptorProto var1, FileDescriptor var2, EnumDescriptor var3, int var4) throws DescriptorValidationException {
         super(null);
         this.index = var4;
         this.proto = var1;
         this.file = var2;
         this.type = var3;
         StringBuilder var5 = new StringBuilder();
         var5.append(var3.getFullName());
         var5.append('.');
         var5.append(var1.getName());
         this.fullName = var5.toString();
         var2.pool.addSymbol(this);
         var2.pool.addEnumValueByNumber(this);
      }

      // $FF: synthetic method
      EnumValueDescriptor(DescriptorProtos.EnumValueDescriptorProto var1, FileDescriptor var2, EnumDescriptor var3, int var4, Object var5) throws DescriptorValidationException {
         this(var1, var2, var3, var4);
      }

      private EnumValueDescriptor(FileDescriptor var1, EnumDescriptor var2, Integer var3) {
         super(null);
         StringBuilder var4 = new StringBuilder();
         var4.append("UNKNOWN_ENUM_VALUE_");
         var4.append(var2.getName());
         var4.append("_");
         var4.append(var3);
         String var7 = var4.toString();
         DescriptorProtos.EnumValueDescriptorProto var6 = DescriptorProtos.EnumValueDescriptorProto.newBuilder().setName(var7).setNumber(var3).build();
         this.index = -1;
         this.proto = var6;
         this.file = var1;
         this.type = var2;
         StringBuilder var5 = new StringBuilder();
         var5.append(var2.getFullName());
         var5.append('.');
         var5.append(var6.getName());
         this.fullName = var5.toString();
      }

      // $FF: synthetic method
      EnumValueDescriptor(FileDescriptor var1, EnumDescriptor var2, Integer var3, Object var4) {
         this(var1, var2, var3);
      }

      private void setProto(DescriptorProtos.EnumValueDescriptorProto var1) {
         this.proto = var1;
      }

      public FileDescriptor getFile() {
         return this.file;
      }

      public String getFullName() {
         return this.fullName;
      }

      public int getIndex() {
         return this.index;
      }

      public String getName() {
         return this.proto.getName();
      }

      public int getNumber() {
         return this.proto.getNumber();
      }

      public DescriptorProtos.EnumValueOptions getOptions() {
         return this.proto.getOptions();
      }

      public EnumDescriptor getType() {
         return this.type;
      }

      public DescriptorProtos.EnumValueDescriptorProto toProto() {
         return this.proto;
      }

      public String toString() {
         return this.proto.getName();
      }
   }

   public static final class FieldDescriptor extends GenericDescriptor implements Comparable<FieldDescriptor>, FieldSet.FieldDescriptorLite<FieldDescriptor> {
      private static final WireFormat.FieldType[] table = WireFormat.FieldType.values();
      private OneofDescriptor containingOneof;
      private Descriptor containingType;
      private Object defaultValue;
      private EnumDescriptor enumType;
      private final Descriptor extensionScope;
      private final FileDescriptor file;
      private final String fullName;
      private final int index;
      private final boolean isProto3Optional;
      private final String jsonName;
      private Descriptor messageType;
      private DescriptorProtos.FieldDescriptorProto proto;
      private Type type;

      static {
         if (Descriptors.FieldDescriptor.Type.values().length != DescriptorProtos.FieldDescriptorProto.Type.values().length) {
            throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
         }
      }

      private FieldDescriptor(DescriptorProtos.FieldDescriptorProto var1, FileDescriptor var2, Descriptor var3, int var4, boolean var5) throws DescriptorValidationException {
         super(null);
         this.index = var4;
         this.proto = var1;
         this.fullName = Descriptors.computeFullName(var2, var3, var1.getName());
         this.file = var2;
         if (var1.hasJsonName()) {
            this.jsonName = var1.getJsonName();
         } else {
            this.jsonName = fieldNameToJsonName(var1.getName());
         }

         if (var1.hasType()) {
            this.type = Descriptors.FieldDescriptor.Type.valueOf(var1.getType());
         }

         this.isProto3Optional = var1.getProto3Optional();
         if (this.getNumber() <= 0) {
            throw new DescriptorValidationException(this, "Field numbers must be positive integers.");
         } else {
            if (var5) {
               if (!var1.hasExtendee()) {
                  throw new DescriptorValidationException(this, "FieldDescriptorProto.extendee not set for extension field.");
               }

               this.containingType = null;
               if (var3 != null) {
                  this.extensionScope = var3;
               } else {
                  this.extensionScope = null;
               }

               if (var1.hasOneofIndex()) {
                  throw new DescriptorValidationException(this, "FieldDescriptorProto.oneof_index set for extension field.");
               }

               this.containingOneof = null;
            } else {
               if (var1.hasExtendee()) {
                  throw new DescriptorValidationException(this, "FieldDescriptorProto.extendee set for non-extension field.");
               }

               this.containingType = var3;
               if (var1.hasOneofIndex()) {
                  if (var1.getOneofIndex() < 0 || var1.getOneofIndex() >= var3.toProto().getOneofDeclCount()) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("FieldDescriptorProto.oneof_index is out of range for type ");
                     var7.append(var3.getName());
                     throw new DescriptorValidationException(this, var7.toString());
                  }

                  OneofDescriptor var6 = (OneofDescriptor)var3.getOneofs().get(var1.getOneofIndex());
                  this.containingOneof = var6;
                  Descriptors.OneofDescriptor.access$2008(var6);
               } else {
                  this.containingOneof = null;
               }

               this.extensionScope = null;
            }

            var2.pool.addSymbol(this);
         }
      }

      // $FF: synthetic method
      FieldDescriptor(DescriptorProtos.FieldDescriptorProto var1, FileDescriptor var2, Descriptor var3, int var4, boolean var5, Object var6) throws DescriptorValidationException {
         this(var1, var2, var3, var4, var5);
      }

      private void crossLink() throws DescriptorValidationException {
         // $FF: Couldn't be decompiled
      }

      private static String fieldNameToJsonName(String var0) {
         int var5 = var0.length();
         StringBuilder var6 = new StringBuilder(var5);
         int var4 = 0;

         for(boolean var3 = false; var4 < var5; ++var4) {
            char var2 = var0.charAt(var4);
            if (var2 == '_') {
               var3 = true;
            } else if (var3) {
               char var1 = var2;
               if ('a' <= var2) {
                  var1 = var2;
                  if (var2 <= 'z') {
                     var1 = (char)(var2 - 97 + 65);
                  }
               }

               var6.append(var1);
               var3 = false;
            } else {
               var6.append(var2);
            }
         }

         return var6.toString();
      }

      private void setProto(DescriptorProtos.FieldDescriptorProto var1) {
         this.proto = var1;
      }

      public int compareTo(FieldDescriptor var1) {
         if (var1.containingType == this.containingType) {
            return this.getNumber() - var1.getNumber();
         } else {
            throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
         }
      }

      public OneofDescriptor getContainingOneof() {
         return this.containingOneof;
      }

      public Descriptor getContainingType() {
         return this.containingType;
      }

      public Object getDefaultValue() {
         if (this.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            return this.defaultValue;
         } else {
            throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
         }
      }

      public EnumDescriptor getEnumType() {
         if (this.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
            return this.enumType;
         } else {
            throw new UnsupportedOperationException(String.format("This field is not of enum type. (%s)", this.fullName));
         }
      }

      public Descriptor getExtensionScope() {
         if (this.isExtension()) {
            return this.extensionScope;
         } else {
            throw new UnsupportedOperationException(String.format("This field is not an extension. (%s)", this.fullName));
         }
      }

      public FileDescriptor getFile() {
         return this.file;
      }

      public String getFullName() {
         return this.fullName;
      }

      public int getIndex() {
         return this.index;
      }

      public JavaType getJavaType() {
         return this.type.getJavaType();
      }

      public String getJsonName() {
         return this.jsonName;
      }

      public WireFormat.JavaType getLiteJavaType() {
         return this.getLiteType().getJavaType();
      }

      public WireFormat.FieldType getLiteType() {
         return table[this.type.ordinal()];
      }

      public Descriptor getMessageType() {
         if (this.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            return this.messageType;
         } else {
            throw new UnsupportedOperationException(String.format("This field is not of message type. (%s)", this.fullName));
         }
      }

      public String getName() {
         return this.proto.getName();
      }

      public int getNumber() {
         return this.proto.getNumber();
      }

      public DescriptorProtos.FieldOptions getOptions() {
         return this.proto.getOptions();
      }

      public OneofDescriptor getRealContainingOneof() {
         OneofDescriptor var1 = this.containingOneof;
         if (var1 != null && !var1.isSynthetic()) {
            var1 = this.containingOneof;
         } else {
            var1 = null;
         }

         return var1;
      }

      public Type getType() {
         return this.type;
      }

      public boolean hasDefaultValue() {
         return this.proto.hasDefaultValue();
      }

      public boolean hasOptionalKeyword() {
         boolean var1;
         if (this.isProto3Optional || this.file.getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2 && this.isOptional() && this.getContainingOneof() == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      boolean hasPresence() {
         boolean var2 = this.isRepeated();
         boolean var1 = false;
         if (var2) {
            return false;
         } else {
            if (this.getType() == Descriptors.FieldDescriptor.Type.MESSAGE || this.getType() == Descriptors.FieldDescriptor.Type.GROUP || this.getContainingOneof() != null || this.file.getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2) {
               var1 = true;
            }

            return var1;
         }
      }

      public MessageLite.Builder internalMergeFrom(MessageLite.Builder var1, MessageLite var2) {
         return ((Message.Builder)var1).mergeFrom((Message)var2);
      }

      public boolean isExtension() {
         return this.proto.hasExtendee();
      }

      public boolean isMapField() {
         boolean var1;
         if (this.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && this.isRepeated() && this.getMessageType().getOptions().getMapEntry()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isOptional() {
         boolean var1;
         if (this.proto.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isPackable() {
         boolean var1;
         if (this.isRepeated() && this.getLiteType().isPackable()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isPacked() {
         boolean var2 = this.isPackable();
         boolean var1 = false;
         if (!var2) {
            return false;
         } else if (this.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2) {
            return this.getOptions().getPacked();
         } else {
            if (!this.getOptions().hasPacked() || this.getOptions().getPacked()) {
               var1 = true;
            }

            return var1;
         }
      }

      public boolean isRepeated() {
         boolean var1;
         if (this.proto.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_REPEATED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isRequired() {
         boolean var1;
         if (this.proto.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_REQUIRED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean needsUtf8Check() {
         if (this.type != Descriptors.FieldDescriptor.Type.STRING) {
            return false;
         } else if (this.getContainingType().getOptions().getMapEntry()) {
            return true;
         } else {
            return this.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO3 ? true : this.getFile().getOptions().getJavaStringCheckUtf8();
         }
      }

      public DescriptorProtos.FieldDescriptorProto toProto() {
         return this.proto;
      }

      public String toString() {
         return this.getFullName();
      }

      public static enum JavaType {
         private static final JavaType[] $VALUES;
         BOOLEAN,
         BYTE_STRING,
         DOUBLE,
         ENUM,
         FLOAT,
         INT,
         LONG,
         MESSAGE,
         STRING;

         private final Object defaultDefault;

         static {
            JavaType var5 = new JavaType("INT", 0, 0);
            INT = var5;
            JavaType var0 = new JavaType("LONG", 1, 0L);
            LONG = var0;
            JavaType var8 = new JavaType("FLOAT", 2, 0.0F);
            FLOAT = var8;
            JavaType var6 = new JavaType("DOUBLE", 3, 0.0);
            DOUBLE = var6;
            JavaType var3 = new JavaType("BOOLEAN", 4, false);
            BOOLEAN = var3;
            JavaType var2 = new JavaType("STRING", 5, "");
            STRING = var2;
            JavaType var4 = new JavaType("BYTE_STRING", 6, ByteString.EMPTY);
            BYTE_STRING = var4;
            JavaType var1 = new JavaType("ENUM", 7, (Object)null);
            ENUM = var1;
            JavaType var7 = new JavaType("MESSAGE", 8, (Object)null);
            MESSAGE = var7;
            $VALUES = new JavaType[]{var5, var0, var8, var6, var3, var2, var4, var1, var7};
         }

         private JavaType(Object var3) {
            this.defaultDefault = var3;
         }

         // $FF: synthetic method
         static Object access$2400(JavaType var0) {
            return var0.defaultDefault;
         }
      }

      public static enum Type {
         private static final Type[] $VALUES;
         BOOL,
         BYTES,
         DOUBLE,
         ENUM,
         FIXED32,
         FIXED64,
         FLOAT,
         GROUP,
         INT32,
         INT64,
         MESSAGE,
         SFIXED32,
         SFIXED64,
         SINT32,
         SINT64,
         STRING,
         UINT32,
         UINT64;

         private JavaType javaType;

         static {
            Type var5 = new Type("DOUBLE", 0, Descriptors.FieldDescriptor.JavaType.DOUBLE);
            DOUBLE = var5;
            Type var4 = new Type("FLOAT", 1, Descriptors.FieldDescriptor.JavaType.FLOAT);
            FLOAT = var4;
            Type var15 = new Type("INT64", 2, Descriptors.FieldDescriptor.JavaType.LONG);
            INT64 = var15;
            Type var17 = new Type("UINT64", 3, Descriptors.FieldDescriptor.JavaType.LONG);
            UINT64 = var17;
            Type var14 = new Type("INT32", 4, Descriptors.FieldDescriptor.JavaType.INT);
            INT32 = var14;
            Type var16 = new Type("FIXED64", 5, Descriptors.FieldDescriptor.JavaType.LONG);
            FIXED64 = var16;
            Type var6 = new Type("FIXED32", 6, Descriptors.FieldDescriptor.JavaType.INT);
            FIXED32 = var6;
            Type var7 = new Type("BOOL", 7, Descriptors.FieldDescriptor.JavaType.BOOLEAN);
            BOOL = var7;
            Type var9 = new Type("STRING", 8, Descriptors.FieldDescriptor.JavaType.STRING);
            STRING = var9;
            Type var10 = new Type("GROUP", 9, Descriptors.FieldDescriptor.JavaType.MESSAGE);
            GROUP = var10;
            Type var2 = new Type("MESSAGE", 10, Descriptors.FieldDescriptor.JavaType.MESSAGE);
            MESSAGE = var2;
            Type var8 = new Type("BYTES", 11, Descriptors.FieldDescriptor.JavaType.BYTE_STRING);
            BYTES = var8;
            Type var13 = new Type("UINT32", 12, Descriptors.FieldDescriptor.JavaType.INT);
            UINT32 = var13;
            Type var1 = new Type("ENUM", 13, Descriptors.FieldDescriptor.JavaType.ENUM);
            ENUM = var1;
            Type var3 = new Type("SFIXED32", 14, Descriptors.FieldDescriptor.JavaType.INT);
            SFIXED32 = var3;
            Type var0 = new Type("SFIXED64", 15, Descriptors.FieldDescriptor.JavaType.LONG);
            SFIXED64 = var0;
            Type var11 = new Type("SINT32", 16, Descriptors.FieldDescriptor.JavaType.INT);
            SINT32 = var11;
            Type var12 = new Type("SINT64", 17, Descriptors.FieldDescriptor.JavaType.LONG);
            SINT64 = var12;
            $VALUES = new Type[]{var5, var4, var15, var17, var14, var16, var6, var7, var9, var10, var2, var8, var13, var1, var3, var0, var11, var12};
         }

         private Type(JavaType var3) {
            this.javaType = var3;
         }

         public static Type valueOf(DescriptorProtos.FieldDescriptorProto.Type var0) {
            return values()[var0.getNumber() - 1];
         }

         public JavaType getJavaType() {
            return this.javaType;
         }

         public DescriptorProtos.FieldDescriptorProto.Type toProto() {
            return DescriptorProtos.FieldDescriptorProto.Type.forNumber(this.ordinal() + 1);
         }
      }
   }

   public static final class FileDescriptor extends GenericDescriptor {
      private final FileDescriptor[] dependencies;
      private final EnumDescriptor[] enumTypes;
      private final FieldDescriptor[] extensions;
      private final Descriptor[] messageTypes;
      private final DescriptorPool pool;
      private DescriptorProtos.FileDescriptorProto proto;
      private final FileDescriptor[] publicDependencies;
      private final ServiceDescriptor[] services;

      private FileDescriptor(DescriptorProtos.FileDescriptorProto var1, FileDescriptor[] var2, DescriptorPool var3, boolean var4) throws DescriptorValidationException {
         super(null);
         this.pool = var3;
         this.proto = var1;
         this.dependencies = (FileDescriptor[])var2.clone();
         HashMap var8 = new HashMap();
         int var7 = var2.length;
         byte var6 = 0;

         int var5;
         for(var5 = 0; var5 < var7; ++var5) {
            FileDescriptor var9 = var2[var5];
            var8.put(var9.getName(), var9);
         }

         ArrayList var13 = new ArrayList();

         for(var5 = 0; var5 < var1.getPublicDependencyCount(); ++var5) {
            var7 = var1.getPublicDependency(var5);
            if (var7 < 0 || var7 >= var1.getDependencyCount()) {
               throw new DescriptorValidationException(this, "Invalid public dependency index.");
            }

            String var12 = var1.getDependency(var7);
            FileDescriptor var10 = (FileDescriptor)var8.get(var12);
            if (var10 == null) {
               if (!var4) {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Invalid public dependency: ");
                  var11.append(var12);
                  throw new DescriptorValidationException(this, var11.toString());
               }
            } else {
               var13.add(var10);
            }
         }

         var2 = new FileDescriptor[var13.size()];
         this.publicDependencies = var2;
         var13.toArray(var2);
         var3.addPackage(this.getPackage(), this);
         this.messageTypes = new Descriptor[var1.getMessageTypeCount()];

         for(var5 = 0; var5 < var1.getMessageTypeCount(); ++var5) {
            this.messageTypes[var5] = new Descriptor(var1.getMessageType(var5), this, (Descriptor)null, var5);
         }

         this.enumTypes = new EnumDescriptor[var1.getEnumTypeCount()];

         for(var5 = 0; var5 < var1.getEnumTypeCount(); ++var5) {
            this.enumTypes[var5] = new EnumDescriptor(var1.getEnumType(var5), this, (Descriptor)null, var5);
         }

         this.services = new ServiceDescriptor[var1.getServiceCount()];

         for(var5 = 0; var5 < var1.getServiceCount(); ++var5) {
            this.services[var5] = new ServiceDescriptor(var1.getService(var5), this, var5);
         }

         this.extensions = new FieldDescriptor[var1.getExtensionCount()];

         for(var5 = var6; var5 < var1.getExtensionCount(); ++var5) {
            this.extensions[var5] = new FieldDescriptor(var1.getExtension(var5), this, (Descriptor)null, var5, true);
         }

      }

      FileDescriptor(String var1, Descriptor var2) throws DescriptorValidationException {
         super(null);
         DescriptorPool var5 = new DescriptorPool(new FileDescriptor[0], true);
         this.pool = var5;
         DescriptorProtos.FileDescriptorProto.Builder var3 = DescriptorProtos.FileDescriptorProto.newBuilder();
         StringBuilder var4 = new StringBuilder();
         var4.append(var2.getFullName());
         var4.append(".placeholder.proto");
         this.proto = var3.setName(var4.toString()).setPackage(var1).addMessageType(var2.toProto()).build();
         this.dependencies = new FileDescriptor[0];
         this.publicDependencies = new FileDescriptor[0];
         this.messageTypes = new Descriptor[]{var2};
         this.enumTypes = new EnumDescriptor[0];
         this.services = new ServiceDescriptor[0];
         this.extensions = new FieldDescriptor[0];
         var5.addPackage(var1, this);
         var5.addSymbol(var2);
      }

      public static FileDescriptor buildFrom(DescriptorProtos.FileDescriptorProto var0, FileDescriptor[] var1) throws DescriptorValidationException {
         return buildFrom(var0, var1, false);
      }

      public static FileDescriptor buildFrom(DescriptorProtos.FileDescriptorProto var0, FileDescriptor[] var1, boolean var2) throws DescriptorValidationException {
         FileDescriptor var3 = new FileDescriptor(var0, var1, new DescriptorPool(var1, var2), var2);
         var3.crossLink();
         return var3;
      }

      private void crossLink() throws DescriptorValidationException {
         Descriptor[] var4 = this.messageTypes;
         int var3 = var4.length;
         byte var2 = 0;

         int var1;
         for(var1 = 0; var1 < var3; ++var1) {
            var4[var1].crossLink();
         }

         ServiceDescriptor[] var5 = this.services;
         var3 = var5.length;

         for(var1 = 0; var1 < var3; ++var1) {
            var5[var1].crossLink();
         }

         FieldDescriptor[] var6 = this.extensions;
         var3 = var6.length;

         for(var1 = var2; var1 < var3; ++var1) {
            var6[var1].crossLink();
         }

      }

      private static FileDescriptor[] findDescriptors(Class<?> var0, String[] var1, String[] var2) {
         ArrayList var4 = new ArrayList();

         for(int var3 = 0; var3 < var1.length; ++var3) {
            try {
               var4.add((FileDescriptor)var0.getClassLoader().loadClass(var1[var3]).getField("descriptor").get((Object)null));
            } catch (Exception var7) {
               Logger var6 = Descriptors.logger;
               StringBuilder var5 = new StringBuilder();
               var5.append("Descriptors for \"");
               var5.append(var2[var3]);
               var5.append("\" can not be found.");
               var6.warning(var5.toString());
            }
         }

         return (FileDescriptor[])var4.toArray(new FileDescriptor[0]);
      }

      public static FileDescriptor internalBuildGeneratedFileFrom(String[] var0, Class<?> var1, String[] var2, String[] var3) {
         return internalBuildGeneratedFileFrom(var0, findDescriptors(var1, var2, var3));
      }

      public static FileDescriptor internalBuildGeneratedFileFrom(String[] var0, FileDescriptor[] var1) {
         byte[] var5 = latin1Cat(var0);

         DescriptorProtos.FileDescriptorProto var6;
         try {
            var6 = DescriptorProtos.FileDescriptorProto.parseFrom(var5);
         } catch (InvalidProtocolBufferException var4) {
            throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", var4);
         }

         try {
            FileDescriptor var7 = buildFrom(var6, var1, true);
            return var7;
         } catch (DescriptorValidationException var3) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Invalid embedded descriptor for \"");
            var2.append(var6.getName());
            var2.append("\".");
            throw new IllegalArgumentException(var2.toString(), var3);
         }
      }

      @Deprecated
      public static void internalBuildGeneratedFileFrom(String[] var0, Class<?> var1, String[] var2, String[] var3, InternalDescriptorAssigner var4) {
         internalBuildGeneratedFileFrom(var0, findDescriptors(var1, var2, var3), var4);
      }

      @Deprecated
      public static void internalBuildGeneratedFileFrom(String[] var0, FileDescriptor[] var1, InternalDescriptorAssigner var2) {
         byte[] var3 = latin1Cat(var0);

         DescriptorProtos.FileDescriptorProto var7;
         try {
            var7 = DescriptorProtos.FileDescriptorProto.parseFrom(var3);
         } catch (InvalidProtocolBufferException var6) {
            throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", var6);
         }

         FileDescriptor var10;
         try {
            var10 = buildFrom(var7, var1, true);
         } catch (DescriptorValidationException var5) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Invalid embedded descriptor for \"");
            var9.append(var7.getName());
            var9.append("\".");
            throw new IllegalArgumentException(var9.toString(), var5);
         }

         ExtensionRegistry var8 = var2.assignDescriptors(var10);
         if (var8 != null) {
            try {
               var7 = DescriptorProtos.FileDescriptorProto.parseFrom((byte[])var3, var8);
            } catch (InvalidProtocolBufferException var4) {
               throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", var4);
            }

            var10.setProto(var7);
         }

      }

      public static void internalUpdateFileDescriptor(FileDescriptor var0, ExtensionRegistry var1) {
         ByteString var2 = var0.proto.toByteString();

         DescriptorProtos.FileDescriptorProto var4;
         try {
            var4 = DescriptorProtos.FileDescriptorProto.parseFrom((ByteString)var2, var1);
         } catch (InvalidProtocolBufferException var3) {
            throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", var3);
         }

         var0.setProto(var4);
      }

      private static byte[] latin1Cat(String[] var0) {
         int var2 = var0.length;
         int var1 = 0;
         if (var2 == 1) {
            return var0[0].getBytes(Internal.ISO_8859_1);
         } else {
            StringBuilder var3 = new StringBuilder();

            for(var2 = var0.length; var1 < var2; ++var1) {
               var3.append(var0[var1]);
            }

            return var3.toString().getBytes(Internal.ISO_8859_1);
         }
      }

      private void setProto(DescriptorProtos.FileDescriptorProto var1) {
         this.proto = var1;
         byte var4 = 0;
         int var2 = 0;

         while(true) {
            Descriptor[] var5 = this.messageTypes;
            if (var2 >= var5.length) {
               var2 = 0;

               while(true) {
                  EnumDescriptor[] var6 = this.enumTypes;
                  if (var2 >= var6.length) {
                     var2 = 0;

                     while(true) {
                        ServiceDescriptor[] var7 = this.services;
                        int var3 = var4;
                        if (var2 >= var7.length) {
                           while(true) {
                              FieldDescriptor[] var8 = this.extensions;
                              if (var3 >= var8.length) {
                                 return;
                              }

                              var8[var3].setProto(var1.getExtension(var3));
                              ++var3;
                           }
                        }

                        var7[var2].setProto(var1.getService(var2));
                        ++var2;
                     }
                  }

                  var6[var2].setProto(var1.getEnumType(var2));
                  ++var2;
               }
            }

            var5[var2].setProto(var1.getMessageType(var2));
            ++var2;
         }
      }

      public EnumDescriptor findEnumTypeByName(String var1) {
         if (var1.indexOf(46) != -1) {
            return null;
         } else {
            String var3 = this.getPackage();
            String var2 = var1;
            if (!var3.isEmpty()) {
               StringBuilder var5 = new StringBuilder();
               var5.append(var3);
               var5.append('.');
               var5.append(var1);
               var2 = var5.toString();
            }

            GenericDescriptor var4 = this.pool.findSymbol(var2);
            return var4 instanceof EnumDescriptor && var4.getFile() == this ? (EnumDescriptor)var4 : null;
         }
      }

      public FieldDescriptor findExtensionByName(String var1) {
         if (var1.indexOf(46) != -1) {
            return null;
         } else {
            String var3 = this.getPackage();
            String var2 = var1;
            if (!var3.isEmpty()) {
               StringBuilder var5 = new StringBuilder();
               var5.append(var3);
               var5.append('.');
               var5.append(var1);
               var2 = var5.toString();
            }

            GenericDescriptor var4 = this.pool.findSymbol(var2);
            return var4 instanceof FieldDescriptor && var4.getFile() == this ? (FieldDescriptor)var4 : null;
         }
      }

      public Descriptor findMessageTypeByName(String var1) {
         if (var1.indexOf(46) != -1) {
            return null;
         } else {
            String var3 = this.getPackage();
            String var2 = var1;
            if (!var3.isEmpty()) {
               StringBuilder var5 = new StringBuilder();
               var5.append(var3);
               var5.append('.');
               var5.append(var1);
               var2 = var5.toString();
            }

            GenericDescriptor var4 = this.pool.findSymbol(var2);
            return var4 instanceof Descriptor && var4.getFile() == this ? (Descriptor)var4 : null;
         }
      }

      public ServiceDescriptor findServiceByName(String var1) {
         if (var1.indexOf(46) != -1) {
            return null;
         } else {
            String var3 = this.getPackage();
            String var2 = var1;
            if (!var3.isEmpty()) {
               StringBuilder var5 = new StringBuilder();
               var5.append(var3);
               var5.append('.');
               var5.append(var1);
               var2 = var5.toString();
            }

            GenericDescriptor var4 = this.pool.findSymbol(var2);
            return var4 instanceof ServiceDescriptor && var4.getFile() == this ? (ServiceDescriptor)var4 : null;
         }
      }

      public List<FileDescriptor> getDependencies() {
         return Collections.unmodifiableList(Arrays.asList(this.dependencies));
      }

      public List<EnumDescriptor> getEnumTypes() {
         return Collections.unmodifiableList(Arrays.asList(this.enumTypes));
      }

      public List<FieldDescriptor> getExtensions() {
         return Collections.unmodifiableList(Arrays.asList(this.extensions));
      }

      public FileDescriptor getFile() {
         return this;
      }

      public String getFullName() {
         return this.proto.getName();
      }

      public List<Descriptor> getMessageTypes() {
         return Collections.unmodifiableList(Arrays.asList(this.messageTypes));
      }

      public String getName() {
         return this.proto.getName();
      }

      public DescriptorProtos.FileOptions getOptions() {
         return this.proto.getOptions();
      }

      public String getPackage() {
         return this.proto.getPackage();
      }

      public List<FileDescriptor> getPublicDependencies() {
         return Collections.unmodifiableList(Arrays.asList(this.publicDependencies));
      }

      public List<ServiceDescriptor> getServices() {
         return Collections.unmodifiableList(Arrays.asList(this.services));
      }

      public Syntax getSyntax() {
         return Descriptors.FileDescriptor.Syntax.PROTO3.name.equals(this.proto.getSyntax()) ? Descriptors.FileDescriptor.Syntax.PROTO3 : Descriptors.FileDescriptor.Syntax.PROTO2;
      }

      boolean supportsUnknownEnumValue() {
         boolean var1;
         if (this.getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO3) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public DescriptorProtos.FileDescriptorProto toProto() {
         return this.proto;
      }

      @Deprecated
      public interface InternalDescriptorAssigner {
         ExtensionRegistry assignDescriptors(FileDescriptor var1);
      }

      public static enum Syntax {
         private static final Syntax[] $VALUES;
         PROTO2,
         PROTO3,
         UNKNOWN;

         private final String name;

         static {
            Syntax var0 = new Syntax("UNKNOWN", 0, "unknown");
            UNKNOWN = var0;
            Syntax var1 = new Syntax("PROTO2", 1, "proto2");
            PROTO2 = var1;
            Syntax var2 = new Syntax("PROTO3", 2, "proto3");
            PROTO3 = var2;
            $VALUES = new Syntax[]{var0, var1, var2};
         }

         private Syntax(String var3) {
            this.name = var3;
         }
      }
   }

   public abstract static class GenericDescriptor {
      private GenericDescriptor() {
      }

      // $FF: synthetic method
      GenericDescriptor(Object var1) {
         this();
      }

      public abstract FileDescriptor getFile();

      public abstract String getFullName();

      public abstract String getName();

      public abstract Message toProto();
   }

   public static final class MethodDescriptor extends GenericDescriptor {
      private final FileDescriptor file;
      private final String fullName;
      private final int index;
      private Descriptor inputType;
      private Descriptor outputType;
      private DescriptorProtos.MethodDescriptorProto proto;
      private final ServiceDescriptor service;

      private MethodDescriptor(DescriptorProtos.MethodDescriptorProto var1, FileDescriptor var2, ServiceDescriptor var3, int var4) throws DescriptorValidationException {
         super(null);
         this.index = var4;
         this.proto = var1;
         this.file = var2;
         this.service = var3;
         StringBuilder var5 = new StringBuilder();
         var5.append(var3.getFullName());
         var5.append('.');
         var5.append(var1.getName());
         this.fullName = var5.toString();
         var2.pool.addSymbol(this);
      }

      // $FF: synthetic method
      MethodDescriptor(DescriptorProtos.MethodDescriptorProto var1, FileDescriptor var2, ServiceDescriptor var3, int var4, Object var5) throws DescriptorValidationException {
         this(var1, var2, var3, var4);
      }

      private void crossLink() throws DescriptorValidationException {
         GenericDescriptor var1 = this.file.pool.lookupSymbol(this.proto.getInputType(), this, Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY);
         StringBuilder var2;
         if (var1 instanceof Descriptor) {
            this.inputType = (Descriptor)var1;
            var1 = this.file.pool.lookupSymbol(this.proto.getOutputType(), this, Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY);
            if (var1 instanceof Descriptor) {
               this.outputType = (Descriptor)var1;
            } else {
               var2 = new StringBuilder();
               var2.append('"');
               var2.append(this.proto.getOutputType());
               var2.append("\" is not a message type.");
               throw new DescriptorValidationException(this, var2.toString());
            }
         } else {
            var2 = new StringBuilder();
            var2.append('"');
            var2.append(this.proto.getInputType());
            var2.append("\" is not a message type.");
            throw new DescriptorValidationException(this, var2.toString());
         }
      }

      private void setProto(DescriptorProtos.MethodDescriptorProto var1) {
         this.proto = var1;
      }

      public FileDescriptor getFile() {
         return this.file;
      }

      public String getFullName() {
         return this.fullName;
      }

      public int getIndex() {
         return this.index;
      }

      public Descriptor getInputType() {
         return this.inputType;
      }

      public String getName() {
         return this.proto.getName();
      }

      public DescriptorProtos.MethodOptions getOptions() {
         return this.proto.getOptions();
      }

      public Descriptor getOutputType() {
         return this.outputType;
      }

      public ServiceDescriptor getService() {
         return this.service;
      }

      public boolean isClientStreaming() {
         return this.proto.getClientStreaming();
      }

      public boolean isServerStreaming() {
         return this.proto.getServerStreaming();
      }

      public DescriptorProtos.MethodDescriptorProto toProto() {
         return this.proto;
      }
   }

   public static final class OneofDescriptor extends GenericDescriptor {
      private Descriptor containingType;
      private int fieldCount;
      private FieldDescriptor[] fields;
      private final FileDescriptor file;
      private final String fullName;
      private final int index;
      private DescriptorProtos.OneofDescriptorProto proto;

      private OneofDescriptor(DescriptorProtos.OneofDescriptorProto var1, FileDescriptor var2, Descriptor var3, int var4) throws DescriptorValidationException {
         super(null);
         this.proto = var1;
         this.fullName = Descriptors.computeFullName(var2, var3, var1.getName());
         this.file = var2;
         this.index = var4;
         this.containingType = var3;
         this.fieldCount = 0;
      }

      // $FF: synthetic method
      OneofDescriptor(DescriptorProtos.OneofDescriptorProto var1, FileDescriptor var2, Descriptor var3, int var4, Object var5) throws DescriptorValidationException {
         this(var1, var2, var3, var4);
      }

      // $FF: synthetic method
      static int access$2008(OneofDescriptor var0) {
         int var1 = var0.fieldCount++;
         return var1;
      }

      private void setProto(DescriptorProtos.OneofDescriptorProto var1) {
         this.proto = var1;
      }

      public Descriptor getContainingType() {
         return this.containingType;
      }

      public FieldDescriptor getField(int var1) {
         return this.fields[var1];
      }

      public int getFieldCount() {
         return this.fieldCount;
      }

      public List<FieldDescriptor> getFields() {
         return Collections.unmodifiableList(Arrays.asList(this.fields));
      }

      public FileDescriptor getFile() {
         return this.file;
      }

      public String getFullName() {
         return this.fullName;
      }

      public int getIndex() {
         return this.index;
      }

      public String getName() {
         return this.proto.getName();
      }

      public DescriptorProtos.OneofOptions getOptions() {
         return this.proto.getOptions();
      }

      public boolean isSynthetic() {
         FieldDescriptor[] var4 = this.fields;
         int var1 = var4.length;
         boolean var3 = false;
         boolean var2 = var3;
         if (var1 == 1) {
            var2 = var3;
            if (var4[0].isProto3Optional) {
               var2 = true;
            }
         }

         return var2;
      }

      public DescriptorProtos.OneofDescriptorProto toProto() {
         return this.proto;
      }
   }

   public static final class ServiceDescriptor extends GenericDescriptor {
      private final FileDescriptor file;
      private final String fullName;
      private final int index;
      private MethodDescriptor[] methods;
      private DescriptorProtos.ServiceDescriptorProto proto;

      private ServiceDescriptor(DescriptorProtos.ServiceDescriptorProto var1, FileDescriptor var2, int var3) throws DescriptorValidationException {
         super(null);
         this.index = var3;
         this.proto = var1;
         this.fullName = Descriptors.computeFullName(var2, (Descriptor)null, var1.getName());
         this.file = var2;
         this.methods = new MethodDescriptor[var1.getMethodCount()];

         for(var3 = 0; var3 < var1.getMethodCount(); ++var3) {
            this.methods[var3] = new MethodDescriptor(var1.getMethod(var3), var2, this, var3);
         }

         var2.pool.addSymbol(this);
      }

      // $FF: synthetic method
      ServiceDescriptor(DescriptorProtos.ServiceDescriptorProto var1, FileDescriptor var2, int var3, Object var4) throws DescriptorValidationException {
         this(var1, var2, var3);
      }

      private void crossLink() throws DescriptorValidationException {
         MethodDescriptor[] var3 = this.methods;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].crossLink();
         }

      }

      private void setProto(DescriptorProtos.ServiceDescriptorProto var1) {
         this.proto = var1;
         int var2 = 0;

         while(true) {
            MethodDescriptor[] var3 = this.methods;
            if (var2 >= var3.length) {
               return;
            }

            var3[var2].setProto(var1.getMethod(var2));
            ++var2;
         }
      }

      public MethodDescriptor findMethodByName(String var1) {
         DescriptorPool var2 = this.file.pool;
         StringBuilder var3 = new StringBuilder();
         var3.append(this.fullName);
         var3.append('.');
         var3.append(var1);
         GenericDescriptor var4 = var2.findSymbol(var3.toString());
         return var4 instanceof MethodDescriptor ? (MethodDescriptor)var4 : null;
      }

      public FileDescriptor getFile() {
         return this.file;
      }

      public String getFullName() {
         return this.fullName;
      }

      public int getIndex() {
         return this.index;
      }

      public List<MethodDescriptor> getMethods() {
         return Collections.unmodifiableList(Arrays.asList(this.methods));
      }

      public String getName() {
         return this.proto.getName();
      }

      public DescriptorProtos.ServiceOptions getOptions() {
         return this.proto.getOptions();
      }

      public DescriptorProtos.ServiceDescriptorProto toProto() {
         return this.proto;
      }
   }
}
