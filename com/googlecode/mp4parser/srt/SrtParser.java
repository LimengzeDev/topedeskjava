package com.googlecode.mp4parser.srt;

import com.googlecode.mp4parser.authoring.tracks.TextTrackImpl;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;

public class SrtParser {
   private static long parse(String var0) {
      return Long.parseLong(var0.split(":")[0].trim()) * 60L * 60L * 1000L + Long.parseLong(var0.split(":")[1].trim()) * 60L * 1000L + Long.parseLong(var0.split(":")[2].split(",")[0].trim()) * 1000L + Long.parseLong(var0.split(":")[2].split(",")[1].trim());
   }

   public static TextTrackImpl parse(InputStream var0) throws IOException {
      LineNumberReader var5 = new LineNumberReader(new InputStreamReader(var0, "UTF-8"));
      TextTrackImpl var6 = new TextTrackImpl();

      while(var5.readLine() != null) {
         String var7 = var5.readLine();
         String var9 = "";

         while(true) {
            String var8 = var5.readLine();
            if (var8 == null || var8.trim().equals("")) {
               long var1 = parse(var7.split("-->")[0]);
               long var3 = parse(var7.split("-->")[1]);
               var6.getSubs().add(new TextTrackImpl.Line(var1, var3, var9));
               break;
            }

            StringBuilder var10 = new StringBuilder(String.valueOf(var9));
            var10.append(var8);
            var10.append("\n");
            var9 = var10.toString();
         }
      }

      return var6;
   }
}
