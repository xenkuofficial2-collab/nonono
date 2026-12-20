package defpackage;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public final class UI_lpzfKCIx implements YwNa7r {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ UI_lpzfKCIx(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    @Override // defpackage.YwNa7r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        mI1bnVs mi1bnvs;
        int i;
        Object l844Z;
        int i2 = this.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.AAWjF6fH;
        switch (i2) {
            case 0:
                MediaCodec_khwFzL khwfzl = (MediaCodec_khwFzL) obj2;
                if (Build.VERSION.SDK_INT >= 34) {
                    khwfzl.VqSO4Lt().startStylusHandwriting((View) khwfzl.AAWjF6fH);
                }
                return rHta768t;
            case 1:
                if (skjdi instanceof mI1bnVs) {
                    mi1bnvs = (mI1bnVs) skjdi;
                    int i3 = mi1bnvs.AAWjF6fH;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        mi1bnvs.AAWjF6fH = i3 - Integer.MIN_VALUE;
                        Object obj3 = mi1bnvs.ADIKda;
                        i = mi1bnvs.AAWjF6fH;
                        if (i == 0) {
                            if (i == 1) {
                                UI_s6jImW7A.rGxYDgGQl(obj3);
                                return rHta768t;
                            }
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                        YwNa7r ywNa7r = (YwNa7r) obj2;
                        D7zN8 d7zN8 = (D7zN8) obj;
                        if (d7zN8 instanceof a0bKh) {
                            throw ((a0bKh) d7zN8).whjgU;
                        }
                        if (!(d7zN8 instanceof r2SHe6)) {
                            if (d7zN8 instanceof Ykf7z ? true : d7zN8 instanceof adqUYg) {
                                Analytics_xd5R7wH.UgSSdblux("This Net_is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            } else {
                                Analytics_hLre3N.ADIKda();
                            }
                            return null;
                        }
                        Object obj4 = ((r2SHe6) d7zN8).whjgU;
                        mi1bnvs.AAWjF6fH = 1;
                        if (ywNa7r.ul9uLJUM(obj4, mi1bnvs) == chvqd) {
                            return chvqd;
                        }
                        return rHta768t;
                    }
                }
                mi1bnvs = new mI1bnVs(this, skjdi);
                Object obj32 = mi1bnvs.ADIKda;
                i = mi1bnvs.AAWjF6fH;
                if (i == 0) {
                }
            case 2:
                gJtZui6 gjtzui6 = (gJtZui6) obj2;
                return ((gjtzui6.pCMOplmOO.ETXmI() instanceof Ykf7z) || (l844Z = gJtZui6.l844Z(gjtzui6, true, skjdi)) != chvqd) ? rHta768t : l844Z;
            case 3:
                ZRybOs zRybOs = (ZRybOs) obj;
                FffiRVf fffiRVf = (FffiRVf) obj2;
                zRybOs.getClass();
                fffiRVf.pCMOplmOO = zRybOs;
                if (fffiRVf.AAWjF6fH) {
                    fffiRVf.AAWjF6fH = false;
                    fffiRVf.ezDzCv6();
                }
                Object f6rOkeW = FffiRVf.f6rOkeW(fffiRVf, zRybOs.f6rOkeW.f6rOkeW, BLhEzjRR.ADIKda, skjdi);
                return f6rOkeW == chvqd ? f6rOkeW : rHta768t;
            default:
                ((YNVL1) obj2).ADIKda.ADIKda(((Number) obj).floatValue());
                return rHta768t;
        }
    }
}
