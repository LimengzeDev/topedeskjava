package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DependencyNode implements Dependency {
   public boolean delegateToWidgetRun = false;
   List<Dependency> dependencies;
   int margin;
   DimensionDependency marginDependency;
   int marginFactor;
   public boolean readyToSolve = false;
   public boolean resolved;
   WidgetRun run;
   List<DependencyNode> targets;
   Type type;
   public Dependency updateDelegate = null;
   public int value;

   public DependencyNode(WidgetRun var1) {
      this.type = DependencyNode.Type.UNKNOWN;
      this.marginFactor = 1;
      this.marginDependency = null;
      this.resolved = false;
      this.dependencies = new ArrayList();
      this.targets = new ArrayList();
      this.run = var1;
   }

   public void addDependency(Dependency var1) {
      this.dependencies.add(var1);
      if (this.resolved) {
         var1.update(var1);
      }

   }

   public void clear() {
      this.targets.clear();
      this.dependencies.clear();
      this.resolved = false;
      this.value = 0;
      this.readyToSolve = false;
      this.delegateToWidgetRun = false;
   }

   public String name() {
      String var1 = this.run.widget.getDebugName();
      StringBuilder var2;
      if (this.type != DependencyNode.Type.LEFT && this.type != DependencyNode.Type.RIGHT) {
         var2 = new StringBuilder();
         var2.append(var1);
         var2.append("_VERTICAL");
         var1 = var2.toString();
      } else {
         var2 = new StringBuilder();
         var2.append(var1);
         var2.append("_HORIZONTAL");
         var1 = var2.toString();
      }

      var2 = new StringBuilder();
      var2.append(var1);
      var2.append(":");
      var2.append(this.type.name());
      return var2.toString();
   }

   public void resolve(int var1) {
      if (!this.resolved) {
         this.resolved = true;
         this.value = var1;
         Iterator var3 = this.dependencies.iterator();

         while(var3.hasNext()) {
            Dependency var2 = (Dependency)var3.next();
            var2.update(var2);
         }

      }
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.run.widget.getDebugName());
      var2.append(":");
      var2.append(this.type);
      var2.append("(");
      Object var1;
      if (this.resolved) {
         var1 = this.value;
      } else {
         var1 = "unresolved";
      }

      var2.append(var1);
      var2.append(") <t=");
      var2.append(this.targets.size());
      var2.append(":d=");
      var2.append(this.dependencies.size());
      var2.append(">");
      return var2.toString();
   }

   public void update(Dependency var1) {
      Iterator var5 = this.targets.iterator();

      do {
         if (!var5.hasNext()) {
            this.readyToSolve = true;
            var1 = this.updateDelegate;
            if (var1 != null) {
               var1.update(this);
            }

            if (this.delegateToWidgetRun) {
               this.run.update(this);
               return;
            }

            DependencyNode var6 = null;
            int var2 = 0;
            Iterator var4 = this.targets.iterator();

            while(var4.hasNext()) {
               DependencyNode var3 = (DependencyNode)var4.next();
               if (!(var3 instanceof DimensionDependency)) {
                  ++var2;
                  var6 = var3;
               }
            }

            if (var6 != null && var2 == 1 && var6.resolved) {
               DimensionDependency var7 = this.marginDependency;
               if (var7 != null) {
                  if (!var7.resolved) {
                     return;
                  }

                  this.margin = this.marginFactor * this.marginDependency.value;
               }

               this.resolve(var6.value + this.margin);
            }

            var1 = this.updateDelegate;
            if (var1 != null) {
               var1.update(this);
            }

            return;
         }
      } while(((DependencyNode)var5.next()).resolved);

   }

   static enum Type {
      private static final Type[] $VALUES;
      BASELINE,
      BOTTOM,
      HORIZONTAL_DIMENSION,
      LEFT,
      RIGHT,
      TOP,
      UNKNOWN,
      VERTICAL_DIMENSION;

      static {
         Type var2 = new Type("UNKNOWN", 0);
         UNKNOWN = var2;
         Type var6 = new Type("HORIZONTAL_DIMENSION", 1);
         HORIZONTAL_DIMENSION = var6;
         Type var4 = new Type("VERTICAL_DIMENSION", 2);
         VERTICAL_DIMENSION = var4;
         Type var0 = new Type("LEFT", 3);
         LEFT = var0;
         Type var3 = new Type("RIGHT", 4);
         RIGHT = var3;
         Type var7 = new Type("TOP", 5);
         TOP = var7;
         Type var1 = new Type("BOTTOM", 6);
         BOTTOM = var1;
         Type var5 = new Type("BASELINE", 7);
         BASELINE = var5;
         $VALUES = new Type[]{var2, var6, var4, var0, var3, var7, var1, var5};
      }
   }
}
