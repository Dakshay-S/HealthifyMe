package com.example.BottomNavMenu.core.di;

import android.content.Context;
import com.example.BottomNavMenu.core.database.HealthDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class DatabaseModule_ProvideHealthDatabaseFactory implements Factory<HealthDatabase> {
  private final Provider<Context> contextProvider;

  public DatabaseModule_ProvideHealthDatabaseFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public HealthDatabase get() {
    return provideHealthDatabase(contextProvider.get());
  }

  public static DatabaseModule_ProvideHealthDatabaseFactory create(
      Provider<Context> contextProvider) {
    return new DatabaseModule_ProvideHealthDatabaseFactory(contextProvider);
  }

  public static HealthDatabase provideHealthDatabase(Context context) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideHealthDatabase(context));
  }
}
