package com.bumptech.glide.mocks;

import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestOptions;
import org.mockito.Mockito;

public final class MockGlideBuilders {
   private MockGlideBuilders() {
   }

   public static <T extends RequestOptions> T mockGlideOptions(Class<T> var0) {
      return (RequestOptions)Mockito.mock(var0, new AnswerSelf());
   }

   public static <T, Y extends RequestBuilder<T>> Y mockGlideRequest(Class<?> var0) {
      return (RequestBuilder)Mockito.mock(var0, new AnswerSelf());
   }

   public static <T> RequestBuilder<T> mockRequestBuilder() {
      return mockGlideRequest(RequestBuilder.class);
   }

   public static RequestOptions mockRequestOptions() {
      return mockGlideOptions(RequestOptions.class);
   }
}
