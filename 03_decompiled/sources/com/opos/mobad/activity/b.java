package com.opos.mobad.activity;

import android.os.RemoteException;
import com.opos.mobad.t.a;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b extends a.AbstractBinderC0973a {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.t.a f7923a;

    public b(com.opos.mobad.t.a aVar) {
        this.f7923a = aVar;
    }

    @Override // com.opos.mobad.t.a
    public void a() throws RemoteException {
        com.opos.mobad.t.a aVar = this.f7923a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void b() {
        this.f7923a = null;
    }

    @Override // com.opos.mobad.t.a
    public void a(com.opos.mobad.t.b bVar) throws RemoteException {
        com.opos.mobad.t.a aVar = this.f7923a;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    @Override // com.opos.mobad.t.a
    public void a(Map map) throws RemoteException {
        com.opos.mobad.t.a aVar = this.f7923a;
        if (aVar != null) {
            aVar.a(map);
        }
    }
}
