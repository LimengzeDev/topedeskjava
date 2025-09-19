package io.netty.handler.codec.dns;

import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class AbstractDnsMessage extends AbstractReferenceCounted implements DnsMessage {
   static final boolean $assertionsDisabled = false;
   private static final int SECTION_COUNT = 4;
   private static final int SECTION_QUESTION;
   private static final ResourceLeakDetector<DnsMessage> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(DnsMessage.class);
   private Object additionals;
   private Object answers;
   private Object authorities;
   private short id;
   private final ResourceLeakTracker<DnsMessage> leak;
   private DnsOpCode opCode;
   private Object questions;
   private boolean recursionDesired;
   private byte z;

   static {
      SECTION_QUESTION = DnsSection.QUESTION.ordinal();
   }

   protected AbstractDnsMessage(int var1) {
      this(var1, DnsOpCode.QUERY);
   }

   protected AbstractDnsMessage(int var1, DnsOpCode var2) {
      this.leak = leakDetector.track(this);
      this.setId(var1);
      this.setOpCode(var2);
   }

   private void addRecord(int var1, int var2, DnsRecord var3) {
      checkQuestion(var1, var3);
      Object var5 = this.sectionAt(var1);
      StringBuilder var7;
      if (var5 == null) {
         if (var2 == 0) {
            this.setSection(var1, var3);
         } else {
            var7 = new StringBuilder();
            var7.append("index: ");
            var7.append(var2);
            var7.append(" (expected: 0)");
            throw new IndexOutOfBoundsException(var7.toString());
         }
      } else if (var5 instanceof DnsRecord) {
         ArrayList var4;
         ArrayList var6;
         if (var2 == 0) {
            var4 = newRecordList();
            var4.add(var3);
            var4.add(castRecord(var5));
            var6 = var4;
         } else {
            if (var2 != 1) {
               var7 = new StringBuilder();
               var7.append("index: ");
               var7.append(var2);
               var7.append(" (expected: 0 or 1)");
               throw new IndexOutOfBoundsException(var7.toString());
            }

            var4 = newRecordList();
            var4.add(castRecord(var5));
            var4.add(var3);
            var6 = var4;
         }

         this.setSection(var1, var6);
      } else {
         ((List)var5).add(var2, var3);
      }
   }

   private void addRecord(int var1, DnsRecord var2) {
      checkQuestion(var1, var2);
      Object var3 = this.sectionAt(var1);
      if (var3 == null) {
         this.setSection(var1, var2);
      } else if (var3 instanceof DnsRecord) {
         ArrayList var4 = newRecordList();
         var4.add(castRecord(var3));
         var4.add(var2);
         this.setSection(var1, var4);
      } else {
         ((List)var3).add(var2);
      }
   }

   private static <T extends DnsRecord> T castRecord(Object var0) {
      return (DnsRecord)var0;
   }

   private static DnsRecord checkQuestion(int var0, DnsRecord var1) {
      if (var0 == SECTION_QUESTION && !(ObjectUtil.checkNotNull(var1, "record") instanceof DnsQuestion)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("record: ");
         var2.append(var1);
         var2.append(" (expected: ");
         var2.append(StringUtil.simpleClassName(DnsQuestion.class));
         var2.append(')');
         throw new IllegalArgumentException(var2.toString());
      } else {
         return var1;
      }
   }

   private void clear(int var1) {
      Object var2 = this.sectionAt(var1);
      this.setSection(var1, (Object)null);
      if (var2 instanceof ReferenceCounted) {
         ((ReferenceCounted)var2).release();
      } else if (var2 instanceof List) {
         List var3 = (List)var2;
         if (!var3.isEmpty()) {
            Iterator var4 = var3.iterator();

            while(var4.hasNext()) {
               ReferenceCountUtil.release(var4.next());
            }
         }
      }

   }

   private int count(int var1) {
      Object var2 = this.sectionAt(var1);
      if (var2 == null) {
         return 0;
      } else {
         return var2 instanceof DnsRecord ? 1 : ((List)var2).size();
      }
   }

   private static ArrayList<DnsRecord> newRecordList() {
      return new ArrayList(2);
   }

   private <T extends DnsRecord> T recordAt(int var1) {
      Object var2 = this.sectionAt(var1);
      if (var2 == null) {
         return null;
      } else if (var2 instanceof DnsRecord) {
         return castRecord(var2);
      } else {
         List var3 = (List)var2;
         return var3.isEmpty() ? null : castRecord(var3.get(0));
      }
   }

   private <T extends DnsRecord> T recordAt(int var1, int var2) {
      Object var3 = this.sectionAt(var1);
      StringBuilder var4;
      if (var3 != null) {
         if (var3 instanceof DnsRecord) {
            if (var2 == 0) {
               return castRecord(var3);
            } else {
               var4 = new StringBuilder();
               var4.append("index: ");
               var4.append(var2);
               var4.append("' (expected: 0)");
               throw new IndexOutOfBoundsException(var4.toString());
            }
         } else {
            return castRecord(((List)var3).get(var2));
         }
      } else {
         var4 = new StringBuilder();
         var4.append("index: ");
         var4.append(var2);
         var4.append(" (expected: none)");
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   private <T extends DnsRecord> T removeRecord(int var1, int var2) {
      Object var3 = this.sectionAt(var1);
      StringBuilder var4;
      if (var3 != null) {
         if (var3 instanceof DnsRecord) {
            if (var2 == 0) {
               DnsRecord var5 = castRecord(var3);
               this.setSection(var1, (Object)null);
               return var5;
            } else {
               var4 = new StringBuilder();
               var4.append("index: ");
               var4.append(var2);
               var4.append(" (expected: 0)");
               throw new IndexOutOfBoundsException(var4.toString());
            }
         } else {
            return castRecord(((List)var3).remove(var2));
         }
      } else {
         var4 = new StringBuilder();
         var4.append("index: ");
         var4.append(var2);
         var4.append(" (expected: none)");
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   private Object sectionAt(int var1) {
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  return this.additionals;
               } else {
                  throw new Error();
               }
            } else {
               return this.authorities;
            }
         } else {
            return this.answers;
         }
      } else {
         return this.questions;
      }
   }

   private static int sectionOrdinal(DnsSection var0) {
      return ((DnsSection)ObjectUtil.checkNotNull(var0, "section")).ordinal();
   }

   private <T extends DnsRecord> T setRecord(int var1, int var2, DnsRecord var3) {
      checkQuestion(var1, var3);
      Object var4 = this.sectionAt(var1);
      StringBuilder var5;
      if (var4 != null) {
         if (var4 instanceof DnsRecord) {
            if (var2 == 0) {
               this.setSection(var1, var3);
               return castRecord(var4);
            } else {
               var5 = new StringBuilder();
               var5.append("index: ");
               var5.append(var2);
               var5.append(" (expected: 0)");
               throw new IndexOutOfBoundsException(var5.toString());
            }
         } else {
            return castRecord(((List)var4).set(var2, var3));
         }
      } else {
         var5 = new StringBuilder();
         var5.append("index: ");
         var5.append(var2);
         var5.append(" (expected: none)");
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   private void setRecord(int var1, DnsRecord var2) {
      this.clear(var1);
      this.setSection(var1, checkQuestion(var1, var2));
   }

   private void setSection(int var1, Object var2) {
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  this.additionals = var2;
               } else {
                  throw new Error();
               }
            } else {
               this.authorities = var2;
            }
         } else {
            this.answers = var2;
         }
      } else {
         this.questions = var2;
      }
   }

   public DnsMessage addRecord(DnsSection var1, int var2, DnsRecord var3) {
      this.addRecord(sectionOrdinal(var1), var2, var3);
      return this;
   }

   public DnsMessage addRecord(DnsSection var1, DnsRecord var2) {
      this.addRecord(sectionOrdinal(var1), var2);
      return this;
   }

   public DnsMessage clear() {
      for(int var1 = 0; var1 < 4; ++var1) {
         this.clear(var1);
      }

      return this;
   }

   public DnsMessage clear(DnsSection var1) {
      this.clear(sectionOrdinal(var1));
      return this;
   }

   public int count() {
      int var1 = 0;

      int var2;
      for(var2 = 0; var1 < 4; ++var1) {
         var2 += this.count(var1);
      }

      return var2;
   }

   public int count(DnsSection var1) {
      return this.count(sectionOrdinal(var1));
   }

   protected void deallocate() {
      this.clear();
      ResourceLeakTracker var1 = this.leak;
      if (var1 != null) {
         var1.close(this);
      }

   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DnsMessage)) {
         return false;
      } else {
         DnsMessage var2 = (DnsMessage)var1;
         if (this.id() != var2.id()) {
            return false;
         } else {
            if (this instanceof DnsQuery) {
               if (!(var2 instanceof DnsQuery)) {
                  return false;
               }
            } else if (var2 instanceof DnsQuery) {
               return false;
            }

            return true;
         }
      }
   }

   public int hashCode() {
      return this.id() * 31 + (this instanceof DnsQuery ^ 1);
   }

   public int id() {
      return this.id & '\uffff';
   }

   public boolean isRecursionDesired() {
      return this.recursionDesired;
   }

   public DnsOpCode opCode() {
      return this.opCode;
   }

   public <T extends DnsRecord> T recordAt(DnsSection var1) {
      return this.recordAt(sectionOrdinal(var1));
   }

   public <T extends DnsRecord> T recordAt(DnsSection var1, int var2) {
      return this.recordAt(sectionOrdinal(var1), var2);
   }

   public <T extends DnsRecord> T removeRecord(DnsSection var1, int var2) {
      return this.removeRecord(sectionOrdinal(var1), var2);
   }

   public DnsMessage retain() {
      return (DnsMessage)super.retain();
   }

   public DnsMessage retain(int var1) {
      return (DnsMessage)super.retain(var1);
   }

   public DnsMessage setId(int var1) {
      this.id = (short)var1;
      return this;
   }

   public DnsMessage setOpCode(DnsOpCode var1) {
      this.opCode = (DnsOpCode)ObjectUtil.checkNotNull(var1, "opCode");
      return this;
   }

   public DnsMessage setRecord(DnsSection var1, DnsRecord var2) {
      this.setRecord(sectionOrdinal(var1), var2);
      return this;
   }

   public <T extends DnsRecord> T setRecord(DnsSection var1, int var2, DnsRecord var3) {
      return this.setRecord(sectionOrdinal(var1), var2, var3);
   }

   public DnsMessage setRecursionDesired(boolean var1) {
      this.recursionDesired = var1;
      return this;
   }

   public DnsMessage setZ(int var1) {
      this.z = (byte)(var1 & 7);
      return this;
   }

   public DnsMessage touch() {
      return (DnsMessage)super.touch();
   }

   public DnsMessage touch(Object var1) {
      ResourceLeakTracker var2 = this.leak;
      if (var2 != null) {
         var2.record(var1);
      }

      return this;
   }

   public int z() {
      return this.z;
   }
}
