package org.mp4parser.aspectj.runtime.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Hashtable;
import java.util.StringTokenizer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.lang.Signature;
import org.mp4parser.aspectj.lang.reflect.AdviceSignature;
import org.mp4parser.aspectj.lang.reflect.CatchClauseSignature;
import org.mp4parser.aspectj.lang.reflect.ConstructorSignature;
import org.mp4parser.aspectj.lang.reflect.FieldSignature;
import org.mp4parser.aspectj.lang.reflect.InitializerSignature;
import org.mp4parser.aspectj.lang.reflect.LockSignature;
import org.mp4parser.aspectj.lang.reflect.MethodSignature;
import org.mp4parser.aspectj.lang.reflect.SourceLocation;
import org.mp4parser.aspectj.lang.reflect.UnlockSignature;

public final class Factory {
   private static Object[] NO_ARGS;
   static Class class$java$lang$ClassNotFoundException;
   static Hashtable prims;
   int count;
   String filename;
   Class lexicalClass;
   ClassLoader lookupClassLoader;

   static {
      Hashtable var0 = new Hashtable();
      prims = var0;
      var0.put("void", Void.TYPE);
      prims.put("boolean", Boolean.TYPE);
      prims.put("byte", Byte.TYPE);
      prims.put("char", Character.TYPE);
      prims.put("short", Short.TYPE);
      prims.put("int", Integer.TYPE);
      prims.put("long", Long.TYPE);
      prims.put("float", Float.TYPE);
      prims.put("double", Double.TYPE);
      NO_ARGS = new Object[0];
   }

   public Factory(String var1, Class var2) {
      this.filename = var1;
      this.lexicalClass = var2;
      this.count = 0;
      this.lookupClassLoader = var2.getClassLoader();
   }

   // $FF: synthetic method
   static Class class$(String var0) {
      try {
         Class var2 = Class.forName(var0);
         return var2;
      } catch (ClassNotFoundException var1) {
         throw new NoClassDefFoundError(var1.getMessage());
      }
   }

   static Class makeClass(String var0, ClassLoader var1) {
      if (var0.equals("*")) {
         return null;
      } else {
         Class var2 = (Class)prims.get(var0);
         if (var2 != null) {
            return var2;
         } else {
            boolean var10001;
            Class var5;
            if (var1 == null) {
               try {
                  return Class.forName(var0);
               } catch (ClassNotFoundException var3) {
                  var10001 = false;
               }
            } else {
               try {
                  var5 = Class.forName(var0, false, var1);
                  return var5;
               } catch (ClassNotFoundException var4) {
                  var10001 = false;
               }
            }

            Class var6 = class$java$lang$ClassNotFoundException;
            var5 = var6;
            if (var6 == null) {
               var5 = class$("java.lang.ClassNotFoundException");
               class$java$lang$ClassNotFoundException = var5;
            }

            return var5;
         }
      }
   }

   public static JoinPoint.StaticPart makeEncSJP(Member var0) {
      String var1;
      Object var3;
      if (var0 instanceof Method) {
         Method var2 = (Method)var0;
         var3 = new MethodSignatureImpl(var2.getModifiers(), var2.getName(), var2.getDeclaringClass(), var2.getParameterTypes(), new String[var2.getParameterTypes().length], var2.getExceptionTypes(), var2.getReturnType());
         var1 = "method-execution";
      } else {
         if (!(var0 instanceof Constructor)) {
            throw new IllegalArgumentException("member must be either a method or constructor");
         }

         Constructor var4 = (Constructor)var0;
         var3 = new ConstructorSignatureImpl(var4.getModifiers(), var4.getDeclaringClass(), var4.getParameterTypes(), new String[var4.getParameterTypes().length], var4.getExceptionTypes());
         var1 = "constructor-execution";
      }

      return new JoinPointImpl.EnclosingStaticPartImpl(-1, var1, (Signature)var3, (SourceLocation)null);
   }

   public static JoinPoint makeJP(JoinPoint.StaticPart var0, Object var1, Object var2) {
      return new JoinPointImpl(var0, var1, var2, NO_ARGS);
   }

   public static JoinPoint makeJP(JoinPoint.StaticPart var0, Object var1, Object var2, Object var3) {
      return new JoinPointImpl(var0, var1, var2, new Object[]{var3});
   }

   public static JoinPoint makeJP(JoinPoint.StaticPart var0, Object var1, Object var2, Object var3, Object var4) {
      return new JoinPointImpl(var0, var1, var2, new Object[]{var3, var4});
   }

   public static JoinPoint makeJP(JoinPoint.StaticPart var0, Object var1, Object var2, Object[] var3) {
      return new JoinPointImpl(var0, var1, var2, var3);
   }

   public AdviceSignature makeAdviceSig(int var1, String var2, Class var3, Class[] var4, String[] var5, Class[] var6, Class var7) {
      AdviceSignatureImpl var8 = new AdviceSignatureImpl(var1, var2, var3, var4, var5, var6, var7);
      var8.setLookupClassLoader(this.lookupClassLoader);
      return var8;
   }

   public AdviceSignature makeAdviceSig(String var1) {
      AdviceSignatureImpl var2 = new AdviceSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public AdviceSignature makeAdviceSig(String var1, String var2, String var3, String var4, String var5, String var6, String var7) {
      int var10 = Integer.parseInt(var1, 16);
      Class var12 = makeClass(var3, this.lookupClassLoader);
      StringTokenizer var15 = new StringTokenizer(var4, ":");
      int var11 = var15.countTokens();
      Class[] var14 = new Class[var11];
      byte var9 = 0;

      int var8;
      for(var8 = 0; var8 < var11; ++var8) {
         var14[var8] = makeClass(var15.nextToken(), this.lookupClassLoader);
      }

      StringTokenizer var17 = new StringTokenizer(var5, ":");
      var11 = var17.countTokens();
      String[] var16 = new String[var11];

      for(var8 = 0; var8 < var11; ++var8) {
         var16[var8] = var17.nextToken();
      }

      var17 = new StringTokenizer(var6, ":");
      var11 = var17.countTokens();
      Class[] var18 = new Class[var11];

      for(var8 = var9; var8 < var11; ++var8) {
         var18[var8] = makeClass(var17.nextToken(), this.lookupClassLoader);
      }

      AdviceSignatureImpl var13 = new AdviceSignatureImpl(var10, var2, var12, var14, var16, var18, makeClass(var7, this.lookupClassLoader));
      var13.setLookupClassLoader(this.lookupClassLoader);
      return var13;
   }

   public CatchClauseSignature makeCatchClauseSig(Class var1, Class var2, String var3) {
      CatchClauseSignatureImpl var4 = new CatchClauseSignatureImpl(var1, var2, var3);
      var4.setLookupClassLoader(this.lookupClassLoader);
      return var4;
   }

   public CatchClauseSignature makeCatchClauseSig(String var1) {
      CatchClauseSignatureImpl var2 = new CatchClauseSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public CatchClauseSignature makeCatchClauseSig(String var1, String var2, String var3) {
      CatchClauseSignatureImpl var4 = new CatchClauseSignatureImpl(makeClass(var1, this.lookupClassLoader), makeClass((new StringTokenizer(var2, ":")).nextToken(), this.lookupClassLoader), (new StringTokenizer(var3, ":")).nextToken());
      var4.setLookupClassLoader(this.lookupClassLoader);
      return var4;
   }

   public ConstructorSignature makeConstructorSig(int var1, Class var2, Class[] var3, String[] var4, Class[] var5) {
      ConstructorSignatureImpl var6 = new ConstructorSignatureImpl(var1, var2, var3, var4, var5);
      var6.setLookupClassLoader(this.lookupClassLoader);
      return var6;
   }

   public ConstructorSignature makeConstructorSig(String var1) {
      ConstructorSignatureImpl var2 = new ConstructorSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public ConstructorSignature makeConstructorSig(String var1, String var2, String var3, String var4, String var5) {
      int var8 = Integer.parseInt(var1, 16);
      Class var10 = makeClass(var2, this.lookupClassLoader);
      StringTokenizer var13 = new StringTokenizer(var3, ":");
      int var9 = var13.countTokens();
      Class[] var12 = new Class[var9];
      byte var7 = 0;

      int var6;
      for(var6 = 0; var6 < var9; ++var6) {
         var12[var6] = makeClass(var13.nextToken(), this.lookupClassLoader);
      }

      StringTokenizer var15 = new StringTokenizer(var4, ":");
      var9 = var15.countTokens();
      String[] var14 = new String[var9];

      for(var6 = 0; var6 < var9; ++var6) {
         var14[var6] = var15.nextToken();
      }

      var15 = new StringTokenizer(var5, ":");
      var9 = var15.countTokens();
      Class[] var16 = new Class[var9];

      for(var6 = var7; var6 < var9; ++var6) {
         var16[var6] = makeClass(var15.nextToken(), this.lookupClassLoader);
      }

      ConstructorSignatureImpl var11 = new ConstructorSignatureImpl(var8, var10, var12, var14, var16);
      var11.setLookupClassLoader(this.lookupClassLoader);
      return var11;
   }

   public JoinPoint.EnclosingStaticPart makeESJP(String var1, Signature var2, int var3) {
      int var4 = this.count++;
      return new JoinPointImpl.EnclosingStaticPartImpl(var4, var1, var2, this.makeSourceLoc(var3, -1));
   }

   public JoinPoint.EnclosingStaticPart makeESJP(String var1, Signature var2, int var3, int var4) {
      int var5 = this.count++;
      return new JoinPointImpl.EnclosingStaticPartImpl(var5, var1, var2, this.makeSourceLoc(var3, var4));
   }

   public JoinPoint.EnclosingStaticPart makeESJP(String var1, Signature var2, SourceLocation var3) {
      int var4 = this.count++;
      return new JoinPointImpl.EnclosingStaticPartImpl(var4, var1, var2, var3);
   }

   public FieldSignature makeFieldSig(int var1, String var2, Class var3, Class var4) {
      FieldSignatureImpl var5 = new FieldSignatureImpl(var1, var2, var3, var4);
      var5.setLookupClassLoader(this.lookupClassLoader);
      return var5;
   }

   public FieldSignature makeFieldSig(String var1) {
      FieldSignatureImpl var2 = new FieldSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public FieldSignature makeFieldSig(String var1, String var2, String var3, String var4) {
      FieldSignatureImpl var5 = new FieldSignatureImpl(Integer.parseInt(var1, 16), var2, makeClass(var3, this.lookupClassLoader), makeClass(var4, this.lookupClassLoader));
      var5.setLookupClassLoader(this.lookupClassLoader);
      return var5;
   }

   public InitializerSignature makeInitializerSig(int var1, Class var2) {
      InitializerSignatureImpl var3 = new InitializerSignatureImpl(var1, var2);
      var3.setLookupClassLoader(this.lookupClassLoader);
      return var3;
   }

   public InitializerSignature makeInitializerSig(String var1) {
      InitializerSignatureImpl var2 = new InitializerSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public InitializerSignature makeInitializerSig(String var1, String var2) {
      InitializerSignatureImpl var3 = new InitializerSignatureImpl(Integer.parseInt(var1, 16), makeClass(var2, this.lookupClassLoader));
      var3.setLookupClassLoader(this.lookupClassLoader);
      return var3;
   }

   public LockSignature makeLockSig() {
      LockSignatureImpl var1 = new LockSignatureImpl(makeClass("Ljava/lang/Object;", this.lookupClassLoader));
      var1.setLookupClassLoader(this.lookupClassLoader);
      return var1;
   }

   public LockSignature makeLockSig(Class var1) {
      LockSignatureImpl var2 = new LockSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public LockSignature makeLockSig(String var1) {
      LockSignatureImpl var2 = new LockSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public MethodSignature makeMethodSig(int var1, String var2, Class var3, Class[] var4, String[] var5, Class[] var6, Class var7) {
      MethodSignatureImpl var8 = new MethodSignatureImpl(var1, var2, var3, var4, var5, var6, var7);
      var8.setLookupClassLoader(this.lookupClassLoader);
      return var8;
   }

   public MethodSignature makeMethodSig(String var1) {
      MethodSignatureImpl var2 = new MethodSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public MethodSignature makeMethodSig(String var1, String var2, String var3, String var4, String var5, String var6, String var7) {
      int var10 = Integer.parseInt(var1, 16);
      Class var12 = makeClass(var3, this.lookupClassLoader);
      StringTokenizer var14 = new StringTokenizer(var4, ":");
      int var11 = var14.countTokens();
      Class[] var13 = new Class[var11];
      byte var9 = 0;

      int var8;
      for(var8 = 0; var8 < var11; ++var8) {
         var13[var8] = makeClass(var14.nextToken(), this.lookupClassLoader);
      }

      StringTokenizer var16 = new StringTokenizer(var5, ":");
      var11 = var16.countTokens();
      String[] var15 = new String[var11];

      for(var8 = 0; var8 < var11; ++var8) {
         var15[var8] = var16.nextToken();
      }

      var16 = new StringTokenizer(var6, ":");
      var11 = var16.countTokens();
      Class[] var17 = new Class[var11];

      for(var8 = var9; var8 < var11; ++var8) {
         var17[var8] = makeClass(var16.nextToken(), this.lookupClassLoader);
      }

      return new MethodSignatureImpl(var10, var2, var12, var13, var15, var17, makeClass(var7, this.lookupClassLoader));
   }

   public JoinPoint.StaticPart makeSJP(String var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8) {
      MethodSignature var10 = this.makeMethodSig(var2, var3, var4, var5, var6, "", var7);
      int var9 = this.count++;
      return new JoinPointImpl.StaticPartImpl(var9, var1, var10, this.makeSourceLoc(var8, -1));
   }

   public JoinPoint.StaticPart makeSJP(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, int var9) {
      MethodSignature var11 = this.makeMethodSig(var2, var3, var4, var5, var6, var7, var8);
      int var10 = this.count++;
      return new JoinPointImpl.StaticPartImpl(var10, var1, var11, this.makeSourceLoc(var9, -1));
   }

   public JoinPoint.StaticPart makeSJP(String var1, Signature var2, int var3) {
      int var4 = this.count++;
      return new JoinPointImpl.StaticPartImpl(var4, var1, var2, this.makeSourceLoc(var3, -1));
   }

   public JoinPoint.StaticPart makeSJP(String var1, Signature var2, int var3, int var4) {
      int var5 = this.count++;
      return new JoinPointImpl.StaticPartImpl(var5, var1, var2, this.makeSourceLoc(var3, var4));
   }

   public JoinPoint.StaticPart makeSJP(String var1, Signature var2, SourceLocation var3) {
      int var4 = this.count++;
      return new JoinPointImpl.StaticPartImpl(var4, var1, var2, var3);
   }

   public SourceLocation makeSourceLoc(int var1, int var2) {
      return new SourceLocationImpl(this.lexicalClass, this.filename, var1);
   }

   public UnlockSignature makeUnlockSig() {
      UnlockSignatureImpl var1 = new UnlockSignatureImpl(makeClass("Ljava/lang/Object;", this.lookupClassLoader));
      var1.setLookupClassLoader(this.lookupClassLoader);
      return var1;
   }

   public UnlockSignature makeUnlockSig(Class var1) {
      UnlockSignatureImpl var2 = new UnlockSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }

   public UnlockSignature makeUnlockSig(String var1) {
      UnlockSignatureImpl var2 = new UnlockSignatureImpl(var1);
      var2.setLookupClassLoader(this.lookupClassLoader);
      return var2;
   }
}
