package com.hihonor.dlinstall.ability.base;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.hihonor.dlinstall.ipc.m;
import com.hihonor.dlinstall.ipc.o;
import com.hihonor.dlinstall.page.a;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class AbstractAbility<T, R> extends m.b<T> implements m.a<T> {
    public m.c<ResponseData<R>> mResult;
    public WeakReference<Context> mWrfContext;

    public AbstractAbility(Context context, T t, long j) {
        super(t, j);
        this.mResult = new m.c<>();
        this.mWrfContext = new WeakReference<>(context);
        this.action = initAction();
        this.command = tag();
    }

    private void executeAbility(o oVar, T t) {
        Bundle buildRequestBundle;
        if (!onPreExecute() || (buildRequestBundle = buildRequestBundle()) == null) {
            return;
        }
        try {
            Context context = this.mWrfContext.get();
            if (context != null) {
                buildRequestBundle.putString("key_caller_package_name", context.getPackageName());
            }
            buildRequestBundle.putLong("key_sdk_version", 14L);
            oVar.a(commandFlag(), buildRequestBundle);
        } catch (RemoteException e) {
            a.b(logTag(), "onSuccessAction exception, e is: " + e.getMessage());
        }
    }

    private m.a<T> initAction() {
        return new m.a<T>() { // from class: com.hihonor.dlinstall.ability.base.AbstractAbility.1
            @Override // com.hihonor.dlinstall.ipc.m.a
            public void onErrorAction(T t, int i, String str) {
                AbstractAbility.this.onErrorAction(t, i, str);
            }

            @Override // com.hihonor.dlinstall.ipc.m.a
            public void onSuccessAction(o oVar, T t) {
                AbstractAbility.this.onSuccessAction(oVar, t);
            }

            @Override // com.hihonor.dlinstall.ipc.m.a
            public void onTimeoutAction(T t) {
                AbstractAbility.this.onTimeoutAction(t);
            }
        };
    }

    public abstract Bundle buildRequestBundle();

    public abstract int commandFlag();

    public String commandStr() {
        return "";
    }

    public ResponseData<R> getExecuteAbilityResponse() {
        try {
            return this.mResult.a(10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            a.b(logTag(), "getExecuteAbilityResult exception, message:" + e.getMessage());
            return null;
        }
    }

    public R getExecuteAbilityResult() {
        try {
            return this.mResult.a(10000L, TimeUnit.MILLISECONDS).data;
        } catch (Exception e) {
            a.b(logTag(), "getExecuteAbilityResult exception, message:" + e.getMessage());
            return null;
        }
    }

    public String logTag() {
        return "[" + tag() + "]";
    }

    @Override // com.hihonor.dlinstall.ipc.m.a
    @Deprecated
    public void onErrorAction(T t, int i, String str) {
        R r = (R) new ResponseData(null, i, str);
        m.c<ResponseData<R>> cVar = this.mResult;
        cVar.f5046a = r;
        cVar.b.run();
        a.b(logTag(), "onErrorAction: data is " + t + ",code is " + i + ",message is " + str);
    }

    public boolean onPreExecute() {
        return true;
    }

    @Override // com.hihonor.dlinstall.ipc.m.a
    @Deprecated
    public void onSuccessAction(o oVar, T t) {
        executeAbility(oVar, t);
    }

    @Override // com.hihonor.dlinstall.ipc.m.a
    @Deprecated
    public void onTimeoutAction(T t) {
        String str = "process " + tag() + " timeout";
        R r = (R) new ResponseData(null, -1, str);
        m.c<ResponseData<R>> cVar = this.mResult;
        cVar.f5046a = r;
        cVar.b.run();
        a.b(logTag(), str);
    }

    public String tag() {
        String commandStr = commandStr();
        return TextUtils.isEmpty(commandStr) ? String.valueOf(commandFlag()) : commandStr;
    }
}
