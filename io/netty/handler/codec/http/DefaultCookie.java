package io.netty.handler.codec.http;

import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

@Deprecated
public class DefaultCookie extends io.netty.handler.codec.http.cookie.DefaultCookie implements Cookie {
   private String comment;
   private String commentUrl;
   private boolean discard;
   private Set<Integer> ports;
   private Set<Integer> unmodifiablePorts;
   private int version;

   public DefaultCookie(String var1, String var2) {
      super(var1, var2);
      Set var3 = Collections.emptySet();
      this.ports = var3;
      this.unmodifiablePorts = var3;
   }

   @Deprecated
   public String comment() {
      return this.comment;
   }

   @Deprecated
   public String commentUrl() {
      return this.commentUrl;
   }

   @Deprecated
   public String getComment() {
      return this.comment();
   }

   @Deprecated
   public String getCommentUrl() {
      return this.commentUrl();
   }

   @Deprecated
   public String getDomain() {
      return this.domain();
   }

   @Deprecated
   public long getMaxAge() {
      return this.maxAge();
   }

   @Deprecated
   public String getName() {
      return this.name();
   }

   @Deprecated
   public String getPath() {
      return this.path();
   }

   @Deprecated
   public Set<Integer> getPorts() {
      return this.ports();
   }

   @Deprecated
   public String getValue() {
      return this.value();
   }

   @Deprecated
   public int getVersion() {
      return this.version();
   }

   @Deprecated
   public boolean isDiscard() {
      return this.discard;
   }

   @Deprecated
   public Set<Integer> ports() {
      if (this.unmodifiablePorts == null) {
         this.unmodifiablePorts = Collections.unmodifiableSet(this.ports);
      }

      return this.unmodifiablePorts;
   }

   @Deprecated
   public void setComment(String var1) {
      this.comment = this.validateValue("comment", var1);
   }

   @Deprecated
   public void setCommentUrl(String var1) {
      this.commentUrl = this.validateValue("commentUrl", var1);
   }

   @Deprecated
   public void setDiscard(boolean var1) {
      this.discard = var1;
   }

   @Deprecated
   public void setPorts(Iterable<Integer> var1) {
      TreeSet var3 = new TreeSet();
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         int var2 = (Integer)var4.next();
         if (var2 <= 0 || var2 > 65535) {
            StringBuilder var5 = new StringBuilder();
            var5.append("port out of range: ");
            var5.append(var2);
            throw new IllegalArgumentException(var5.toString());
         }

         var3.add(var2);
      }

      if (var3.isEmpty()) {
         Set var6 = Collections.emptySet();
         this.ports = var6;
         this.unmodifiablePorts = var6;
      } else {
         this.ports = var3;
         this.unmodifiablePorts = null;
      }

   }

   @Deprecated
   public void setPorts(int... var1) {
      Objects.requireNonNull(var1, "ports");
      int[] var5 = (int[])var1.clone();
      if (var5.length == 0) {
         Set var8 = Collections.emptySet();
         this.ports = var8;
         this.unmodifiablePorts = var8;
      } else {
         TreeSet var6 = new TreeSet();
         int var3 = var5.length;
         int var2 = 0;

         while(true) {
            if (var2 >= var3) {
               this.ports = var6;
               this.unmodifiablePorts = null;
               break;
            }

            int var4 = var5[var2];
            if (var4 <= 0 || var4 > 65535) {
               StringBuilder var7 = new StringBuilder();
               var7.append("port out of range: ");
               var7.append(var4);
               throw new IllegalArgumentException(var7.toString());
            }

            var6.add(var4);
            ++var2;
         }
      }

   }

   @Deprecated
   public void setVersion(int var1) {
      this.version = var1;
   }

   @Deprecated
   public int version() {
      return this.version;
   }
}
