package androidx.camera.extensions.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class VersionName {
    private static final VersionName CURRENT = new VersionName("1.3.0");
    private final Version mVersion;

    public VersionName(@NonNull String str) {
        this.mVersion = Version.parse(str);
    }

    @NonNull
    public static VersionName getCurrentVersion() {
        return CURRENT;
    }

    @NonNull
    public Version getVersion() {
        return this.mVersion;
    }

    @NonNull
    public String toVersionString() {
        return this.mVersion.toString();
    }

    public VersionName(int i, int i2, int i3, String str) {
        this.mVersion = Version.create(i, i2, i3, str);
    }
}
