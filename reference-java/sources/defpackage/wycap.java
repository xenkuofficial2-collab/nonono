package defpackage;

/* loaded from: classes.dex */
public abstract class wycap {
    public static final UI_UCRH6ME f6rOkeW = new UI_UCRH6ME(new t8uXYFVy(20));

    public static final G47j96X f6rOkeW(QM13DLl5f qM13DLl5f, int i, int i2) {
        G47j96X whjgU = qM13DLl5f.whjgU(i);
        int i3 = i + 1;
        while (i3 < i2) {
            G47j96X whjgU2 = qM13DLl5f.whjgU(i3);
            i3++;
            whjgU = new G47j96X(Math.min(whjgU.f6rOkeW, whjgU2.f6rOkeW), Math.min(whjgU.whjgU, whjgU2.whjgU), Math.max(whjgU.ezDzCv6, whjgU2.ezDzCv6), Math.max(whjgU.ul9uLJUM, whjgU2.ul9uLJUM));
        }
        float[] fArr = null;
        if (qM13DLl5f.f6rOkeW.whjgU.whjgU.f6rOkeW == 4) {
            UI_UCRH6ME ucrh6me = f6rOkeW;
            NZHRGor nZHRGor = (NZHRGor) ((ThreadLocal) ucrh6me.AAWjF6fH).get();
            if (nZHRGor == null || nZHRGor.f6rOkeW != qM13DLl5f) {
                try {
                    fArr = whjgU(qM13DLl5f);
                } catch (Exception unused) {
                }
                ((ThreadLocal) ucrh6me.AAWjF6fH).set(new NZHRGor(qM13DLl5f, fArr));
            } else {
                fArr = nZHRGor.whjgU;
            }
        }
        float f = (fArr != null && i >= 0 && i < fArr.length) ? fArr[i] : 0.0f;
        return f == TimelineKeyframeEngine.ezDzCv6 ? whjgU : whjgU.pCMOplmOO(f, TimelineKeyframeEngine.ezDzCv6);
    }

    public static final float[] whjgU(QM13DLl5f qM13DLl5f) {
        z3U0iR z3u0ir = qM13DLl5f.f6rOkeW;
        k7lr2I k7lr2i = qM13DLl5f.whjgU;
        float[] fArr = null;
        if (uj7tU9.ul9uLJUM(z3u0ir.AAWjF6fH)) {
            String str = z3u0ir.f6rOkeW.AAWjF6fH;
            if (str.length() != 0) {
                float f = (int) (qM13DLl5f.ezDzCv6 >> 32);
                int i = k7lr2i.UgSSdblux;
                for (int i2 = 0; i2 < i; i2++) {
                    int HFMOOd6dn = qM13DLl5f.HFMOOd6dn(i2);
                    int ezDzCv6 = k7lr2i.ezDzCv6(i2, false);
                    if (ezDzCv6 < str.length() && ezDzCv6 > HFMOOd6dn) {
                        int i3 = ezDzCv6 - 1;
                        if (str.charAt(i3) != '\n') {
                            while (i3 > HFMOOd6dn && EffectDef_ahYTF0COw.nxY6Wnl(str.charAt(i3))) {
                                i3--;
                            }
                            if (i3 > HFMOOd6dn) {
                                int i4 = 0;
                                for (int i5 = HFMOOd6dn; i5 < i3; i5++) {
                                    if (str.charAt(i5) == ' ') {
                                        i4++;
                                    }
                                }
                                if (i4 != 0) {
                                    boolean Ads_z = qM13DLl5f.pCMOplmOO(HFMOOd6dn) == fu4co.AAWjF6fH;
                                    G47j96X whjgU = qM13DLl5f.whjgU(i3);
                                    float f2 = Ads_z ? whjgU.f6rOkeW : f - whjgU.ezDzCv6;
                                    if (f2 > 0.5f) {
                                        if (Ads_z) {
                                            f2 = -f2;
                                        }
                                        float f3 = f2 / i4;
                                        if (fArr == null) {
                                            fArr = new float[str.length()];
                                        }
                                        int i6 = 0;
                                        while (HFMOOd6dn < ezDzCv6) {
                                            fArr[HFMOOd6dn] = i6 * f3;
                                            if (str.charAt(HFMOOd6dn) == ' ' && HFMOOd6dn < i3) {
                                                i6++;
                                            }
                                            HFMOOd6dn++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return fArr;
            }
        }
        return null;
    }
}
