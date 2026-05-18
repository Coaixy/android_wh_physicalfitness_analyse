package com.zjwh.android_wh_physicalfitness.mvi.auth;

import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizeBean;
import com.zjwh.android_wh_physicalfitness.entity.authorize.AuthorizePreBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AuthorizeContract {

    public interface IPresenter {
        void getPreAuthorizeInfo(String appKey);

        void goAuthorize(String appKey, String code);
    }

    public interface IView {
        void authorizeError();

        void authorizeSuccess(AuthorizeBean bean);

        void getPreAuthorizeInfoError();

        void getPreAuthorizeInfoSuccess(AuthorizePreBean bean);
    }
}
