package com.amap.api.col.p0003nsl;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.amap.api.col.p0003nsl.ie;
import com.amap.api.navi.R;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ij extends Dialog implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private TextView f2766a;
    private Spinner b;
    private ie c;

    public ij(Context context) {
        super(context, R.style.amap_navi_dialog_theme);
        View a2 = ib.a(context, R.layout.amap_navi_custom_dialog, null);
        setContentView(a2);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        window.setAttributes(attributes);
        this.f2766a = (TextView) a2.findViewById(R.id.network_Info);
        this.b = (Spinner) a2.findViewById(R.id.spDwon);
        TextView textView = (TextView) a2.findViewById(R.id.start);
        ((TextView) a2.findViewById(R.id.exit)).setOnClickListener(this);
        textView.setOnClickListener(this);
        ArrayList arrayList = new ArrayList();
        arrayList.add("tsapi.amap.com");
        arrayList.add("restsdk.amap.com");
        arrayList.add("dualstack-tsapi.amap.com");
        arrayList.add("dualstack-restsdk.amap.com");
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_item);
        this.b.setAdapter((SpinnerAdapter) arrayAdapter);
        setCancelable(false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (2147479622 == view.getId()) {
            cancel();
            ie ieVar = this.c;
            if (ieVar != null) {
                ieVar.a();
                return;
            }
            return;
        }
        if (2147479623 == view.getId() && this.c == null) {
            ie ieVar2 = new ie(getContext(), new ie.b() { // from class: com.amap.api.col.3nsl.ij.1
                @Override // com.amap.api.col.3nsl.ie.b
                public final void a(String str) {
                    ij.this.f2766a.append(str);
                }
            });
            this.c = ieVar2;
            ieVar2.a(this.b.getSelectedItem().toString());
        }
    }
}
