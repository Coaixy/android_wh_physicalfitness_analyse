package com.baidu.oauth.sdkbqt.view;

import android.view.View;
import android.widget.AdapterView;
import com.baidu.oauth.sdkbqt.view.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class h implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f3711a;

    public h(g gVar) {
        this.f3711a = gVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        i iVar;
        iVar = this.f3711a.b;
        g.a item = iVar.getItem(i);
        item.c.a(item);
    }
}
