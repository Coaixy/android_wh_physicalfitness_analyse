package com.bytedance.sdk.openadsdk.core.activity.base;

import android.os.Bundle;
import android.view.View;
import com.byazt.hd.ax;
import com.byazt.jm.eb;
import com.byazt.ka.TTScrollView;
import com.byazt.r.l;
import com.byazt.sq.NativeVideoTsView;
import com.byazt.sq.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTVideoScrollWebPageActivity extends TTVideoWebPageActivity {
    private TTScrollView yq;

    @Override // com.byazt.ar.BaseLandingPageActivity, com.byazt.ar.BaseThemeActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TTScrollView tTScrollView = (TTScrollView) findViewById(2114387873);
        this.yq = tTScrollView;
        tTScrollView.setListener(new TTScrollView.st() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity.1
            @Override // com.byazt.ka.TTScrollView.st
            public void st(boolean z) {
                try {
                    l lVar = ((TTVideoWebPageActivity) TTVideoScrollWebPageActivity.this).j;
                    if (lVar != null && (lVar instanceof k)) {
                        if (!z || lVar.g()) {
                            ((TTVideoWebPageActivity) TTVideoScrollWebPageActivity.this).j.re();
                        } else {
                            ((k) ((TTVideoWebPageActivity) TTVideoScrollWebPageActivity.this).j).re(false);
                        }
                    }
                } catch (Throwable th) {
                    ax.l("TTVideoScrollWebPageActivity", "onCreate isShow error", th);
                }
            }
        });
        l lVar = ((TTVideoWebPageActivity) this).j;
        if (lVar != null) {
            lVar.k(false);
        }
        NativeVideoTsView nativeVideoTsView = ((TTVideoWebPageActivity) this).by;
        if (nativeVideoTsView != null) {
            nativeVideoTsView.setVideoAdInteractionListener(new l.InterfaceC0262l() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity.2
                @Override // com.byazt.r.l.InterfaceC0262l
                public void q_() {
                    l lVar2;
                    if (TTVideoScrollWebPageActivity.this.yq == null || TTVideoScrollWebPageActivity.this.yq.st() || (lVar2 = ((TTVideoWebPageActivity) TTVideoScrollWebPageActivity.this).j) == null) {
                        return;
                    }
                    lVar2.mi();
                }

                @Override // com.byazt.r.l.InterfaceC0262l
                public void r_() {
                }

                @Override // com.byazt.r.l.InterfaceC0262l
                public void s_() {
                }

                @Override // com.byazt.r.l.InterfaceC0262l
                public void st(long j, long j2) {
                }

                @Override // com.byazt.r.l.InterfaceC0262l
                public void t_() {
                }
            });
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        super.setContentView(eb.j(this));
    }
}
