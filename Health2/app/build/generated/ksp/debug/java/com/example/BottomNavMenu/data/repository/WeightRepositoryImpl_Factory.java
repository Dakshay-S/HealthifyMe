package com.example.BottomNavMenu.data.repository;

import com.example.BottomNavMenu.data.local.dao.WeightDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class WeightRepositoryImpl_Factory implements Factory<WeightRepositoryImpl> {
  private final Provider<WeightDao> weightDaoProvider;

  public WeightRepositoryImpl_Factory(Provider<WeightDao> weightDaoProvider) {
    this.weightDaoProvider = weightDaoProvider;
  }

  @Override
  public WeightRepositoryImpl get() {
    return newInstance(weightDaoProvider.get());
  }

  public static WeightRepositoryImpl_Factory create(Provider<WeightDao> weightDaoProvider) {
    return new WeightRepositoryImpl_Factory(weightDaoProvider);
  }

  public static WeightRepositoryImpl newInstance(WeightDao weightDao) {
    return new WeightRepositoryImpl(weightDao);
  }
}
