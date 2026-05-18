package com.hihonor.dlinstall.ipc;

import android.os.Bundle;
import android.text.TextUtils;
import com.hihonor.dlinstall.AppShelfStatus;
import com.hihonor.dlinstall.ipc.m;
import com.hihonor.dlinstall.ipc.p;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e extends p.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m.c f5037a;
    public final /* synthetic */ m b;

    public e(m mVar, m.c cVar) {
        this.b = mVar;
        this.f5037a = cVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [R, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [R, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v6, types: [R, java.util.ArrayList] */
    @Override // com.hihonor.dlinstall.ipc.p
    public void onQueryResult(Bundle bundle) {
        m mVar = this.b;
        m.c cVar = this.f5037a;
        mVar.getClass();
        if (bundle == null) {
            cVar.f5046a = new ArrayList();
            cVar.b.run();
            return;
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("key_app_shelf_status_list");
        if (parcelableArrayList == null || parcelableArrayList.size() == 0) {
            cVar.f5046a = new ArrayList();
            cVar.b.run();
            return;
        }
        ?? arrayList = new ArrayList();
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            Bundle bundle2 = (Bundle) it.next();
            String string = bundle2.getString("key_package_name");
            if (!TextUtils.isEmpty(string)) {
                boolean z = bundle2.getBoolean("key_is_online");
                boolean z2 = bundle2.getBoolean("key_is_online_max_version");
                ArrayList<String> stringArrayList = bundle2.getStringArrayList("key_supported_country_list");
                if (stringArrayList == null || stringArrayList.size() == 0) {
                    stringArrayList = new ArrayList<>();
                }
                arrayList.add(new AppShelfStatus(string, z, z2, stringArrayList));
            }
        }
        cVar.f5046a = arrayList;
        cVar.b.run();
    }
}
