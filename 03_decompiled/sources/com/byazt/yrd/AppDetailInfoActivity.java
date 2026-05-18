package com.byazt.yrd;

import android.app.Activity;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.bytedance.gromore.R;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 156, 1220})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AppDetailInfoActivity extends Activity {
    public long eb;
    public TextView ix;
    public ListView k;
    public LinearLayout l;
    public List<Pair<String, String>> mi;
    public long re;
    public ImageView st;

    @com.byazt.od.st(st = {0, 1, 156, 1344})
    /* renamed from: com.byazt.yrd.AppDetailInfoActivity$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            mi.st("lp_app_detail_click_close", AppDetailInfoActivity.this.re);
            AppDetailInfoActivity.this.finish();
        }
    }

    @com.byazt.od.st(st = {0, 1, 156, 1343})
    /* renamed from: com.byazt.yrd.AppDetailInfoActivity$2, reason: invalid class name */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            mi.st("lp_app_detail_click_download", AppDetailInfoActivity.this.re);
            com.byazt.yrd.ix.st().ix(AppDetailInfoActivity.this.re);
            com.byazt.hx.l.st((Activity) AppDetailInfoActivity.this);
            com.byazt.hx.l.st(com.byazt.yrd.ix.st().ix());
        }
    }

    @com.byazt.od.st(st = {0, 1, 156, 2361})
    public static class ix {
        public TextView ix;
        public View l;
        public TextView st;

        private ix() {
        }

        public /* synthetic */ ix(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    @com.byazt.od.st(st = {0, 1, 156, 2335})
    public class st extends BaseAdapter {
        private st() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return AppDetailInfoActivity.this.mi.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return AppDetailInfoActivity.this.mi.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ix ixVar;
            if (view == null) {
                view = View.inflate(AppDetailInfoActivity.this, R.layout.ttdownloader_item_permission, null);
                ixVar = new ix(null);
                ixVar.st = (TextView) view.findViewById(R.id.tv_permission_title);
                ixVar.ix = (TextView) view.findViewById(R.id.tv_permission_description);
                ixVar.l = view.findViewById(R.id.dash_line);
                view.setTag(ixVar);
            } else {
                ixVar = (ix) view.getTag();
            }
            ixVar.st.setText((CharSequence) ((Pair) AppDetailInfoActivity.this.mi.get(i)).first);
            ixVar.ix.setText((CharSequence) ((Pair) AppDetailInfoActivity.this.mi.get(i)).second);
            if (i == getCount() - 1) {
                ixVar.l.setVisibility(8);
            }
            return view;
        }

        public /* synthetic */ st(AppDetailInfoActivity appDetailInfoActivity, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private native void ix();

    public static native void st(Activity activity, long j);

    private native boolean st();

    @Override // android.app.Activity
    public native void onBackPressed();

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);
}
