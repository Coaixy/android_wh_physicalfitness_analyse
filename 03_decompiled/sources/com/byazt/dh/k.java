package com.byazt.dh;

@com.byazt.od.st(st = {0, 1, 1991, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static void st(com.byazt.ucq.st stVar, String str) {
        com.byazt.orw.ix.ix("TMe_reward", "RewardUtils  ".concat(String.valueOf(str)));
        if (stVar == null) {
            com.byazt.orw.ix.ix("TMe_reward", "rewardItem is null ");
            return;
        }
        com.byazt.orw.ix.ix("TMe_reward", "rewardItem.getRewardName " + stVar.l());
        com.byazt.orw.ix.ix("TMe_reward", "rewardItem.getAmount " + stVar.ix());
        com.byazt.orw.ix.ix("TMe_reward", "rewardItem.getCustomData() " + stVar.k());
        com.byazt.orw.ix.ix("TMe_reward", "rewardItem.rewardVerify() " + stVar.st());
    }
}
