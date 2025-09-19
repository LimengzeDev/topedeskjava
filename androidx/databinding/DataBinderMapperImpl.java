package androidx.databinding;

public class DataBinderMapperImpl extends MergedDataBinderMapper {
   DataBinderMapperImpl() {
      this.addMapper(new com.tpln.clauncher.DataBinderMapperImpl());
   }
}
