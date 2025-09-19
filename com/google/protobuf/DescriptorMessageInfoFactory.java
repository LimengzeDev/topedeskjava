package com.google.protobuf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

final class DescriptorMessageInfoFactory implements MessageInfoFactory {
   private static final String GET_DEFAULT_INSTANCE_METHOD_NAME = "getDefaultInstance";
   private static final DescriptorMessageInfoFactory instance = new DescriptorMessageInfoFactory();
   private static IsInitializedCheckAnalyzer isInitializedCheckAnalyzer = new IsInitializedCheckAnalyzer();
   private static final Set<String> specialFieldNames = new HashSet(Arrays.asList("cached_size", "serialized_size", "class"));

   private DescriptorMessageInfoFactory() {
   }

   private static java.lang.reflect.Field bitField(Class<?> var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("bitField");
      var2.append(var1);
      var2.append("_");
      return field(var0, var2.toString());
   }

   private static FieldInfo buildOneofMember(Class<?> var0, Descriptors.FieldDescriptor var1, OneofState var2, boolean var3, Internal.EnumVerifier var4) {
      OneofInfo var6 = var2.getOneof(var0, var1.getContainingOneof());
      FieldType var5 = getFieldType(var1);
      var0 = getOneofStoredType(var0, var1, var5);
      return FieldInfo.forOneofMemberField(var1.getNumber(), var5, var6, var0, var3, var4);
   }

   private static java.lang.reflect.Field cachedSizeField(Class<?> var0, Descriptors.FieldDescriptor var1) {
      return field(var0, getCachedSizeFieldName(var1));
   }

   private static MessageInfo convert(Class<?> var0, Descriptors.Descriptor var1) {
      int var2 = null.$SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax[var1.getFile().getSyntax().ordinal()];
      if (var2 != 1) {
         if (var2 == 2) {
            return convertProto3(var0, var1);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Unsupported syntax: ");
            var3.append(var1.getFile().getSyntax());
            throw new IllegalArgumentException(var3.toString());
         }
      } else {
         return convertProto2(var0, var1);
      }
   }

   private static StructuralMessageInfo convertProto2(Class<?> var0, Descriptors.Descriptor var1) {
      List var12 = var1.getFields();
      StructuralMessageInfo.Builder var11 = StructuralMessageInfo.newBuilder(var12.size());
      var11.withDefaultInstance(getDefaultInstance(var0));
      var11.withSyntax(ProtoSyntax.PROTO2);
      var11.withMessageSetWireFormat(var1.getOptions().getMessageSetWireFormat());
      OneofState var13 = new OneofState();
      byte var6 = 0;
      java.lang.reflect.Field var18 = null;
      int var3 = 0;
      int var4 = 0;

      int var2;
      int var5;
      for(var2 = 1; var3 < var12.size(); var4 = var5) {
         Descriptors.FieldDescriptor var14 = (Descriptors.FieldDescriptor)var12.get(var3);
         boolean var8 = var14.getFile().getOptions().getJavaStringCheckUtf8();
         Internal.EnumVerifier var9;
         if (var14.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
            var9 = new Internal.EnumVerifier(var14) {
               final Descriptors.FieldDescriptor val$fd;

               {
                  this.val$fd = var1;
               }

               public boolean isInRange(int var1) {
                  boolean var2;
                  if (this.val$fd.getEnumType().findValueByNumber(var1) != null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  return var2;
               }
            };
         } else {
            var9 = null;
         }

         label81: {
            if (var14.getContainingOneof() != null) {
               var11.withField(buildOneofMember(var0, var14, var13, var8, var9));
            } else {
               java.lang.reflect.Field var15 = field(var0, var14);
               var5 = var14.getNumber();
               FieldType var16 = getFieldType(var14);
               if (var14.isMapField()) {
                  Descriptors.FieldDescriptor var21 = var14.getMessageType().findFieldByNumber(2);
                  if (var21.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                     var9 = new Internal.EnumVerifier(var21) {
                        final Descriptors.FieldDescriptor val$valueField;

                        {
                           this.val$valueField = var1;
                        }

                        public boolean isInRange(int var1) {
                           boolean var2;
                           if (this.val$valueField.getEnumType().findValueByNumber(var1) != null) {
                              var2 = true;
                           } else {
                              var2 = false;
                           }

                           return var2;
                        }
                     };
                  }

                  var11.withField(FieldInfo.forMapField(var15, var5, SchemaUtil.getMapDefaultEntry(var0, var14.getName()), var9));
                  var5 = var4;
                  break label81;
               }

               if (var14.isRepeated()) {
                  if (var9 != null) {
                     if (var14.isPacked()) {
                        var11.withField(FieldInfo.forPackedFieldWithEnumVerifier(var15, var5, var16, var9, cachedSizeField(var0, var14)));
                        var5 = var4;
                     } else {
                        var11.withField(FieldInfo.forFieldWithEnumVerifier(var15, var5, var16, var9));
                        var5 = var4;
                     }
                  } else if (var14.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                     var11.withField(FieldInfo.forRepeatedMessageField(var15, var5, var16, getTypeForRepeatedMessageField(var0, var14)));
                     var5 = var4;
                  } else if (var14.isPacked()) {
                     var11.withField(FieldInfo.forPackedField(var15, var5, var16, cachedSizeField(var0, var14)));
                     var5 = var4;
                  } else {
                     var11.withField(FieldInfo.forField(var15, var5, var16, var8));
                     var5 = var4;
                  }
                  break label81;
               }

               java.lang.reflect.Field var10 = var18;
               if (var18 == null) {
                  var10 = bitField(var0, var4);
               }

               if (var14.isRequired()) {
                  var11.withField(FieldInfo.forProto2RequiredField(var15, var5, var16, var10, var2, var8, var9));
                  var18 = var10;
               } else {
                  var11.withField(FieldInfo.forProto2OptionalField(var15, var5, var16, var10, var2, var8, var9));
                  var18 = var10;
               }
            }

            int var7 = var2 << 1;
            var5 = var4;
            var2 = var7;
            if (var7 == 0) {
               var5 = var4 + 1;
               var18 = null;
               var2 = 1;
            }
         }

         ++var3;
      }

      ArrayList var17 = new ArrayList();

      for(var2 = 0; var2 < var12.size(); ++var2) {
         Descriptors.FieldDescriptor var19 = (Descriptors.FieldDescriptor)var12.get(var2);
         if (var19.isRequired() || var19.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE && needsIsInitializedCheck(var19.getMessageType())) {
            var17.add(var19.getNumber());
         }
      }

      int[] var20 = new int[var17.size()];

      for(var2 = var6; var2 < var17.size(); ++var2) {
         var20[var2] = (Integer)var17.get(var2);
      }

      var11.withCheckInitialized(var20);
      return var11.build();
   }

   private static StructuralMessageInfo convertProto3(Class<?> var0, Descriptors.Descriptor var1) {
      List var6 = var1.getFields();
      StructuralMessageInfo.Builder var5 = StructuralMessageInfo.newBuilder(var6.size());
      var5.withDefaultInstance(getDefaultInstance(var0));
      var5.withSyntax(ProtoSyntax.PROTO3);
      OneofState var4 = new OneofState();

      for(int var2 = 0; var2 < var6.size(); ++var2) {
         Descriptors.FieldDescriptor var3 = (Descriptors.FieldDescriptor)var6.get(var2);
         if (var3.getContainingOneof() != null) {
            var5.withField(buildOneofMember(var0, var3, var4, true, (Internal.EnumVerifier)null));
         } else if (var3.isMapField()) {
            var5.withField(FieldInfo.forMapField(field(var0, var3), var3.getNumber(), SchemaUtil.getMapDefaultEntry(var0, var3.getName()), (Internal.EnumVerifier)null));
         } else if (var3.isRepeated() && var3.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            var5.withField(FieldInfo.forRepeatedMessageField(field(var0, var3), var3.getNumber(), getFieldType(var3), getTypeForRepeatedMessageField(var0, var3)));
         } else if (var3.isPacked()) {
            var5.withField(FieldInfo.forPackedField(field(var0, var3), var3.getNumber(), getFieldType(var3), cachedSizeField(var0, var3)));
         } else {
            var5.withField(FieldInfo.forField(field(var0, var3), var3.getNumber(), getFieldType(var3), true));
         }
      }

      return var5.build();
   }

   private static Descriptors.Descriptor descriptorForType(Class<?> var0) {
      return getDefaultInstance(var0).getDescriptorForType();
   }

   private static java.lang.reflect.Field field(Class<?> var0, Descriptors.FieldDescriptor var1) {
      return field(var0, getFieldName(var1));
   }

   private static java.lang.reflect.Field field(Class<?> var0, String var1) {
      try {
         java.lang.reflect.Field var4 = var0.getDeclaredField(var1);
         return var4;
      } catch (Exception var3) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unable to find field ");
         var2.append(var1);
         var2.append(" in message class ");
         var2.append(var0.getName());
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static String getCachedSizeFieldName(Descriptors.FieldDescriptor var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(snakeCaseToCamelCase(var0.getName()));
      var1.append("MemoizedSerializedSize");
      return var1.toString();
   }

   private static Message getDefaultInstance(Class<?> var0) {
      try {
         Message var1 = (Message)var0.getDeclaredMethod("getDefaultInstance").invoke((Object)null);
         return var1;
      } catch (Exception var3) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unable to get default instance for message class ");
         var2.append(var0.getName());
         throw new IllegalArgumentException(var2.toString(), var3);
      }
   }

   static String getFieldName(Descriptors.FieldDescriptor var0) {
      String var3;
      if (var0.getType() == Descriptors.FieldDescriptor.Type.GROUP) {
         var3 = var0.getMessageType().getName();
      } else {
         var3 = var0.getName();
      }

      String var1;
      if (specialFieldNames.contains(var3)) {
         var1 = "__";
      } else {
         var1 = "_";
      }

      StringBuilder var2 = new StringBuilder();
      var2.append(snakeCaseToCamelCase(var3));
      var2.append(var1);
      return var2.toString();
   }

   private static FieldType getFieldType(Descriptors.FieldDescriptor var0) {
      FieldType var2;
      switch (null.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[var0.getType().ordinal()]) {
         case 1:
            if (!var0.isRepeated()) {
               return FieldType.BOOL;
            }

            if (var0.isPacked()) {
               var2 = FieldType.BOOL_LIST_PACKED;
            } else {
               var2 = FieldType.BOOL_LIST;
            }

            return var2;
         case 2:
            if (var0.isRepeated()) {
               var2 = FieldType.BYTES_LIST;
            } else {
               var2 = FieldType.BYTES;
            }

            return var2;
         case 3:
            if (!var0.isRepeated()) {
               return FieldType.DOUBLE;
            }

            if (var0.isPacked()) {
               var2 = FieldType.DOUBLE_LIST_PACKED;
            } else {
               var2 = FieldType.DOUBLE_LIST;
            }

            return var2;
         case 4:
            if (!var0.isRepeated()) {
               return FieldType.ENUM;
            }

            if (var0.isPacked()) {
               var2 = FieldType.ENUM_LIST_PACKED;
            } else {
               var2 = FieldType.ENUM_LIST;
            }

            return var2;
         case 5:
            if (!var0.isRepeated()) {
               return FieldType.FIXED32;
            }

            if (var0.isPacked()) {
               var2 = FieldType.FIXED32_LIST_PACKED;
            } else {
               var2 = FieldType.FIXED32_LIST;
            }

            return var2;
         case 6:
            if (!var0.isRepeated()) {
               return FieldType.FIXED64;
            }

            if (var0.isPacked()) {
               var2 = FieldType.FIXED64_LIST_PACKED;
            } else {
               var2 = FieldType.FIXED64_LIST;
            }

            return var2;
         case 7:
            if (!var0.isRepeated()) {
               return FieldType.FLOAT;
            }

            if (var0.isPacked()) {
               var2 = FieldType.FLOAT_LIST_PACKED;
            } else {
               var2 = FieldType.FLOAT_LIST;
            }

            return var2;
         case 8:
            if (var0.isRepeated()) {
               var2 = FieldType.GROUP_LIST;
            } else {
               var2 = FieldType.GROUP;
            }

            return var2;
         case 9:
            if (!var0.isRepeated()) {
               return FieldType.INT32;
            }

            if (var0.isPacked()) {
               var2 = FieldType.INT32_LIST_PACKED;
            } else {
               var2 = FieldType.INT32_LIST;
            }

            return var2;
         case 10:
            if (!var0.isRepeated()) {
               return FieldType.INT64;
            }

            if (var0.isPacked()) {
               var2 = FieldType.INT64_LIST_PACKED;
            } else {
               var2 = FieldType.INT64_LIST;
            }

            return var2;
         case 11:
            if (var0.isMapField()) {
               return FieldType.MAP;
            }

            if (var0.isRepeated()) {
               var2 = FieldType.MESSAGE_LIST;
            } else {
               var2 = FieldType.MESSAGE;
            }

            return var2;
         case 12:
            if (!var0.isRepeated()) {
               return FieldType.SFIXED32;
            }

            if (var0.isPacked()) {
               var2 = FieldType.SFIXED32_LIST_PACKED;
            } else {
               var2 = FieldType.SFIXED32_LIST;
            }

            return var2;
         case 13:
            if (!var0.isRepeated()) {
               return FieldType.SFIXED64;
            }

            if (var0.isPacked()) {
               var2 = FieldType.SFIXED64_LIST_PACKED;
            } else {
               var2 = FieldType.SFIXED64_LIST;
            }

            return var2;
         case 14:
            if (!var0.isRepeated()) {
               return FieldType.SINT32;
            }

            if (var0.isPacked()) {
               var2 = FieldType.SINT32_LIST_PACKED;
            } else {
               var2 = FieldType.SINT32_LIST;
            }

            return var2;
         case 15:
            if (!var0.isRepeated()) {
               return FieldType.SINT64;
            }

            if (var0.isPacked()) {
               var2 = FieldType.SINT64_LIST_PACKED;
            } else {
               var2 = FieldType.SINT64_LIST;
            }

            return var2;
         case 16:
            if (var0.isRepeated()) {
               var2 = FieldType.STRING_LIST;
            } else {
               var2 = FieldType.STRING;
            }

            return var2;
         case 17:
            if (!var0.isRepeated()) {
               return FieldType.UINT32;
            }

            if (var0.isPacked()) {
               var2 = FieldType.UINT32_LIST_PACKED;
            } else {
               var2 = FieldType.UINT32_LIST;
            }

            return var2;
         case 18:
            if (!var0.isRepeated()) {
               return FieldType.UINT64;
            }

            if (var0.isPacked()) {
               var2 = FieldType.UINT64_LIST_PACKED;
            } else {
               var2 = FieldType.UINT64_LIST;
            }

            return var2;
         default:
            StringBuilder var1 = new StringBuilder();
            var1.append("Unsupported field type: ");
            var1.append(var0.getType());
            throw new IllegalArgumentException(var1.toString());
      }
   }

   public static DescriptorMessageInfoFactory getInstance() {
      return instance;
   }

   private static Class<?> getOneofStoredType(Class<?> var0, Descriptors.FieldDescriptor var1, FieldType var2) {
      switch (null.$SwitchMap$com$google$protobuf$JavaType[var2.getJavaType().ordinal()]) {
         case 1:
            return Boolean.class;
         case 2:
            return ByteString.class;
         case 3:
            return Double.class;
         case 4:
            return Float.class;
         case 5:
         case 6:
            return Integer.class;
         case 7:
            return Long.class;
         case 8:
            return String.class;
         case 9:
            return getOneofStoredTypeForMessage(var0, var1);
         default:
            StringBuilder var3 = new StringBuilder();
            var3.append("Invalid type for oneof: ");
            var3.append(var2);
            throw new IllegalArgumentException(var3.toString());
      }
   }

   private static Class<?> getOneofStoredTypeForMessage(Class<?> param0, Descriptors.FieldDescriptor param1) {
      // $FF: Couldn't be decompiled
   }

   private static Class<?> getTypeForRepeatedMessageField(Class<?> param0, Descriptors.FieldDescriptor param1) {
      // $FF: Couldn't be decompiled
   }

   private static String getterForField(String var0) {
      var0 = snakeCaseToCamelCase(var0);
      StringBuilder var1 = new StringBuilder("get");
      var1.append(Character.toUpperCase(var0.charAt(0)));
      var1.append(var0.substring(1, var0.length()));
      return var1.toString();
   }

   private static boolean needsIsInitializedCheck(Descriptors.Descriptor var0) {
      return isInitializedCheckAnalyzer.needsIsInitializedCheck(var0);
   }

   private static String snakeCaseToCamelCase(String var0) {
      StringBuilder var4 = new StringBuilder(var0.length() + 1);
      int var3 = 0;

      for(boolean var2 = false; var3 < var0.length(); ++var3) {
         char var1 = var0.charAt(var3);
         if (var1 != '_') {
            if (!Character.isDigit(var1)) {
               if (var2) {
                  var4.append(Character.toUpperCase(var1));
                  var2 = false;
               } else if (var3 == 0) {
                  var4.append(Character.toLowerCase(var1));
               } else {
                  var4.append(var1);
               }
               continue;
            }

            var4.append(var1);
         }

         var2 = true;
      }

      return var4.toString();
   }

   public boolean isSupported(Class<?> var1) {
      return GeneratedMessageV3.class.isAssignableFrom(var1);
   }

   public MessageInfo messageInfoFor(Class<?> var1) {
      if (GeneratedMessageV3.class.isAssignableFrom(var1)) {
         return convert(var1, descriptorForType(var1));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unsupported message type: ");
         var2.append(var1.getName());
         throw new IllegalArgumentException(var2.toString());
      }
   }

   static class IsInitializedCheckAnalyzer {
      private int index = 0;
      private final Map<Descriptors.Descriptor, Node> nodeCache = new HashMap();
      private final Map<Descriptors.Descriptor, Boolean> resultCache = new ConcurrentHashMap();
      private final Stack<Node> stack = new Stack();

      private void analyze(StronglyConnectedComponent var1) {
         Iterator var4 = var1.messages.iterator();

         boolean var2;
         Descriptors.Descriptor var5;
         label41:
         while(true) {
            boolean var3 = var4.hasNext();
            var2 = true;
            if (var3) {
               var5 = (Descriptors.Descriptor)var4.next();
               if (var5.isExtendable()) {
                  break;
               }

               Iterator var7 = var5.getFields().iterator();

               while(true) {
                  if (!var7.hasNext()) {
                     continue label41;
                  }

                  Descriptors.FieldDescriptor var6 = (Descriptors.FieldDescriptor)var7.next();
                  if (var6.isRequired()) {
                     break label41;
                  }

                  if (var6.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                     Node var8 = (Node)this.nodeCache.get(var6.getMessageType());
                     if (var8.component != var1 && var8.component.needsIsInitializedCheck) {
                        break label41;
                     }
                  }
               }
            }

            var2 = false;
            break;
         }

         var1.needsIsInitializedCheck = var2;
         var4 = var1.messages.iterator();

         while(var4.hasNext()) {
            var5 = (Descriptors.Descriptor)var4.next();
            this.resultCache.put(var5, var1.needsIsInitializedCheck);
         }

      }

      private Node dfs(Descriptors.Descriptor var1) {
         int var2 = this.index++;
         Node var3 = new Node(var1, var2);
         this.stack.push(var3);
         this.nodeCache.put(var1, var3);
         Iterator var6 = var1.getFields().iterator();

         Node var4;
         while(var6.hasNext()) {
            Descriptors.FieldDescriptor var5 = (Descriptors.FieldDescriptor)var6.next();
            if (var5.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
               var4 = (Node)this.nodeCache.get(var5.getMessageType());
               if (var4 == null) {
                  var4 = this.dfs(var5.getMessageType());
                  var3.lowLink = Math.min(var3.lowLink, var4.lowLink);
               } else if (var4.component == null) {
                  var3.lowLink = Math.min(var3.lowLink, var4.lowLink);
               }
            }
         }

         if (var3.index == var3.lowLink) {
            StronglyConnectedComponent var7 = new StronglyConnectedComponent();

            do {
               var4 = (Node)this.stack.pop();
               var4.component = var7;
               var7.messages.add(var4.descriptor);
            } while(var4 != var3);

            this.analyze(var7);
         }

         return var3;
      }

      public boolean needsIsInitializedCheck(Descriptors.Descriptor var1) {
         Boolean var3 = (Boolean)this.resultCache.get(var1);
         if (var3 != null) {
            return var3;
         } else {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label182: {
               try {
                  var3 = (Boolean)this.resultCache.get(var1);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label182;
               }

               boolean var2;
               if (var3 != null) {
                  label176:
                  try {
                     var2 = var3;
                     return var2;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label176;
                  }
               } else {
                  label178:
                  try {
                     var2 = this.dfs(var1).component.needsIsInitializedCheck;
                     return var2;
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label178;
                  }
               }
            }

            while(true) {
               Throwable var24 = var10000;

               try {
                  throw var24;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      private static class Node {
         StronglyConnectedComponent component;
         final Descriptors.Descriptor descriptor;
         final int index;
         int lowLink;

         Node(Descriptors.Descriptor var1, int var2) {
            this.descriptor = var1;
            this.index = var2;
            this.lowLink = var2;
            this.component = null;
         }
      }

      private static class StronglyConnectedComponent {
         final List<Descriptors.Descriptor> messages;
         boolean needsIsInitializedCheck;

         private StronglyConnectedComponent() {
            this.messages = new ArrayList();
            this.needsIsInitializedCheck = false;
         }

         // $FF: synthetic method
         StronglyConnectedComponent(Object var1) {
            this();
         }
      }
   }

   private static final class OneofState {
      private OneofInfo[] oneofs;

      private OneofState() {
         this.oneofs = new OneofInfo[2];
      }

      // $FF: synthetic method
      OneofState(Object var1) {
         this();
      }

      private static OneofInfo newInfo(Class<?> var0, Descriptors.OneofDescriptor var1) {
         String var2 = DescriptorMessageInfoFactory.snakeCaseToCamelCase(var1.getName());
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append("_");
         String var5 = var3.toString();
         StringBuilder var4 = new StringBuilder();
         var4.append(var2);
         var4.append("Case_");
         var2 = var4.toString();
         return new OneofInfo(var1.getIndex(), DescriptorMessageInfoFactory.field(var0, var2), DescriptorMessageInfoFactory.field(var0, var5));
      }

      OneofInfo getOneof(Class<?> var1, Descriptors.OneofDescriptor var2) {
         int var3 = var2.getIndex();
         OneofInfo[] var4 = this.oneofs;
         if (var3 >= var4.length) {
            this.oneofs = (OneofInfo[])Arrays.copyOf(var4, var3 * 2);
         }

         OneofInfo var5 = this.oneofs[var3];
         OneofInfo var6 = var5;
         if (var5 == null) {
            var6 = newInfo(var1, var2);
            this.oneofs[var3] = var6;
         }

         return var6;
      }
   }
}
