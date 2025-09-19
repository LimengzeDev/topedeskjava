package org.mockito.internal.configuration;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import org.mockito.Mock;
import org.mockito.MockSettings;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.util.StringUtil;
import org.mockito.internal.util.Supplier;
import org.mockito.quality.Strictness;

public class MockAnnotationProcessor implements FieldAnnotationProcessor<Mock> {
   static Class<?> inferParameterizedType(Type var0, String var1, String var2) {
      if (var0 instanceof ParameterizedType) {
         Type[] var4 = ((ParameterizedType)var0).getActualTypeArguments();
         if (var4.length == 1 && var4[0] instanceof Class) {
            return (Class)var4[0];
         }
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("Mockito cannot infer a static mock from a raw type for ");
      var5.append(var1);
      String var6 = var5.toString();
      StringBuilder var7 = new StringBuilder();
      var7.append("Instead of @Mock ");
      var7.append(var2);
      var7.append(" you need to specify a parameterized type");
      var1 = var7.toString();
      StringBuilder var3 = new StringBuilder();
      var3.append("@Mock ");
      var3.append(var2);
      var3.append("<Sample>");
      throw new MockitoException(StringUtil.join(var6, "", var1, "For example, if you would like to mock Sample.class, specify", "", var3.toString(), "", "as the type parameter. If the type is itself parameterized, it should be specified as raw type."));
   }

   public static Object processAnnotationForMock(Mock var0, Class<?> var1, Supplier<Type> var2, String var3) {
      MockSettings var4 = Mockito.withSettings();
      if (var0.extraInterfaces().length > 0) {
         var4.extraInterfaces(var0.extraInterfaces());
      }

      if ("".equals(var0.name())) {
         var4.name(var3);
      } else {
         var4.name(var0.name());
      }

      if (var0.serializable()) {
         var4.serializable();
      }

      if (var0.stubOnly()) {
         var4.stubOnly();
      }

      if (var0.lenient()) {
         var4.lenient();
      }

      if (var0.strictness() != Mock.Strictness.TEST_LEVEL_DEFAULT) {
         var4.strictness(Strictness.valueOf(var0.strictness().toString()));
      }

      if (!var0.mockMaker().isEmpty()) {
         var4.mockMaker(var0.mockMaker());
      }

      if (var0.withoutAnnotations()) {
         var4.withoutAnnotations();
      }

      var4.genericTypeToMock((Type)var2.get());
      var4.defaultAnswer(var0.answer());
      if (var1 == MockedStatic.class) {
         return Mockito.mockStatic(inferParameterizedType((Type)var2.get(), var3, "MockedStatic"), var4);
      } else {
         return var1 == MockedConstruction.class ? Mockito.mockConstruction(inferParameterizedType((Type)var2.get(), var3, "MockedConstruction"), var4) : Mockito.mock(var1, var4);
      }
   }

   public Object process(Mock var1, Field var2) {
      Class var3 = var2.getType();
      Objects.requireNonNull(var2);
      return processAnnotationForMock(var1, var3, new MockAnnotationProcessor$$ExternalSyntheticLambda0(var2), var2.getName());
   }
}
