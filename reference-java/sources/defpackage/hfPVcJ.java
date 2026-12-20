package defpackage;

/* loaded from: classes.dex */
public abstract class hfPVcJ implements Cloneable {
    public b8G2emmL AAWjF6fH;
    public final b8G2emmL ADIKda;

    public hfPVcJ(b8G2emmL b8g2emml) {
        this.ADIKda = b8g2emml;
        if (b8g2emml.HFMOOd6dn()) {
            Analytics_hLre3N.wZgCypW("Default instance must be immutable.");
            throw null;
        }
        this.AAWjF6fH = b8g2emml.ADIKda();
    }

    public final Object clone() {
        hfPVcJ hfpvcj = (hfPVcJ) this.ADIKda.ezDzCv6(5);
        hfpvcj.AAWjF6fH = whjgU();
        return hfpvcj;
    }

    public final void ezDzCv6() {
        if (this.AAWjF6fH.HFMOOd6dn()) {
            return;
        }
        b8G2emmL ADIKda = this.ADIKda.ADIKda();
        b8G2emmL b8g2emml = this.AAWjF6fH;
        wBmN8tg1 wbmn8tg1 = wBmN8tg1.ezDzCv6;
        wbmn8tg1.getClass();
        wbmn8tg1.f6rOkeW(ADIKda.getClass()).f6rOkeW(ADIKda, b8g2emml);
        this.AAWjF6fH = ADIKda;
    }

    public final b8G2emmL f6rOkeW() {
        b8G2emmL whjgU = whjgU();
        whjgU.getClass();
        if (b8G2emmL.UgSSdblux(whjgU, true)) {
            return whjgU;
        }
        throw new SK7QZujwG();
    }

    public final b8G2emmL whjgU() {
        boolean HFMOOd6dn = this.AAWjF6fH.HFMOOd6dn();
        b8G2emmL b8g2emml = this.AAWjF6fH;
        if (!HFMOOd6dn) {
            return b8g2emml;
        }
        b8g2emml.getClass();
        wBmN8tg1 wbmn8tg1 = wBmN8tg1.ezDzCv6;
        wbmn8tg1.getClass();
        wbmn8tg1.f6rOkeW(b8g2emml.getClass()).whjgU(b8g2emml);
        b8g2emml.pCMOplmOO();
        return this.AAWjF6fH;
    }
}
