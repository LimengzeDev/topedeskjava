package com.googlecode.mp4parser;

import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.lang.NoAspectBoundException;
import org.mp4parser.aspectj.lang.annotation.Aspect;
import org.mp4parser.aspectj.lang.annotation.Before;

@Aspect
public class RequiresParseDetailAspect {
   private static Throwable ajc$initFailureCause;
   public static final RequiresParseDetailAspect ajc$perSingletonInstance;

   static {
      label20:
      try {
         ajc$postClinit();
      } catch (Throwable var2) {
         ajc$initFailureCause = var2;
         break label20;
      }

   }

   // $FF: synthetic method
   private static void ajc$postClinit() {
      ajc$perSingletonInstance = new RequiresParseDetailAspect();
   }

   public static RequiresParseDetailAspect aspectOf() {
      RequiresParseDetailAspect var0 = ajc$perSingletonInstance;
      if (var0 != null) {
         return var0;
      } else {
         throw new NoAspectBoundException("com.googlecode.mp4parser.RequiresParseDetailAspect", ajc$initFailureCause);
      }
   }

   public static boolean hasAspect() {
      return ajc$perSingletonInstance != null;
   }

   @Before("this(com.googlecode.mp4parser.AbstractBox) && ((execution(public * * (..)) && !( execution(* parseDetails()) || execution(* getNumOfBytesToFirstChild()) || execution(* getType()) || execution(* isParsed()) || execution(* getHeader(*)) || execution(* parse()) || execution(* getBox(*)) || execution(* getSize()) || execution(* getOffset()) || execution(* parseDetails()) || execution(* _parseDetails(*)) || execution(* parse(*,*,*,*)) || execution(* getIsoFile()) || execution(* getParent()) || execution(* setParent(*)) || execution(* getUserType()) || execution(* setUserType(*))) && !@annotation(com.googlecode.mp4parser.annotations.DoNotParseDetail)) || @annotation(com.googlecode.mp4parser.annotations.ParseDetail))")
   public void before(JoinPoint var1) {
      if (var1.getTarget() instanceof AbstractBox) {
         if (!((AbstractBox)var1.getTarget()).isParsed()) {
            ((AbstractBox)var1.getTarget()).parseDetails();
         }

      } else {
         StringBuilder var2 = new StringBuilder("Only methods in subclasses of ");
         var2.append(AbstractBox.class.getName());
         var2.append(" can  be annotated with ParseDetail");
         throw new RuntimeException(var2.toString());
      }
   }
}
