package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Descriptor(
   tags = {3}
)
public class ESDescriptor extends BaseDescriptor {
   private static Logger log = Logger.getLogger(ESDescriptor.class.getName());
   int URLFlag;
   int URLLength = 0;
   String URLString;
   DecoderConfigDescriptor decoderConfigDescriptor;
   int dependsOnEsId;
   int esId;
   int oCREsId;
   int oCRstreamFlag;
   List<BaseDescriptor> otherDescriptors = new ArrayList();
   int remoteODFlag;
   SLConfigDescriptor slConfigDescriptor;
   int streamDependenceFlag;
   int streamPriority;

   public ESDescriptor() {
      this.tag = 3;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ESDescriptor var3 = (ESDescriptor)var1;
         if (this.URLFlag != var3.URLFlag) {
            return false;
         } else if (this.URLLength != var3.URLLength) {
            return false;
         } else if (this.dependsOnEsId != var3.dependsOnEsId) {
            return false;
         } else if (this.esId != var3.esId) {
            return false;
         } else if (this.oCREsId != var3.oCREsId) {
            return false;
         } else if (this.oCRstreamFlag != var3.oCRstreamFlag) {
            return false;
         } else if (this.remoteODFlag != var3.remoteODFlag) {
            return false;
         } else if (this.streamDependenceFlag != var3.streamDependenceFlag) {
            return false;
         } else if (this.streamPriority != var3.streamPriority) {
            return false;
         } else {
            label81: {
               String var2 = this.URLString;
               if (var2 != null) {
                  if (var2.equals(var3.URLString)) {
                     break label81;
                  }
               } else if (var3.URLString == null) {
                  break label81;
               }

               return false;
            }

            DecoderConfigDescriptor var5 = this.decoderConfigDescriptor;
            if (var5 != null) {
               if (!var5.equals(var3.decoderConfigDescriptor)) {
                  return false;
               }
            } else if (var3.decoderConfigDescriptor != null) {
               return false;
            }

            List var6 = this.otherDescriptors;
            if (var6 != null) {
               if (!var6.equals(var3.otherDescriptors)) {
                  return false;
               }
            } else if (var3.otherDescriptors != null) {
               return false;
            }

            SLConfigDescriptor var7 = this.slConfigDescriptor;
            SLConfigDescriptor var4 = var3.slConfigDescriptor;
            if (var7 != null) {
               if (!var7.equals(var4)) {
                  return false;
               }
            } else if (var4 != null) {
               return false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   int getContentSize() {
      int var2;
      if (this.streamDependenceFlag > 0) {
         var2 = 5;
      } else {
         var2 = 3;
      }

      int var1 = var2;
      if (this.URLFlag > 0) {
         var1 = var2 + this.URLLength + 1;
      }

      var2 = var1;
      if (this.oCRstreamFlag > 0) {
         var2 = var1 + 2;
      }

      int var3 = this.decoderConfigDescriptor.getSize();
      var1 = this.slConfigDescriptor.getSize();
      if (this.otherDescriptors.size() <= 0) {
         return var2 + var3 + var1;
      } else {
         throw new RuntimeException(" Doesn't handle other descriptors yet");
      }
   }

   public DecoderConfigDescriptor getDecoderConfigDescriptor() {
      return this.decoderConfigDescriptor;
   }

   public int getDependsOnEsId() {
      return this.dependsOnEsId;
   }

   public int getEsId() {
      return this.esId;
   }

   public List<BaseDescriptor> getOtherDescriptors() {
      return this.otherDescriptors;
   }

   public int getRemoteODFlag() {
      return this.remoteODFlag;
   }

   public SLConfigDescriptor getSlConfigDescriptor() {
      return this.slConfigDescriptor;
   }

   public int getStreamDependenceFlag() {
      return this.streamDependenceFlag;
   }

   public int getStreamPriority() {
      return this.streamPriority;
   }

   public int getURLFlag() {
      return this.URLFlag;
   }

   public int getURLLength() {
      return this.URLLength;
   }

   public String getURLString() {
      return this.URLString;
   }

   public int getoCREsId() {
      return this.oCREsId;
   }

   public int getoCRstreamFlag() {
      return this.oCRstreamFlag;
   }

   public int hashCode() {
      int var8 = this.esId;
      int var7 = this.streamDependenceFlag;
      int var10 = this.URLFlag;
      int var6 = this.oCRstreamFlag;
      int var5 = this.streamPriority;
      int var9 = this.URLLength;
      String var14 = this.URLString;
      int var4 = 0;
      int var1;
      if (var14 != null) {
         var1 = var14.hashCode();
      } else {
         var1 = 0;
      }

      int var12 = this.remoteODFlag;
      int var13 = this.dependsOnEsId;
      int var11 = this.oCREsId;
      DecoderConfigDescriptor var15 = this.decoderConfigDescriptor;
      int var2;
      if (var15 != null) {
         var2 = var15.hashCode();
      } else {
         var2 = 0;
      }

      SLConfigDescriptor var16 = this.slConfigDescriptor;
      int var3;
      if (var16 != null) {
         var3 = var16.hashCode();
      } else {
         var3 = 0;
      }

      List var17 = this.otherDescriptors;
      if (var17 != null) {
         var4 = var17.hashCode();
      }

      return (((((((((((var8 * 31 + var7) * 31 + var10) * 31 + var6) * 31 + var5) * 31 + var9) * 31 + var1) * 31 + var12) * 31 + var13) * 31 + var11) * 31 + var2) * 31 + var3) * 31 + var4;
   }

   public void parseDetail(ByteBuffer var1) throws IOException {
      this.esId = IsoTypeReader.readUInt16(var1);
      int var2 = IsoTypeReader.readUInt8(var1);
      int var3 = var2 >>> 7;
      this.streamDependenceFlag = var3;
      this.URLFlag = var2 >>> 6 & 1;
      this.oCRstreamFlag = var2 >>> 5 & 1;
      this.streamPriority = var2 & 31;
      if (var3 == 1) {
         this.dependsOnEsId = IsoTypeReader.readUInt16(var1);
      }

      if (this.URLFlag == 1) {
         var2 = IsoTypeReader.readUInt8(var1);
         this.URLLength = var2;
         this.URLString = IsoTypeReader.readString(var1, var2);
      }

      if (this.oCRstreamFlag == 1) {
         this.oCREsId = IsoTypeReader.readUInt16(var1);
      }

      while(var1.remaining() > 1) {
         BaseDescriptor var4 = ObjectDescriptorFactory.createFrom(-1, var1);
         if (var4 instanceof DecoderConfigDescriptor) {
            this.decoderConfigDescriptor = (DecoderConfigDescriptor)var4;
         } else if (var4 instanceof SLConfigDescriptor) {
            this.slConfigDescriptor = (SLConfigDescriptor)var4;
         } else {
            this.otherDescriptors.add(var4);
         }
      }

   }

   public ByteBuffer serialize() {
      ByteBuffer var1 = ByteBuffer.wrap(new byte[this.getSize()]);
      IsoTypeWriter.writeUInt8(var1, 3);
      this.writeSize(var1, this.getContentSize());
      IsoTypeWriter.writeUInt16(var1, this.esId);
      IsoTypeWriter.writeUInt8(var1, this.streamDependenceFlag << 7 | this.URLFlag << 6 | this.oCRstreamFlag << 5 | this.streamPriority & 31);
      if (this.streamDependenceFlag > 0) {
         IsoTypeWriter.writeUInt16(var1, this.dependsOnEsId);
      }

      if (this.URLFlag > 0) {
         IsoTypeWriter.writeUInt8(var1, this.URLLength);
         IsoTypeWriter.writeUtf8String(var1, this.URLString);
      }

      if (this.oCRstreamFlag > 0) {
         IsoTypeWriter.writeUInt16(var1, this.oCREsId);
      }

      ByteBuffer var3 = this.decoderConfigDescriptor.serialize();
      ByteBuffer var2 = this.slConfigDescriptor.serialize();
      var1.put(var3.array());
      var1.put(var2.array());
      return var1;
   }

   public void setDecoderConfigDescriptor(DecoderConfigDescriptor var1) {
      this.decoderConfigDescriptor = var1;
   }

   public void setDependsOnEsId(int var1) {
      this.dependsOnEsId = var1;
   }

   public void setEsId(int var1) {
      this.esId = var1;
   }

   public void setRemoteODFlag(int var1) {
      this.remoteODFlag = var1;
   }

   public void setSlConfigDescriptor(SLConfigDescriptor var1) {
      this.slConfigDescriptor = var1;
   }

   public void setStreamDependenceFlag(int var1) {
      this.streamDependenceFlag = var1;
   }

   public void setStreamPriority(int var1) {
      this.streamPriority = var1;
   }

   public void setURLFlag(int var1) {
      this.URLFlag = var1;
   }

   public void setURLLength(int var1) {
      this.URLLength = var1;
   }

   public void setURLString(String var1) {
      this.URLString = var1;
   }

   public void setoCREsId(int var1) {
      this.oCREsId = var1;
   }

   public void setoCRstreamFlag(int var1) {
      this.oCRstreamFlag = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ESDescriptor");
      var1.append("{esId=");
      var1.append(this.esId);
      var1.append(", streamDependenceFlag=");
      var1.append(this.streamDependenceFlag);
      var1.append(", URLFlag=");
      var1.append(this.URLFlag);
      var1.append(", oCRstreamFlag=");
      var1.append(this.oCRstreamFlag);
      var1.append(", streamPriority=");
      var1.append(this.streamPriority);
      var1.append(", URLLength=");
      var1.append(this.URLLength);
      var1.append(", URLString='");
      var1.append(this.URLString);
      var1.append('\'');
      var1.append(", remoteODFlag=");
      var1.append(this.remoteODFlag);
      var1.append(", dependsOnEsId=");
      var1.append(this.dependsOnEsId);
      var1.append(", oCREsId=");
      var1.append(this.oCREsId);
      var1.append(", decoderConfigDescriptor=");
      var1.append(this.decoderConfigDescriptor);
      var1.append(", slConfigDescriptor=");
      var1.append(this.slConfigDescriptor);
      var1.append('}');
      return var1.toString();
   }
}
