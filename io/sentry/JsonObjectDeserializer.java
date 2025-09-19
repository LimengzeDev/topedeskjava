package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public final class JsonObjectDeserializer {
   private final ArrayList<Token> tokens = new ArrayList();

   private Token getCurrentToken() {
      if (this.tokens.isEmpty()) {
         return null;
      } else {
         ArrayList var1 = this.tokens;
         return (Token)var1.get(var1.size() - 1);
      }
   }

   private boolean handleArrayOrMapEnd() {
      if (this.hasOneToken()) {
         return true;
      } else {
         Token var1 = this.getCurrentToken();
         this.popCurrentToken();
         if (this.getCurrentToken() instanceof TokenName) {
            TokenName var3 = (TokenName)this.getCurrentToken();
            this.popCurrentToken();
            TokenMap var2 = (TokenMap)this.getCurrentToken();
            if (var3 != null && var1 != null && var2 != null) {
               var2.value.put(var3.value, var1.getValue());
            }
         } else if (this.getCurrentToken() instanceof TokenArray) {
            TokenArray var4 = (TokenArray)this.getCurrentToken();
            if (var1 != null && var4 != null) {
               var4.value.add(var1.getValue());
            }
         }

         return false;
      }
   }

   private boolean handlePrimitive(NextValue var1) throws IOException {
      Object var2 = var1.nextValue();
      if (this.getCurrentToken() == null && var2 != null) {
         this.pushCurrentToken(new TokenPrimitive(var2));
         return true;
      } else {
         if (this.getCurrentToken() instanceof TokenName) {
            TokenName var3 = (TokenName)this.getCurrentToken();
            this.popCurrentToken();
            ((TokenMap)this.getCurrentToken()).value.put(var3.value, var2);
         } else if (this.getCurrentToken() instanceof TokenArray) {
            ((TokenArray)this.getCurrentToken()).value.add(var2);
         }

         return false;
      }
   }

   private boolean hasOneToken() {
      int var1 = this.tokens.size();
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   // $FF: synthetic method
   static Object lambda$parse$1() throws IOException {
      return null;
   }

   private Object nextNumber(JsonObjectReader var1) throws IOException {
      int var4;
      try {
         var4 = var1.nextInt();
      } catch (Exception var7) {
         double var2;
         try {
            var2 = var1.nextDouble();
         } catch (Exception var6) {
            return var1.nextLong();
         }

         return var2;
      }

      return var4;
   }

   private void parse(JsonObjectReader var1) throws IOException {
      boolean var2;
      label26: {
         switch (null.$SwitchMap$io$sentry$vendor$gson$stream$JsonToken[var1.peek().ordinal()]) {
            case 1:
               var1.beginArray();
               this.pushCurrentToken(new TokenArray());
               break;
            case 2:
               var1.endArray();
               var2 = this.handleArrayOrMapEnd();
               break label26;
            case 3:
               var1.beginObject();
               this.pushCurrentToken(new TokenMap());
               break;
            case 4:
               var1.endObject();
               var2 = this.handleArrayOrMapEnd();
               break label26;
            case 5:
               this.pushCurrentToken(new TokenName(var1.nextName()));
               break;
            case 6:
               Objects.requireNonNull(var1);
               var2 = this.handlePrimitive(new JsonObjectDeserializer$$ExternalSyntheticLambda2(var1));
               break label26;
            case 7:
               var2 = this.handlePrimitive(new JsonObjectDeserializer$$ExternalSyntheticLambda0(this, var1));
               break label26;
            case 8:
               Objects.requireNonNull(var1);
               var2 = this.handlePrimitive(new JsonObjectDeserializer$$ExternalSyntheticLambda1(var1));
               break label26;
            case 9:
               var1.nextNull();
               var2 = this.handlePrimitive(JsonObjectDeserializer$$ExternalSyntheticLambda3.INSTANCE);
               break label26;
            case 10:
               var2 = true;
               break label26;
         }

         var2 = false;
      }

      if (!var2) {
         this.parse(var1);
      }

   }

   private void popCurrentToken() {
      if (!this.tokens.isEmpty()) {
         ArrayList var1 = this.tokens;
         var1.remove(var1.size() - 1);
      }
   }

   private void pushCurrentToken(Token var1) {
      this.tokens.add(var1);
   }

   public Object deserialize(JsonObjectReader var1) throws IOException {
      this.parse(var1);
      Token var2 = this.getCurrentToken();
      return var2 != null ? var2.getValue() : null;
   }

   // $FF: synthetic method
   public Object lambda$parse$0$io_sentry_JsonObjectDeserializer/* $FF was: lambda$parse$0$io-sentry-JsonObjectDeserializer*/(JsonObjectReader var1) throws IOException {
      return this.nextNumber(var1);
   }

   private interface NextValue {
      Object nextValue() throws IOException;
   }

   private interface Token {
      Object getValue();
   }

   private static final class TokenArray implements Token {
      final ArrayList<Object> value;

      private TokenArray() {
         this.value = new ArrayList();
      }

      // $FF: synthetic method
      TokenArray(Object var1) {
         this();
      }

      public Object getValue() {
         return this.value;
      }
   }

   private static final class TokenMap implements Token {
      final HashMap<String, Object> value;

      private TokenMap() {
         this.value = new HashMap();
      }

      // $FF: synthetic method
      TokenMap(Object var1) {
         this();
      }

      public Object getValue() {
         return this.value;
      }
   }

   private static final class TokenName implements Token {
      final String value;

      TokenName(String var1) {
         this.value = var1;
      }

      public Object getValue() {
         return this.value;
      }
   }

   private static final class TokenPrimitive implements Token {
      final Object value;

      TokenPrimitive(Object var1) {
         this.value = var1;
      }

      public Object getValue() {
         return this.value;
      }
   }
}
