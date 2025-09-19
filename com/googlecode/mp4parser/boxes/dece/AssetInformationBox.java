package com.googlecode.mp4parser.boxes.dece;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AssetInformationBox extends AbstractFullBox {
   static final boolean $assertionsDisabled = false;
   public static final String TYPE = "ainf";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   String apid = "";
   String profileVersion = "0000";

   static {
      ajc$preClinit();
   }

   public AssetInformationBox() {
      super("ainf");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AssetInformationBox.java", AssetInformationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getApid", "com.googlecode.mp4parser.boxes.dece.AssetInformationBox", "", "", "", "java.lang.String"), 131);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setApid", "com.googlecode.mp4parser.boxes.dece.AssetInformationBox", "java.lang.String", "apid", "", "void"), 135);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getProfileVersion", "com.googlecode.mp4parser.boxes.dece.AssetInformationBox", "", "", "", "java.lang.String"), 139);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setProfileVersion", "com.googlecode.mp4parser.boxes.dece.AssetInformationBox", "java.lang.String", "profileVersion", "", "void"), 143);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.profileVersion = IsoTypeReader.readString(var1, 4);
      this.apid = IsoTypeReader.readString(var1);
   }

   public String getApid() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.apid;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      if (this.getVersion() == 0) {
         var1.put(Utf8.convert(this.profileVersion), 0, 4);
         var1.put(Utf8.convert(this.apid));
         var1.put((byte)0);
      } else {
         StringBuilder var2 = new StringBuilder("Unknown ainf version ");
         var2.append(this.getVersion());
         throw new RuntimeException(var2.toString());
      }
   }

   protected long getContentSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.apid) + 9);
   }

   public String getProfileVersion() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.profileVersion;
   }

   @DoNotParseDetail
   public boolean isHidden() {
      return (this.getFlags() & 1) == 1;
   }

   public void setApid(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.apid = var1;
   }

   @DoNotParseDetail
   public void setHidden(boolean var1) {
      int var2 = this.getFlags();
      if (this.isHidden() ^ var1) {
         if (var1) {
            this.setFlags(var2 | 1);
         } else {
            this.setFlags(16777214 & var2);
         }
      }

   }

   public void setProfileVersion(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.profileVersion = var1;
   }

   public static class Entry {
      public String assetId;
      public String namespace;
      public String profileLevelIdc;

      public Entry(String var1, String var2, String var3) {
         this.namespace = var1;
         this.profileLevelIdc = var2;
         this.assetId = var3;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            if (!this.assetId.equals(var2.assetId)) {
               return false;
            } else if (!this.namespace.equals(var2.namespace)) {
               return false;
            } else {
               return this.profileLevelIdc.equals(var2.profileLevelIdc);
            }
         } else {
            return false;
         }
      }

      public int getSize() {
         return Utf8.utf8StringLengthInBytes(this.namespace) + 3 + Utf8.utf8StringLengthInBytes(this.profileLevelIdc) + Utf8.utf8StringLengthInBytes(this.assetId);
      }

      public int hashCode() {
         return (this.namespace.hashCode() * 31 + this.profileLevelIdc.hashCode()) * 31 + this.assetId.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("{namespace='");
         var1.append(this.namespace);
         var1.append('\'');
         var1.append(", profileLevelIdc='");
         var1.append(this.profileLevelIdc);
         var1.append('\'');
         var1.append(", assetId='");
         var1.append(this.assetId);
         var1.append('\'');
         var1.append('}');
         return var1.toString();
      }
   }
}
