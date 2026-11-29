package com.example.BottomNavMenu.data.repository;

import com.example.BottomNavMenu.data.local.dao.SleepDao;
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
public final class SleepRepositoryImpl_Factory implements Factory<SleepRepositoryImpl> {
  private final Provider<SleepDao> sleepDaoProvider;

  public SleepRepositoryImpl_Factory(Provider<SleepDao> sleepDaoProvider) {
    this.sleepDaoProvider = sleepDaoProvider;
  }

  @Override
  public SleepRepositoryImpl get() {
    return newInstance(sleepDaoProvider.get());
  }

  public static SleepRepositoryImpl_Factory create(Provider<SleepDao> sleepDaoProvider) {
    return new SleepRepositoryImpl_Factory(sleepDaoProvider);
  }

  public static SleepRepositoryImpl newInstance(SleepDao sleepDao) {
    return new SleepRepositoryImpl(sleepDao);
  }
}
