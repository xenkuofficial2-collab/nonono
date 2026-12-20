package defpackage;

import android.text.Layout;

/* loaded from: classes2.dex */
public final class zJrlGov {
    public CharSequence ezDzCv6;
    public long f6rOkeW = 0;
    public long whjgU = 0;
    public int ul9uLJUM = 2;
    public float l844Z = -3.4028235E38f;
    public int UgSSdblux = 1;
    public int HFMOOd6dn = 0;
    public float pCMOplmOO = -3.4028235E38f;
    public int ADIKda = Integer.MIN_VALUE;
    public float AAWjF6fH = 1.0f;
    public int QVd7WzeM = Integer.MIN_VALUE;

    /* JADX WARN: Code restructure failed: missing block: B:51:0x007d, code lost:
    
        if (UI_r6 == 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Graphics_fy f6rOkeW() {
        Layout.Alignment alignment;
        float f;
        CharSequence charSequence;
        float f2 = this.pCMOplmOO;
        float f3 = -3.4028235E38f;
        if (f2 == -3.4028235E38f) {
            int i = this.ul9uLJUM;
            f2 = i != 4 ? i != 5 ? 0.5f : 1.0f : 0.0f;
        }
        int i2 = this.ADIKda;
        if (i2 == Integer.MIN_VALUE) {
            int i3 = this.ul9uLJUM;
            if (i3 != 1) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            i2 = 1;
                        }
                    }
                }
                i2 = 2;
            }
            i2 = 0;
        }
        Graphics_fy fyVar = new Graphics_fy();
        int i4 = this.ul9uLJUM;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        if (i4 != 5) {
                            cJndfciT.u7AVZt5("Unknown textAlignment: ", i4, new StringBuilder(String.valueOf(i4).length() + 23));
                            alignment = null;
                        }
                    }
                }
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            fyVar.ezDzCv6 = alignment;
            f = this.l844Z;
            int i5 = this.UgSSdblux;
            if (f != -3.4028235E38f || i5 != 0 || (f >= TimelineKeyframeEngine.ezDzCv6 && f <= 1.0f)) {
                if (f == -3.4028235E38f) {
                    f3 = f;
                }
                fyVar.l844Z = f3;
                fyVar.UgSSdblux = i5;
                fyVar.HFMOOd6dn = this.HFMOOd6dn;
                fyVar.pCMOplmOO = f2;
                fyVar.ADIKda = i2;
                float f4 = this.AAWjF6fH;
                if (i2 == 0) {
                    f2 = 1.0f - f2;
                } else if (i2 != 1) {
                    if (i2 != 2) {
                        Analytics_xd5R7wH.UgSSdblux(String.valueOf(i2));
                        return null;
                    }
                } else if (f2 <= 0.5f) {
                    f2 += f2;
                } else {
                    float f5 = 1.0f - f2;
                    f2 = f5 + f5;
                }
                fyVar.ETXmI = Math.min(f4, f2);
                fyVar.LyrUgTu = this.QVd7WzeM;
                charSequence = this.ezDzCv6;
                if (charSequence != null) {
                    fyVar.f6rOkeW = charSequence;
                    fyVar.whjgU = null;
                }
                return fyVar;
            }
            f3 = 1.0f;
            fyVar.l844Z = f3;
            fyVar.UgSSdblux = i5;
            fyVar.HFMOOd6dn = this.HFMOOd6dn;
            fyVar.pCMOplmOO = f2;
            fyVar.ADIKda = i2;
            float f42 = this.AAWjF6fH;
            if (i2 == 0) {
            }
            fyVar.ETXmI = Math.min(f42, f2);
            fyVar.LyrUgTu = this.QVd7WzeM;
            charSequence = this.ezDzCv6;
            if (charSequence != null) {
            }
            return fyVar;
        }
        alignment = Layout.Alignment.ALIGN_NORMAL;
        fyVar.ezDzCv6 = alignment;
        f = this.l844Z;
        int UI_i52 = this.UgSSdblux;
        if (f != -3.4028235E38f) {
        }
        if (f == -3.4028235E38f) {
        }
        fyVar.l844Z = f3;
        fyVar.UgSSdblux = UI_i52;
        fyVar.HFMOOd6dn = this.HFMOOd6dn;
        fyVar.pCMOplmOO = f2;
        fyVar.ADIKda = i2;
        float f422 = this.AAWjF6fH;
        if (i2 == 0) {
        }
        fyVar.ETXmI = Math.min(f422, f2);
        fyVar.LyrUgTu = this.QVd7WzeM;
        charSequence = this.ezDzCv6;
        if (charSequence != null) {
        }
        return fyVar;
    }
}
