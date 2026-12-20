package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class kp0 implements Runnable {
    public final lp0 AAWjF6fH;
    public ScheduledFuture K9OlLG;
    public PoseTrack_BwRocq LyrUgTu;
    public String QVd7WzeM;
    public Ads_q90 wZgCypW;
    public String yzolvGg;
    public final ArrayList ADIKda = new ArrayList();
    public int VqSO4Lt = 2;
    public int ETXmI = 2;

    public kp0(lp0 lp0Var) {
        this.AAWjF6fH = lp0Var;
    }

    public final synchronized void ADIKda(int i) {
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            this.VqSO4Lt = i;
        }
    }

    public final synchronized void HFMOOd6dn(String str) {
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            this.yzolvGg = str;
        }
    }

    public final synchronized void UgSSdblux(Ads_q90 q90Var) {
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            this.wZgCypW = q90Var;
        }
    }

    public final synchronized void ezDzCv6(String str) {
        boolean matches;
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            if (TextUtils.isEmpty(str)) {
                matches = false;
            } else {
                matches = Pattern.matches((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.qRyk3wvH), str);
            }
            if (matches) {
                this.QVd7WzeM = str;
            }
        }
    }

    public final synchronized void f6rOkeW(hp0 hp0Var) {
        try {
            if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
                ArrayList arrayList = this.ADIKda;
                hp0Var.UgSSdblux();
                arrayList.add(hp0Var);
                ScheduledFuture scheduledFuture = this.K9OlLG;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.K9OlLG = kq.ul9uLJUM.schedule(this, ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.EXVA7hdZ)).intValue(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void l844Z(PoseTrack_BwRocq bwRocq) {
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            this.LyrUgTu = bwRocq;
        }
    }

    public final synchronized void pCMOplmOO() {
        try {
            if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
                ScheduledFuture scheduledFuture = this.K9OlLG;
                int i = 0;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ArrayList arrayList = this.ADIKda;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hp0 hp0Var = (hp0) obj;
                    int i2 = this.VqSO4Lt;
                    if (i2 != 2) {
                        hp0Var.ETXmI(i2);
                    }
                    if (!TextUtils.isEmpty(this.QVd7WzeM)) {
                        hp0Var.ezDzCv6(this.QVd7WzeM);
                    }
                    if (!TextUtils.isEmpty(this.yzolvGg) && !hp0Var.QVd7WzeM()) {
                        hp0Var.LyrUgTu(this.yzolvGg);
                    }
                    PoseTrack_BwRocq bwRocq = this.LyrUgTu;
                    if (bwRocq != null) {
                        hp0Var.HFMOOd6dn(bwRocq);
                    } else {
                        Ads_q90 q90Var = this.wZgCypW;
                        if (q90Var != null) {
                            hp0Var.AAWjF6fH(q90Var);
                        }
                    }
                    hp0Var.v1apS(this.ETXmI);
                    this.AAWjF6fH.whjgU(hp0Var.yzolvGg());
                }
                arrayList.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        pCMOplmOO();
    }

    public final synchronized void ul9uLJUM(Bundle bundle) {
        if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
            this.ETXmI = EffectDef_swMCD5Wa.jFnKp(bundle);
        }
    }

    public final synchronized void whjgU(ArrayList arrayList) {
        try {
            if (((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue()) {
                if (!arrayList.contains("banner") && !arrayList.contains("BANNER")) {
                    if (!arrayList.contains("interstitial") && !arrayList.contains("INTERSTITIAL")) {
                        if (!arrayList.contains("native") && !arrayList.contains("NATIVE")) {
                            if (!arrayList.contains("rewarded") && !arrayList.contains("REWARDED")) {
                                if (arrayList.contains("app_open_ad")) {
                                    this.VqSO4Lt = 7;
                                } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains("REWARDED_INTERSTITIAL")) {
                                    this.VqSO4Lt = 6;
                                }
                            }
                            this.VqSO4Lt = 5;
                        }
                        this.VqSO4Lt = 8;
                    }
                    this.VqSO4Lt = 4;
                }
                this.VqSO4Lt = 3;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
