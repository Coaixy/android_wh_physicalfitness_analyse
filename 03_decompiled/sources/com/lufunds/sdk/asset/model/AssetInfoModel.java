package com.lufunds.sdk.asset.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AssetInfoModel {
    public AssetInfo assetInfo;
    public ConfigData configData;
    public String openStatus;
    public String title;

    public class AssetInfo {
        public String amountTitle;
        public String btnSchema;
        public String btnText;
        public String totalAmount;
        public String yesProfit;
        public String yesProfitTitle;

        public AssetInfo() {
        }
    }

    public class ConfigData {
        public String imagePath;
        public String link;
        public String title;

        public ConfigData() {
        }
    }
}
