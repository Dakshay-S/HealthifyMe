package com.example.BottomNavMenu.core.di;

import com.example.BottomNavMenu.core.network.NetworkInterceptor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class NetworkModule_ProvideNetworkInterceptorFactory implements Factory<NetworkInterceptor> {
  @Override
  public NetworkInterceptor get() {
    return provideNetworkInterceptor();
  }

  public static NetworkModule_ProvideNetworkInterceptorFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static NetworkInterceptor provideNetworkInterceptor() {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideNetworkInterceptor());
  }

  private static final class InstanceHolder {
    private static final NetworkModule_ProvideNetworkInterceptorFactory INSTANCE = new NetworkModule_ProvideNetworkInterceptorFactory();
  }
}
