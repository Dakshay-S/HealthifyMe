package com.example.BottomNavMenu.data.repository;

import com.example.BottomNavMenu.data.local.dao.StepsDao;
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
public final class StepsRepositoryImpl_Factory implements Factory<StepsRepositoryImpl> {
  private final Provider<StepsDao> stepsDaoProvider;

  public StepsRepositoryImpl_Factory(Provider<StepsDao> stepsDaoProvider) {
    this.stepsDaoProvider = stepsDaoProvider;
  }

  @Override
  public StepsRepositoryImpl get() {
    return newInstance(stepsDaoProvider.get());
  }

  public static StepsRepositoryImpl_Factory create(Provider<StepsDao> stepsDaoProvider) {
    return new StepsRepositoryImpl_Factory(stepsDaoProvider);
  }

  public static StepsRepositoryImpl newInstance(StepsDao stepsDao) {
    return new StepsRepositoryImpl(stepsDao);
  }
}
