package com.example.BottomNavMenu.data.repository;

import com.example.BottomNavMenu.data.local.db.dao.UserStatsDao;
import com.example.BottomNavMenu.data.remote.api.ApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class UserStatsRepositoryImpl_Factory implements Factory<UserStatsRepositoryImpl> {
  private final Provider<UserStatsDao> userStatsDaoProvider;

  private final Provider<ApiService> apiServiceProvider;

  public UserStatsRepositoryImpl_Factory(Provider<UserStatsDao> userStatsDaoProvider,
      Provider<ApiService> apiServiceProvider) {
    this.userStatsDaoProvider = userStatsDaoProvider;
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public UserStatsRepositoryImpl get() {
    return newInstance(userStatsDaoProvider.get(), apiServiceProvider.get());
  }

  public static UserStatsRepositoryImpl_Factory create(Provider<UserStatsDao> userStatsDaoProvider,
      Provider<ApiService> apiServiceProvider) {
    return new UserStatsRepositoryImpl_Factory(userStatsDaoProvider, apiServiceProvider);
  }

  public static UserStatsRepositoryImpl newInstance(UserStatsDao userStatsDao,
      ApiService apiService) {
    return new UserStatsRepositoryImpl(userStatsDao, apiService);
  }
}
