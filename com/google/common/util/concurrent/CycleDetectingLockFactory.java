package com.google.common.util.concurrent;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.MapMaker;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class CycleDetectingLockFactory {
   private static final ThreadLocal<ArrayList<LockGraphNode>> acquiredLocks = new ThreadLocal<ArrayList<LockGraphNode>>() {
      protected ArrayList<LockGraphNode> initialValue() {
         return Lists.newArrayListWithCapacity(3);
      }
   };
   private static final ConcurrentMap<Class<? extends Enum>, Map<? extends Enum, LockGraphNode>> lockGraphNodesPerType = (new MapMaker()).weakKeys().makeMap();
   private static final Logger logger = Logger.getLogger(CycleDetectingLockFactory.class.getName());
   final Policy policy;

   private CycleDetectingLockFactory(Policy var1) {
      this.policy = (Policy)Preconditions.checkNotNull(var1);
   }

   // $FF: synthetic method
   CycleDetectingLockFactory(Policy var1, Object var2) {
      this(var1);
   }

   private void aboutToAcquire(CycleDetectingLock var1) {
      if (!var1.isAcquiredByCurrentThread()) {
         ArrayList var2 = (ArrayList)acquiredLocks.get();
         LockGraphNode var3 = var1.getLockGraphNode();
         var3.checkAcquiredLocks(this.policy, var2);
         var2.add(var3);
      }

   }

   static <E extends Enum<E>> Map<E, LockGraphNode> createNodes(Class<E> var0) {
      EnumMap var5 = Maps.newEnumMap(var0);
      Enum[] var6 = (Enum[])var0.getEnumConstants();
      int var4 = var6.length;
      ArrayList var9 = Lists.newArrayListWithCapacity(var4);
      int var2 = var6.length;
      byte var3 = 0;

      int var1;
      for(var1 = 0; var1 < var2; ++var1) {
         Enum var7 = var6[var1];
         LockGraphNode var8 = new LockGraphNode(getLockName(var7));
         var9.add(var8);
         var5.put(var7, var8);
      }

      var2 = 1;

      while(true) {
         var1 = var3;
         if (var2 >= var4) {
            while(var1 < var4 - 1) {
               LockGraphNode var10 = (LockGraphNode)var9.get(var1);
               Policies var11 = CycleDetectingLockFactory.Policies.DISABLED;
               ++var1;
               var10.checkAcquiredLocks(var11, var9.subList(var1, var4));
            }

            return Collections.unmodifiableMap(var5);
         }

         ((LockGraphNode)var9.get(var2)).checkAcquiredLocks(CycleDetectingLockFactory.Policies.THROW, var9.subList(0, var2));
         ++var2;
      }
   }

   private static String getLockName(Enum<?> var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getDeclaringClass().getSimpleName());
      var1.append(".");
      var1.append(var0.name());
      return var1.toString();
   }

   private static Map<? extends Enum, LockGraphNode> getOrCreateNodes(Class<? extends Enum> var0) {
      ConcurrentMap var1 = lockGraphNodesPerType;
      Map var2 = (Map)var1.get(var0);
      if (var2 != null) {
         return var2;
      } else {
         var2 = createNodes(var0);
         return (Map)MoreObjects.firstNonNull((Map)var1.putIfAbsent(var0, var2), var2);
      }
   }

   private static void lockStateChanged(CycleDetectingLock var0) {
      if (!var0.isAcquiredByCurrentThread()) {
         ArrayList var2 = (ArrayList)acquiredLocks.get();
         LockGraphNode var3 = var0.getLockGraphNode();

         for(int var1 = var2.size() - 1; var1 >= 0; --var1) {
            if (var2.get(var1) == var3) {
               var2.remove(var1);
               break;
            }
         }
      }

   }

   public static CycleDetectingLockFactory newInstance(Policy var0) {
      return new CycleDetectingLockFactory(var0);
   }

   public static <E extends Enum<E>> WithExplicitOrdering<E> newInstanceWithExplicitOrdering(Class<E> var0, Policy var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new WithExplicitOrdering(var1, getOrCreateNodes(var0));
   }

   public ReentrantLock newReentrantLock(String var1) {
      return this.newReentrantLock(var1, false);
   }

   public ReentrantLock newReentrantLock(String var1, boolean var2) {
      Object var3;
      if (this.policy == CycleDetectingLockFactory.Policies.DISABLED) {
         var3 = new ReentrantLock(var2);
      } else {
         var3 = new CycleDetectingReentrantLock(this, new LockGraphNode(var1), var2);
      }

      return (ReentrantLock)var3;
   }

   public ReentrantReadWriteLock newReentrantReadWriteLock(String var1) {
      return this.newReentrantReadWriteLock(var1, false);
   }

   public ReentrantReadWriteLock newReentrantReadWriteLock(String var1, boolean var2) {
      Object var3;
      if (this.policy == CycleDetectingLockFactory.Policies.DISABLED) {
         var3 = new ReentrantReadWriteLock(var2);
      } else {
         var3 = new CycleDetectingReentrantReadWriteLock(this, new LockGraphNode(var1), var2);
      }

      return (ReentrantReadWriteLock)var3;
   }

   private interface CycleDetectingLock {
      LockGraphNode getLockGraphNode();

      boolean isAcquiredByCurrentThread();
   }

   final class CycleDetectingReentrantLock extends ReentrantLock implements CycleDetectingLock {
      private final LockGraphNode lockGraphNode;
      final CycleDetectingLockFactory this$0;

      private CycleDetectingReentrantLock(CycleDetectingLockFactory var1, LockGraphNode var2, boolean var3) {
         super(var3);
         this.this$0 = var1;
         this.lockGraphNode = (LockGraphNode)Preconditions.checkNotNull(var2);
      }

      // $FF: synthetic method
      CycleDetectingReentrantLock(CycleDetectingLockFactory var1, LockGraphNode var2, boolean var3, Object var4) {
         this(var1, var2, var3);
      }

      public LockGraphNode getLockGraphNode() {
         return this.lockGraphNode;
      }

      public boolean isAcquiredByCurrentThread() {
         return this.isHeldByCurrentThread();
      }

      public void lock() {
         this.this$0.aboutToAcquire(this);

         try {
            super.lock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }

      }

      public void lockInterruptibly() throws InterruptedException {
         this.this$0.aboutToAcquire(this);

         try {
            super.lockInterruptibly();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }

      }

      public boolean tryLock() {
         this.this$0.aboutToAcquire(this);

         boolean var1;
         try {
            var1 = super.tryLock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }

         return var1;
      }

      public boolean tryLock(long var1, TimeUnit var3) throws InterruptedException {
         this.this$0.aboutToAcquire(this);

         boolean var4;
         try {
            var4 = super.tryLock(var1, var3);
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }

         return var4;
      }

      public void unlock() {
         try {
            super.unlock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this);
         }

      }
   }

   private class CycleDetectingReentrantReadLock extends ReentrantReadWriteLock.ReadLock {
      final CycleDetectingReentrantReadWriteLock readWriteLock;
      final CycleDetectingLockFactory this$0;

      CycleDetectingReentrantReadLock(CycleDetectingLockFactory var1, CycleDetectingReentrantReadWriteLock var2) {
         super(var2);
         this.this$0 = var1;
         this.readWriteLock = var2;
      }

      public void lock() {
         this.this$0.aboutToAcquire(this.readWriteLock);

         try {
            super.lock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

      }

      public void lockInterruptibly() throws InterruptedException {
         this.this$0.aboutToAcquire(this.readWriteLock);

         try {
            super.lockInterruptibly();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

      }

      public boolean tryLock() {
         this.this$0.aboutToAcquire(this.readWriteLock);

         boolean var1;
         try {
            var1 = super.tryLock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

         return var1;
      }

      public boolean tryLock(long var1, TimeUnit var3) throws InterruptedException {
         this.this$0.aboutToAcquire(this.readWriteLock);

         boolean var4;
         try {
            var4 = super.tryLock(var1, var3);
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

         return var4;
      }

      public void unlock() {
         try {
            super.unlock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

      }
   }

   final class CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements CycleDetectingLock {
      private final LockGraphNode lockGraphNode;
      private final CycleDetectingReentrantReadLock readLock;
      final CycleDetectingLockFactory this$0;
      private final CycleDetectingReentrantWriteLock writeLock;

      private CycleDetectingReentrantReadWriteLock(CycleDetectingLockFactory var1, LockGraphNode var2, boolean var3) {
         super(var3);
         this.this$0 = var1;
         this.readLock = var1.new CycleDetectingReentrantReadLock(var1, this);
         this.writeLock = var1.new CycleDetectingReentrantWriteLock(var1, this);
         this.lockGraphNode = (LockGraphNode)Preconditions.checkNotNull(var2);
      }

      // $FF: synthetic method
      CycleDetectingReentrantReadWriteLock(CycleDetectingLockFactory var1, LockGraphNode var2, boolean var3, Object var4) {
         this(var1, var2, var3);
      }

      public LockGraphNode getLockGraphNode() {
         return this.lockGraphNode;
      }

      public boolean isAcquiredByCurrentThread() {
         boolean var1;
         if (!this.isWriteLockedByCurrentThread() && this.getReadHoldCount() <= 0) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public ReentrantReadWriteLock.ReadLock readLock() {
         return this.readLock;
      }

      public ReentrantReadWriteLock.WriteLock writeLock() {
         return this.writeLock;
      }
   }

   private class CycleDetectingReentrantWriteLock extends ReentrantReadWriteLock.WriteLock {
      final CycleDetectingReentrantReadWriteLock readWriteLock;
      final CycleDetectingLockFactory this$0;

      CycleDetectingReentrantWriteLock(CycleDetectingLockFactory var1, CycleDetectingReentrantReadWriteLock var2) {
         super(var2);
         this.this$0 = var1;
         this.readWriteLock = var2;
      }

      public void lock() {
         this.this$0.aboutToAcquire(this.readWriteLock);

         try {
            super.lock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

      }

      public void lockInterruptibly() throws InterruptedException {
         this.this$0.aboutToAcquire(this.readWriteLock);

         try {
            super.lockInterruptibly();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

      }

      public boolean tryLock() {
         this.this$0.aboutToAcquire(this.readWriteLock);

         boolean var1;
         try {
            var1 = super.tryLock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

         return var1;
      }

      public boolean tryLock(long var1, TimeUnit var3) throws InterruptedException {
         this.this$0.aboutToAcquire(this.readWriteLock);

         boolean var4;
         try {
            var4 = super.tryLock(var1, var3);
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

         return var4;
      }

      public void unlock() {
         try {
            super.unlock();
         } finally {
            CycleDetectingLockFactory.lockStateChanged(this.readWriteLock);
         }

      }
   }

   private static class ExampleStackTrace extends IllegalStateException {
      static final StackTraceElement[] EMPTY_STACK_TRACE = new StackTraceElement[0];
      static final ImmutableSet<String> EXCLUDED_CLASS_NAMES = ImmutableSet.of(CycleDetectingLockFactory.class.getName(), ExampleStackTrace.class.getName(), LockGraphNode.class.getName());

      ExampleStackTrace(LockGraphNode var1, LockGraphNode var2) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1.getLockName());
         var5.append(" -> ");
         var5.append(var2.getLockName());
         super(var5.toString());
         StackTraceElement[] var6 = this.getStackTrace();
         int var4 = var6.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            if (WithExplicitOrdering.class.getName().equals(var6[var3].getClassName())) {
               this.setStackTrace(EMPTY_STACK_TRACE);
               break;
            }

            if (!EXCLUDED_CLASS_NAMES.contains(var6[var3].getClassName())) {
               this.setStackTrace((StackTraceElement[])Arrays.copyOfRange(var6, var3, var4));
               break;
            }
         }

      }
   }

   private static class LockGraphNode {
      final Map<LockGraphNode, ExampleStackTrace> allowedPriorLocks = (new MapMaker()).weakKeys().makeMap();
      final Map<LockGraphNode, PotentialDeadlockException> disallowedPriorLocks = (new MapMaker()).weakKeys().makeMap();
      final String lockName;

      LockGraphNode(String var1) {
         this.lockName = (String)Preconditions.checkNotNull(var1);
      }

      @NullableDecl
      private ExampleStackTrace findPathTo(LockGraphNode var1, Set<LockGraphNode> var2) {
         if (!var2.add(this)) {
            return null;
         } else {
            ExampleStackTrace var3 = (ExampleStackTrace)this.allowedPriorLocks.get(var1);
            if (var3 != null) {
               return var3;
            } else {
               Iterator var6 = this.allowedPriorLocks.entrySet().iterator();

               Map.Entry var4;
               LockGraphNode var5;
               do {
                  if (!var6.hasNext()) {
                     return null;
                  }

                  var4 = (Map.Entry)var6.next();
                  var5 = (LockGraphNode)var4.getKey();
                  var3 = var5.findPathTo(var1, var2);
               } while(var3 == null);

               ExampleStackTrace var7 = new ExampleStackTrace(var5, this);
               var7.setStackTrace(((ExampleStackTrace)var4.getValue()).getStackTrace());
               var7.initCause(var3);
               return var7;
            }
         }
      }

      void checkAcquiredLock(Policy var1, LockGraphNode var2) {
         boolean var3;
         if (this != var2) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkState(var3, "Attempted to acquire multiple locks with the same rank %s", var2.getLockName());
         if (!this.allowedPriorLocks.containsKey(var2)) {
            PotentialDeadlockException var4 = (PotentialDeadlockException)this.disallowedPriorLocks.get(var2);
            if (var4 != null) {
               var1.handlePotentialDeadlock(new PotentialDeadlockException(var2, this, var4.getConflictingStackTrace()));
            } else {
               ExampleStackTrace var5 = var2.findPathTo(this, Sets.newIdentityHashSet());
               if (var5 == null) {
                  this.allowedPriorLocks.put(var2, new ExampleStackTrace(var2, this));
               } else {
                  var4 = new PotentialDeadlockException(var2, this, var5);
                  this.disallowedPriorLocks.put(var2, var4);
                  var1.handlePotentialDeadlock(var4);
               }

            }
         }
      }

      void checkAcquiredLocks(Policy var1, List<LockGraphNode> var2) {
         int var4 = var2.size();

         for(int var3 = 0; var3 < var4; ++var3) {
            this.checkAcquiredLock(var1, (LockGraphNode)var2.get(var3));
         }

      }

      String getLockName() {
         return this.lockName;
      }
   }

   public static enum Policies implements Policy {
      private static final Policies[] $VALUES;
      DISABLED,
      THROW,
      WARN;

      static {
         Policies var1 = new Policies("THROW", 0) {
            public void handlePotentialDeadlock(PotentialDeadlockException var1) {
               throw var1;
            }
         };
         THROW = var1;
         Policies var2 = new Policies("WARN", 1) {
            public void handlePotentialDeadlock(PotentialDeadlockException var1) {
               CycleDetectingLockFactory.logger.log(Level.SEVERE, "Detected potential deadlock", var1);
            }
         };
         WARN = var2;
         Policies var0 = new Policies("DISABLED", 2) {
            public void handlePotentialDeadlock(PotentialDeadlockException var1) {
            }
         };
         DISABLED = var0;
         $VALUES = new Policies[]{var1, var2, var0};
      }

      private Policies() {
      }

      // $FF: synthetic method
      Policies(Object var3) {
         this();
      }
   }

   public interface Policy {
      void handlePotentialDeadlock(PotentialDeadlockException var1);
   }

   public static final class PotentialDeadlockException extends ExampleStackTrace {
      private final ExampleStackTrace conflictingStackTrace;

      private PotentialDeadlockException(LockGraphNode var1, LockGraphNode var2, ExampleStackTrace var3) {
         super(var1, var2);
         this.conflictingStackTrace = var3;
         this.initCause(var3);
      }

      // $FF: synthetic method
      PotentialDeadlockException(LockGraphNode var1, LockGraphNode var2, ExampleStackTrace var3, Object var4) {
         this(var1, var2, var3);
      }

      public ExampleStackTrace getConflictingStackTrace() {
         return this.conflictingStackTrace;
      }

      public String getMessage() {
         StringBuilder var2 = new StringBuilder(super.getMessage());

         for(Object var1 = this.conflictingStackTrace; var1 != null; var1 = ((Throwable)var1).getCause()) {
            var2.append(", ");
            var2.append(((Throwable)var1).getMessage());
         }

         return var2.toString();
      }
   }

   public static final class WithExplicitOrdering<E extends Enum<E>> extends CycleDetectingLockFactory {
      private final Map<E, LockGraphNode> lockGraphNodes;

      WithExplicitOrdering(Policy var1, Map<E, LockGraphNode> var2) {
         super(var1, null);
         this.lockGraphNodes = var2;
      }

      public ReentrantLock newReentrantLock(E var1) {
         return this.newReentrantLock(var1, false);
      }

      public ReentrantLock newReentrantLock(E var1, boolean var2) {
         Object var3;
         if (this.policy == CycleDetectingLockFactory.Policies.DISABLED) {
            var3 = new ReentrantLock(var2);
         } else {
            var3 = new CycleDetectingReentrantLock(this, (LockGraphNode)this.lockGraphNodes.get(var1), var2);
         }

         return (ReentrantLock)var3;
      }

      public ReentrantReadWriteLock newReentrantReadWriteLock(E var1) {
         return this.newReentrantReadWriteLock(var1, false);
      }

      public ReentrantReadWriteLock newReentrantReadWriteLock(E var1, boolean var2) {
         Object var3;
         if (this.policy == CycleDetectingLockFactory.Policies.DISABLED) {
            var3 = new ReentrantReadWriteLock(var2);
         } else {
            var3 = new CycleDetectingReentrantReadWriteLock(this, (LockGraphNode)this.lockGraphNodes.get(var1), var2);
         }

         return (ReentrantReadWriteLock)var3;
      }
   }
}
