package com.mp4parser.iso14496.part12;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.Mp4Arrays;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TrackReferenceTypeBox extends AbstractBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   long[] trackIds = new long[0];

   static {
      ajc$preClinit();
   }

   public TrackReferenceTypeBox(String var1) {
      super(var1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TrackReferenceTypeBox.java", TrackReferenceTypeBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTrackIds", "com.mp4parser.iso14496.part12.TrackReferenceTypeBox", "", "", "", "[J"), 58);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTrackIds", "com.mp4parser.iso14496.part12.TrackReferenceTypeBox", "[J", "trackIds", "", "void"), 62);
   }

   protected void _parseDetails(ByteBuffer var1) {
      while(var1.remaining() >= 4) {
         this.trackIds = Mp4Arrays.copyOfAndAppend(this.trackIds, IsoTypeReader.readUInt32(var1));
      }

   }

   protected void getContent(ByteBuffer var1) {
      long[] var4 = this.trackIds;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         IsoTypeWriter.writeUInt32(var1, var4[var2]);
      }

   }

   protected long getContentSize() {
      return (long)(this.trackIds.length * 4);
   }

   public long[] getTrackIds() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.trackIds;
   }

   public void setTrackIds(long[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.trackIds = var1;
   }
}
