package com.example.BottomNavMenu.data.repository;

import com.example.BottomNavMenu.data.local.dao.CaloriesDao;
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
public final class CaloriesRepositoryImpl_Factory implements Factory<CaloriesRepositoryImpl> {
  private final Provider<CaloriesDao> caloriesDaoProvider;

  public CaloriesRepositoryImpl_Factory(Provider<CaloriesDao> caloriesDaoProvider) {
    this.caloriesDaoProvider = caloriesDaoProvider;
  }

  @Override
  public CaloriesRepositoryImpl get() {
    return newInstance(caloriesDaoProvider.get());
  }

  public static CaloriesRepositoryImpl_Factory create(Provider<CaloriesDao> caloriesDaoProvider) {
    return new CaloriesRepositoryImpl_Factory(caloriesDaoProvider);
  }

  public static CaloriesRepositoryImpl newInstance(CaloriesDao caloriesDao) {
    return new CaloriesRepositoryImpl(caloriesDao);
  }
}
