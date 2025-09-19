package org.mp4parser.aspectj.lang.reflect;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public interface AjType<T> extends Type, AnnotatedElement {
   Advice getAdvice(String var1) throws NoSuchAdviceException;

   Advice[] getAdvice(AdviceKind... var1);

   AjType<?>[] getAjTypes();

   Constructor getConstructor(AjType<?>... var1) throws NoSuchMethodException;

   Constructor[] getConstructors();

   DeclareAnnotation[] getDeclareAnnotations();

   DeclareErrorOrWarning[] getDeclareErrorOrWarnings();

   DeclareParents[] getDeclareParents();

   DeclarePrecedence[] getDeclarePrecedence();

   DeclareSoft[] getDeclareSofts();

   Advice getDeclaredAdvice(String var1) throws NoSuchAdviceException;

   Advice[] getDeclaredAdvice(AdviceKind... var1);

   AjType<?>[] getDeclaredAjTypes();

   Constructor getDeclaredConstructor(AjType<?>... var1) throws NoSuchMethodException;

   Constructor[] getDeclaredConstructors();

   Field getDeclaredField(String var1) throws NoSuchFieldException;

   Field[] getDeclaredFields();

   InterTypeConstructorDeclaration getDeclaredITDConstructor(AjType<?> var1, AjType<?>... var2) throws NoSuchMethodException;

   InterTypeConstructorDeclaration[] getDeclaredITDConstructors();

   InterTypeFieldDeclaration getDeclaredITDField(String var1, AjType<?> var2) throws NoSuchFieldException;

   InterTypeFieldDeclaration[] getDeclaredITDFields();

   InterTypeMethodDeclaration getDeclaredITDMethod(String var1, AjType<?> var2, AjType<?>... var3) throws NoSuchMethodException;

   InterTypeMethodDeclaration[] getDeclaredITDMethods();

   Method getDeclaredMethod(String var1, AjType<?>... var2) throws NoSuchMethodException;

   Method[] getDeclaredMethods();

   Pointcut getDeclaredPointcut(String var1) throws NoSuchPointcutException;

   Pointcut[] getDeclaredPointcuts();

   AjType<?> getDeclaringType();

   Constructor getEnclosingConstructor();

   Method getEnclosingMethod();

   AjType<?> getEnclosingType();

   T[] getEnumConstants();

   Field getField(String var1) throws NoSuchFieldException;

   Field[] getFields();

   Type getGenericSupertype();

   InterTypeConstructorDeclaration getITDConstructor(AjType<?> var1, AjType<?>... var2) throws NoSuchMethodException;

   InterTypeConstructorDeclaration[] getITDConstructors();

   InterTypeFieldDeclaration getITDField(String var1, AjType<?> var2) throws NoSuchFieldException;

   InterTypeFieldDeclaration[] getITDFields();

   InterTypeMethodDeclaration getITDMethod(String var1, AjType<?> var2, AjType<?>... var3) throws NoSuchMethodException;

   InterTypeMethodDeclaration[] getITDMethods();

   AjType<?>[] getInterfaces();

   Class<T> getJavaClass();

   Method getMethod(String var1, AjType<?>... var2) throws NoSuchMethodException;

   Method[] getMethods();

   int getModifiers();

   String getName();

   Package getPackage();

   PerClause getPerClause();

   Pointcut getPointcut(String var1) throws NoSuchPointcutException;

   Pointcut[] getPointcuts();

   AjType<?> getSupertype();

   TypeVariable<Class<T>>[] getTypeParameters();

   boolean isArray();

   boolean isAspect();

   boolean isEnum();

   boolean isInstance(Object var1);

   boolean isInterface();

   boolean isLocalClass();

   boolean isMemberAspect();

   boolean isMemberClass();

   boolean isPrimitive();

   boolean isPrivileged();
}
