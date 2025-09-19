package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public abstract class InitialObjectDescriptor extends ObjectDescriptorBase {
   int audioProfileLevelIndication;
   List<ESDescriptor> esDescriptors = new ArrayList();
   List<ExtensionDescriptor> extensionDescriptors = new ArrayList();
   int graphicsProfileLevelIndication;
   int includeInlineProfileLevelFlag;
   int oDProfileLevelIndication;
   private int objectDescriptorId;
   int sceneProfileLevelIndication;
   List<BaseDescriptor> unknownDescriptors = new ArrayList();
   int urlFlag;
   int urlLength;
   String urlString;
   int visualProfileLevelIndication;

   public void parseDetail(ByteBuffer var1) throws IOException {
      int var2 = IsoTypeReader.readUInt16(var1);
      this.objectDescriptorId = ('\uffc0' & var2) >> 6;
      this.urlFlag = (var2 & 63) >> 5;
      this.includeInlineProfileLevelFlag = (var2 & 31) >> 4;
      int var3 = this.getSize() - 2;
      if (this.urlFlag == 1) {
         var2 = IsoTypeReader.readUInt8(var1);
         this.urlLength = var2;
         this.urlString = IsoTypeReader.readString(var1, var2);
         var2 = var3 - (this.urlLength + 1);
      } else {
         this.oDProfileLevelIndication = IsoTypeReader.readUInt8(var1);
         this.sceneProfileLevelIndication = IsoTypeReader.readUInt8(var1);
         this.audioProfileLevelIndication = IsoTypeReader.readUInt8(var1);
         this.visualProfileLevelIndication = IsoTypeReader.readUInt8(var1);
         this.graphicsProfileLevelIndication = IsoTypeReader.readUInt8(var1);
         var3 -= 5;
         var2 = var3;
         if (var3 > 2) {
            BaseDescriptor var4 = ObjectDescriptorFactory.createFrom(-1, var1);
            var2 = var3 - var4.getSize();
            if (var4 instanceof ESDescriptor) {
               this.esDescriptors.add((ESDescriptor)var4);
            } else {
               this.unknownDescriptors.add(var4);
            }
         }
      }

      if (var2 > 2) {
         BaseDescriptor var5 = ObjectDescriptorFactory.createFrom(-1, var1);
         if (var5 instanceof ExtensionDescriptor) {
            this.extensionDescriptors.add((ExtensionDescriptor)var5);
         } else {
            this.unknownDescriptors.add(var5);
         }
      }

   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("InitialObjectDescriptor");
      var1.append("{objectDescriptorId=");
      var1.append(this.objectDescriptorId);
      var1.append(", urlFlag=");
      var1.append(this.urlFlag);
      var1.append(", includeInlineProfileLevelFlag=");
      var1.append(this.includeInlineProfileLevelFlag);
      var1.append(", urlLength=");
      var1.append(this.urlLength);
      var1.append(", urlString='");
      var1.append(this.urlString);
      var1.append('\'');
      var1.append(", oDProfileLevelIndication=");
      var1.append(this.oDProfileLevelIndication);
      var1.append(", sceneProfileLevelIndication=");
      var1.append(this.sceneProfileLevelIndication);
      var1.append(", audioProfileLevelIndication=");
      var1.append(this.audioProfileLevelIndication);
      var1.append(", visualProfileLevelIndication=");
      var1.append(this.visualProfileLevelIndication);
      var1.append(", graphicsProfileLevelIndication=");
      var1.append(this.graphicsProfileLevelIndication);
      var1.append(", esDescriptors=");
      var1.append(this.esDescriptors);
      var1.append(", extensionDescriptors=");
      var1.append(this.extensionDescriptors);
      var1.append(", unknownDescriptors=");
      var1.append(this.unknownDescriptors);
      var1.append('}');
      return var1.toString();
   }
}
