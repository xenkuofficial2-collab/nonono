package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import java.Ads_io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class hYcqyvGd implements zv {
    public Object HFMOOd6dn;
    public Object UgSSdblux;
    public int ezDzCv6;
    public int f6rOkeW;
    public Object l844Z;
    public Object pCMOplmOO;
    public final Object ul9uLJUM;
    public int whjgU;
    public static final int[] ADIKda = new int[3];
    public static final float[] AAWjF6fH = {TimelineKeyframeEngine.ezDzCv6, 0.5f, 1.0f};
    public static final int[] QVd7WzeM = new int[4];
    public static final float[] ETXmI = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.5f, 1.0f};

    public hYcqyvGd(int i) {
        switch (i) {
            case 2:
                this.ul9uLJUM = new byjmRN(1023);
                this.l844Z = new ArrayList();
                this.UgSSdblux = new ArrayList();
                this.HFMOOd6dn = new ArrayList();
                this.f6rOkeW = 16777216;
                break;
            default:
                this.pCMOplmOO = new Path();
                Paint paint = new Paint();
                this.HFMOOd6dn = paint;
                Paint paint2 = new Paint();
                this.ul9uLJUM = paint2;
                this.f6rOkeW = BV1igo.ul9uLJUM(-16777216, 68);
                this.whjgU = BV1igo.ul9uLJUM(-16777216, 20);
                this.ezDzCv6 = BV1igo.ul9uLJUM(-16777216, 0);
                paint2.setColor(this.f6rOkeW);
                paint.setColor(0);
                Paint paint3 = new Paint(4);
                this.l844Z = paint3;
                paint3.setStyle(Paint.Style.FILL);
                this.UgSSdblux = new Paint(paint3);
                break;
        }
    }

    @Override // defpackage.zv
    public void AAWjF6fH() {
        this.ezDzCv6 = this.f6rOkeW;
    }

    @Override // defpackage.zv
    public void ADIKda(ByteBuffer byteBuffer, int i) {
        ow owVar = (ow) this.pCMOplmOO;
        byteBuffer.asShortBuffer().get((short[]) this.l844Z, owVar.AAWjF6fH * owVar.whjgU, i / 2);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // defpackage.zv
    public void ETXmI(int i, int i2) {
        int i3;
        short[] sArr = (short[]) this.l844Z;
        int i4 = 0;
        while (true) {
            ow owVar = (ow) this.pCMOplmOO;
            if (i4 >= owVar.pCMOplmOO / i2) {
                return;
            }
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int i7 = owVar.whjgU;
                i3 = i7 * i2;
                if (i5 < i3) {
                    i6 += sArr[H6OWkXZ5h.l844Z(i4, i3, i7 * i, i5)];
                    i5++;
                }
            }
            ((short[]) this.ul9uLJUM)[i4] = (short) (i6 / i3);
            i4++;
        }
    }

    @Override // defpackage.zv
    public void HFMOOd6dn(int i) {
        this.HFMOOd6dn = O6GpiiET((short[]) this.HFMOOd6dn, ((ow) this.pCMOplmOO).ETXmI, i);
    }

    @Override // defpackage.zv
    public int K9OlLG(int i, int i2) {
        return rGxYDgGQl((short[]) this.ul9uLJUM, 0, i, i2);
    }

    @Override // defpackage.zv
    public /* synthetic */ Object LjzdkTaiR() {
        return (short[]) this.l844Z;
    }

    @Override // defpackage.zv
    public /* synthetic */ Object LyrUgTu() {
        return (short[]) this.UgSSdblux;
    }

    public short[] O6GpiiET(short[] sArr, int i, int i2) {
        ow owVar = (ow) this.pCMOplmOO;
        int length = sArr.length;
        int i3 = owVar.whjgU;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    @Override // defpackage.zv
    public void QVd7WzeM(int i, int i2, int i3, int i4, int i5) {
        short[] sArr = (short[]) this.UgSSdblux;
        short[] sArr2 = (short[]) this.l844Z;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i4 * i2) + i6;
            int Ads_i8 = (i5 * i2) + i6;
            int UI_i9 = (i3 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[UI_i9] = (short) (((sArr2[Ads_i8] * i10) + ((i - i10) * sArr2[i7])) / i);
                UI_i9 += i2;
                i7 += i2;
                Ads_i8 += i2;
            }
        }
    }

    @Override // defpackage.zv
    public boolean UgSSdblux() {
        int i = this.f6rOkeW;
        return i != 0 && ((ow) this.pCMOplmOO).K9OlLG != 0 && this.whjgU <= i * 3 && i + i > this.ezDzCv6 * 3;
    }

    @Override // defpackage.zv
    public /* synthetic */ Object VqSO4Lt() {
        return (short[]) this.HFMOOd6dn;
    }

    @Override // defpackage.zv
    public void ezDzCv6(int i) {
        this.l844Z = O6GpiiET((short[]) this.l844Z, ((ow) this.pCMOplmOO).AAWjF6fH, i);
    }

    @Override // defpackage.zv
    public int f6rOkeW() {
        return 2;
    }

    @Override // defpackage.zv
    public void l844Z() {
        this.ezDzCv6 = 0;
        this.f6rOkeW = 0;
        this.whjgU = 0;
    }

    @Override // defpackage.zv
    public void pCMOplmOO(ByteBuffer byteBuffer, int i) {
        ow owVar = (ow) this.pCMOplmOO;
        byteBuffer.asShortBuffer().put((short[]) this.UgSSdblux, 0, owVar.whjgU * i);
        byteBuffer.position(((i + i) * owVar.whjgU) + byteBuffer.position());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable qLct9R1Ik(gUgBW1mY gugbw1my, gUgBW1mY gugbw1my2, List list, ZoQjxgQI zoQjxgQI) {
        LTAoL lTAoL;
        int i;
        int i2;
        int i3;
        List list2;
        float[] fArr;
        float[] fArr2;
        boolean[] zArr;
        if (zoQjxgQI instanceof LTAoL) {
            lTAoL = (LTAoL) zoQjxgQI;
            int i4 = lTAoL.K9OlLG;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lTAoL.K9OlLG = i4 - Integer.MIN_VALUE;
                Object obj = lTAoL.LyrUgTu;
                i = lTAoL.K9OlLG;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    int size = list.size();
                    float[] fArr3 = new float[size];
                    float[] fArr4 = new float[size];
                    boolean[] zArr2 = new boolean[size];
                    Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(0, size), 64);
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(QsFrG, 10));
                    Iterator it = QsFrG.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it;
                        if (!vga4y9fVar.QVd7WzeM) {
                            break;
                        }
                        int nextInt = vga4y9fVar.nextInt();
                        arrayList.add(EffectDef_p54LN8d.rinpGNjq6(nextInt, Math.min(size, nextInt + 64)));
                    }
                    HGtiPmD5Y hGtiPmD5Y = new HGtiPmD5Y(arrayList, this, list, gugbw1my, gugbw1my2, fArr3, fArr4, zArr2, null);
                    lTAoL.ADIKda = list;
                    lTAoL.AAWjF6fH = fArr3;
                    lTAoL.QVd7WzeM = fArr4;
                    lTAoL.ETXmI = zArr2;
                    lTAoL.yzolvGg = size;
                    lTAoL.K9OlLG = 1;
                    Object AAWjF6fH2 = EffectDef_VVuLd.AAWjF6fH(hGtiPmD5Y, lTAoL);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (AAWjF6fH2 == chvqd) {
                        return chvqd;
                    }
                    i3 = size;
                    list2 = list;
                    fArr = fArr3;
                    fArr2 = fArr4;
                    zArr = zArr2;
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i3 = lTAoL.yzolvGg;
                    zArr = lTAoL.ETXmI;
                    fArr2 = lTAoL.QVd7WzeM;
                    fArr = lTAoL.AAWjF6fH;
                    list2 = lTAoL.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                ArrayList arrayList2 = new ArrayList(i3);
                for (i2 = 0; i2 < i3; i2++) {
                    if (zArr[i2]) {
                        ((iCSxP) list2.get(i2)).f6rOkeW(fArr[i2], fArr2[i2]);
                        arrayList2.add(list2.get(i2));
                    }
                }
                return arrayList2;
            }
        }
        lTAoL = new LTAoL(this, zoQjxgQI);
        Object obj2 = lTAoL.LyrUgTu;
        i = lTAoL.K9OlLG;
        if (i != 0) {
        }
        ArrayList arrayList22 = new ArrayList(i3);
        while (i2 < i3) {
        }
        return arrayList22;
    }

    public int rGxYDgGQl(short[] sArr, int i, int i2, int i3) {
        int i4 = 1;
        int i5 = 255;
        int i6 = 0;
        int i7 = 0;
        while (i2 <= i3) {
            int Ads_i8 = 0;
            for (int UI_i9 = 0; UI_i9 < i2; UI_i9++) {
                int i10 = ((ow) this.pCMOplmOO).whjgU * i;
                Ads_i8 += Math.abs(sArr[i10 + UI_i9] - sArr[(i10 + i2) + UI_i9]);
            }
            int i11 = Ads_i8 * i6;
            int i12 = i4 * i2;
            if (i11 < i12) {
                i4 = Ads_i8;
            }
            if (i11 < i12) {
                i6 = i2;
            }
            int i13 = Ads_i8 * i5;
            int i14 = i7 * i2;
            if (i13 > i14) {
                i7 = Ads_i8;
            }
            if (i13 > i14) {
                i5 = i2;
            }
            i2++;
        }
        this.f6rOkeW = i4 / i6;
        this.whjgU = i7 / i5;
        return i6;
    }

    @Override // defpackage.zv
    public void rj2oTU(int i) {
        this.UgSSdblux = O6GpiiET((short[]) this.UgSSdblux, ((ow) this.pCMOplmOO).QVd7WzeM, i);
    }

    @Override // defpackage.zv
    public int ul9uLJUM(int i, int i2, int i3) {
        return rGxYDgGQl((short[]) this.l844Z, i, i2, i3);
    }

    @Override // defpackage.zv
    public void wZgCypW(long j, long j2, int i) {
        int i2 = 0;
        while (true) {
            ow owVar = (ow) this.pCMOplmOO;
            int i3 = owVar.whjgU;
            if (i2 >= i3) {
                return;
            }
            short[] sArr = (short[]) this.UgSSdblux;
            int i4 = owVar.QVd7WzeM;
            short[] sArr2 = (short[]) this.HFMOOd6dn;
            int i5 = (i * i3) + i2;
            short s = sArr2[i5];
            short s2 = sArr2[i5 + i3];
            long j3 = owVar.LyrUgTu * j;
            long j4 = owVar.yzolvGg * j2;
            long j5 = (r2 + 1) * j2;
            int i6 = i2;
            long j6 = j5 - j4;
            long j7 = j5 - j3;
            sArr[(i4 * i3) + i6] = (short) ((((j6 - j7) * s2) + (j7 * s)) / j6);
            i2 = i6 + 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object whjgU(QaVInR qaVInR, long j, ZoQjxgQI zoQjxgQI) {
        wW3Xxo8 ww3xxo8;
        int i;
        gUgBW1mY gugbw1my;
        int size;
        gUgBW1mY gugbw1my2;
        hYcqyvGd hycqyvgd;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        float f;
        float max;
        Iterator it;
        float[] fArr;
        int i11;
        int i12;
        ArrayList arrayList = (ArrayList) this.HFMOOd6dn;
        byjmRN byjmrn = (byjmRN) this.ul9uLJUM;
        if (zoQjxgQI instanceof wW3Xxo8) {
            ww3xxo8 = (wW3Xxo8) zoQjxgQI;
            int i13 = ww3xxo8.LyrUgTu;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                ww3xxo8.LyrUgTu = i13 - Integer.MIN_VALUE;
                Object obj = ww3xxo8.ETXmI;
                i = ww3xxo8.LyrUgTu;
                boolean Ads_z = true;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (arrayList.isEmpty()) {
                        this.whjgU = qaVInR.f6rOkeW;
                        this.ezDzCv6 = qaVInR.whjgU;
                    }
                    if (qaVInR.f6rOkeW != this.whjgU || qaVInR.whjgU != this.ezDzCv6) {
                        Analytics_hLre3N.wZgCypW("frame size changed mid-clip");
                        return null;
                    }
                    gugbw1my = new gUgBW1mY(qaVInR);
                    size = arrayList.size();
                    arrayList.add(new Long(j));
                    gUgBW1mY gugbw1my3 = (gUgBW1mY) this.pCMOplmOO;
                    if (gugbw1my3 != null && !((ArrayList) this.UgSSdblux).isEmpty()) {
                        ArrayList arrayList2 = (ArrayList) this.UgSSdblux;
                        ww3xxo8.ADIKda = gugbw1my;
                        ww3xxo8.AAWjF6fH = this;
                        ww3xxo8.QVd7WzeM = size;
                        ww3xxo8.LyrUgTu = 1;
                        Serializable qLct9R1Ik = qLct9R1Ik(gugbw1my3, gugbw1my, arrayList2, ww3xxo8);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (qLct9R1Ik == chvqd) {
                            return chvqd;
                        }
                        gugbw1my2 = gugbw1my;
                        obj = qLct9R1Ik;
                        hycqyvgd = this;
                    }
                    if (((ArrayList) this.UgSSdblux).size() >= 200.0f || (((ArrayList) this.UgSSdblux).size() < 360.0f && size % 3 == 0)) {
                        pBbhew pbbhew = (pBbhew) ((ArrayList) gugbw1my.AAWjF6fH).get(0);
                        QaVInR qaVInR2 = pbbhew.f6rOkeW;
                        i2 = qaVInR2.f6rOkeW;
                        i3 = qaVInR2.whjgU;
                        int i14 = 3;
                        i4 = byjmrn.f6rOkeW + 3;
                        i5 = i4 * 2;
                        if (i2 > i5 && i3 > i5) {
                            i6 = i2 * i3;
                            float[] fArr2 = new float[i6];
                            float[] fArr3 = new float[i6];
                            float[] fArr4 = new float[i6];
                            i7 = 0;
                            while (i7 < i3) {
                                int i15 = i7 * i2;
                                int i16 = i2 - 3;
                                boolean z2 = Ads_z;
                                int i17 = i14;
                                while (i17 < i16) {
                                    int i18 = -3;
                                    float f2 = TimelineKeyframeEngine.ezDzCv6;
                                    float f3 = TimelineKeyframeEngine.ezDzCv6;
                                    float f4 = TimelineKeyframeEngine.ezDzCv6;
                                    while (true) {
                                        i11 = i15 + i17;
                                        int i19 = i11 + i18;
                                        float f5 = pbbhew.whjgU[i19];
                                        i12 = i17;
                                        float f6 = pbbhew.ezDzCv6[i19];
                                        f2 = (f5 * f5) + f2;
                                        f3 = (f5 * f6) + f3;
                                        f4 = (f6 * f6) + f4;
                                        if (i18 != 3) {
                                            i18++;
                                            i17 = i12;
                                        }
                                    }
                                    fArr2[i11] = f2;
                                    fArr3[i11] = f3;
                                    fArr4[i11] = f4;
                                    i17 = i12 + 1;
                                }
                                i7++;
                                Ads_z = z2;
                                i14 = 3;
                            }
                            boolean z3 = Ads_z;
                            float[] fArr5 = new float[i6];
                            Ads_i8 = i3 - i4;
                            UI_i9 = i4;
                            while (UI_i9 < Ads_i8) {
                                int i20 = i2 - i4;
                                int DataModel_i21 = i4;
                                while (DataModel_i21 < i20) {
                                    int i22 = -3;
                                    float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                                    float f8 = TimelineKeyframeEngine.ezDzCv6;
                                    float Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
                                    while (true) {
                                        int u7AVZt5 = x81uH1X.u7AVZt5(UI_i9, i22, i2, DataModel_i21);
                                        UI_f7 += fArr2[u7AVZt5];
                                        f8 += fArr3[u7AVZt5];
                                        Ads_f9 += fArr4[u7AVZt5];
                                        fArr = fArr5;
                                        if (i22 != 3) {
                                            i22++;
                                            fArr5 = fArr;
                                        }
                                    }
                                    float f10 = UI_f7 * 0.020408163f;
                                    float f11 = f8 * 0.020408163f;
                                    float f12 = Ads_f9 * 0.020408163f;
                                    float f13 = (f10 + f12) * 0.5f;
                                    float f14 = (f10 - f12) * 0.5f;
                                    fArr[(UI_i9 * i2) + DataModel_i21] = f13 - ((float) Math.sqrt((f11 * f11) + (f14 * f14)));
                                    DataModel_i21++;
                                    UI_i9 = UI_i9;
                                    i20 = i20;
                                    fArr5 = fArr;
                                }
                                UI_i9++;
                            }
                            float[] fArr6 = fArr5;
                            f = TimelineKeyframeEngine.ezDzCv6;
                            for (i10 = 0; i10 < i6; i10++) {
                                float f15 = fArr6[i10];
                                if (f15 > f) {
                                    f = f15;
                                }
                            }
                            max = Math.max(0.002f * f, 5.0E-5f);
                            if (f >= max) {
                                float f16 = i2;
                                int i23 = (int) (f16 / 10.0f);
                                int i24 = i23 + 1;
                                float f17 = i3;
                                int i25 = (int) (f17 / 10.0f);
                                int i26 = i25 + 1;
                                boolean[] zArr = new boolean[i24 * i26];
                                Iterator it2 = ((ArrayList) this.UgSSdblux).iterator();
                                it2.getClass();
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    next.getClass();
                                    float f18 = max;
                                    iCSxP icsxp = (iCSxP) next;
                                    int i27 = i3;
                                    float[] fArr7 = icsxp.ezDzCv6;
                                    int i28 = icsxp.l844Z;
                                    float f19 = fArr7[i28 - 1];
                                    zArr[(EffectDef_p54LN8d.Nz1TwXGk((int) (icsxp.ul9uLJUM[i28 - 1] / 10.0f), 0, i25) * i24) + EffectDef_p54LN8d.Nz1TwXGk((int) (f19 / 10.0f), 0, i23)] = z3;
                                    max = f18;
                                    i3 = i27;
                                }
                                float f20 = max;
                                int i29 = i3;
                                int size2 = 400 - ((ArrayList) this.UgSSdblux).size();
                                if (size2 > 0) {
                                    int i30 = i2;
                                    float sqrt = (float) Math.sqrt((f16 * f17) / 400.0f);
                                    if (sqrt < 10.0f) {
                                        sqrt = 10.0f;
                                    }
                                    int i31 = (int) (f16 / sqrt);
                                    if (i31 < z3) {
                                        i31 = z3 ? 1 : 0;
                                    }
                                    int i32 = (int) (f17 / sqrt);
                                    if (i32 < z3) {
                                        i32 = 1;
                                    }
                                    ArrayList arrayList3 = new ArrayList(i31 * i32);
                                    int i33 = 0;
                                    while (i33 < i32) {
                                        int i34 = i32;
                                        int i35 = 0;
                                        while (i35 < i31) {
                                            int i36 = i35;
                                            int max2 = Math.max(i4, (i35 * i30) / i31);
                                            int i37 = i36 + 1;
                                            int i38 = i31;
                                            int min = Math.min(i30 - i4, (i37 * i30) / i38);
                                            int max3 = Math.max(i4, (i33 * i29) / i34);
                                            int i39 = i4;
                                            int min2 = Math.min(Ads_i8, ((i33 + 1) * i29) / i34);
                                            int i40 = Ads_i8;
                                            int i41 = i30;
                                            int i42 = i33;
                                            int i43 = -1;
                                            int i44 = -1;
                                            float f21 = f20;
                                            while (max3 < min2) {
                                                int i45 = max3 * i41;
                                                int i46 = min2;
                                                for (int i47 = max2; i47 < min; i47++) {
                                                    float f22 = fArr6[i45 + i47];
                                                    if (f22 > f21) {
                                                        i43 = i47;
                                                        i44 = max3;
                                                        f21 = f22;
                                                    }
                                                }
                                                max3++;
                                                min2 = i46;
                                            }
                                            if (i43 >= 0) {
                                                arrayList3.add(new Lgwgrg(f21, i43, i44));
                                            }
                                            i35 = i37;
                                            Ads_i8 = i40;
                                            i31 = i38;
                                            i4 = i39;
                                            i30 = i41;
                                            i33 = i42;
                                        }
                                        i33++;
                                        i32 = i34;
                                    }
                                    if (arrayList3.size() > 1) {
                                        ZX2rm3VDs.CaRhJh1(arrayList3, new hmdnWs(11));
                                    }
                                    Iterator it3 = arrayList3.iterator();
                                    it3.getClass();
                                    int i48 = 0;
                                    while (it3.hasNext()) {
                                        Object next2 = it3.next();
                                        next2.getClass();
                                        Lgwgrg lgwgrg = (Lgwgrg) next2;
                                        if (i48 >= size2) {
                                            break;
                                        }
                                        float f23 = lgwgrg.f6rOkeW;
                                        float f24 = lgwgrg.whjgU;
                                        int i49 = (int) (f23 / 10.0f);
                                        int i50 = (int) (f24 / 10.0f);
                                        int DataModel_i51 = size2;
                                        int UI_i52 = -1;
                                        while (true) {
                                            if (UI_i52 >= 2) {
                                                it = it3;
                                                int i53 = this.f6rOkeW;
                                                this.f6rOkeW = i53 + 1;
                                                iCSxP icsxp2 = new iCSxP(i53, size);
                                                icsxp2.f6rOkeW(f23, f24);
                                                ((ArrayList) this.l844Z).add(icsxp2);
                                                ((ArrayList) this.UgSSdblux).add(icsxp2);
                                                zArr[(EffectDef_p54LN8d.Nz1TwXGk(i50, 0, i25) * i24) + EffectDef_p54LN8d.Nz1TwXGk(i49, 0, i23)] = true;
                                                i48++;
                                                break;
                                            }
                                            it = it3;
                                            int i54 = -1;
                                            for (int i55 = 2; i54 < i55; i55 = 2) {
                                                int i56 = i49 + i54;
                                                int i57 = i54;
                                                int i58 = i50 + UI_i52;
                                                if (i56 < 0 || i58 < 0 || i56 >= i24 || i58 >= i26 || !zArr[(i58 * i24) + i56]) {
                                                    i54 = i57 + 1;
                                                }
                                            }
                                            UI_i52++;
                                            it3 = it;
                                        }
                                        it3 = it;
                                        size2 = DataModel_i51;
                                    }
                                }
                            }
                        }
                    }
                    this.pCMOplmOO = gugbw1my;
                    return RHta768t.f6rOkeW;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                size = ww3xxo8.QVd7WzeM;
                hycqyvgd = ww3xxo8.AAWjF6fH;
                gugbw1my2 = ww3xxo8.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                hycqyvgd.UgSSdblux = (ArrayList) obj;
                gugbw1my = gugbw1my2;
                if (((ArrayList) this.UgSSdblux).size() >= 200.0f) {
                }
                pBbhew pbbhew2 = (pBbhew) ((ArrayList) gugbw1my.AAWjF6fH).get(0);
                QaVInR qaVInR22 = pbbhew2.f6rOkeW;
                i2 = qaVInR22.f6rOkeW;
                i3 = qaVInR22.whjgU;
                int i142 = 3;
                i4 = byjmrn.f6rOkeW + 3;
                i5 = i4 * 2;
                if (i2 > i5) {
                    i6 = i2 * i3;
                    float[] fArr22 = new float[i6];
                    float[] fArr32 = new float[i6];
                    float[] fArr42 = new float[i6];
                    i7 = 0;
                    while (i7 < i3) {
                    }
                    boolean MediaCodec_z32 = Ads_z;
                    float[] fArr52 = new float[i6];
                    Ads_i8 = i3 - i4;
                    UI_i9 = i4;
                    while (UI_i9 < Ads_i8) {
                    }
                    float[] fArr62 = fArr52;
                    f = TimelineKeyframeEngine.ezDzCv6;
                    while (i10 < i6) {
                    }
                    max = Math.max(0.002f * f, 5.0E-5f);
                    if (f >= max) {
                    }
                }
                this.pCMOplmOO = gugbw1my;
                return RHta768t.f6rOkeW;
            }
        }
        ww3xxo8 = new wW3Xxo8(this, zoQjxgQI);
        Object obj2 = ww3xxo8.ETXmI;
        i = ww3xxo8.LyrUgTu;
        boolean Ads_z4 = true;
        if (i != 0) {
        }
        hycqyvgd.UgSSdblux = (ArrayList) obj2;
        gugbw1my = gugbw1my2;
        if (((ArrayList) this.UgSSdblux).size() >= 200.0f) {
        }
        pBbhew pbbhew22 = (pBbhew) ((ArrayList) gugbw1my.AAWjF6fH).get(0);
        QaVInR qaVInR222 = pbbhew22.f6rOkeW;
        i2 = qaVInR222.f6rOkeW;
        i3 = qaVInR222.whjgU;
        int i1422 = 3;
        i4 = byjmrn.f6rOkeW + 3;
        i5 = i4 * 2;
        if (i2 > i5) {
        }
        this.pCMOplmOO = gugbw1my;
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.zv
    public void yzolvGg(int i, int i2) {
        for (int i3 = 0; i3 < ((ow) this.pCMOplmOO).whjgU * i2; i3++) {
            ((short[]) this.l844Z)[i + i3] = 0;
        }
    }

    public hYcqyvGd(ow owVar) {
        this.pCMOplmOO = owVar;
        int i = owVar.pCMOplmOO;
        this.ul9uLJUM = new short[i];
        int i2 = i * owVar.whjgU;
        this.l844Z = new short[i2];
        this.UgSSdblux = new short[i2];
        this.HFMOOd6dn = new short[i2];
    }

    public hYcqyvGd(int i, ArrayList arrayList, ArrayList arrayList2, List list, GLRender_MQETX mqetx, PhzDg1d4w phzDg1d4w, int i2, int i3) {
        this.f6rOkeW = i;
        this.ul9uLJUM = arrayList;
        this.l844Z = arrayList2;
        this.UgSSdblux = list;
        this.HFMOOd6dn = mqetx;
        this.pCMOplmOO = phzDg1d4w;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
    }
}
