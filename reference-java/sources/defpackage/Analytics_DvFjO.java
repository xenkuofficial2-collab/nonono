package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_DvFjO implements UvOOzwCME {
    private static final f84bunf descriptor;
    public static final Analytics_DvFjO f6rOkeW;

    static {
        Analytics_DvFjO dvFjO = new Analytics_DvFjO();
        f6rOkeW = dvFjO;
        r60PqXU r60pqxu = new r60PqXU("com.google.firebase.sessions.Time", dvFjO, 3);
        r60pqxu.ETXmI("ms", false);
        r60pqxu.ETXmI("us", true);
        r60pqxu.ETXmI("seconds", true);
        descriptor = r60pqxu;
    }

    @Override // defpackage.UvOOzwCME
    public final mcuUQ[] ezDzCv6() {
        NSFrfOz8U nSFrfOz8U = NSFrfOz8U.f6rOkeW;
        return new mcuUQ[]{nSFrfOz8U, nSFrfOz8U, nSFrfOz8U};
    }

    @Override // defpackage.mcuUQ
    public final Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        yAHK1u.getClass();
        f84bunf f84bunfVar = descriptor;
        Graphics_YAHK1u ul9uLJUM = yAHK1u.ul9uLJUM(f84bunfVar);
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        boolean Ads_z = true;
        while (Ads_z) {
            int UgSSdblux = ul9uLJUM.UgSSdblux(f84bunfVar);
            if (UgSSdblux == -1) {
                Ads_z = false;
            } else if (UgSSdblux == 0) {
                j = ul9uLJUM.AAWjF6fH(f84bunfVar, 0);
                i |= 1;
            } else if (UgSSdblux == 1) {
                j2 = ul9uLJUM.AAWjF6fH(f84bunfVar, 1);
                i |= 2;
            } else {
                if (UgSSdblux != 2) {
                    throw new pzDIf(UgSSdblux);
                }
                j3 = ul9uLJUM.AAWjF6fH(f84bunfVar, 2);
                i |= 4;
            }
        }
        ul9uLJUM.qLct9R1Ik(f84bunfVar);
        return new C31iUC8(i, j, j2, j3);
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return descriptor;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        C31iUC8 c31iUC8 = (C31iUC8) obj;
        c31iUC8.getClass();
        f84bunf f84bunfVar = descriptor;
        BpNwn ezDzCv6 = bpNwn.ezDzCv6(f84bunfVar);
        long j = c31iUC8.f6rOkeW;
        long j2 = c31iUC8.ezDzCv6;
        long j3 = c31iUC8.whjgU;
        ezDzCv6.pCMOplmOO(f84bunfVar, 0, j);
        if (ezDzCv6.wZgCypW(f84bunfVar) || j3 != j * 1000) {
            ezDzCv6.pCMOplmOO(f84bunfVar, 1, j3);
        }
        if (ezDzCv6.wZgCypW(f84bunfVar) || j2 != j / 1000) {
            ezDzCv6.pCMOplmOO(f84bunfVar, 2, j2);
        }
        ezDzCv6.LyrUgTu(f84bunfVar);
    }
}
