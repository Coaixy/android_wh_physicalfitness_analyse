package androidx.camera.video.internal.encoder;

import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public interface TimeProvider {
    long realtimeUs();

    long uptimeUs();
}
