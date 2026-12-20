package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class BIDjF {
    public static final BIDjF ul9uLJUM = new BIDjF();
    public final KJ0eGKOw ezDzCv6;
    public final ss89Nh f6rOkeW;
    public final Graphics_gYOzq72AO whjgU;

    public BIDjF() {
        ss89Nh ss89nh = new ss89Nh(0);
        Graphics_gYOzq72AO gyozq72ao = EffectDef_P7QN3tBz.ETXmI;
        this.f6rOkeW = ss89nh;
        this.whjgU = gyozq72ao;
        this.ezDzCv6 = new KJ0eGKOw(0);
    }

    public final Object f6rOkeW(mcuUQ mcuuq, String str) {
        byte Ads_b;
        mcuuq.getClass();
        this.f6rOkeW.getClass();
        Graphics_o35Jb o35jb = new Graphics_o35Jb(str);
        Object LyrUgTu = new Graphics_YAHK1u(this, mD2eyLa0.QVd7WzeM, o35jb, mcuuq.ul9uLJUM()).LyrUgTu(mcuuq);
        String str2 = (String) o35jb.LyrUgTu;
        int i = o35jb.AAWjF6fH;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                o35jb.AAWjF6fH = i2;
                Ads_b = EffectDef_merbN6e.rGxYDgGQl(charAt);
                break;
            }
            i = i2;
        }
        o35jb.AAWjF6fH = str2.length();
        Ads_b = 10;
        if (Ads_b == 10) {
            return LyrUgTu;
        }
        Graphics_o35Jb.ETXmI(o35jb, "Expected EOF after parsing, but had " + str.charAt(o35jb.AAWjF6fH - 1) + " instead", 0, 6);
        throw null;
    }

    public final String whjgU(mcuUQ mcuuq, Object obj) {
        char[] cArr;
        mcuuq.getClass();
        pv pvVar = new pv(2, (byte) 0);
        LEitc lEitc = LEitc.ezDzCv6;
        synchronized (lEitc) {
            JAvXTOIr7 jAvXTOIr7 = lEitc.f6rOkeW;
            cArr = null;
            char[] cArr2 = (char[]) (jAvXTOIr7.isEmpty() ? null : jAvXTOIr7.removeLast());
            if (cArr2 != null) {
                lEitc.whjgU -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[Token.CATCH];
        }
        pvVar.QVd7WzeM = cArr;
        try {
            mD2eyLa0 md2eyla0 = mD2eyLa0.QVd7WzeM;
            BpNwn[] bpNwnArr = new BpNwn[mD2eyLa0.K9OlLG.l844Z()];
            this.f6rOkeW.getClass();
            new BpNwn(new GLRender_NOXDWhz(pvVar), this, md2eyla0, bpNwnArr).ETXmI(mcuuq, obj);
            return pvVar.toString();
        } finally {
            pvVar.l844Z();
        }
    }
}
