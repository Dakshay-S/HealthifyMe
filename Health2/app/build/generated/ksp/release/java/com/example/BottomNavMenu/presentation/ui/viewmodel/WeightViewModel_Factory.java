package com.example.BottomNavMenu.presentation.ui.viewmodel;

import com.example.BottomNavMenu.domain.usecase.WeightGainUseCase;
import com.example.BottomNavMenu.domain.usecase.WeightLossUseCase;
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
public final class WeightViewModel_Factory implements Factory<WeightViewModel> {
  private final Provider<WeightGainUseCase> weightGainUseCaseProvider;

  private final Provider<WeightLossUseCase> weightLossUseCaseProvider;

  public WeightViewModel_Factory(Provider<WeightGainUseCase> weightGainUseCaseProvider,
      Provider<WeightLossUseCase> weightLossUseCaseProvider) {
    this.weightGainUseCaseProvider = weightGainUseCaseProvider;
    this.weightLossUseCaseProvider = weightLossUseCaseProvider;
  }

  @Override
  public WeightViewModel get() {
    return newInstance(weightGainUseCaseProvider.get(), weightLossUseCaseProvider.get());
  }

  public static WeightViewModel_Factory create(
      Provider<WeightGainUseCase> weightGainUseCaseProvider,
      Provider<WeightLossUseCase> weightLossUseCaseProvider) {
    return new WeightViewModel_Factory(weightGainUseCaseProvider, weightLossUseCaseProvider);
  }

  public static WeightViewModel newInstance(WeightGainUseCase weightGainUseCase,
      WeightLossUseCase weightLossUseCase) {
    return new WeightViewModel(weightGainUseCase, weightLossUseCase);
  }
}
