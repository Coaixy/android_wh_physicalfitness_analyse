package com.huawei.openalliance.ad.ipc;

import com.huawei.hms.ads.annotation.AllApi;
import com.huawei.openalliance.ad.annotations.DataKeep;

@DataKeep
@AllApi
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class CallResult<T> {
    private int code = -1;
    private T data;
    private String msg;

    @AllApi
    public int getCode() {
        return this.code;
    }

    @AllApi
    public T getData() {
        return this.data;
    }

    @AllApi
    public String getMsg() {
        return this.msg;
    }

    @AllApi
    public void setCode(int i) {
        this.code = i;
    }

    @AllApi
    public void setData(T t) {
        this.data = t;
    }

    @AllApi
    public void setMsg(String str) {
        this.msg = str;
    }
}
