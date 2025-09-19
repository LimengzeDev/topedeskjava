package net.bytebuddy.jar.asm;

final class Edge {
   static final int EXCEPTION = Integer.MAX_VALUE;
   static final int JUMP = 0;
   final int info;
   Edge nextEdge;
   final Label successor;

   Edge(int var1, Label var2, Edge var3) {
      this.info = var1;
      this.successor = var2;
      this.nextEdge = var3;
   }
}
