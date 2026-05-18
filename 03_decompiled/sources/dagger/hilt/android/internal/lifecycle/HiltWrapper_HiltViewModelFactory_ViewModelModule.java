package dagger.hilt.android.internal.lifecycle;

import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.internal.lifecycle.HiltViewModelFactory;
import dagger.hilt.codegen.OriginatingElement;

@OriginatingElement(topLevelClass = HiltViewModelFactory.class)
@Module(includes = {HiltViewModelFactory.ViewModelModule.class})
@InstallIn({ViewModelComponent.class})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HiltWrapper_HiltViewModelFactory_ViewModelModule {
}
