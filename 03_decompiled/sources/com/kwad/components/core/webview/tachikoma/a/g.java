package com.kwad.components.core.webview.tachikoma.a;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.tachikoma.c.y;
import com.kwad.sdk.components.m;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class g implements m {
    public abstract void a(y yVar);

    public abstract void bP();

    public abstract void bQ();

    public abstract void bR();

    public abstract void bS();

    @Override // com.kwad.sdk.components.m
    public final Object call(@Nullable Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            try {
                final y yVar = new y();
                if (objArr[0] instanceof String) {
                    yVar.parseJson(new JSONObject((String) objArr[0]));
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.core.webview.tachikoma.a.g.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            if (yVar.zq()) {
                                g.this.bS();
                                return;
                            }
                            if (yVar.zs()) {
                                return;
                            }
                            if (yVar.zt()) {
                                g.this.bQ();
                                return;
                            }
                            if (yVar.zu()) {
                                g.this.bP();
                            } else if (yVar.zr()) {
                                g.this.bR();
                            } else if (yVar.isFailed()) {
                                g.this.a(yVar);
                            }
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
