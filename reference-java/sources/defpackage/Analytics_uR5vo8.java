package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_uR5vo8 implements UvOOzwCME {
    private static final f84bunf descriptor;
    public static final Analytics_uR5vo8 f6rOkeW;

    static {
        Analytics_uR5vo8 ur5vo8 = new Analytics_uR5vo8();
        f6rOkeW = ur5vo8;
        r60PqXU r60pqxu = new r60PqXU("com.google.firebase.sessions.settings.SessionConfigs", ur5vo8, 5);
        r60pqxu.ETXmI("sessionsEnabled", false);
        r60pqxu.ETXmI("sessionSamplingRate", false);
        r60pqxu.ETXmI("sessionTimeoutSeconds", false);
        r60pqxu.ETXmI("cacheDurationSeconds", false);
        r60pqxu.ETXmI("cacheUpdatedTimeSeconds", false);
        descriptor = r60pqxu;
    }

    @Override // defpackage.UvOOzwCME
    public final mcuUQ[] ezDzCv6() {
        mcuUQ Nz1TwXGk = EffectDef_ahYTF0COw.Nz1TwXGk(N0wBH0d.f6rOkeW);
        mcuUQ Nz1TwXGk2 = EffectDef_ahYTF0COw.Nz1TwXGk(ycJEo.f6rOkeW);
        egP6H44QP egp6h44qp = egP6H44QP.f6rOkeW;
        return new mcuUQ[]{Nz1TwXGk, Nz1TwXGk2, EffectDef_ahYTF0COw.Nz1TwXGk(egp6h44qp), EffectDef_ahYTF0COw.Nz1TwXGk(egp6h44qp), EffectDef_ahYTF0COw.Nz1TwXGk(NSFrfOz8U.f6rOkeW)};
    }

    @Override // defpackage.mcuUQ
    public final Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        yAHK1u.getClass();
        f84bunf f84bunfVar = descriptor;
        Graphics_YAHK1u ul9uLJUM = yAHK1u.ul9uLJUM(f84bunfVar);
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        boolean Ads_z = true;
        while (Ads_z) {
            int UgSSdblux = ul9uLJUM.UgSSdblux(f84bunfVar);
            if (UgSSdblux == -1) {
                Ads_z = false;
            } else if (UgSSdblux == 0) {
                bool = (Boolean) ul9uLJUM.ETXmI(f84bunfVar, 0, N0wBH0d.f6rOkeW, bool);
                i |= 1;
            } else if (UgSSdblux == 1) {
                d = (Double) ul9uLJUM.ETXmI(f84bunfVar, 1, ycJEo.f6rOkeW, d);
                i |= 2;
            } else if (UgSSdblux == 2) {
                num = (Integer) ul9uLJUM.ETXmI(f84bunfVar, 2, egP6H44QP.f6rOkeW, num);
                i |= 4;
            } else if (UgSSdblux == 3) {
                num2 = (Integer) ul9uLJUM.ETXmI(f84bunfVar, 3, egP6H44QP.f6rOkeW, num2);
                i |= 8;
            } else {
                if (UgSSdblux != 4) {
                    throw new pzDIf(UgSSdblux);
                }
                l = (Long) ul9uLJUM.ETXmI(f84bunfVar, 4, NSFrfOz8U.f6rOkeW, l);
                i |= 16;
            }
        }
        ul9uLJUM.qLct9R1Ik(f84bunfVar);
        return new vIVJbt2(i, bool, d, num, num2, l);
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return descriptor;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        vIVJbt2 vivjbt2 = (vIVJbt2) obj;
        vivjbt2.getClass();
        f84bunf f84bunfVar = descriptor;
        BpNwn ezDzCv6 = bpNwn.ezDzCv6(f84bunfVar);
        ezDzCv6.AAWjF6fH(f84bunfVar, 0, N0wBH0d.f6rOkeW, vivjbt2.f6rOkeW);
        ezDzCv6.AAWjF6fH(f84bunfVar, 1, ycJEo.f6rOkeW, vivjbt2.whjgU);
        egP6H44QP egp6h44qp = egP6H44QP.f6rOkeW;
        ezDzCv6.AAWjF6fH(f84bunfVar, 2, egp6h44qp, vivjbt2.ezDzCv6);
        ezDzCv6.AAWjF6fH(f84bunfVar, 3, egp6h44qp, vivjbt2.ul9uLJUM);
        ezDzCv6.AAWjF6fH(f84bunfVar, 4, NSFrfOz8U.f6rOkeW, vivjbt2.l844Z);
        ezDzCv6.LyrUgTu(f84bunfVar);
    }
}
