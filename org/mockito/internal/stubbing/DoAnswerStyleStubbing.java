package org.mockito.internal.stubbing;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;

class DoAnswerStyleStubbing implements Serializable {
   private final List<Answer<?>> answers = new ArrayList();
   private Strictness stubbingStrictness;

   void clear() {
      this.answers.clear();
      this.stubbingStrictness = null;
   }

   List<Answer<?>> getAnswers() {
      return this.answers;
   }

   Strictness getStubbingStrictness() {
      return this.stubbingStrictness;
   }

   boolean isSet() {
      return this.answers.isEmpty();
   }

   void setAnswers(List<Answer<?>> var1, Strictness var2) {
      this.stubbingStrictness = var2;
      this.answers.addAll(var1);
   }
}
