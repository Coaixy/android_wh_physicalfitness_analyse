package com.kwad.components.core.request.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.request.j;
import com.kwad.sdk.commercial.convert.e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    @NonNull
    public final ImpInfo aaO;

    @NonNull
    public final com.kwad.components.core.request.c ajf;

    @Nullable
    public j ajg;

    @Nullable
    public List<String> ajh;
    public boolean aji;
    public boolean ajj;

    @Nullable
    public c ajk;
    private String ajl;

    /* renamed from: com.kwad.components.core.request.model.a$a, reason: collision with other inner class name */
    public static class C0736a {
        public ImpInfo aaO;
        public com.kwad.components.core.request.c ajf;
        public boolean aji;
        public boolean ajj;
        public j ajm;

        public final C0736a a(@NonNull com.kwad.components.core.request.c cVar) {
            this.ajf = cVar;
            return this;
        }

        public final C0736a aY(boolean z) {
            this.aji = true;
            return this;
        }

        public final C0736a aZ(boolean z) {
            this.ajj = z;
            return this;
        }

        public final C0736a e(ImpInfo impInfo) {
            this.aaO = impInfo;
            return this;
        }

        public final a wc() {
            if (com.kwad.components.ad.f.a.oF.booleanValue() && (this.aaO == null || this.ajf == null)) {
                throw new IllegalStateException("AdRequestParams build Illegal");
            }
            return new a(this, (byte) 0);
        }

        public final C0736a a(j jVar) {
            this.ajm = jVar;
            return this;
        }
    }

    public /* synthetic */ a(C0736a c0736a, byte b) {
        this(c0736a);
    }

    public static void a(@NonNull a aVar, AdResultData adResultData, boolean z) {
        e.a(aVar.aaO.adScene, aVar.wb(), adResultData.getAdSource());
        if (adResultData.isAdResultDataEmpty()) {
            aVar.ajf.a(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg, z);
        } else {
            aVar.ajf.a(adResultData, z);
        }
    }

    public final void bg(String str) {
        this.ajl = str;
    }

    public final int getAdNum() {
        SceneImpl sceneImpl = this.aaO.adScene;
        if (sceneImpl != null) {
            return sceneImpl.getAdNum();
        }
        return 1;
    }

    public final int getAdStyle() {
        SceneImpl sceneImpl = this.aaO.adScene;
        if (sceneImpl != null) {
            return sceneImpl.adStyle;
        }
        return 0;
    }

    public final long getPosId() {
        SceneImpl sceneImpl = this.aaO.adScene;
        if (sceneImpl != null) {
            return sceneImpl.getPosId();
        }
        return -1L;
    }

    @Nullable
    public final j wa() {
        return this.ajg;
    }

    public final String wb() {
        return !TextUtils.isEmpty(this.ajl) ? this.ajl : "network_only";
    }

    private a(C0736a c0736a) {
        this.aaO = c0736a.aaO;
        this.ajf = c0736a.ajf;
        this.aji = c0736a.aji;
        this.ajj = c0736a.ajj;
        this.ajg = c0736a.ajm;
    }

    public static void a(@NonNull a aVar, int i, String str, boolean z) {
        aVar.ajf.a(i, str, z);
        e.a(aVar.getAdStyle(), i, str, aVar.wb());
    }
}
