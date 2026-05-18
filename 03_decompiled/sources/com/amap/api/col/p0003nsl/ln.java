package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import com.amap.api.col.p0003nsl.mo;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.help.Inputtips;
import com.amap.api.services.help.InputtipsQuery;
import com.amap.api.services.help.Tip;
import com.amap.api.services.interfaces.IInputtipsSearch;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ln implements IInputtipsSearch {

    /* renamed from: a, reason: collision with root package name */
    private Context f2856a;
    private Inputtips.InputtipsListener b;
    private Handler c;
    private InputtipsQuery d;

    public ln(Context context, Inputtips.InputtipsListener inputtipsListener) throws AMapException {
        mp a2 = mo.a(context, jn.a(false));
        if (a2.f2985a != mo.c.SuccessCode) {
            String str = a2.b;
            throw new AMapException(str, 1, str, a2.f2985a.a());
        }
        this.f2856a = context.getApplicationContext();
        this.b = inputtipsListener;
        this.c = jz.a();
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final InputtipsQuery getQuery() {
        return this.d;
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final ArrayList<Tip> requestInputtips() throws AMapException {
        return a(this.d);
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void requestInputtipsAsyn() {
        try {
            ky.a().a(new Runnable() { // from class: com.amap.api.col.3nsl.ln.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message obtainMessage = jz.a().obtainMessage();
                    obtainMessage.obj = ln.this.b;
                    obtainMessage.arg1 = 5;
                    try {
                        try {
                            ln lnVar = ln.this;
                            ArrayList<? extends Parcelable> a2 = lnVar.a(lnVar.d);
                            Bundle bundle = new Bundle();
                            bundle.putParcelableArrayList("result", a2);
                            obtainMessage.setData(bundle);
                            obtainMessage.what = 1000;
                        } catch (AMapException e) {
                            obtainMessage.what = e.getErrorCode();
                        }
                    } finally {
                        ln.this.c.sendMessage(obtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            jo.a(th, "Inputtips", "requestInputtipsAsynThrowable");
        }
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void setInputtipsListener(Inputtips.InputtipsListener inputtipsListener) {
        this.b = inputtipsListener;
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void setQuery(InputtipsQuery inputtipsQuery) {
        this.d = inputtipsQuery;
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void requestInputtips(String str, String str2) throws AMapException {
        requestInputtips(str, str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<Tip> a(InputtipsQuery inputtipsQuery) throws AMapException {
        try {
            jx.a(this.f2856a);
            if (inputtipsQuery != null) {
                if (inputtipsQuery.getKeyword() != null && !inputtipsQuery.getKeyword().equals("")) {
                    return new jv(this.f2856a, inputtipsQuery).d();
                }
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (Throwable th) {
            jo.a(th, "Inputtips", "requestInputtips");
            if (th instanceof AMapException) {
                throw th;
            }
            return null;
        }
    }

    @Override // com.amap.api.services.interfaces.IInputtipsSearch
    public final void requestInputtips(String str, String str2, String str3) throws AMapException {
        if (str != null && !str.equals("")) {
            InputtipsQuery inputtipsQuery = new InputtipsQuery(str, str2);
            this.d = inputtipsQuery;
            inputtipsQuery.setType(str3);
            requestInputtipsAsyn();
            return;
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    public ln(Context context, InputtipsQuery inputtipsQuery) {
        this.f2856a = context.getApplicationContext();
        this.d = inputtipsQuery;
        this.c = jz.a();
    }
}
