package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.Executor;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Wj3s2K {
    public static final jKCVpB2J f6rOkeW = new jKCVpB2J(new ADtrlR9(14));
    public static Boolean whjgU;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003c, code lost:
    
        if (r14.HFMOOd6dn(r11) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final Zmx3Uz2p zmx3Uz2p, final k9aSAXlAz k9asaxlaz, final Cx6aSDZpW cx6aSDZpW, final List list, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean Ads_z;
        boolean HFMOOd6dn;
        Object NypfFTf;
        Executor executor = (Executor) a9wpCYS.QVd7WzeM(f6rOkeW);
        if (executor == null || !whjgU(zmx3Uz2p.AAWjF6fH.length())) {
            a9wpCYS.rinpGNjq6(-517807721);
            a9wpCYS.VqSO4Lt(false);
            return;
        }
        a9wpCYS.rinpGNjq6(-518708178);
        final bf7HG bf7hg = (bf7HG) a9wpCYS.QVd7WzeM(RyRPy.LyrUgTu);
        final RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
        boolean z2 = true;
        if (((i & Token.DOT) ^ 48) > 32) {
        }
        if ((i & 48) != 32) {
            Ads_z = false;
            boolean l844Z = Ads_z | a9wpCYS.l844Z(bf7hg.ordinal()) | a9wpCYS.ADIKda(list);
            if ((((i & 14) ^ 6) > 4 || !a9wpCYS.HFMOOd6dn(zmx3Uz2p)) && (i & 6) != 4) {
                z2 = false;
            }
            HFMOOd6dn = l844Z | z2 | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.ADIKda(cx6aSDZpW);
            NypfFTf = a9wpCYS.NypfFTf();
            if (!HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                Object obj = new Runnable() { // from class: aNgmH
                    @Override // java.lang.Runnable
                    public final void run() {
                        PoseTrack_aFXv5A YjE2wtb2;
                        k9aSAXlAz k9asaxlaz2 = k9aSAXlAz.this;
                        bf7HG bf7hg2 = bf7hg;
                        Zmx3Uz2p zmx3Uz2p2 = zmx3Uz2p;
                        RIs4oPKOG rIs4oPKOG2 = rIs4oPKOG;
                        Cx6aSDZpW cx6aSDZpW2 = cx6aSDZpW;
                        Trace.beginSection("BackgroundTextMeasurement");
                        try {
                            pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                            PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                            if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                                throw new IllegalStateException("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                            }
                            try {
                                pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                                try {
                                    k9aSAXlAz K9OlLG = PoseTrack_RG1xsfDXV.K9OlLG(k9asaxlaz2, bf7hg2);
                                    List list2 = list;
                                    if (list2 == null) {
                                        list2 = iSrlW8ZYG.ADIKda;
                                    }
                                    new Graphics_VfGLH9F(zmx3Uz2p2, K9OlLG, list2, rIs4oPKOG2, cx6aSDZpW2).HFMOOd6dn();
                                    pXEiAqk.VqSO4Lt(AAWjF6fH);
                                    YjE2wtb2.LjzdkTaiR().wZgCypW();
                                    YjE2wtb2.ezDzCv6();
                                    Trace.endSection();
                                } catch (Throwable th) {
                                    pXEiAqk.VqSO4Lt(AAWjF6fH);
                                    throw th;
                                }
                            } finally {
                            }
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                };
                a9wpCYS.IlzY9q(obj);
                NypfFTf = obj;
            }
            executor.execute((Runnable) NypfFTf);
            a9wpCYS.VqSO4Lt(false);
        }
        Ads_z = true;
        boolean l844Z2 = Ads_z | a9wpCYS.l844Z(bf7hg.ordinal()) | a9wpCYS.ADIKda(list);
        if (((i & 14) ^ 6) > 4) {
        }
        z2 = false;
        HFMOOd6dn = l844Z2 | z2 | a9wpCYS.HFMOOd6dn(rIs4oPKOG) | a9wpCYS.ADIKda(cx6aSDZpW);
        NypfFTf = a9wpCYS.NypfFTf();
        if (!HFMOOd6dn) {
        }
        Object obj2 = new Runnable() { // from class: aNgmH
            @Override // java.lang.Runnable
            public final void run() {
                PoseTrack_aFXv5A YjE2wtb2;
                k9aSAXlAz k9asaxlaz2 = k9aSAXlAz.this;
                bf7HG bf7hg2 = bf7hg;
                Zmx3Uz2p zmx3Uz2p2 = zmx3Uz2p;
                RIs4oPKOG rIs4oPKOG2 = rIs4oPKOG;
                Cx6aSDZpW cx6aSDZpW2 = cx6aSDZpW;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                    PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                    if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                    }
                    try {
                        pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                        try {
                            k9aSAXlAz K9OlLG = PoseTrack_RG1xsfDXV.K9OlLG(k9asaxlaz2, bf7hg2);
                            List list2 = list;
                            if (list2 == null) {
                                list2 = iSrlW8ZYG.ADIKda;
                            }
                            new Graphics_VfGLH9F(zmx3Uz2p2, K9OlLG, list2, rIs4oPKOG2, cx6aSDZpW2).HFMOOd6dn();
                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                            YjE2wtb2.LjzdkTaiR().wZgCypW();
                            YjE2wtb2.ezDzCv6();
                            Trace.endSection();
                        } catch (Throwable th) {
                            pXEiAqk.VqSO4Lt(AAWjF6fH);
                            throw th;
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
        };
        a9wpCYS.IlzY9q(obj2);
        NypfFTf = obj2;
        executor.execute((Runnable) NypfFTf);
        a9wpCYS.VqSO4Lt(false);
    }

    public static final boolean whjgU(int i) {
        if (Build.VERSION.SDK_INT >= 28 && i >= 8 && i < 1000) {
            if (whjgU == null) {
                whjgU = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            }
            Boolean bool = whjgU;
            bool.getClass();
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
