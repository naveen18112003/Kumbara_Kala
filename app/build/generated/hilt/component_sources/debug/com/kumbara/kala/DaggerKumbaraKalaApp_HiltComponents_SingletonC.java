package com.kumbara.kala;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.kumbara.kala.data.local.datastore.PreferencesManager;
import com.kumbara.kala.data.local.db.KumbaraDatabase;
import com.kumbara.kala.data.local.db.dao.AnalyticsDao;
import com.kumbara.kala.data.local.db.dao.ArtisanDao;
import com.kumbara.kala.data.local.db.dao.ProductDao;
import com.kumbara.kala.data.local.db.dao.StoryCardDao;
import com.kumbara.kala.data.local.file.FileStorageManager;
import com.kumbara.kala.data.remote.api.GeminiApiService;
import com.kumbara.kala.data.repository.AiBenefitRepositoryImpl;
import com.kumbara.kala.data.repository.AnalyticsRepositoryImpl;
import com.kumbara.kala.data.repository.ArtisanRepositoryImpl;
import com.kumbara.kala.data.repository.ProductRepositoryImpl;
import com.kumbara.kala.data.repository.StoryCardRepositoryImpl;
import com.kumbara.kala.di.AppModule_ProvideFileStorageManagerFactory;
import com.kumbara.kala.di.AppModule_ProvideNetworkMonitorFactory;
import com.kumbara.kala.di.AppModule_ProvidePreferencesManagerFactory;
import com.kumbara.kala.di.DatabaseModule_ProvideAnalyticsDaoFactory;
import com.kumbara.kala.di.DatabaseModule_ProvideArtisanDaoFactory;
import com.kumbara.kala.di.DatabaseModule_ProvideDatabaseFactory;
import com.kumbara.kala.di.DatabaseModule_ProvideProductDaoFactory;
import com.kumbara.kala.di.DatabaseModule_ProvideStoryCardDaoFactory;
import com.kumbara.kala.di.NetworkModule_ProvideGeminiApiServiceFactory;
import com.kumbara.kala.di.NetworkModule_ProvideMoshiFactory;
import com.kumbara.kala.di.NetworkModule_ProvideOkHttpClientFactory;
import com.kumbara.kala.di.NetworkModule_ProvideRetrofitFactory;
import com.kumbara.kala.ui.screen.analytics.AnalyticsViewModel;
import com.kumbara.kala.ui.screen.analytics.AnalyticsViewModel_HiltModules;
import com.kumbara.kala.ui.screen.analytics.AnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.analytics.AnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.benefit.BenefitGeneratorViewModel;
import com.kumbara.kala.ui.screen.benefit.BenefitGeneratorViewModel_HiltModules;
import com.kumbara.kala.ui.screen.benefit.BenefitGeneratorViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.benefit.BenefitGeneratorViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.card.CardViewModel;
import com.kumbara.kala.ui.screen.card.CardViewModel_HiltModules;
import com.kumbara.kala.ui.screen.card.CardViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.card.CardViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.catalogue.CatalogueViewModel;
import com.kumbara.kala.ui.screen.catalogue.CatalogueViewModel_HiltModules;
import com.kumbara.kala.ui.screen.catalogue.CatalogueViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.catalogue.CatalogueViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.home.HomeViewModel;
import com.kumbara.kala.ui.screen.home.HomeViewModel_HiltModules;
import com.kumbara.kala.ui.screen.home.HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.home.HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.language.LanguageViewModel;
import com.kumbara.kala.ui.screen.language.LanguageViewModel_HiltModules;
import com.kumbara.kala.ui.screen.language.LanguageViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.language.LanguageViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.onboarding.OnboardingViewModel;
import com.kumbara.kala.ui.screen.onboarding.OnboardingViewModel_HiltModules;
import com.kumbara.kala.ui.screen.onboarding.OnboardingViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.onboarding.OnboardingViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.product.AddEditProductViewModel;
import com.kumbara.kala.ui.screen.product.AddEditProductViewModel_HiltModules;
import com.kumbara.kala.ui.screen.product.AddEditProductViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.product.AddEditProductViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.savedcards.SavedCardsViewModel;
import com.kumbara.kala.ui.screen.savedcards.SavedCardsViewModel_HiltModules;
import com.kumbara.kala.ui.screen.savedcards.SavedCardsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.savedcards.SavedCardsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.settings.SettingsViewModel;
import com.kumbara.kala.ui.screen.settings.SettingsViewModel_HiltModules;
import com.kumbara.kala.ui.screen.settings.SettingsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.settings.SettingsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.ui.screen.splash.SplashViewModel;
import com.kumbara.kala.ui.screen.splash.SplashViewModel_HiltModules;
import com.kumbara.kala.ui.screen.splash.SplashViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.kumbara.kala.ui.screen.splash.SplashViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.kumbara.kala.util.FallbackBenefits;
import com.kumbara.kala.util.ImageCompressor;
import com.kumbara.kala.util.NetworkMonitor;
import com.kumbara.kala.util.ShareUtils;
import com.kumbara.kala.util.StoryCardRenderer;
import com.squareup.moshi.Moshi;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideApplicationFactory;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DaggerKumbaraKalaApp_HiltComponents_SingletonC {
  private DaggerKumbaraKalaApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public KumbaraKalaApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements KumbaraKalaApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public KumbaraKalaApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements KumbaraKalaApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public KumbaraKalaApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements KumbaraKalaApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public KumbaraKalaApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements KumbaraKalaApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public KumbaraKalaApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements KumbaraKalaApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public KumbaraKalaApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements KumbaraKalaApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public KumbaraKalaApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements KumbaraKalaApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public KumbaraKalaApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends KumbaraKalaApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends KumbaraKalaApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends KumbaraKalaApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends KumbaraKalaApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(11).put(AddEditProductViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, AddEditProductViewModel_HiltModules.KeyModule.provide()).put(AnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, AnalyticsViewModel_HiltModules.KeyModule.provide()).put(BenefitGeneratorViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, BenefitGeneratorViewModel_HiltModules.KeyModule.provide()).put(CardViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CardViewModel_HiltModules.KeyModule.provide()).put(CatalogueViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CatalogueViewModel_HiltModules.KeyModule.provide()).put(HomeViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, HomeViewModel_HiltModules.KeyModule.provide()).put(LanguageViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, LanguageViewModel_HiltModules.KeyModule.provide()).put(OnboardingViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, OnboardingViewModel_HiltModules.KeyModule.provide()).put(SavedCardsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, SavedCardsViewModel_HiltModules.KeyModule.provide()).put(SettingsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, SettingsViewModel_HiltModules.KeyModule.provide()).put(SplashViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, SplashViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }
  }

  private static final class ViewModelCImpl extends KumbaraKalaApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AddEditProductViewModel> addEditProductViewModelProvider;

    private Provider<AnalyticsViewModel> analyticsViewModelProvider;

    private Provider<BenefitGeneratorViewModel> benefitGeneratorViewModelProvider;

    private Provider<CardViewModel> cardViewModelProvider;

    private Provider<CatalogueViewModel> catalogueViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<LanguageViewModel> languageViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<SavedCardsViewModel> savedCardsViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<SplashViewModel> splashViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.addEditProductViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.analyticsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.benefitGeneratorViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.cardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.catalogueViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.languageViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.savedCardsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.splashViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(11).put(AddEditProductViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) addEditProductViewModelProvider)).put(AnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) analyticsViewModelProvider)).put(BenefitGeneratorViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) benefitGeneratorViewModelProvider)).put(CardViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) cardViewModelProvider)).put(CatalogueViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) catalogueViewModelProvider)).put(HomeViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) homeViewModelProvider)).put(LanguageViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) languageViewModelProvider)).put(OnboardingViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) onboardingViewModelProvider)).put(SavedCardsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) savedCardsViewModelProvider)).put(SettingsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) settingsViewModelProvider)).put(SplashViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) splashViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.kumbara.kala.ui.screen.product.AddEditProductViewModel 
          return (T) new AddEditProductViewModel(ApplicationContextModule_ProvideApplicationFactory.provideApplication(singletonCImpl.applicationContextModule), singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.analyticsRepositoryImplProvider.get(), singletonCImpl.provideFileStorageManagerProvider.get(), singletonCImpl.imageCompressorProvider.get());

          case 1: // com.kumbara.kala.ui.screen.analytics.AnalyticsViewModel 
          return (T) new AnalyticsViewModel(singletonCImpl.analyticsRepositoryImplProvider.get(), singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.storyCardRepositoryImplProvider.get());

          case 2: // com.kumbara.kala.ui.screen.benefit.BenefitGeneratorViewModel 
          return (T) new BenefitGeneratorViewModel(singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.artisanRepositoryImplProvider.get(), singletonCImpl.aiBenefitRepositoryImplProvider.get(), singletonCImpl.storyCardRepositoryImplProvider.get(), singletonCImpl.analyticsRepositoryImplProvider.get(), singletonCImpl.storyCardRendererProvider.get(), singletonCImpl.provideFileStorageManagerProvider.get(), singletonCImpl.provideNetworkMonitorProvider.get(), singletonCImpl.providePreferencesManagerProvider.get());

          case 3: // com.kumbara.kala.ui.screen.card.CardViewModel 
          return (T) new CardViewModel(ApplicationContextModule_ProvideApplicationFactory.provideApplication(singletonCImpl.applicationContextModule), singletonCImpl.storyCardRepositoryImplProvider.get(), singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.analyticsRepositoryImplProvider.get(), singletonCImpl.provideFileStorageManagerProvider.get(), singletonCImpl.storyCardRendererProvider.get(), singletonCImpl.shareUtilsProvider.get(), singletonCImpl.providePreferencesManagerProvider.get());

          case 4: // com.kumbara.kala.ui.screen.catalogue.CatalogueViewModel 
          return (T) new CatalogueViewModel(singletonCImpl.productRepositoryImplProvider.get());

          case 5: // com.kumbara.kala.ui.screen.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.artisanRepositoryImplProvider.get(), singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.storyCardRepositoryImplProvider.get(), singletonCImpl.analyticsRepositoryImplProvider.get());

          case 6: // com.kumbara.kala.ui.screen.language.LanguageViewModel 
          return (T) new LanguageViewModel(singletonCImpl.providePreferencesManagerProvider.get());

          case 7: // com.kumbara.kala.ui.screen.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.artisanRepositoryImplProvider.get(), singletonCImpl.providePreferencesManagerProvider.get());

          case 8: // com.kumbara.kala.ui.screen.savedcards.SavedCardsViewModel 
          return (T) new SavedCardsViewModel(singletonCImpl.storyCardRepositoryImplProvider.get());

          case 9: // com.kumbara.kala.ui.screen.settings.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.providePreferencesManagerProvider.get(), singletonCImpl.provideFileStorageManagerProvider.get());

          case 10: // com.kumbara.kala.ui.screen.splash.SplashViewModel 
          return (T) new SplashViewModel(singletonCImpl.providePreferencesManagerProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends KumbaraKalaApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends KumbaraKalaApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends KumbaraKalaApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<KumbaraDatabase> provideDatabaseProvider;

    private Provider<ProductRepositoryImpl> productRepositoryImplProvider;

    private Provider<AnalyticsRepositoryImpl> analyticsRepositoryImplProvider;

    private Provider<FileStorageManager> provideFileStorageManagerProvider;

    private Provider<ImageCompressor> imageCompressorProvider;

    private Provider<StoryCardRepositoryImpl> storyCardRepositoryImplProvider;

    private Provider<ArtisanRepositoryImpl> artisanRepositoryImplProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Moshi> provideMoshiProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<GeminiApiService> provideGeminiApiServiceProvider;

    private Provider<PreferencesManager> providePreferencesManagerProvider;

    private Provider<FallbackBenefits> fallbackBenefitsProvider;

    private Provider<AiBenefitRepositoryImpl> aiBenefitRepositoryImplProvider;

    private Provider<StoryCardRenderer> storyCardRendererProvider;

    private Provider<NetworkMonitor> provideNetworkMonitorProvider;

    private Provider<ShareUtils> shareUtilsProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private ProductDao productDao() {
      return DatabaseModule_ProvideProductDaoFactory.provideProductDao(provideDatabaseProvider.get());
    }

    private AnalyticsDao analyticsDao() {
      return DatabaseModule_ProvideAnalyticsDaoFactory.provideAnalyticsDao(provideDatabaseProvider.get());
    }

    private StoryCardDao storyCardDao() {
      return DatabaseModule_ProvideStoryCardDaoFactory.provideStoryCardDao(provideDatabaseProvider.get());
    }

    private ArtisanDao artisanDao() {
      return DatabaseModule_ProvideArtisanDaoFactory.provideArtisanDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<KumbaraDatabase>(singletonCImpl, 1));
      this.productRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ProductRepositoryImpl>(singletonCImpl, 0));
      this.analyticsRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AnalyticsRepositoryImpl>(singletonCImpl, 2));
      this.provideFileStorageManagerProvider = DoubleCheck.provider(new SwitchingProvider<FileStorageManager>(singletonCImpl, 3));
      this.imageCompressorProvider = DoubleCheck.provider(new SwitchingProvider<ImageCompressor>(singletonCImpl, 4));
      this.storyCardRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<StoryCardRepositoryImpl>(singletonCImpl, 5));
      this.artisanRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ArtisanRepositoryImpl>(singletonCImpl, 6));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 10));
      this.provideMoshiProvider = DoubleCheck.provider(new SwitchingProvider<Moshi>(singletonCImpl, 11));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 9));
      this.provideGeminiApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<GeminiApiService>(singletonCImpl, 8));
      this.providePreferencesManagerProvider = DoubleCheck.provider(new SwitchingProvider<PreferencesManager>(singletonCImpl, 12));
      this.fallbackBenefitsProvider = DoubleCheck.provider(new SwitchingProvider<FallbackBenefits>(singletonCImpl, 13));
      this.aiBenefitRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AiBenefitRepositoryImpl>(singletonCImpl, 7));
      this.storyCardRendererProvider = DoubleCheck.provider(new SwitchingProvider<StoryCardRenderer>(singletonCImpl, 14));
      this.provideNetworkMonitorProvider = DoubleCheck.provider(new SwitchingProvider<NetworkMonitor>(singletonCImpl, 15));
      this.shareUtilsProvider = DoubleCheck.provider(new SwitchingProvider<ShareUtils>(singletonCImpl, 16));
    }

    @Override
    public void injectKumbaraKalaApp(KumbaraKalaApp kumbaraKalaApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.kumbara.kala.data.repository.ProductRepositoryImpl 
          return (T) new ProductRepositoryImpl(singletonCImpl.productDao());

          case 1: // com.kumbara.kala.data.local.db.KumbaraDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.kumbara.kala.data.repository.AnalyticsRepositoryImpl 
          return (T) new AnalyticsRepositoryImpl(singletonCImpl.analyticsDao());

          case 3: // com.kumbara.kala.data.local.file.FileStorageManager 
          return (T) AppModule_ProvideFileStorageManagerFactory.provideFileStorageManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.kumbara.kala.util.ImageCompressor 
          return (T) new ImageCompressor();

          case 5: // com.kumbara.kala.data.repository.StoryCardRepositoryImpl 
          return (T) new StoryCardRepositoryImpl(singletonCImpl.storyCardDao());

          case 6: // com.kumbara.kala.data.repository.ArtisanRepositoryImpl 
          return (T) new ArtisanRepositoryImpl(singletonCImpl.artisanDao());

          case 7: // com.kumbara.kala.data.repository.AiBenefitRepositoryImpl 
          return (T) new AiBenefitRepositoryImpl(singletonCImpl.provideGeminiApiServiceProvider.get(), singletonCImpl.providePreferencesManagerProvider.get(), singletonCImpl.fallbackBenefitsProvider.get());

          case 8: // com.kumbara.kala.data.remote.api.GeminiApiService 
          return (T) NetworkModule_ProvideGeminiApiServiceFactory.provideGeminiApiService(singletonCImpl.provideRetrofitProvider.get());

          case 9: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideMoshiProvider.get());

          case 10: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient();

          case 11: // com.squareup.moshi.Moshi 
          return (T) NetworkModule_ProvideMoshiFactory.provideMoshi();

          case 12: // com.kumbara.kala.data.local.datastore.PreferencesManager 
          return (T) AppModule_ProvidePreferencesManagerFactory.providePreferencesManager(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 13: // com.kumbara.kala.util.FallbackBenefits 
          return (T) new FallbackBenefits();

          case 14: // com.kumbara.kala.util.StoryCardRenderer 
          return (T) new StoryCardRenderer();

          case 15: // com.kumbara.kala.util.NetworkMonitor 
          return (T) AppModule_ProvideNetworkMonitorFactory.provideNetworkMonitor(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 16: // com.kumbara.kala.util.ShareUtils 
          return (T) new ShareUtils();

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
