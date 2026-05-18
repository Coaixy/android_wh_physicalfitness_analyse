package com.kwad.components.core.innerEc.a;

import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    private final AtomicBoolean Po;
    private final String TAG;
    private final AtomicBoolean ru;

    public static class a {
        private static final f SE = new f(0);
    }

    public /* synthetic */ f(byte b) {
        this();
    }

    public static f rh() {
        return a.SE;
    }

    public final void eN() {
        h.rj().rl();
        this.ru.set(false);
    }

    public final void fc() {
        h.rj().rk();
        this.ru.set(true);
    }

    private f() {
        this.TAG = "AuthHintManager";
        this.ru = new AtomicBoolean();
        this.Po = new AtomicBoolean();
    }

    public final synchronized void a(final AdTemplate adTemplate, final j jVar) {
        if (!this.Po.get() && !this.ru.get()) {
            com.kwad.sdk.core.d.c.d("AuthHintManager", "startLoadAuthHintCard");
            this.Po.set(true);
            by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.a.f.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.a(adTemplate, new d() { // from class: com.kwad.components.core.innerEc.a.f.1.1
                        @Override // com.kwad.components.core.innerEc.a.d
                        public final void gf() {
                            com.kwad.sdk.core.d.c.d("AuthHintManager", "onViewClose");
                            f.this.eN();
                        }

                        @Override // com.kwad.components.core.innerEc.a.d
                        public final void oI() {
                            j jVar2 = jVar;
                            if (jVar2 != null) {
                                jVar2.oI();
                            }
                        }

                        @Override // com.kwad.components.core.innerEc.a.d
                        public final void pe() {
                            com.kwad.sdk.core.d.c.d("AuthHintManager", "onViewShow");
                            f.this.fc();
                        }

                        @Override // com.kwad.components.core.innerEc.a.d
                        public final void ra() {
                            j jVar2 = jVar;
                            if (jVar2 != null) {
                                jVar2.ra();
                            }
                        }

                        @Override // com.kwad.components.core.innerEc.a.d
                        public final void rf() {
                            j jVar2 = jVar;
                            if (jVar2 != null) {
                                jVar2.qZ();
                            }
                            f.this.ru.set(false);
                        }
                    });
                    f.this.Po.set(false);
                }
            });
            return;
        }
        com.kwad.sdk.core.d.c.d("AuthHintManager", "mLoadDisable: " + this.ru.get() + ", mLoadDisable: " + this.Po.get());
    }
}
