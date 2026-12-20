package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class EqtmUa extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ FffiRVf QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ EqtmUa(FffiRVf fffiRVf, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = fffiRVf;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        FffiRVf fffiRVf = this.QVd7WzeM;
        switch (i) {
            case 0:
                EqtmUa eqtmUa = new EqtmUa(fffiRVf, skjdi, 0);
                eqtmUa.AAWjF6fH = obj;
                return eqtmUa;
            default:
                EqtmUa eqtmUa2 = new EqtmUa(fffiRVf, skjdi, 1);
                eqtmUa2.AAWjF6fH = obj;
                return eqtmUa2;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ZRybOs zRybOs = (ZRybOs) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((EqtmUa) create(zRybOs, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean Ads_z;
        NmB4VKq nmB4VKq;
        int i = this.ADIKda;
        FffiRVf fffiRVf = this.QVd7WzeM;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                ZRybOs zRybOs = (ZRybOs) this.AAWjF6fH;
                fffiRVf.ul9uLJUM.getClass();
                return ZRybOs.f6rOkeW(zRybOs, null, XtwijCz6z.f6rOkeW(), null, 5);
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                ZRybOs zRybOs2 = (ZRybOs) this.AAWjF6fH;
                bxnM0L6 bxnm0l6 = fffiRVf.UgSSdblux;
                boolean l844Z = fffiRVf.l844Z(zRybOs2);
                Map map = zRybOs2.ezDzCv6;
                if (map != null) {
                    bxnm0l6.getClass();
                    Ads_z = false;
                    if (!bxnm0l6.UgSSdblux) {
                        ArrayList wDcZsq = Timeline_an1.wDcZsq(bxnm0l6.f6rOkeW);
                        ArrayList arrayList = new ArrayList();
                        int size = wDcZsq.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = wDcZsq.get(i2);
                            i2++;
                            xhH7UL1 xhh7ul1 = (xhH7UL1) obj2;
                            b0tV8Cvv b0tv8cvv = (b0tV8Cvv) map.get(xhh7ul1.f6rOkeW);
                            DataModel_yluye yluyeVar = b0tv8cvv != null ? new DataModel_yluye(xhh7ul1, b0tv8cvv) : null;
                            if (yluyeVar != null) {
                                arrayList.add(yluyeVar);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                Object obj3 = arrayList.get(i3);
                                i3++;
                                DataModel_yluye yluyeVar2 = (DataModel_yluye) obj3;
                                xhH7UL1 xhh7ul12 = (xhH7UL1) yluyeVar2.ADIKda;
                                b0tV8Cvv b0tv8cvv2 = (b0tV8Cvv) yluyeVar2.AAWjF6fH;
                                boolean efpUr = EffectDef_kpF3wsvz.efpUr(bxnm0l6.f6rOkeW(), xhh7ul12.f6rOkeW);
                                int i4 = xhh7ul12.whjgU;
                                if (efpUr) {
                                    if (i4 == b0tv8cvv2.f6rOkeW && EffectDef_kpF3wsvz.efpUr((String) bxnm0l6.ul9uLJUM.getValue(), b0tv8cvv2.whjgU)) {
                                    }
                                } else if (i4 != b0tv8cvv2.f6rOkeW) {
                                }
                            }
                        }
                    }
                    boolean ul9uLJUM = fffiRVf.ul9uLJUM(zRybOs2);
                    if (!Ads_z) {
                        map = bxnm0l6.whjgU(LQieKsISC.ADIKda);
                    } else if (ul9uLJUM) {
                        map = bxnm0l6.whjgU(map);
                    }
                    nmB4VKq = !Ads_z ? null : zRybOs2.f6rOkeW;
                    if (l844Z && !Ads_z) {
                        return ul9uLJUM ? ZRybOs.f6rOkeW(zRybOs2, null, null, bxnm0l6.whjgU(map), 3) : zRybOs2;
                    }
                    NmB4VKq f6rOkeW = fffiRVf.whjgU.f6rOkeW(nmB4VKq);
                    NamvrZPeG namvrZPeG = fffiRVf.ezDzCv6;
                    EffectDef_kpF3wsvz.udFZ2CUi(EffectDef_VVuLd.whjgU(namvrZPeG.l844Z), null, null, new n6zBHg6D(namvrZPeG, f6rOkeW, null), 3);
                    bxnm0l6.UgSSdblux = true;
                    return new ZRybOs(f6rOkeW, null, map);
                }
                Ads_z = true;
                boolean ul9uLJUM2 = fffiRVf.ul9uLJUM(zRybOs2);
                if (!Ads_z) {
                }
                if (!Ads_z) {
                }
                if (l844Z) {
                }
                NmB4VKq f6rOkeW2 = fffiRVf.whjgU.f6rOkeW(nmB4VKq);
                NamvrZPeG namvrZPeG2 = fffiRVf.ezDzCv6;
                EffectDef_kpF3wsvz.udFZ2CUi(EffectDef_VVuLd.whjgU(namvrZPeG2.l844Z), null, null, new n6zBHg6D(namvrZPeG2, f6rOkeW2, null), 3);
                bxnm0l6.UgSSdblux = true;
                return new ZRybOs(f6rOkeW2, null, map);
        }
    }
}
