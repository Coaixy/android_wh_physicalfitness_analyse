package com.tianmu.biz.bean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MockBean {

    /* renamed from: a, reason: collision with root package name */
    private Header f10369a;
    private MockData b;
    private MockLog c;

    public static class Header {

        /* renamed from: a, reason: collision with root package name */
        private boolean f10370a;

        public boolean isxTmSt() {
            return this.f10370a;
        }

        public void setxTmSt(boolean z) {
            this.f10370a = z;
        }
    }

    public static class MockData {

        /* renamed from: a, reason: collision with root package name */
        private boolean f10371a;

        public boolean isAd() {
            return this.f10371a;
        }

        public void setAd(boolean z) {
            this.f10371a = z;
        }
    }

    public static class MockLog {

        /* renamed from: a, reason: collision with root package name */
        private boolean f10372a;

        public boolean isShowImportantLog() {
            return this.f10372a;
        }

        public void setShowImportantLog(boolean z) {
            this.f10372a = z;
        }
    }

    public Header getHeader() {
        return this.f10369a;
    }

    public MockLog getLog() {
        return this.c;
    }

    public MockData getMockData() {
        return this.b;
    }

    public void setHeader(Header header) {
        this.f10369a = header;
    }

    public void setLog(MockLog mockLog) {
        this.c = mockLog;
    }

    public void setMockData(MockData mockData) {
        this.b = mockData;
    }
}
