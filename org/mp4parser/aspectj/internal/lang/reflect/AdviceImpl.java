package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import org.mp4parser.aspectj.lang.annotation.AdviceName;
import org.mp4parser.aspectj.lang.reflect.Advice;
import org.mp4parser.aspectj.lang.reflect.AdviceKind;
import org.mp4parser.aspectj.lang.reflect.AjType;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;
import org.mp4parser.aspectj.lang.reflect.PointcutExpression;

public class AdviceImpl implements Advice {
   private static final String AJC_INTERNAL = "org.mp4parser.aspectj.runtime.internal";
   private final Method adviceMethod;
   private AjType[] exceptionTypes;
   private Type[] genericParameterTypes;
   private boolean hasExtraParam;
   private final AdviceKind kind;
   private AjType[] parameterTypes;
   private PointcutExpression pointcutExpression;

   protected AdviceImpl(Method var1, String var2, AdviceKind var3) {
      this.hasExtraParam = false;
      this.kind = var3;
      this.adviceMethod = var1;
      this.pointcutExpression = new PointcutExpressionImpl(var2);
   }

   protected AdviceImpl(Method var1, String var2, AdviceKind var3, String var4) {
      this(var1, var2, var3);
      this.hasExtraParam = true;
   }

   public AjType getDeclaringType() {
      return AjTypeSystem.getAjType(this.adviceMethod.getDeclaringClass());
   }

   public AjType<?>[] getExceptionTypes() {
      if (this.exceptionTypes == null) {
         Class[] var2 = this.adviceMethod.getExceptionTypes();
         this.exceptionTypes = new AjType[var2.length];

         for(int var1 = 0; var1 < var2.length; ++var1) {
            this.exceptionTypes[var1] = AjTypeSystem.getAjType(var2[var1]);
         }
      }

      return this.exceptionTypes;
   }

   public Type[] getGenericParameterTypes() {
      if (this.genericParameterTypes == null) {
         Type[] var6 = this.adviceMethod.getGenericParameterTypes();
         int var5 = var6.length;
         byte var4 = 0;
         int var1 = 0;

         int var2;
         int var3;
         for(var3 = 0; var1 < var5; var3 = var2) {
            Type var7 = var6[var1];
            var2 = var3;
            if (var7 instanceof Class) {
               var2 = var3;
               if (((Class)var7).getPackage().getName().equals("org.mp4parser.aspectj.runtime.internal")) {
                  var2 = var3 + 1;
               }
            }

            ++var1;
         }

         this.genericParameterTypes = new Type[var6.length - var3];
         var1 = var4;

         while(true) {
            Type[] var8 = this.genericParameterTypes;
            if (var1 >= var8.length) {
               break;
            }

            if (var6[var1] instanceof Class) {
               var8[var1] = AjTypeSystem.getAjType((Class)var6[var1]);
            } else {
               var8[var1] = var6[var1];
            }

            ++var1;
         }
      }

      return this.genericParameterTypes;
   }

   public AdviceKind getKind() {
      return this.kind;
   }

   public String getName() {
      String var2 = this.adviceMethod.getName();
      String var1 = var2;
      if (var2.startsWith("ajc$")) {
         AdviceName var3 = (AdviceName)this.adviceMethod.getAnnotation(AdviceName.class);
         if (var3 != null) {
            var1 = var3.value();
         } else {
            var1 = "";
         }
      }

      return var1;
   }

   public AjType<?>[] getParameterTypes() {
      if (this.parameterTypes == null) {
         Class[] var7 = this.adviceMethod.getParameterTypes();
         int var5 = var7.length;
         byte var4 = 0;
         int var1 = 0;

         int var2;
         int var3;
         for(var3 = 0; var1 < var5; var3 = var2) {
            var2 = var3;
            if (var7[var1].getPackage().getName().equals("org.mp4parser.aspectj.runtime.internal")) {
               var2 = var3 + 1;
            }

            ++var1;
         }

         this.parameterTypes = new AjType[var7.length - var3];
         var1 = var4;

         while(true) {
            AjType[] var6 = this.parameterTypes;
            if (var1 >= var6.length) {
               break;
            }

            var6[var1] = AjTypeSystem.getAjType(var7[var1]);
            ++var1;
         }
      }

      return this.parameterTypes;
   }

   public PointcutExpression getPointcutExpression() {
      return this.pointcutExpression;
   }

   public String toString() {
      StringBuffer var5 = new StringBuffer();
      if (this.getName().length() > 0) {
         var5.append("@AdviceName(\"");
         var5.append(this.getName());
         var5.append("\") ");
      }

      if (this.getKind() == AdviceKind.AROUND) {
         var5.append(this.adviceMethod.getGenericReturnType().toString());
         var5.append(" ");
      }

      int var1 = null.$SwitchMap$org$aspectj$lang$reflect$AdviceKind[this.getKind().ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  if (var1 == 5) {
                     var5.append("before(");
                  }
               } else {
                  var5.append("around(");
               }
            } else {
               var5.append("after(");
            }
         } else {
            var5.append("after(");
         }
      } else {
         var5.append("after(");
      }

      AjType[] var6 = this.getParameterTypes();
      int var2 = var6.length;
      var1 = var2;
      if (this.hasExtraParam) {
         var1 = var2 - 1;
      }

      byte var3 = 0;
      var2 = 0;

      while(var2 < var1) {
         var5.append(var6[var2].getName());
         int var4 = var2 + 1;
         var2 = var4;
         if (var4 < var1) {
            var5.append(",");
            var2 = var4;
         }
      }

      label66: {
         var5.append(") ");
         var2 = null.$SwitchMap$org$aspectj$lang$reflect$AdviceKind[this.getKind().ordinal()];
         if (var2 != 2) {
            if (var2 != 3) {
               break label66;
            }
         } else {
            var5.append("returning");
            if (this.hasExtraParam) {
               var5.append("(");
               var5.append(var6[var1 - 1].getName());
               var5.append(") ");
            }
         }

         var5.append("throwing");
         if (this.hasExtraParam) {
            var5.append("(");
            var5.append(var6[var1 - 1].getName());
            var5.append(") ");
         }
      }

      var6 = this.getExceptionTypes();
      if (var6.length > 0) {
         var5.append("throws ");
         var1 = var3;

         while(var1 < var6.length) {
            var5.append(var6[var1].getName());
            var2 = var1 + 1;
            var1 = var2;
            if (var2 < var6.length) {
               var5.append(",");
               var1 = var2;
            }
         }

         var5.append(" ");
      }

      var5.append(": ");
      var5.append(this.getPointcutExpression().asString());
      return var5.toString();
   }
}
