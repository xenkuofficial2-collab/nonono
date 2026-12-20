package defpackage;

import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.Ads_io.IOException;
import java.util.NoSuchElementException;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_hLre3N implements l3RCqHWn, sQ1y4Win, B1IL0ID, Ko0TMs {
    public final /* synthetic */ int ADIKda;

    public static /* synthetic */ void ADIKda() {
        throw new FVZOGnye(false);
    }

    public static /* synthetic */ void ETXmI(String str) {
        throw new IOException(str);
    }

    public static /* synthetic */ void HFMOOd6dn(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void K9OlLG() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void LyrUgTu(Object obj, String str) {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void QVd7WzeM(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void UgSSdblux(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void l844Z(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " Net_is present but null: ") + obj);
    }

    public static /* synthetic */ void pCMOplmOO(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static /* synthetic */ void ul9uLJUM(double d) {
        throw new GWv0u("Forbidden numeric value: " + d, 6);
    }

    public static /* synthetic */ void wZgCypW(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void whjgU() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void yzolvGg() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.Ko0TMs
    public w42 AAWjF6fH(Object obj) {
        switch (this.ADIKda) {
            case 10:
                break;
            default:
                break;
        }
        return PoseTrack_RG1xsfDXV.wZgCypW(null);
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        switch (this.ADIKda) {
            case 0:
                return (ScheduledExecutorService) ExecutorsRegistrar.whjgU.get();
            case 1:
                uMhJuZ1D umhjuz1d = ExecutorsRegistrar.f6rOkeW;
                return VFS9i.ADIKda;
            case 9:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(t1Var);
            case 13:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(t1Var);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(t1Var);
        }
    }

    @Override // defpackage.sQ1y4Win
    public sLCBS f6rOkeW(Zmx3Uz2p zmx3Uz2p) {
        zmx3Uz2p.getClass();
        String str = zmx3Uz2p.AAWjF6fH;
        bRz34 brz34 = new bRz34();
        brz34.whjgU(str);
        PoseTrack_XMgOicf.pCMOplmOO(str, brz34, PoseTrack_XMgOicf.l844Z, XcKdE5p6S.VIhQS3, null);
        DataModel_eQlr9C eqlr9c = PoseTrack_XMgOicf.ul9uLJUM;
        long j = PoseTrack_uQ1bq0.f6rOkeW;
        ZSYDwg6 zSYDwg6 = ZSYDwg6.wZgCypW;
        PoseTrack_XMgOicf.pCMOplmOO(str, brz34, eqlr9c, j, zSYDwg6);
        PoseTrack_XMgOicf.pCMOplmOO(str, brz34, PoseTrack_XMgOicf.ezDzCv6, XcKdE5p6S.Je7HgT, zSYDwg6);
        PoseTrack_XMgOicf.pCMOplmOO(str, brz34, PoseTrack_XMgOicf.UgSSdblux, XcKdE5p6S.nRQYckxJL, null);
        PoseTrack_XMgOicf.pCMOplmOO(str, brz34, PoseTrack_XMgOicf.HFMOOd6dn, XcKdE5p6S.vm8bbaTX, null);
        return new sLCBS(brz34.l844Z(), McH9ous.f6rOkeW);
    }

    @Override // defpackage.B1IL0ID
    public void onFailure(Exception exc) {
    }

    public /* synthetic */ Analytics_hLre3N(int i) {
        this.ADIKda = i;
    }
}
