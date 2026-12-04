package com.example.BottomNavMenu.core.di;

import com.example.BottomNavMenu.core.network.AuthInterceptor;
import com.example.BottomNavMenu.core.security.SecurePreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class NetworkModule_ProvideAuthInterceptorFactory implements Factory<AuthInterceptor> {
  private final Provider<SecurePreferences> securePreferencesProvider;

  public NetworkModule_ProvideAuthInterceptorFactory(
      Provider<SecurePreferences> securePreferencesProvider) {
    this.securePreferencesProvider = securePreferencesProvider;
  }

  @Override
  public AuthInterceptor get() {
    return provideAuthInterceptor(securePreferencesProvider.get());
  }

  public static NetworkModule_ProvideAuthInterceptorFactory create(
      Provider<SecurePreferences> securePreferencesProvider) {
    return new NetworkModule_ProvideAuthInterceptorFactory(securePreferencesProvider);
  }

  public static AuthInterceptor provideAuthInterceptor(SecurePreferences securePreferences) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideAuthInterceptor(securePreferences));
  }
}
