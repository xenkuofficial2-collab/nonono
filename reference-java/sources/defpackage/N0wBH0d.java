package defpackage;

/* loaded from: classes2.dex */
public final class N0wBH0d implements mcuUQ {
    public static final N0wBH0d f6rOkeW = new N0wBH0d();
    public static final Sjny4R8oI whjgU = new Sjny4R8oI("kotlin.Boolean", jF3Dn.l844Z);

    @Override // defpackage.mcuUQ
    public final Object f6rOkeW(Graphics_YAHK1u yAHK1u) {
        boolean Ads_z;
        boolean z2;
        yAHK1u.getClass();
        Graphics_o35Jb o35jb = (Graphics_o35Jb) yAHK1u.ul9uLJUM;
        int wDcZsq = o35jb.wDcZsq();
        String str = (String) o35jb.LyrUgTu;
        if (wDcZsq == str.length()) {
            Graphics_o35Jb.ETXmI(o35jb, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(wDcZsq) == '\"') {
            wDcZsq++;
            Ads_z = true;
        } else {
            Ads_z = false;
        }
        int qLct9R1Ik = o35jb.qLct9R1Ik(wDcZsq);
        if (qLct9R1Ik >= str.length() || qLct9R1Ik == -1) {
            Graphics_o35Jb.ETXmI(o35jb, "EOF", 0, 6);
            throw null;
        }
        int i = qLct9R1Ik + 1;
        int charAt = str.charAt(qLct9R1Ik) | ' ';
        if (charAt == 102) {
            o35jb.ul9uLJUM(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                Graphics_o35Jb.ETXmI(o35jb, "Expected valid boolean literal prefix, but had '" + o35jb.AAWjF6fH() + '\'', 0, 6);
                throw null;
            }
            o35jb.ul9uLJUM(i, "rue");
            z2 = true;
        }
        if (Ads_z) {
            if (o35jb.AAWjF6fH == str.length()) {
                Graphics_o35Jb.ETXmI(o35jb, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(o35jb.AAWjF6fH) != '\"') {
                Graphics_o35Jb.ETXmI(o35jb, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            o35jb.AAWjF6fH++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // defpackage.mcuUQ
    public final f84bunf ul9uLJUM() {
        return whjgU;
    }

    @Override // defpackage.mcuUQ
    public final void whjgU(BpNwn bpNwn, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (bpNwn.f6rOkeW) {
            bpNwn.yzolvGg(String.valueOf(booleanValue));
        } else {
            ((pv) ((GLRender_NOXDWhz) bpNwn.whjgU).AAWjF6fH).ADIKda(String.valueOf(booleanValue));
        }
    }
}
