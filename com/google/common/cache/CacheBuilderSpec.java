package com.google.common.cache;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class CacheBuilderSpec {
   private static final Splitter KEYS_SPLITTER = Splitter.on(',').trimResults();
   private static final Splitter KEY_VALUE_SPLITTER = Splitter.on('=').trimResults();
   private static final ImmutableMap<String, ValueParser> VALUE_PARSERS;
   long accessExpirationDuration;
   @MonotonicNonNullDecl
   TimeUnit accessExpirationTimeUnit;
   @MonotonicNonNullDecl
   Integer concurrencyLevel;
   @MonotonicNonNullDecl
   Integer initialCapacity;
   @MonotonicNonNullDecl
   LocalCache.Strength keyStrength;
   @MonotonicNonNullDecl
   Long maximumSize;
   @MonotonicNonNullDecl
   Long maximumWeight;
   @MonotonicNonNullDecl
   Boolean recordStats;
   long refreshDuration;
   @MonotonicNonNullDecl
   TimeUnit refreshTimeUnit;
   private final String specification;
   @MonotonicNonNullDecl
   LocalCache.Strength valueStrength;
   long writeExpirationDuration;
   @MonotonicNonNullDecl
   TimeUnit writeExpirationTimeUnit;

   static {
      VALUE_PARSERS = ImmutableMap.builder().put("initialCapacity", new InitialCapacityParser()).put("maximumSize", new MaximumSizeParser()).put("maximumWeight", new MaximumWeightParser()).put("concurrencyLevel", new ConcurrencyLevelParser()).put("weakKeys", new KeyStrengthParser(LocalCache.Strength.WEAK)).put("softValues", new ValueStrengthParser(LocalCache.Strength.SOFT)).put("weakValues", new ValueStrengthParser(LocalCache.Strength.WEAK)).put("recordStats", new RecordStatsParser()).put("expireAfterAccess", new AccessDurationParser()).put("expireAfterWrite", new WriteDurationParser()).put("refreshAfterWrite", new RefreshDurationParser()).put("refreshInterval", new RefreshDurationParser()).build();
   }

   private CacheBuilderSpec(String var1) {
      this.specification = var1;
   }

   public static CacheBuilderSpec disableCaching() {
      return parse("maximumSize=0");
   }

   @NullableDecl
   private static Long durationInNanos(long var0, @NullableDecl TimeUnit var2) {
      Long var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.toNanos(var0);
      }

      return var3;
   }

   private static String format(String var0, Object... var1) {
      return String.format(Locale.ROOT, var0, var1);
   }

   public static CacheBuilderSpec parse(String var0) {
      CacheBuilderSpec var4 = new CacheBuilderSpec(var0);
      String var7;
      ValueParser var9;
      if (!var0.isEmpty()) {
         for(Iterator var5 = KEYS_SPLITTER.split(var0).iterator(); var5.hasNext(); var9.parse(var4, var7, var0)) {
            String var6 = (String)var5.next();
            ImmutableList var8 = ImmutableList.copyOf(KEY_VALUE_SPLITTER.split(var6));
            Preconditions.checkArgument(var8.isEmpty() ^ true, "blank key-value pair");
            int var1 = var8.size();
            boolean var3 = false;
            boolean var2;
            if (var1 <= 2) {
               var2 = true;
            } else {
               var2 = false;
            }

            Preconditions.checkArgument(var2, "key-value pair %s with more than one equals sign", var6);
            var7 = (String)var8.get(0);
            var9 = (ValueParser)VALUE_PARSERS.get(var7);
            var2 = var3;
            if (var9 != null) {
               var2 = true;
            }

            Preconditions.checkArgument(var2, "unknown key %s", var7);
            if (var8.size() == 1) {
               var0 = null;
            } else {
               var0 = (String)var8.get(1);
            }
         }
      }

      return var4;
   }

   public boolean equals(@NullableDecl Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CacheBuilderSpec)) {
         return false;
      } else {
         CacheBuilderSpec var3 = (CacheBuilderSpec)var1;
         if (!Objects.equal(this.initialCapacity, var3.initialCapacity) || !Objects.equal(this.maximumSize, var3.maximumSize) || !Objects.equal(this.maximumWeight, var3.maximumWeight) || !Objects.equal(this.concurrencyLevel, var3.concurrencyLevel) || !Objects.equal(this.keyStrength, var3.keyStrength) || !Objects.equal(this.valueStrength, var3.valueStrength) || !Objects.equal(this.recordStats, var3.recordStats) || !Objects.equal(durationInNanos(this.writeExpirationDuration, this.writeExpirationTimeUnit), durationInNanos(var3.writeExpirationDuration, var3.writeExpirationTimeUnit)) || !Objects.equal(durationInNanos(this.accessExpirationDuration, this.accessExpirationTimeUnit), durationInNanos(var3.accessExpirationDuration, var3.accessExpirationTimeUnit)) || !Objects.equal(durationInNanos(this.refreshDuration, this.refreshTimeUnit), durationInNanos(var3.refreshDuration, var3.refreshTimeUnit))) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      return Objects.hashCode(new Object[]{this.initialCapacity, this.maximumSize, this.maximumWeight, this.concurrencyLevel, this.keyStrength, this.valueStrength, this.recordStats, durationInNanos(this.writeExpirationDuration, this.writeExpirationTimeUnit), durationInNanos(this.accessExpirationDuration, this.accessExpirationTimeUnit), durationInNanos(this.refreshDuration, this.refreshTimeUnit)});
   }

   CacheBuilder<Object, Object> toCacheBuilder() {
      CacheBuilder var2 = CacheBuilder.newBuilder();
      Integer var3 = this.initialCapacity;
      if (var3 != null) {
         var2.initialCapacity(var3);
      }

      Long var4 = this.maximumSize;
      if (var4 != null) {
         var2.maximumSize(var4);
      }

      var4 = this.maximumWeight;
      if (var4 != null) {
         var2.maximumWeight(var4);
      }

      var3 = this.concurrencyLevel;
      if (var3 != null) {
         var2.concurrencyLevel(var3);
      }

      if (this.keyStrength != null) {
         if (null.$SwitchMap$com$google$common$cache$LocalCache$Strength[this.keyStrength.ordinal()] != 1) {
            throw new AssertionError();
         }

         var2.weakKeys();
      }

      if (this.valueStrength != null) {
         int var1 = null.$SwitchMap$com$google$common$cache$LocalCache$Strength[this.valueStrength.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               throw new AssertionError();
            }

            var2.softValues();
         } else {
            var2.weakValues();
         }
      }

      Boolean var5 = this.recordStats;
      if (var5 != null && var5) {
         var2.recordStats();
      }

      TimeUnit var6 = this.writeExpirationTimeUnit;
      if (var6 != null) {
         var2.expireAfterWrite(this.writeExpirationDuration, var6);
      }

      var6 = this.accessExpirationTimeUnit;
      if (var6 != null) {
         var2.expireAfterAccess(this.accessExpirationDuration, var6);
      }

      var6 = this.refreshTimeUnit;
      if (var6 != null) {
         var2.refreshAfterWrite(this.refreshDuration, var6);
      }

      return var2;
   }

   public String toParsableString() {
      return this.specification;
   }

   public String toString() {
      return MoreObjects.toStringHelper(this).addValue(this.toParsableString()).toString();
   }

   static class AccessDurationParser extends DurationParser {
      protected void parseDuration(CacheBuilderSpec var1, long var2, TimeUnit var4) {
         boolean var5;
         if (var1.accessExpirationTimeUnit == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "expireAfterAccess already set");
         var1.accessExpirationDuration = var2;
         var1.accessExpirationTimeUnit = var4;
      }
   }

   static class ConcurrencyLevelParser extends IntegerParser {
      protected void parseInteger(CacheBuilderSpec var1, int var2) {
         boolean var3;
         if (var1.concurrencyLevel == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3, "concurrency level was already set to ", var1.concurrencyLevel);
         var1.concurrencyLevel = var2;
      }
   }

   abstract static class DurationParser implements ValueParser {
      public void parse(CacheBuilderSpec var1, String var2, String var3) {
         boolean var5;
         if (var3 != null && !var3.isEmpty()) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "value of key %s omitted", var2);

         boolean var10001;
         char var4;
         try {
            var4 = var3.charAt(var3.length() - 1);
         } catch (NumberFormatException var13) {
            var10001 = false;
            throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
         }

         TimeUnit var6;
         if (var4 != 'd') {
            if (var4 != 'h') {
               if (var4 != 'm') {
                  if (var4 != 's') {
                     try {
                        IllegalArgumentException var14 = new IllegalArgumentException(CacheBuilderSpec.format("key %s invalid format.  was %s, must end with one of [dDhHmMsS]", var2, var3));
                        throw var14;
                     } catch (NumberFormatException var7) {
                        var10001 = false;
                        throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
                     }
                  }

                  try {
                     var6 = TimeUnit.SECONDS;
                  } catch (NumberFormatException var12) {
                     var10001 = false;
                     throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
                  }
               } else {
                  try {
                     var6 = TimeUnit.MINUTES;
                  } catch (NumberFormatException var11) {
                     var10001 = false;
                     throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
                  }
               }
            } else {
               try {
                  var6 = TimeUnit.HOURS;
               } catch (NumberFormatException var10) {
                  var10001 = false;
                  throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
               }
            }
         } else {
            try {
               var6 = TimeUnit.DAYS;
            } catch (NumberFormatException var9) {
               var10001 = false;
               throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
            }
         }

         try {
            this.parseDuration(var1, Long.parseLong(var3.substring(0, var3.length() - 1)), var6);
         } catch (NumberFormatException var8) {
            var10001 = false;
            throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
         }
      }

      protected abstract void parseDuration(CacheBuilderSpec var1, long var2, TimeUnit var4);
   }

   static class InitialCapacityParser extends IntegerParser {
      protected void parseInteger(CacheBuilderSpec var1, int var2) {
         boolean var3;
         if (var1.initialCapacity == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3, "initial capacity was already set to ", var1.initialCapacity);
         var1.initialCapacity = var2;
      }
   }

   abstract static class IntegerParser implements ValueParser {
      public void parse(CacheBuilderSpec var1, String var2, String var3) {
         boolean var4;
         if (var3 != null && !var3.isEmpty()) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "value of key %s omitted", var2);

         try {
            this.parseInteger(var1, Integer.parseInt(var3));
         } catch (NumberFormatException var5) {
            throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3), var5);
         }
      }

      protected abstract void parseInteger(CacheBuilderSpec var1, int var2);
   }

   static class KeyStrengthParser implements ValueParser {
      private final LocalCache.Strength strength;

      public KeyStrengthParser(LocalCache.Strength var1) {
         this.strength = var1;
      }

      public void parse(CacheBuilderSpec var1, String var2, @NullableDecl String var3) {
         boolean var5 = true;
         boolean var4;
         if (var3 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "key %s does not take values", var2);
         if (var1.keyStrength == null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "%s was already set to %s", var2, var1.keyStrength);
         var1.keyStrength = this.strength;
      }
   }

   abstract static class LongParser implements ValueParser {
      public void parse(CacheBuilderSpec var1, String var2, String var3) {
         boolean var4;
         if (var3 != null && !var3.isEmpty()) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "value of key %s omitted", var2);

         try {
            this.parseLong(var1, Long.parseLong(var3));
         } catch (NumberFormatException var5) {
            throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3), var5);
         }
      }

      protected abstract void parseLong(CacheBuilderSpec var1, long var2);
   }

   static class MaximumSizeParser extends LongParser {
      protected void parseLong(CacheBuilderSpec var1, long var2) {
         Long var6 = var1.maximumSize;
         boolean var5 = true;
         boolean var4;
         if (var6 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "maximum size was already set to ", var1.maximumSize);
         if (var1.maximumWeight == null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "maximum weight was already set to ", var1.maximumWeight);
         var1.maximumSize = var2;
      }
   }

   static class MaximumWeightParser extends LongParser {
      protected void parseLong(CacheBuilderSpec var1, long var2) {
         Long var6 = var1.maximumWeight;
         boolean var5 = true;
         boolean var4;
         if (var6 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "maximum weight was already set to ", var1.maximumWeight);
         if (var1.maximumSize == null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "maximum size was already set to ", var1.maximumSize);
         var1.maximumWeight = var2;
      }
   }

   static class RecordStatsParser implements ValueParser {
      public void parse(CacheBuilderSpec var1, String var2, @NullableDecl String var3) {
         boolean var5 = false;
         boolean var4;
         if (var3 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "recordStats does not take values");
         var4 = var5;
         if (var1.recordStats == null) {
            var4 = true;
         }

         Preconditions.checkArgument(var4, "recordStats already set");
         var1.recordStats = true;
      }
   }

   static class RefreshDurationParser extends DurationParser {
      protected void parseDuration(CacheBuilderSpec var1, long var2, TimeUnit var4) {
         boolean var5;
         if (var1.refreshTimeUnit == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "refreshAfterWrite already set");
         var1.refreshDuration = var2;
         var1.refreshTimeUnit = var4;
      }
   }

   private interface ValueParser {
      void parse(CacheBuilderSpec var1, String var2, @NullableDecl String var3);
   }

   static class ValueStrengthParser implements ValueParser {
      private final LocalCache.Strength strength;

      public ValueStrengthParser(LocalCache.Strength var1) {
         this.strength = var1;
      }

      public void parse(CacheBuilderSpec var1, String var2, @NullableDecl String var3) {
         boolean var5 = true;
         boolean var4;
         if (var3 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "key %s does not take values", var2);
         if (var1.valueStrength == null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "%s was already set to %s", var2, var1.valueStrength);
         var1.valueStrength = this.strength;
      }
   }

   static class WriteDurationParser extends DurationParser {
      protected void parseDuration(CacheBuilderSpec var1, long var2, TimeUnit var4) {
         boolean var5;
         if (var1.writeExpirationTimeUnit == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "expireAfterWrite already set");
         var1.writeExpirationDuration = var2;
         var1.writeExpirationTimeUnit = var4;
      }
   }
}
