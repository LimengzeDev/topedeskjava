package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class TextFormatParseInfoTree {
   private Map<Descriptors.FieldDescriptor, List<TextFormatParseLocation>> locationsFromField;
   Map<Descriptors.FieldDescriptor, List<TextFormatParseInfoTree>> subtreesFromField;

   private TextFormatParseInfoTree(Map<Descriptors.FieldDescriptor, List<TextFormatParseLocation>> var1, Map<Descriptors.FieldDescriptor, List<Builder>> var2) {
      HashMap var3 = new HashMap();
      Iterator var4 = var1.entrySet().iterator();

      while(var4.hasNext()) {
         Map.Entry var6 = (Map.Entry)var4.next();
         var3.put(var6.getKey(), Collections.unmodifiableList((List)var6.getValue()));
      }

      this.locationsFromField = Collections.unmodifiableMap(var3);
      HashMap var7 = new HashMap();
      Iterator var8 = var2.entrySet().iterator();

      while(var8.hasNext()) {
         Map.Entry var10 = (Map.Entry)var8.next();
         ArrayList var9 = new ArrayList();
         Iterator var5 = ((List)var10.getValue()).iterator();

         while(var5.hasNext()) {
            var9.add(((Builder)var5.next()).build());
         }

         var7.put(var10.getKey(), Collections.unmodifiableList(var9));
      }

      this.subtreesFromField = Collections.unmodifiableMap(var7);
   }

   // $FF: synthetic method
   TextFormatParseInfoTree(Map var1, Map var2, Object var3) {
      this(var1, var2);
   }

   public static Builder builder() {
      return new Builder();
   }

   private static <T> T getFromList(List<T> var0, int var1, Descriptors.FieldDescriptor var2) {
      if (var1 < var0.size() && var1 >= 0) {
         return var0.get(var1);
      } else {
         String var3;
         if (var2 == null) {
            var3 = "<null>";
         } else {
            var3 = var2.getName();
         }

         throw new IllegalArgumentException(String.format("Illegal index field: %s, index %d", var3, var1));
      }
   }

   public TextFormatParseLocation getLocation(Descriptors.FieldDescriptor var1, int var2) {
      return (TextFormatParseLocation)getFromList(this.getLocations(var1), var2, var1);
   }

   public List<TextFormatParseLocation> getLocations(Descriptors.FieldDescriptor var1) {
      List var2 = (List)this.locationsFromField.get(var1);
      List var3 = var2;
      if (var2 == null) {
         var3 = Collections.emptyList();
      }

      return var3;
   }

   public TextFormatParseInfoTree getNestedTree(Descriptors.FieldDescriptor var1, int var2) {
      return (TextFormatParseInfoTree)getFromList(this.getNestedTrees(var1), var2, var1);
   }

   public List<TextFormatParseInfoTree> getNestedTrees(Descriptors.FieldDescriptor var1) {
      List var2 = (List)this.subtreesFromField.get(var1);
      List var3 = var2;
      if (var2 == null) {
         var3 = Collections.emptyList();
      }

      return var3;
   }

   public static class Builder {
      private Map<Descriptors.FieldDescriptor, List<TextFormatParseLocation>> locationsFromField;
      private Map<Descriptors.FieldDescriptor, List<Builder>> subtreeBuildersFromField;

      private Builder() {
         this.locationsFromField = new HashMap();
         this.subtreeBuildersFromField = new HashMap();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      public TextFormatParseInfoTree build() {
         return new TextFormatParseInfoTree(this.locationsFromField, this.subtreeBuildersFromField);
      }

      public Builder getBuilderForSubMessageField(Descriptors.FieldDescriptor var1) {
         List var3 = (List)this.subtreeBuildersFromField.get(var1);
         Object var2 = var3;
         if (var3 == null) {
            var2 = new ArrayList();
            this.subtreeBuildersFromField.put(var1, var2);
         }

         Builder var4 = new Builder();
         ((List)var2).add(var4);
         return var4;
      }

      public Builder setLocation(Descriptors.FieldDescriptor var1, TextFormatParseLocation var2) {
         List var4 = (List)this.locationsFromField.get(var1);
         Object var3 = var4;
         if (var4 == null) {
            var3 = new ArrayList();
            this.locationsFromField.put(var1, var3);
         }

         ((List)var3).add(var2);
         return this;
      }
   }
}
