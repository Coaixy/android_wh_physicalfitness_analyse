package com.kwad.components.core.emotion;

import android.app.Application;
import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.f;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.network.l;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static void a(final Application application) {
        new l<b, EmotionPackageResponse>() { // from class: com.kwad.components.core.emotion.a.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.l
            @NonNull
            /* renamed from: ar, reason: merged with bridge method [inline-methods] */
            public EmotionPackageResponse parseData(String str) {
                EmotionPackageResponse emotionPackageResponse = new EmotionPackageResponse();
                emotionPackageResponse.parseJson(new JSONObject(str));
                f.b(application, emotionPackageResponse.getFullJson());
                return emotionPackageResponse;
            }

            @NonNull
            private static b qA() {
                return new b();
            }

            @Override // com.kwad.sdk.core.network.a
            @NonNull
            public final /* synthetic */ com.kwad.sdk.core.network.f createRequest() {
                return qA();
            }
        }.request(new g<b, EmotionPackageResponse>() { // from class: com.kwad.components.core.emotion.a.2
            @Override // com.kwad.sdk.core.network.g
            public final /* bridge */ /* synthetic */ void onError(@NonNull b bVar, int i, String str) {
            }

            @Override // com.kwad.sdk.core.network.g
            public final /* bridge */ /* synthetic */ void onStartRequest(@NonNull b bVar) {
            }

            @Override // com.kwad.sdk.core.network.g
            public final /* bridge */ /* synthetic */ void onSuccess(@NonNull b bVar, @NonNull EmotionPackageResponse emotionPackageResponse) {
            }
        });
    }
}
