package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ObjectDescriptorFactory {
   protected static Map<Integer, Map<Integer, Class<? extends BaseDescriptor>>> descriptorRegistry = new HashMap();
   protected static Logger log = Logger.getLogger(ObjectDescriptorFactory.class.getName());

   static {
      HashSet var3 = new HashSet();
      var3.add(DecoderSpecificInfo.class);
      var3.add(SLConfigDescriptor.class);
      var3.add(BaseDescriptor.class);
      var3.add(ExtensionDescriptor.class);
      var3.add(ObjectDescriptorBase.class);
      var3.add(ProfileLevelIndicationDescriptor.class);
      var3.add(AudioSpecificConfig.class);
      var3.add(ExtensionProfileLevelDescriptor.class);
      var3.add(ESDescriptor.class);
      var3.add(DecoderConfigDescriptor.class);
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         Class var7 = (Class)var5.next();
         Descriptor var8 = (Descriptor)var7.getAnnotation(Descriptor.class);
         int[] var6 = var8.tags();
         int var1 = var8.objectTypeIndication();
         Map var4 = (Map)descriptorRegistry.get(var1);
         Object var9 = var4;
         if (var4 == null) {
            var9 = new HashMap();
         }

         int var2 = var6.length;

         for(int var0 = 0; var0 < var2; ++var0) {
            ((Map)var9).put(var6[var0], var7);
         }

         descriptorRegistry.put(var1, var9);
      }

   }

   public static BaseDescriptor createFrom(int var0, ByteBuffer var1) throws IOException {
      int var2 = IsoTypeReader.readUInt8(var1);
      Map var4 = (Map)descriptorRegistry.get(var0);
      Map var3 = var4;
      if (var4 == null) {
         var3 = (Map)descriptorRegistry.get(-1);
      }

      Class var10 = (Class)var3.get(var2);
      Object var11;
      if (var10 != null && !var10.isInterface() && !Modifier.isAbstract(var10.getModifiers())) {
         try {
            var11 = (BaseDescriptor)var10.newInstance();
         } catch (Exception var7) {
            Logger var12 = log;
            Level var8 = Level.SEVERE;
            StringBuilder var13 = new StringBuilder("Couldn't instantiate BaseDescriptor class ");
            var13.append(var10);
            var13.append(" for objectTypeIndication ");
            var13.append(var0);
            var13.append(" and tag ");
            var13.append(var2);
            var12.log(var8, var13.toString(), var7);
            throw new RuntimeException(var7);
         }
      } else {
         Logger var5 = log;
         StringBuilder var9 = new StringBuilder("No ObjectDescriptor found for objectTypeIndication ");
         var9.append(Integer.toHexString(var0));
         var9.append(" and tag ");
         var9.append(Integer.toHexString(var2));
         var9.append(" found: ");
         var9.append(var10);
         var5.warning(var9.toString());
         var11 = new UnknownDescriptor();
      }

      ((BaseDescriptor)var11).parse(var2, var1);
      return (BaseDescriptor)var11;
   }
}
