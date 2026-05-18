package com.acse.ottn;

import android.annotation.SuppressLint;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.RequiresApi;
import com.acse.ottn.n0;
import com.acse.ottn.service.ShopHelperService;
import java.io.ObjectStreamException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class s4 {
    public static s4 b = null;
    public static String c = "VideoSoftwareUtil";
    public static CountDownTimer d;

    /* renamed from: a, reason: collision with root package name */
    public List<String> f2164a;

    public class a implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityNodeInfo f2165a;

        public a(AccessibilityNodeInfo accessibilityNodeInfo) {
            this.f2165a = accessibilityNodeInfo;
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
        }

        @Override // com.acse.ottn.n0.d
        @RequiresApi(api = 16)
        public void a(long j) {
            CountDownTimer countDownTimer;
            s4.this.f2164a = new ArrayList();
            s4.this.a(this.f2165a);
            s4 s4Var = s4.this;
            if (!s4Var.a(s4Var.f2164a) || (countDownTimer = s4.d) == null) {
                return;
            }
            countDownTimer.cancel();
            s4.d = null;
        }
    }

    public static s4 a() {
        if (b == null) {
            synchronized (s4.class) {
                try {
                    if (b == null) {
                        b = new s4();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public final Object b() throws ObjectStreamException {
        return b;
    }

    @RequiresApi(api = 16)
    public void a(ShopHelperService shopHelperService) {
        CountDownTimer a2 = n0.a().a(3500, 1000, new a(shopHelperService.getRootInActiveWindow()));
        d = a2;
        a2.start();
    }

    @SuppressLint({"NewApi"})
    public void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo != null && accessibilityNodeInfo.getChildCount() == 0) {
            if (accessibilityNodeInfo.getText() != null) {
                String trim = accessibilityNodeInfo.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                this.f2164a.add(trim);
                return;
            }
            return;
        }
        if (accessibilityNodeInfo != null) {
            for (int i = 0; i < accessibilityNodeInfo.getChildCount(); i++) {
                if (accessibilityNodeInfo.getChild(i) != null) {
                    a(accessibilityNodeInfo.getChild(i));
                }
            }
        }
    }

    public boolean a(List<String> list) {
        if (list != null && list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).trim().equals("合计:")) {
                    h2.a(c, "合计:" + i);
                    int i2 = i + 1;
                    if (list.size() <= i2) {
                        return false;
                    }
                    if (list.get(i2).trim().length() > 0) {
                        h2.a(c, "合计:" + list.get(i2));
                        return true;
                    }
                }
            }
            return false;
        }
        h2.a(c, "lists = null");
        return false;
    }
}
