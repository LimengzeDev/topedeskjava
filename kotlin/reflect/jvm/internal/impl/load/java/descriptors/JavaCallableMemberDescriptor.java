package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface JavaCallableMemberDescriptor extends CallableMemberDescriptor {
   JavaCallableMemberDescriptor enhance(KotlinType var1, List<KotlinType> var2, KotlinType var3, Pair<CallableDescriptor.UserDataKey<?>, ?> var4);
}
