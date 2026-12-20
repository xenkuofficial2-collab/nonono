package defpackage;

import android.graphics.Bitmap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Graphics_BhT142hia extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ wrznDVW ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ VflyhM yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_BhT142hia(wrznDVW wrzndvw, float f, float f2, long j, VflyhM vflyhM, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = wrzndvw;
        this.AAWjF6fH = f;
        this.QVd7WzeM = f2;
        this.ETXmI = j;
        this.yzolvGg = vflyhM;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new Graphics_BhT142hia(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((Graphics_BhT142hia) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r2 > r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0068, code lost:
    
        if ((r8.ezDzCv6 >>> 24) != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a1, code lost:
    
        if (r2 > r1) goto L40;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        boolean Ads_z;
        char c;
        Float f;
        Float valueOf;
        Float valueOf2;
        int ceil;
        float f2;
        float f3;
        UI_s6jImW7A.rGxYDgGQl(obj);
        int ceil2 = (int) Math.ceil(this.AAWjF6fH);
        boolean z2 = true;
        int i = ceil2 < 1 ? 1 : ceil2;
        int ceil3 = (int) Math.ceil(this.QVd7WzeM);
        int i2 = ceil3 < 1 ? 1 : ceil3;
        int max = (4096 - Math.max(i, i2)) / 2;
        if (max < 0) {
            max = 0;
        }
        boolean z3 = 2;
        wrznDVW wrzndvw = this.ADIKda;
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        dqe5KkZ dqe5kkz = bR5hKZl9 instanceof dqe5KkZ ? (dqe5KkZ) bR5hKZl9 : null;
        char c2 = 24;
        if (dqe5kkz != null) {
            yToyNaXI ytoynaxi = dqe5kkz.f6rOkeW;
            yToyNaXI ytoynaxi2 = yToyNaXI.LINE;
            float f4 = dqe5kkz.ul9uLJUM;
            if (ytoynaxi != ytoynaxi2) {
                f2 = 0.0f;
                if (f4 > TimelineKeyframeEngine.ezDzCv6) {
                    f3 = 2.0f;
                } else {
                    f3 = 2.0f;
                }
                f4 = 0.0f;
            } else if (f4 < 2.0f) {
                f2 = 0.0f;
                f3 = 2.0f;
                f4 = 2.0f;
            } else {
                f2 = 0.0f;
                f3 = 2.0f;
            }
            ceil = (int) Math.ceil(f4 > f2 ? (f4 / f3) + 1.0f : f2);
        } else {
            if ((bR5hKZl9 instanceof I3SCFW ? (I3SCFW) bR5hKZl9 : null) != null) {
                ceil = (int) Math.ceil(EffectDef_lpDEzQ097.wG8XtF(r8));
            } else {
                yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
                if (ynf4kkn == null) {
                    max = 0;
                } else {
                    float f5 = 0.0f;
                    boolean Ads_z4 = false;
                    for (Timeline_xsf5Ve8AE xsf5ve8ae : ynf4kkn.LyrUgTu) {
                        boolean z5 = z2;
                        if (xsf5ve8ae.ul9uLJUM) {
                            float abs = Math.abs(xsf5ve8ae.wZgCypW);
                            float abs2 = Math.abs(xsf5ve8ae.K9OlLG);
                            Ads_z = z3;
                            Iterator it = xsf5ve8ae.lfEweIeJ.iterator();
                            if (it.hasNext()) {
                                f = null;
                                float abs3 = Math.abs(((AXn6vn2N) it.next()).QVd7WzeM);
                                while (it.hasNext()) {
                                    abs3 = Math.max(abs3, Math.abs(((AXn6vn2N) it.next()).QVd7WzeM));
                                    c2 = c2;
                                }
                                c = c2;
                                valueOf = Float.valueOf(abs3);
                            } else {
                                c = c2;
                                valueOf = null;
                                f = null;
                            }
                            float floatValue = valueOf != null ? valueOf.floatValue() : 0.0f;
                            Iterator it2 = xsf5ve8ae.j8bBm6Bc.iterator();
                            if (it2.hasNext()) {
                                float abs4 = Math.abs(((AXn6vn2N) it2.next()).QVd7WzeM);
                                while (it2.hasNext()) {
                                    abs4 = Math.max(abs4, Math.abs(((AXn6vn2N) it2.next()).QVd7WzeM));
                                }
                                valueOf2 = Float.valueOf(abs4);
                            } else {
                                valueOf2 = f;
                            }
                            float floatValue2 = valueOf2 != null ? valueOf2.floatValue() : 0.0f;
                            float[] fArr = new float[4];
                            fArr[0] = abs;
                            fArr[z5 ? 1 : 0] = abs2;
                            fArr[Ads_z ? 1 : 0] = floatValue;
                            fArr[3] = floatValue2;
                            f5 = Timeline_vOY1MgJ.IexGxNR(f5, fArr);
                            Ads_z4 = z5 ? 1 : 0;
                        } else {
                            Ads_z = z3;
                            c = c2;
                        }
                        z2 = z5 ? 1 : 0;
                        z3 = Ads_z;
                        c2 = c;
                        Ads_z4 = Ads_z4;
                    }
                    obj2 = null;
                    float udFZ2CUi = EffectDef_lr.udFZ2CUi(ynf4kkn, 2.75f);
                    int kYyJL6z = (int) (Ads_z4 ? x81uH1X.kYyJL6z(f5, 1.4f, 64.0f, udFZ2CUi) : (float) Math.ceil(udFZ2CUi));
                    if (Graphics_k91.vnhhF08tq(wrzndvw, 2.75f, ynf4kkn.K9OlLG == null ? null : Graphics_IEu2ot.yzolvGg.u7AVZt5(ynf4kkn)) > TimelineKeyframeEngine.ezDzCv6) {
                        int ceil4 = (int) Math.ceil(r2 + kYyJL6z);
                        if (max < 0) {
                            max = 0;
                        }
                        max = EffectDef_p54LN8d.Nz1TwXGk(ceil4, 0, max);
                    } else if (kYyJL6z <= max) {
                        max = kYyJL6z;
                    }
                }
            }
            obj2 = null;
        }
        int i3 = max * 2;
        int i4 = i + i3;
        int i5 = i3 + i2;
        float min = Math.min(1.0f, 1024.0f / Math.max(i4, i5));
        Graphics_NMJWMwF nMJWMwF = Graphics_xMKMokL3J.f6rOkeW;
        int i6 = max;
        Bitmap f6rOkeW = Graphics_xMKMokL3J.f6rOkeW(wrzndvw, i, i2, this.yzolvGg, this.ETXmI, i6, min, null, 30);
        if (f6rOkeW == null) {
            return obj2;
        }
        try {
            int width = f6rOkeW.getWidth();
            int height = f6rOkeW.getHeight();
            byte[] bArr = new byte[width * height];
            int[] iArr = new int[width];
            int i7 = 0;
            while (i7 < height) {
                int[] iArr2 = iArr;
                int Ads_i8 = i7;
                f6rOkeW.getPixels(iArr2, 0, width, 0, Ads_i8, width, 1);
                int UI_i9 = Ads_i8 * width;
                for (int i10 = 0; i10 < width; i10++) {
                    bArr[UI_i9 + i10] = (byte) (iArr2[i10] >>> 24);
                }
                i7 = Ads_i8 + 1;
                iArr = iArr2;
            }
            float f6 = -i6;
            pWy55fb pwy55fb = new pWy55fb(width, height, bArr, f6, f6, i4 / width, i5 / height);
            f6rOkeW.recycle();
            return pwy55fb;
        } catch (Throwable th) {
            f6rOkeW.recycle();
            throw th;
        }
    }
}
