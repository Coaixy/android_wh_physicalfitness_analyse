package com.life.humanaction.staisport.algorithms;

import com.life.humanaction.staisport.interfaces.IAlgorithmManager;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import com.life.humanaction.staisport.sdk.IAlgorithm;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AlgorithmManager {
    public static final int INTERMEDIATE = 2;
    public static final int JUNIOR = 1;
    public static final int PRIMARY = 0;
    private static final double viersion = 1.2d;
    private final IAlgorithmManager algorithmManager;

    public AlgorithmManager() {
        this(0);
    }

    private IAlgorithmManager getAlgorithmManger(int i) {
        return i != 0 ? i != 2 ? new JuniorAlgorithmMangerImpl() : new IntermediateAlgorithmMangerImpl() : new PrimaryAlgorithmManagerImpl();
    }

    public IAlgorithm getAlgorithm(AiSportEnum aiSportEnum) {
        return this.algorithmManager.getAlgorithm(aiSportEnum);
    }

    public AlgorithmManager(int i) {
        this.algorithmManager = getAlgorithmManger(i);
    }
}
