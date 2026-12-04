package com.example.BottomNavMenu.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class SuggestionRepositoryImpl_Factory implements Factory<SuggestionRepositoryImpl> {
  @Override
  public SuggestionRepositoryImpl get() {
    return newInstance();
  }

  public static SuggestionRepositoryImpl_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static SuggestionRepositoryImpl newInstance() {
    return new SuggestionRepositoryImpl();
  }

  private static final class InstanceHolder {
    private static final SuggestionRepositoryImpl_Factory INSTANCE = new SuggestionRepositoryImpl_Factory();
  }
}
