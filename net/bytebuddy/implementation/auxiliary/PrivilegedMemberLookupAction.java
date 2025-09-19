package net.bytebuddy.implementation.auxiliary;

import java.lang.reflect.Type;
import java.security.PrivilegedExceptionAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.FieldAccessor;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.RandomString;

public enum PrivilegedMemberLookupAction implements AuxiliaryType {
   private static final PrivilegedMemberLookupAction[] $VALUES;
   private static final MethodDescription.InDefinedShape DEFAULT_CONSTRUCTOR;
   FOR_DECLARED_CONSTRUCTOR,
   FOR_DECLARED_METHOD,
   FOR_PUBLIC_CONSTRUCTOR,
   FOR_PUBLIC_METHOD;

   private static final String TYPE_FIELD = "type";
   private final Map<String, Class<?>> fields;
   private final MethodDescription.InDefinedShape methodDescription;

   static {
      PrivilegedMemberLookupAction var2 = new PrivilegedMemberLookupAction("FOR_PUBLIC_METHOD", 0, "getMethod", "name", String.class, "parameters", Class[].class);
      FOR_PUBLIC_METHOD = var2;
      PrivilegedMemberLookupAction var3 = new PrivilegedMemberLookupAction("FOR_DECLARED_METHOD", 1, "getDeclaredMethod", "name", String.class, "parameters", Class[].class);
      FOR_DECLARED_METHOD = var3;
      PrivilegedMemberLookupAction var1 = new PrivilegedMemberLookupAction("FOR_PUBLIC_CONSTRUCTOR", 2, "getConstructor", "parameters", Class[].class);
      FOR_PUBLIC_CONSTRUCTOR = var1;
      PrivilegedMemberLookupAction var0 = new PrivilegedMemberLookupAction("FOR_DECLARED_CONSTRUCTOR", 3, "getDeclaredConstructor", "parameters", Class[].class);
      FOR_DECLARED_CONSTRUCTOR = var0;
      $VALUES = new PrivilegedMemberLookupAction[]{var2, var3, var1, var0};
      DEFAULT_CONSTRUCTOR = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly();
   }

   private PrivilegedMemberLookupAction(String var3, String var4, Class var5) {
      try {
         MethodDescription.ForLoadedMethod var7 = new MethodDescription.ForLoadedMethod(Class.class.getMethod(var3, var5));
         this.methodDescription = var7;
      } catch (NoSuchMethodException var6) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Could not locate method: ");
         var8.append(var3);
         throw new IllegalStateException(var8.toString(), var6);
      }

      this.fields = Collections.singletonMap(var4, var5);
   }

   private PrivilegedMemberLookupAction(String var3, String var4, Class var5, String var6, Class var7) {
      try {
         MethodDescription.ForLoadedMethod var10 = new MethodDescription.ForLoadedMethod(Class.class.getMethod(var3, var5, var7));
         this.methodDescription = var10;
      } catch (NoSuchMethodException var8) {
         StringBuilder var9 = new StringBuilder();
         var9.append("Could not locate method: ");
         var9.append(var3);
         throw new IllegalStateException(var9.toString(), var8);
      }

      LinkedHashMap var11 = new LinkedHashMap();
      this.fields = var11;
      var11.put(var4, var5);
      var11.put(var6, var7);
   }

   public static AuxiliaryType of(MethodDescription var0) {
      PrivilegedMemberLookupAction var2;
      if (var0.isConstructor()) {
         if (var0.isPublic()) {
            var2 = FOR_PUBLIC_CONSTRUCTOR;
         } else {
            var2 = FOR_DECLARED_CONSTRUCTOR;
         }

         return var2;
      } else if (var0.isMethod()) {
         if (var0.isPublic()) {
            var2 = FOR_PUBLIC_METHOD;
         } else {
            var2 = FOR_DECLARED_METHOD;
         }

         return var2;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot load constant for type initializer: ");
         var1.append(var0);
         throw new IllegalStateException(var1.toString());
      }
   }

   public String getSuffix() {
      return RandomString.hashOf(this.name().hashCode());
   }

   public DynamicType make(String var1, ClassFileVersion var2, MethodAccessorFactory var3) {
      Implementation.Composable var8 = MethodCall.invoke((MethodDescription)DEFAULT_CONSTRUCTOR).andThen(FieldAccessor.ofField("type").setsArgumentAt(0));
      Iterator var5 = this.fields.keySet().iterator();

      for(int var4 = 1; var5.hasNext(); ++var4) {
         var8 = var8.andThen(FieldAccessor.ofField((String)var5.next()).setsArgumentAt(var4));
      }

      DynamicType.Builder.FieldDefinition.Optional.Valuable var6 = (new ByteBuddy(var2)).with(TypeValidation.DISABLED).subclass(PrivilegedExceptionAction.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(var1).modifiers(DEFAULT_TYPE_MODIFIER).defineConstructor(Visibility.PUBLIC).withParameters(CompoundList.of((Object)Class.class, (List)(new ArrayList(this.fields.values())))).intercept(var8).method(ElementMatchers.named("run")).intercept(MethodCall.invoke((MethodDescription)this.methodDescription).onField("type").withField((String[])this.fields.keySet().toArray(new String[0]))).defineField("type", Class.class, new ModifierContributor.ForField[]{Visibility.PRIVATE});

      Map.Entry var9;
      for(Iterator var7 = this.fields.entrySet().iterator(); var7.hasNext(); var6 = var6.defineField((String)var9.getKey(), (Type)var9.getValue(), Visibility.PRIVATE)) {
         var9 = (Map.Entry)var7.next();
      }

      return var6.make();
   }
}
