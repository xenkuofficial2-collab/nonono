package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_HltVGihH implements UvOOzwCME {
    private static final f84bunf descriptor;
    public static final Analytics_HltVGihH f6rOkeW;

    static {
        Analytics_HltVGihH hltVGihH = new Analytics_HltVGihH();
        f6rOkeW = hltVGihH;
        r60PqXU r60pqxu = new r60PqXU("com.google.firebase.sessions.SessionDetails", hltVGihH, 4);
        r60pqxu.ETXmI("sessionId", false);
        r60pqxu.ETXmI("firstSessionId", false);
        r60pqxu.ETXmI("sessionIndex", false);
        r60pqxu.ETXmI("sessionStartTimestampUs", false);
        descriptor = r60pqxu;
    }

    @Override // defpackage.UvOOzwCME
    public final mcuUQ[] ezDzCv6() {
        oAYBzcx oaybzcx = oAYBzcx.f6rOkeW;
        return new mcuUQ[]{oaybzcx, oaybzcx, egP6H44QP.f6rOkeW, NSFrfOz8U.f6rOkeW};
    }

    @Override // defpackage.mcuUQ
    public final Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        yAHK1u.getClass();
        f84bunf f84bunfVar = descriptor;
        Graphics_YAHK1u ul9uLJUM = yAHK1u.ul9uLJUM(f84bunfVar);
        int i = 0;
        int i2 = 0;
        String str = null;
        String str2 = null;
        long j = 0;
        boolean Ads_z = true;
        while (Ads_z) {
            int UgSSdblux = ul9uLJUM.UgSSdblux(f84bunfVar);
            if (UgSSdblux == -1) {
                Ads_z = false;
            } else if (UgSSdblux == 0) {
                str = ul9uLJUM.K9OlLG(f84bunfVar, 0);
                i |= 1;
            } else if (UgSSdblux == 1) {
                str2 = ul9uLJUM.K9OlLG(f84bunfVar, 1);
                i |= 2;
            } else if (UgSSdblux == 2) {
                i2 = ul9uLJUM.pCMOplmOO(f84bunfVar, 2);
                i |= 4;
            } else {
                if (UgSSdblux != 3) {
                    throw new pzDIf(UgSSdblux);
                }
                j = ul9uLJUM.AAWjF6fH(f84bunfVar, 3);
                i |= 8;
            }
        }
        ul9uLJUM.qLct9R1Ik(f84bunfVar);
        return new NmB4VKq(i, i2, j, str, str2);
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return descriptor;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        NmB4VKq nmB4VKq = (NmB4VKq) obj;
        nmB4VKq.getClass();
        f84bunf f84bunfVar = descriptor;
        BpNwn ezDzCv6 = bpNwn.ezDzCv6(f84bunfVar);
        String str = nmB4VKq.f6rOkeW;
        str.getClass();
        ezDzCv6.l844Z(f84bunfVar, 0);
        ezDzCv6.yzolvGg(str);
        String str2 = nmB4VKq.whjgU;
        str2.getClass();
        ezDzCv6.l844Z(f84bunfVar, 1);
        ezDzCv6.yzolvGg(str2);
        int i = nmB4VKq.ezDzCv6;
        ezDzCv6.l844Z(f84bunfVar, 2);
        ezDzCv6.UgSSdblux(i);
        ezDzCv6.pCMOplmOO(f84bunfVar, 3, nmB4VKq.ul9uLJUM);
        ezDzCv6.LyrUgTu(f84bunfVar);
    }
}
