package defpackage;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import java.util.Objects;

/* loaded from: classes2.dex */
public final /* synthetic */ class gZoDuG implements l21 {
    public final /* synthetic */ MLInfer_Ov0u16d9 AAWjF6fH;
    public final /* synthetic */ nMQlWfB ADIKda;

    public /* synthetic */ gZoDuG(nMQlWfB nmqlwfb, MLInfer_Ov0u16d9 ov0u16d9) {
        this.ADIKda = nmqlwfb;
        this.AAWjF6fH = ov0u16d9;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r1.equals("audio/eac3") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 32) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        UI_r6 = r9.HFMOOd6dn;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (UI_r6 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (UI_r6.ADIKda != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x003c, code lost:
    
        if (r1.equals("audio/ac4") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0045, code lost:
    
        if (r1.equals("audio/ac3") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if (r1.equals("audio/eac3-joc") != false) goto L29;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.l21
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean wZgCypW(Object obj) {
        dFMsijD dfmsijd;
        Spatializer spatializer;
        boolean isAvailable;
        Spatializer spatializer2;
        boolean isEnabled;
        boolean Ads_z;
        boolean isAvailable2;
        Spatializer spatializer3;
        boolean isEnabled2;
        int i;
        int i2;
        i42 i42Var = (i42) obj;
        if (!this.AAWjF6fH.efpUr) {
            return true;
        }
        nMQlWfB nmqlwfb = this.ADIKda;
        Boolean bool = nmqlwfb.ADIKda;
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        int i3 = i42Var.j8bBm6Bc;
        String str = i42Var.wZgCypW;
        if (i3 == -1 || i3 <= 2) {
            return true;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    break;
                case 187078296:
                    break;
                case 187078297:
                    break;
                case 1504578661:
                    break;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (dfmsijd = nmqlwfb.HFMOOd6dn) != null && dfmsijd.ADIKda && (spatializer = (Spatializer) dfmsijd.AAWjF6fH) != null) {
            isAvailable = spatializer.isAvailable();
            if (isAvailable && (spatializer2 = (Spatializer) nmqlwfb.HFMOOd6dn.AAWjF6fH) != null) {
                isEnabled = spatializer2.isEnabled();
                if (isEnabled) {
                    dFMsijD dfmsijd2 = nmqlwfb.HFMOOd6dn;
                    kz kzVar = nmqlwfb.pCMOplmOO;
                    Spatializer spatializer4 = (Spatializer) dfmsijd2.AAWjF6fH;
                    if (spatializer4 != null && dfmsijd2.ADIKda) {
                        isAvailable2 = spatializer4.isAvailable();
                        if (isAvailable2 && (spatializer3 = (Spatializer) dfmsijd2.AAWjF6fH) != null) {
                            isEnabled2 = spatializer3.isEnabled();
                            if (isEnabled2) {
                                int i4 = i42Var.j8bBm6Bc;
                                if (Objects.equals(str, "audio/eac3-joc")) {
                                    if (i4 == 16) {
                                        i = 12;
                                        i2 = i42Var.Nz1TwXGk;
                                        if (i2 != -1 || i4 != i) {
                                            i2 = to0.l844Z(i);
                                        }
                                        if (i2 != 0) {
                                            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(i2);
                                            int i5 = i42Var.IexGxNR;
                                            if (i5 != -1) {
                                                channelMask.setSampleRate(i5);
                                            }
                                            Spatializer spatializer5 = (Spatializer) dfmsijd2.AAWjF6fH;
                                            spatializer5.getClass();
                                            Ads_z = hz.ezDzCv6(spatializer5).canBeSpatialized(kzVar.f6rOkeW(), channelMask.build());
                                            if (!Ads_z) {
                                                return true;
                                            }
                                        }
                                    }
                                    i = i4;
                                    i2 = i42Var.Nz1TwXGk;
                                    if (i2 != -1) {
                                    }
                                    i2 = to0.l844Z(i);
                                    if (i2 != 0) {
                                    }
                                } else if (Objects.equals(str, "audio/iamf")) {
                                    if (i4 == -1) {
                                        i = 6;
                                        i2 = i42Var.Nz1TwXGk;
                                        if (i2 != -1) {
                                        }
                                        i2 = to0.l844Z(i);
                                        if (i2 != 0) {
                                        }
                                    }
                                    i = i4;
                                    i2 = i42Var.Nz1TwXGk;
                                    if (i2 != -1) {
                                    }
                                    i2 = to0.l844Z(i);
                                    if (i2 != 0) {
                                    }
                                } else {
                                    if (Objects.equals(str, "audio/ac4") && (i4 == 18 || i4 == 21)) {
                                        i = 24;
                                        i2 = i42Var.Nz1TwXGk;
                                        if (i2 != -1) {
                                        }
                                        i2 = to0.l844Z(i);
                                        if (i2 != 0) {
                                        }
                                    }
                                    i = i4;
                                    i2 = i42Var.Nz1TwXGk;
                                    if (i2 != -1) {
                                    }
                                    i2 = to0.l844Z(i);
                                    if (i2 != 0) {
                                    }
                                }
                            }
                        }
                    }
                    Ads_z = false;
                    if (!Ads_z) {
                    }
                }
            }
        }
        return false;
    }
}
