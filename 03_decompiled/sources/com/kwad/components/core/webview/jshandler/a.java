package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.sdk.core.webview.c.a {
    private b aoK;

    @KsJson
    /* renamed from: com.kwad.components.core.webview.jshandler.a$a, reason: collision with other inner class name */
    public static class C0741a extends com.kwad.sdk.core.response.a.a {
        public String ON;
        public String aoN;
        public String aoO;
    }

    public interface b {
        void c(C0741a c0741a);
    }

    @KsJson
    public static class c extends com.kwad.sdk.core.response.a.a {
        public int aoP;
        public long aoQ;
        public boolean aoR;
        public int errorCode;
    }

    public a(b bVar) {
        this.aoK = bVar;
    }

    private void b(final C0741a c0741a) {
        by.postOnUiThread(new com.kwad.sdk.utils.bi() { // from class: com.kwad.components.core.webview.jshandler.a.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (a.this.aoK != null) {
                    a.this.aoK.c(c0741a);
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "adOutCallback";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        try {
            C0741a c0741a = new C0741a();
            c0741a.parseJson(new JSONObject(str));
            b(c0741a);
        } catch (Throwable unused) {
        }
    }
}
