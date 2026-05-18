package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Quirk;

@RequiresApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class CrashWhenOnDisableTooSoon implements Quirk {
    public static boolean load() {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG");
    }
}
