package com.opos.mobad.template.j;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b extends c {
    public b(int i) {
        super(i);
    }

    @Override // com.opos.mobad.template.j.a
    public void a(int i, int[] iArr) {
        if (this.e) {
            super.a(i, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onInteractionClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void b(long j, long j2) {
        if (this.e) {
            super.b(j, j2);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onResume mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void c(View view, int[] iArr) {
        if (this.e) {
            super.c(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onEndPageBtnClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void d(View view, int[] iArr) {
        if (this.e) {
            super.d(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onPermissionClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void e(View view, int[] iArr) {
        if (this.e) {
            super.e(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onPrivacyClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void f(View view, int[] iArr) {
        if (this.e) {
            super.f(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onIntroduceClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void g(View view, int[] iArr) {
        if (this.e) {
            super.g(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onBtnClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void h(View view, int[] iArr) {
        if (this.e) {
            super.h(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onExtClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void i(View view, int[] iArr) {
        if (this.e) {
            super.i(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onVideoClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void j(View view, int[] iArr) {
        if (this.e) {
            super.j(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onFeedBackClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void k(View view, int[] iArr) {
        if (this.e) {
            super.k(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onVIPClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void a(long j, long j2) {
        if (this.e) {
            super.a(j, j2);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onPause mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void b(View view, int[] iArr) {
        if (this.e) {
            super.b(view, iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onEndPageExtClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void a(View view, int i, boolean z) {
        com.opos.cmn.an.f.a.b("VideoTemplateState", "onMockEventIntercepted onViewMockEvent:" + i + ";disAllowClick:" + z);
        if (this.e) {
            super.a(view, i, z);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onMockEventIntercepted mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void b(int[] iArr) {
        if (this.e) {
            super.b(iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onShake mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void a(View view, int[] iArr, boolean z) {
        if (this.e) {
            super.a(view, iArr, z);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onSoundClick mHasStart = false");
        }
    }

    @Override // com.opos.mobad.template.j.a
    public void a(int[] iArr) {
        if (this.e) {
            super.a(iArr);
        } else {
            com.opos.cmn.an.f.a.b("VideoTemplateState", "onEndPageShake mHasStart = false");
        }
    }
}
