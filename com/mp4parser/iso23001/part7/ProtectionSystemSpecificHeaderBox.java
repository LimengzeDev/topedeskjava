package com.mp4parser.iso23001.part7;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.UUIDConverter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class ProtectionSystemSpecificHeaderBox extends AbstractFullBox {
   static final boolean $assertionsDisabled = false;
   public static byte[] OMA2_SYSTEM_ID;
   public static byte[] PLAYREADY_SYSTEM_ID;
   public static final String TYPE = "pssh";
   public static byte[] WIDEVINE;
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   byte[] content;
   List<UUID> keyIds = new ArrayList();
   byte[] systemId;

   static {
      ajc$preClinit();
      OMA2_SYSTEM_ID = UUIDConverter.convert(UUID.fromString("A2B55680-6F43-11E0-9A3F-0002A5D5C51B"));
      WIDEVINE = UUIDConverter.convert(UUID.fromString("edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"));
      PLAYREADY_SYSTEM_ID = UUIDConverter.convert(UUID.fromString("9A04F079-9840-4286-AB92-E65BE0885F95"));
   }

   public ProtectionSystemSpecificHeaderBox() {
      super("pssh");
   }

   public ProtectionSystemSpecificHeaderBox(byte[] var1, byte[] var2) {
      super("pssh");
      this.content = var2;
      this.systemId = var1;
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("ProtectionSystemSpecificHeaderBox.java", ProtectionSystemSpecificHeaderBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getKeyIds", "com.mp4parser.iso23001.part7.ProtectionSystemSpecificHeaderBox", "", "", "", "java.util.List"), 50);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setKeyIds", "com.mp4parser.iso23001.part7.ProtectionSystemSpecificHeaderBox", "java.util.List", "keyIds", "", "void"), 54);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSystemId", "com.mp4parser.iso23001.part7.ProtectionSystemSpecificHeaderBox", "", "", "", "[B"), 61);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSystemId", "com.mp4parser.iso23001.part7.ProtectionSystemSpecificHeaderBox", "[B", "systemId", "", "void"), 65);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getContent", "com.mp4parser.iso23001.part7.ProtectionSystemSpecificHeaderBox", "", "", "", "[B"), 70);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setContent", "com.mp4parser.iso23001.part7.ProtectionSystemSpecificHeaderBox", "[B", "content", "", "void"), 74);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      byte[] var3 = new byte[16];
      this.systemId = var3;
      var1.get(var3);
      if (this.getVersion() > 0) {
         for(int var2 = CastUtils.l2i(IsoTypeReader.readUInt32(var1)); var2 > 0; --var2) {
            var3 = new byte[16];
            var1.get(var3);
            this.keyIds.add(UUIDConverter.convert(var3));
         }
      }

      IsoTypeReader.readUInt32(var1);
      var3 = new byte[var1.remaining()];
      this.content = var3;
      var1.get(var3);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.put(this.systemId, 0, 16);
      if (this.getVersion() > 0) {
         IsoTypeWriter.writeUInt32(var1, (long)this.keyIds.size());
         Iterator var2 = this.keyIds.iterator();

         while(var2.hasNext()) {
            var1.put(UUIDConverter.convert((UUID)var2.next()));
         }
      }

      IsoTypeWriter.writeUInt32(var1, (long)this.content.length);
      var1.put(this.content);
   }

   public byte[] getContent() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.content;
   }

   protected long getContentSize() {
      long var3 = (long)(this.content.length + 24);
      long var1 = var3;
      if (this.getVersion() > 0) {
         var1 = var3 + 4L + (long)(this.keyIds.size() * 16);
      }

      return var1;
   }

   public List<UUID> getKeyIds() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.keyIds;
   }

   public byte[] getSystemId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.systemId;
   }

   public void setContent(byte[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.content = var1;
   }

   public void setKeyIds(List<UUID> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.keyIds = var1;
   }

   public void setSystemId(byte[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.systemId = var1;
   }
}
