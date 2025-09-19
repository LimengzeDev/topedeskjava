package net.bytebuddy.utility.visitor;

import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.Attribute;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.RecordComponentVisitor;
import net.bytebuddy.jar.asm.TypePath;
import net.bytebuddy.utility.nullability.MaybeNull;

public abstract class MetadataAwareClassVisitor extends ClassVisitor {
   private boolean triggerAttributes = true;
   private boolean triggerNestHost = true;
   private boolean triggerOuterClass = true;

   protected MetadataAwareClassVisitor(int var1, ClassVisitor var2) {
      super(var1, var2);
   }

   private void considerTriggerAfterAttributes() {
      if (this.triggerAttributes) {
         this.triggerAttributes = false;
         this.onAfterAttributes();
      }

   }

   private void considerTriggerNestHost() {
      if (this.triggerNestHost) {
         this.triggerNestHost = false;
         this.onNestHost();
      }

   }

   private void considerTriggerOuterClass() {
      if (this.triggerOuterClass) {
         this.triggerOuterClass = false;
         this.onOuterType();
      }

   }

   protected void onAfterAttributes() {
   }

   protected void onNestHost() {
   }

   protected void onOuterType() {
   }

   @MaybeNull
   protected AnnotationVisitor onVisitAnnotation(String var1, boolean var2) {
      return super.visitAnnotation(var1, var2);
   }

   protected void onVisitAttribute(Attribute var1) {
      super.visitAttribute(var1);
   }

   protected void onVisitEnd() {
      super.visitEnd();
   }

   @MaybeNull
   protected FieldVisitor onVisitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
      return super.visitField(var1, var2, var3, var4, var5);
   }

   protected void onVisitInnerClass(String var1, @MaybeNull String var2, @MaybeNull String var3, int var4) {
      super.visitInnerClass(var1, var2, var3, var4);
   }

   @MaybeNull
   protected MethodVisitor onVisitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
      return super.visitMethod(var1, var2, var3, var4, var5);
   }

   protected void onVisitNestHost(String var1) {
      super.visitNestHost(var1);
   }

   protected void onVisitNestMember(String var1) {
      super.visitNestMember(var1);
   }

   protected void onVisitOuterClass(String var1, @MaybeNull String var2, @MaybeNull String var3) {
      super.visitOuterClass(var1, var2, var3);
   }

   protected void onVisitPermittedSubclass(String var1) {
      super.visitPermittedSubclass(var1);
   }

   @MaybeNull
   protected RecordComponentVisitor onVisitRecordComponent(String var1, String var2, @MaybeNull String var3) {
      return super.visitRecordComponent(var1, var2, var3);
   }

   @MaybeNull
   protected AnnotationVisitor onVisitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      return super.visitTypeAnnotation(var1, var2, var3, var4);
   }

   @MaybeNull
   public final AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      return this.onVisitAnnotation(var1, var2);
   }

   public final void visitAttribute(Attribute var1) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      this.onVisitAttribute(var1);
   }

   public final void visitEnd() {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      this.considerTriggerAfterAttributes();
      this.onVisitEnd();
   }

   @MaybeNull
   public final FieldVisitor visitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      this.considerTriggerAfterAttributes();
      return this.onVisitField(var1, var2, var3, var4, var5);
   }

   public final void visitInnerClass(String var1, @MaybeNull String var2, @MaybeNull String var3, int var4) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      this.considerTriggerAfterAttributes();
      this.onVisitInnerClass(var1, var2, var3, var4);
   }

   @MaybeNull
   public final MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      this.considerTriggerAfterAttributes();
      return this.onVisitMethod(var1, var2, var3, var4, var5);
   }

   public final void visitNestHost(String var1) {
      this.triggerNestHost = false;
      this.onVisitNestHost(var1);
   }

   public final void visitNestMember(String var1) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      this.considerTriggerAfterAttributes();
      this.onVisitNestMember(var1);
   }

   public final void visitOuterClass(String var1, @MaybeNull String var2, @MaybeNull String var3) {
      this.considerTriggerNestHost();
      this.triggerOuterClass = false;
      this.onVisitOuterClass(var1, var2, var3);
   }

   public final void visitPermittedSubclass(String var1) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      this.considerTriggerAfterAttributes();
      this.onVisitPermittedSubclass(var1);
   }

   @MaybeNull
   public RecordComponentVisitor visitRecordComponent(String var1, String var2, @MaybeNull String var3) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      this.considerTriggerAfterAttributes();
      return this.onVisitRecordComponent(var1, var2, var3);
   }

   @MaybeNull
   public final AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      this.considerTriggerNestHost();
      this.considerTriggerOuterClass();
      return this.onVisitTypeAnnotation(var1, var2, var3, var4);
   }
}
