package androidx.camera.camera2.internal;

import android.media.CamcorderProfile;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
interface CamcorderProfileHelper {
    CamcorderProfile get(int i, int i2);

    boolean hasProfile(int i, int i2);
}
