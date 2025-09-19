package org.mp4parser.aspectj.runtime.reflect;

import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.lang.ProceedingJoinPoint;
import org.mp4parser.aspectj.lang.Signature;
import org.mp4parser.aspectj.lang.reflect.SourceLocation;
import org.mp4parser.aspectj.runtime.internal.AroundClosure;

class JoinPointImpl implements ProceedingJoinPoint {
   Object _this;
   private AroundClosure arc;
   Object[] args;
   JoinPoint.StaticPart staticPart;
   Object target;

   public JoinPointImpl(JoinPoint.StaticPart var1, Object var2, Object var3, Object[] var4) {
      this.staticPart = var1;
      this._this = var2;
      this.target = var3;
      this.args = var4;
   }

   public Object[] getArgs() {
      if (this.args == null) {
         this.args = new Object[0];
      }

      Object[] var1 = this.args;
      Object[] var2 = new Object[var1.length];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      return var2;
   }

   public String getKind() {
      return this.staticPart.getKind();
   }

   public Signature getSignature() {
      return this.staticPart.getSignature();
   }

   public SourceLocation getSourceLocation() {
      return this.staticPart.getSourceLocation();
   }

   public JoinPoint.StaticPart getStaticPart() {
      return this.staticPart;
   }

   public Object getTarget() {
      return this.target;
   }

   public Object getThis() {
      return this._this;
   }

   public Object proceed() throws Throwable {
      AroundClosure var1 = this.arc;
      return var1 == null ? null : var1.run(var1.getState());
   }

   public Object proceed(Object[] var1) throws Throwable {
      AroundClosure var10 = this.arc;
      if (var10 == null) {
         return null;
      } else {
         int var2 = var10.getFlags();
         int var3 = 1;
         boolean var5;
         if ((65536 & var2) != 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         byte var4;
         if ((var2 & 4096) != 0) {
            var4 = 1;
         } else {
            var4 = 0;
         }

         byte var6;
         if ((var2 & 256) != 0) {
            var6 = 1;
         } else {
            var6 = 0;
         }

         boolean var8;
         if ((var2 & 16) != 0) {
            var8 = true;
         } else {
            var8 = false;
         }

         boolean var9;
         if ((var2 & 1) != 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         Object[] var11 = this.arc.getState();
         byte var7;
         if (var8 && !var5) {
            var7 = 1;
         } else {
            var7 = 0;
         }

         if (var4 != 0 && var6 != 0) {
            var11[0] = var1[0];
         } else {
            var3 = 0;
         }

         var2 = var3;
         if (var8) {
            var2 = var3;
            if (var9) {
               if (var5) {
                  var2 = var6 + 1;
                  var11[0] = var1[var6];
               } else {
                  var2 = var4 + 1;
                  var11[var4] = var1[var4];
               }
            }
         }

         for(var3 = var2; var3 < var1.length; ++var3) {
            var11[var3 - var2 + var4 + 0 + var7] = var1[var3];
         }

         return this.arc.run(var11);
      }
   }

   public void set$AroundClosure(AroundClosure var1) {
      this.arc = var1;
   }

   public final String toLongString() {
      return this.staticPart.toLongString();
   }

   public final String toShortString() {
      return this.staticPart.toShortString();
   }

   public final String toString() {
      return this.staticPart.toString();
   }

   static class EnclosingStaticPartImpl extends StaticPartImpl implements JoinPoint.EnclosingStaticPart {
      public EnclosingStaticPartImpl(int var1, String var2, Signature var3, SourceLocation var4) {
         super(var1, var2, var3, var4);
      }
   }

   static class StaticPartImpl implements JoinPoint.StaticPart {
      private int id;
      String kind;
      Signature signature;
      SourceLocation sourceLocation;

      public StaticPartImpl(int var1, String var2, Signature var3, SourceLocation var4) {
         this.kind = var2;
         this.signature = var3;
         this.sourceLocation = var4;
         this.id = var1;
      }

      public int getId() {
         return this.id;
      }

      public String getKind() {
         return this.kind;
      }

      public Signature getSignature() {
         return this.signature;
      }

      public SourceLocation getSourceLocation() {
         return this.sourceLocation;
      }

      public final String toLongString() {
         return this.toString(StringMaker.longStringMaker);
      }

      public final String toShortString() {
         return this.toString(StringMaker.shortStringMaker);
      }

      public final String toString() {
         return this.toString(StringMaker.middleStringMaker);
      }

      String toString(StringMaker var1) {
         StringBuffer var2 = new StringBuffer();
         var2.append(var1.makeKindName(this.getKind()));
         var2.append("(");
         var2.append(((SignatureImpl)this.getSignature()).toString(var1));
         var2.append(")");
         return var2.toString();
      }
   }
}
