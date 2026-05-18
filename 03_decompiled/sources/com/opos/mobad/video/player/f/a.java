package com.opos.mobad.video.player.f;

import com.opos.mobad.cmn.service.pkginstall.c;
import com.opos.mobad.model.data.AdItemData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a implements d {

    /* renamed from: a, reason: collision with root package name */
    private c.b f9730a;

    @Override // com.opos.mobad.video.player.f.d
    public void a(c.b bVar) {
        this.f9730a = bVar;
    }

    @Override // com.opos.mobad.cmn.service.pkginstall.c.b
    public void b(AdItemData adItemData, String str) {
        c.b bVar = this.f9730a;
        if (bVar != null) {
            bVar.b(adItemData, str);
        }
    }

    @Override // com.opos.mobad.ad.b.a
    public void c() {
    }

    @Override // com.opos.mobad.cmn.service.pkginstall.c.b
    public void a(AdItemData adItemData, String str) {
        c.b bVar = this.f9730a;
        if (bVar != null) {
            bVar.a(adItemData, str);
        }
    }

    @Override // com.opos.mobad.cmn.service.pkginstall.c.b
    public void c(AdItemData adItemData, String str) {
        c.b bVar = this.f9730a;
        if (bVar != null) {
            bVar.c(adItemData, str);
        }
    }
}
