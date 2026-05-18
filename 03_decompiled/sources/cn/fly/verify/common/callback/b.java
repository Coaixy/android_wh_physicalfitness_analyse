package cn.fly.verify.common.callback;

import cn.fly.verify.common.exception.VerifyException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public interface b<T> {
    void onFailure(VerifyException verifyException);

    void onSuccess(T t);
}
