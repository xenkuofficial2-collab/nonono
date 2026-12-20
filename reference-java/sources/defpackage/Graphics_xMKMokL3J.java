package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public abstract class Graphics_xMKMokL3J {
    public static final float ezDzCv6;
    public static final Graphics_NMJWMwF f6rOkeW = new Graphics_NMJWMwF();
    public static final AW1fgN whjgU;

    static {
        bEFdO whjgU2 = Graphics_ucfY3hUbt.whjgU();
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        whjgU = new AW1fgN(EffectDef_P7QN3tBz.IexGxNR(whjgU2, K7AczM5.f6rOkeW));
        ezDzCv6 = 4096.0f;
    }

    public static Bitmap f6rOkeW(wrznDVW wrzndvw, int i, int i2, VflyhM vflyhM, long j, int i3, float f, Bitmap bitmap, int i4) {
        UI_un0 un0Var;
        long kYyJL6z;
        Bitmap bitmap2 = bitmap;
        DCw78 dCw78 = EffectDef_lr.HFMOOd6dn;
        wrzndvw.getClass();
        vflyhM.getClass();
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        int i5 = i3 * 2;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, 0.05f, 8.0f);
        float f2 = i + i5;
        float f3 = i2 + i5;
        float max = Math.max(f2 * j8bBm6Bc, f3 * j8bBm6Bc) / ezDzCv6;
        if (max > 1.0f) {
            float f4 = j8bBm6Bc / max;
            j8bBm6Bc = f4 >= 0.05f ? f4 : 0.05f;
        }
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil((f2 * j8bBm6Bc) - 0.001f), 1, 4096);
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil((j8bBm6Bc * f3) - 0.001f), 1, 4096);
        float f5 = Nz1TwXGk / f2;
        float f6 = Nz1TwXGk2 / f3;
        try {
            if (bitmap2 != null) {
                try {
                    if (!bitmap2.isRecycled() && bitmap2.getWidth() == Nz1TwXGk && bitmap2.getHeight() == Nz1TwXGk2) {
                        bitmap2.eraseColor(0);
                        Graphics_YU2hfiI ezDzCv62 = EffectDef_b22.ezDzCv6(new Graphics_d1CbL(bitmap2));
                        IPZeZUvD1 iPZeZUvD1 = new IPZeZUvD1();
                        pUn1Sv9b pun1sv9b = iPZeZUvD1.ADIKda;
                        bf7HG bf7hg = bf7HG.ADIKda;
                        RIs4oPKOG rIs4oPKOG = pun1sv9b.f6rOkeW;
                        bf7HG bf7hg2 = pun1sv9b.whjgU;
                        aj7olK aj7olk = pun1sv9b.ezDzCv6;
                        long j2 = pun1sv9b.ul9uLJUM;
                        pun1sv9b.f6rOkeW = dCw78;
                        pun1sv9b.whjgU = bf7hg;
                        pun1sv9b.ezDzCv6 = ezDzCv62;
                        pun1sv9b.ul9uLJUM = (Float.floatToRawIntBits(r8) & 4294967295L) | (Float.floatToRawIntBits(r7) << 32);
                        ezDzCv62.HFMOOd6dn();
                        un0Var = iPZeZUvD1.AAWjF6fH;
                        kYyJL6z = un0Var.kYyJL6z();
                        un0Var.rGxYDgGQl().HFMOOd6dn();
                        UI_UCRH6ME ucrh6me = (UI_UCRH6ME) un0Var.AAWjF6fH;
                        ucrh6me.u7AVZt5(f5, f6, 0L);
                        float UI_f7 = i3;
                        ucrh6me.wG8XtF(UI_f7, UI_f7);
                        Timeline_t78RT.rj2oTU(iPZeZUvD1, wrzndvw, f6rOkeW, whjgU, H7oSE.K9OlLG, new GLRender_PvFTkx0(6), vflyhM, j, null, null, i4);
                        un0Var.rGxYDgGQl().VqSO4Lt();
                        un0Var.rDKpR1(kYyJL6z);
                        ezDzCv62.VqSO4Lt();
                        pun1sv9b.f6rOkeW = rIs4oPKOG;
                        pun1sv9b.whjgU = bf7hg2;
                        pun1sv9b.ezDzCv6 = aj7olk;
                        pun1sv9b.ul9uLJUM = j2;
                        return bitmap2;
                    }
                } catch (Exception unused) {
                    return null;
                }
            }
            UI_UCRH6ME ucrh6me2 = (UI_UCRH6ME) un0Var.AAWjF6fH;
            ucrh6me2.u7AVZt5(f5, f6, 0L);
            float f72 = i3;
            ucrh6me2.wG8XtF(f72, f72);
            Timeline_t78RT.rj2oTU(iPZeZUvD1, wrzndvw, f6rOkeW, whjgU, H7oSE.K9OlLG, new GLRender_PvFTkx0(6), vflyhM, j, null, null, i4);
            un0Var.rGxYDgGQl().VqSO4Lt();
            un0Var.rDKpR1(kYyJL6z);
            ezDzCv62.VqSO4Lt();
            pun1sv9b.f6rOkeW = rIs4oPKOG;
            pun1sv9b.whjgU = bf7hg2;
            pun1sv9b.ezDzCv6 = aj7olk;
            pun1sv9b.ul9uLJUM = j2;
            return bitmap2;
        } catch (Throwable th) {
            un0Var.rGxYDgGQl().VqSO4Lt();
            un0Var.rDKpR1(kYyJL6z);
            throw th;
        }
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        bitmap2 = Bitmap.createBitmap(Nz1TwXGk, Nz1TwXGk2, Bitmap.Config.ARGB_8888);
        bitmap2.getClass();
        Graphics_YU2hfiI ezDzCv622 = EffectDef_b22.ezDzCv6(new Graphics_d1CbL(bitmap2));
        IPZeZUvD1 iPZeZUvD12 = new IPZeZUvD1();
        pUn1Sv9b pun1sv9b2 = iPZeZUvD12.ADIKda;
        bf7HG bf7hg3 = bf7HG.ADIKda;
        RIs4oPKOG rIs4oPKOG2 = pun1sv9b2.f6rOkeW;
        bf7HG bf7hg22 = pun1sv9b2.whjgU;
        aj7olK aj7olk2 = pun1sv9b2.ezDzCv6;
        long j22 = pun1sv9b2.ul9uLJUM;
        pun1sv9b2.f6rOkeW = dCw78;
        pun1sv9b2.whjgU = bf7hg3;
        pun1sv9b2.ezDzCv6 = ezDzCv622;
        pun1sv9b2.ul9uLJUM = (Float.floatToRawIntBits(r8) & 4294967295L) | (Float.floatToRawIntBits(r7) << 32);
        ezDzCv622.HFMOOd6dn();
        un0Var = iPZeZUvD12.AAWjF6fH;
        kYyJL6z = un0Var.kYyJL6z();
        un0Var.rGxYDgGQl().HFMOOd6dn();
    }
}
