package dagger.hilt.android.migration;

import android.app.Application;
import androidx.annotation.NonNull;
import dagger.hilt.android.internal.migration.HasCustomInject;
import dagger.hilt.internal.Preconditions;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CustomInjection {
    private CustomInjection() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void inject(@NonNull Application app) {
        Preconditions.checkNotNull(app);
        Preconditions.checkArgument(app instanceof HasCustomInject, "'%s' is not a custom inject application. Check that you have annotated the application with both @HiltAndroidApp and @CustomInject.", app.getClass());
        ((HasCustomInject) app).customInject();
    }
}
