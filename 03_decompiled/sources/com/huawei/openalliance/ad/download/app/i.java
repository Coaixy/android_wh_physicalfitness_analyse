package com.huawei.openalliance.ad.download.app;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.huawei.hms.ads.base.R;
import com.huawei.openalliance.ad.inter.data.PermissionEntity;
import com.huawei.openalliance.ad.utils.ag;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class i extends BaseAdapter {
    private static final int Code = 2;
    private List<PermissionEntity> I;
    private Context V;
    private LayoutInflater Z;

    public static class a {
        TextView Code;

        public a(View view) {
            this.Code = (TextView) view.findViewById(R.id.hiad_permissions_dialog_child_tv);
        }
    }

    public static class b {
        TextView Code;

        public b(View view) {
            this.Code = (TextView) view.findViewById(R.id.hiad_permissions_dialog_parent_tv);
        }
    }

    public i(Context context, List<PermissionEntity> list) {
        this.V = context;
        this.I = list;
        this.Z = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (ag.Code(this.I)) {
            return 0;
        }
        return this.I.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (ag.Code(this.I)) {
            return null;
        }
        return this.I.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        if (ag.Code(this.I)) {
            return 0L;
        }
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        if (ag.Code(this.I) || this.I.get(i) == null) {
            return 0;
        }
        return this.I.get(i).V();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        r8.setText(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L17;
     */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            java.util.List<com.huawei.openalliance.ad.inter.data.PermissionEntity> r0 = r5.I
            java.lang.Object r0 = r0.get(r6)
            com.huawei.openalliance.ad.inter.data.PermissionEntity r0 = (com.huawei.openalliance.ad.inter.data.PermissionEntity) r0
            int r1 = r5.getItemViewType(r6)
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L44
            r4 = 1
            if (r1 == r4) goto L15
            goto L6e
        L15:
            if (r7 != 0) goto L28
            android.view.LayoutInflater r7 = r5.Z
            int r1 = com.huawei.hms.ads.base.R.layout.hiad_permission_dialog_child_item
            android.view.View r7 = r7.inflate(r1, r8, r2)
            com.huawei.openalliance.ad.download.app.i$a r8 = new com.huawei.openalliance.ad.download.app.i$a
            r8.<init>(r7)
            r7.setTag(r8)
            goto L2e
        L28:
            java.lang.Object r8 = r7.getTag()
            com.huawei.openalliance.ad.download.app.i$a r8 = (com.huawei.openalliance.ad.download.app.i.a) r8
        L2e:
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.Code()
            goto L36
        L35:
            r0 = r3
        L36:
            android.widget.TextView r8 = r8.Code
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L3f
            goto L40
        L3f:
            r3 = r0
        L40:
            r8.setText(r3)
            goto L6e
        L44:
            if (r7 != 0) goto L57
            android.view.LayoutInflater r7 = r5.Z
            int r1 = com.huawei.hms.ads.base.R.layout.hiad_permission_dialog_parent_item
            android.view.View r7 = r7.inflate(r1, r8, r2)
            com.huawei.openalliance.ad.download.app.i$b r8 = new com.huawei.openalliance.ad.download.app.i$b
            r8.<init>(r7)
            r7.setTag(r8)
            goto L5d
        L57:
            java.lang.Object r8 = r7.getTag()
            com.huawei.openalliance.ad.download.app.i$b r8 = (com.huawei.openalliance.ad.download.app.i.b) r8
        L5d:
            if (r0 == 0) goto L64
            java.lang.String r0 = r0.Code()
            goto L65
        L64:
            r0 = r3
        L65:
            android.widget.TextView r8 = r8.Code
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L3f
            goto L40
        L6e:
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r8, r6}
            java.lang.String r8 = "AppPermissionsDialog"
            java.lang.String r0 = "getView, time:%s, position:%s"
            com.huawei.hms.ads.fh.Code(r8, r0, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.openalliance.ad.download.app.i.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return false;
    }
}
