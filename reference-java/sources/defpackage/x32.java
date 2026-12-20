package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class x32 {
    public long A05T2PMh;
    public final Rpx5juwcg AAWjF6fH;
    public long ABtCvv;
    public final Rpx5juwcg ADIKda;
    public int BeCsUfuE;
    public boolean DeqBrqJkz;
    public l10 ETXmI;
    public int EdgpIq;
    public final ArrayDeque HFMOOd6dn;
    public boolean HyZdy;
    public ByteBuffer IexGxNR;
    public boolean JDp16;
    public Handler Je7HgT;
    public final p32 K9OlLG;
    public boolean LjzdkTaiR;
    public pt LyrUgTu;
    public boolean NypfFTf;
    public float Nz1TwXGk;
    public u32 O6GpiiET;
    public s02 QVd7WzeM;
    public final l51 UgSSdblux;
    public AudioDeviceInfo UhKhm3qDn;
    public long VIhQS3;
    public t32 VqSO4Lt;
    public int YjE2wtb2;
    public long efpUr;
    public final d42 ezDzCv6;
    public final Context f6rOkeW;
    public long j8bBm6Bc;
    public ByteBuffer jFnKp;
    public long kYyJL6z;
    public final ux l844Z;
    public long lfEweIeJ;
    public final Net_M1A8Hm7 nRQYckxJL;
    public long nccOKIk2y;
    public boolean nxY6Wnl;
    public s32 pCMOplmOO;
    public n32 qLct9R1Ik;
    public boolean rDKpR1;
    public u32 rGxYDgGQl;
    public kz rj2oTU;
    public long u7AVZt5;
    public int udFZ2CUi;
    public final ux ul9uLJUM;
    public b1 v1apS;
    public boolean vnhhF08tq;
    public k90 w1oFEcp8;
    public long wDcZsq;
    public int wG8XtF;
    public zr wZgCypW;
    public final r32 whjgU;
    public pt yzolvGg;

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0086, code lost:
    
        r11 = r0.getDeviceId();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x32(NcFkgVSma ncFkgVSma) {
        int deviceId;
        Context context = (Context) ncFkgVSma.ezDzCv6;
        this.f6rOkeW = context == null ? null : context.getApplicationContext();
        this.rj2oTU = kz.whjgU;
        this.nRQYckxJL = (Net_M1A8Hm7) ncFkgVSma.UgSSdblux;
        this.K9OlLG = (p32) ncFkgVSma.l844Z;
        r32 r32Var = new r32();
        this.whjgU = r32Var;
        d42 d42Var = new d42();
        d42Var.yzolvGg = to0.whjgU;
        this.ezDzCv6 = d42Var;
        this.ul9uLJUM = new ux(0);
        this.l844Z = new ux(1);
        this.UgSSdblux = h41.qLct9R1Ik(d42Var, r32Var);
        this.Nz1TwXGk = 1.0f;
        this.udFZ2CUi = 0;
        this.w1oFEcp8 = new k90();
        b1 b1Var = b1.ul9uLJUM;
        this.O6GpiiET = new u32(b1Var, 0L, 0L);
        this.v1apS = b1Var;
        this.LjzdkTaiR = false;
        this.HFMOOd6dn = new ArrayDeque();
        this.ADIKda = new Rpx5juwcg(this);
        this.AAWjF6fH = new Rpx5juwcg(this);
        int i = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && deviceId != 0 && deviceId != -1) {
            i = deviceId;
        }
        this.EdgpIq = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int ezDzCv6(ByteBuffer byteBuffer, int i) {
        int i2;
        int i3;
        int i4;
        byte Ads_b;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        if (i == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i2 = 0;
            } else {
                byte b2 = byteBuffer.get(26);
                int i10 = 28;
                int i11 = 28;
                for (int i12 = 0; i12 < b2; i12++) {
                    i11 += byteBuffer.get(i12 + 27);
                }
                byte b3 = byteBuffer.get(i11 + 26);
                for (int i13 = 0; i13 < b3; i13++) {
                    i10 += byteBuffer.get(i11 + 27 + i13);
                }
                i2 = i11 + i10;
            }
            int i14 = byteBuffer.get(i2 + 26) + 27 + i2;
            return (int) ((Graphics_lc1.IexGxNR(byteBuffer.get(i14), byteBuffer.limit() - i14 > 1 ? byteBuffer.get(i14 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i != 30) {
            switch (i) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int position = byteBuffer.position();
                    String str = to0.f6rOkeW;
                    int i15 = byteBuffer.getInt(position);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        i15 = Integer.reverseBytes(i15);
                    }
                    if ((i15 & (-2097152)) == -2097152 && (i7 = (i15 >>> 19) & 3) != 1 && (Ads_i8 = (i15 >>> 17) & 3) != 0) {
                        int i16 = i15 >>> 12;
                        int i17 = (i15 >>> 10) & 3;
                        int i18 = i16 & 15;
                        if (i18 != 0 && i18 != 15 && i17 != 3) {
                            i6 = 1152;
                            if (Ads_i8 != 1) {
                                if (Ads_i8 != 2) {
                                    i6 = 384;
                                }
                            } else if (i7 != 3) {
                                i6 = 576;
                            }
                            if (i6 == -1) {
                                return i6;
                            }
                            Analytics_hLre3N.whjgU();
                            return 0;
                        }
                    }
                    i6 = -1;
                    if (i6 == -1) {
                    }
                    break;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i) {
                        case 14:
                            int position2 = byteBuffer.position();
                            int limit = byteBuffer.limit() - 10;
                            int i19 = position2;
                            while (true) {
                                if (i19 <= limit) {
                                    String str2 = to0.f6rOkeW;
                                    int i20 = byteBuffer.getInt(i19 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        i20 = Integer.reverseBytes(i20);
                                    }
                                    if ((i20 & (-2)) == -126718022) {
                                        UI_i9 = i19 - position2;
                                    } else {
                                        i19++;
                                    }
                                } else {
                                    UI_i9 = -1;
                                }
                            }
                            if (UI_i9 != -1) {
                                return (40 << ((byteBuffer.get((byteBuffer.position() + UI_i9) + ((byteBuffer.get((byteBuffer.position() + UI_i9) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                            }
                            return 0;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int position3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(position3);
                            return EffectDef_kg2B870dM.NypfFTf(new tg0(16, bArr)).ezDzCv6;
                        case 18:
                            break;
                        default:
                            Analytics_xd5R7wH.UgSSdblux(H6OWkXZ5h.wZgCypW("Unexpected audio encoding: ", i, new StringBuilder(String.valueOf(i).length() + 27)));
                            return 0;
                    }
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return EffectDef_P7QN3tBz.yzolvGg[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int position4 = byteBuffer.position();
        byte b4 = byteBuffer.get(position4);
        if (b4 != -2) {
            if (b4 == -1) {
                i4 = (byteBuffer.get(position4 + 4) & 7) << 4;
                Ads_b = byteBuffer.get(position4 + 7);
            } else if (b4 != 31) {
                i4 = (byteBuffer.get(position4 + 4) & 1) << 6;
                i5 = byteBuffer.get(position4 + 5) & 252;
                i3 = (i5 >> 2) | i4;
            } else {
                i4 = (byteBuffer.get(position4 + 5) & 7) << 4;
                Ads_b = byteBuffer.get(position4 + 6);
            }
            i5 = Ads_b & 60;
            i3 = (i5 >> 2) | i4;
        } else {
            i3 = ((byteBuffer.get(position4 + 4) & 252) >> 2) | ((byteBuffer.get(position4 + 5) & 1) << 6);
        }
        return (i3 + 1) * 32;
    }

    public final void AAWjF6fH() {
        if (this.LyrUgTu != null) {
            pt ptVar = this.yzolvGg;
            if (ptVar != null) {
                this.LyrUgTu = ptVar;
                this.yzolvGg = null;
            }
            try {
                this.LyrUgTu = this.LyrUgTu.whjgU(this.K9OlLG.whjgU(LyrUgTu((i42) this.LyrUgTu.ul9uLJUM)));
            } catch (j12 e) {
                Analytics_BvM6dqV.ADIKda(new m22(e, (i42) this.LyrUgTu.ezDzCv6));
                return;
            }
        }
        f6rOkeW();
    }

    public final void ADIKda() {
        boolean Ads_z;
        Rpx5juwcg rpx5juwcg = this.AAWjF6fH;
        if (this.jFnKp == null) {
            return;
        }
        if (((Exception) rpx5juwcg.QVd7WzeM) != null) {
            synchronized (n32.wZgCypW) {
                Ads_z = n32.VqSO4Lt > 0;
            }
            if (Ads_z || SystemClock.elapsedRealtime() < rpx5juwcg.AAWjF6fH) {
                return;
            }
        }
        int remaining = this.jFnKp.remaining();
        try {
            boolean f6rOkeW = this.qLct9R1Ik.f6rOkeW(this.jFnKp, this.BeCsUfuE);
            this.ABtCvv = SystemClock.elapsedRealtime();
            rpx5juwcg.QVd7WzeM = null;
            rpx5juwcg.ADIKda = -9223372036854775807L;
            rpx5juwcg.AAWjF6fH = -9223372036854775807L;
            this.qLct9R1Ik.whjgU();
            int remaining2 = remaining - this.jFnKp.remaining();
            if (this.LyrUgTu.ezDzCv6()) {
                this.nccOKIk2y += remaining2;
            }
            pt ptVar = this.LyrUgTu;
            if (f6rOkeW) {
                if (!ptVar.ezDzCv6()) {
                    PoseTrack_ATPsxy9L.QsFrG(this.jFnKp == this.IexGxNR);
                    this.efpUr = ((this.wG8XtF * this.BeCsUfuE) - this.wDcZsq) + this.efpUr;
                    this.wDcZsq = 0L;
                }
                this.jFnKp = null;
                return;
            }
            if (ptVar.ezDzCv6() || remaining2 <= 0) {
                return;
            }
            PoseTrack_ATPsxy9L.QsFrG(this.YjE2wtb2 > 0);
            long LjzdkTaiR = to0.LjzdkTaiR(this.YjE2wtb2 - this.jFnKp.remaining(), this.wG8XtF * this.BeCsUfuE, this.YjE2wtb2, RoundingMode.CEILING);
            this.efpUr += LjzdkTaiR - this.wDcZsq;
            this.wDcZsq = LjzdkTaiR;
        } catch (h12 e) {
            boolean z2 = e.AAWjF6fH;
            if (z2) {
                if (yzolvGg() <= 0) {
                    if (this.qLct9R1Ik.whjgU()) {
                        this.LyrUgTu.getClass();
                    }
                }
                r2 = true;
            }
            o22 o22Var = new o22(e.ADIKda, (i42) this.LyrUgTu.ezDzCv6, r2);
            l10 l10Var = this.ETXmI;
            if (l10Var != null) {
                l10Var.JDp16(o22Var);
            }
            if (z2) {
                throw o22Var;
            }
            rpx5juwcg.whjgU(o22Var);
        }
    }

    public final boolean ETXmI() {
        return this.qLct9R1Ik != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0042 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean HFMOOd6dn() {
        ByteBuffer byteBuffer;
        if (!this.wZgCypW.whjgU()) {
            ADIKda();
            return this.jFnKp == null;
        }
        zr zrVar = this.wZgCypW;
        if (zrVar.whjgU() && !zrVar.ul9uLJUM) {
            zrVar.ul9uLJUM = true;
            ((qu) zrVar.whjgU.get(0)).whjgU();
        }
        UgSSdblux();
        if (!this.wZgCypW.ezDzCv6() || ((byteBuffer = this.jFnKp) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final int K9OlLG(i42 i42Var) {
        boolean Ads_z;
        int i = i42Var.BeCsUfuE;
        if (!to0.ul9uLJUM(i) || i == 2) {
            Ads_z = false;
        } else {
            f32 f32Var = new f32(i42Var);
            f32Var.IexGxNR = 2;
            i42Var = new i42(f32Var);
            Ads_z = true;
        }
        int i2 = this.K9OlLG.f6rOkeW(LyrUgTu(i42Var)).ul9uLJUM;
        if (i2 != 1) {
            if (i2 != 2) {
                return 0;
            }
            if (!Ads_z) {
                return 2;
            }
        }
        return 1;
    }

    public final k12 LyrUgTu(i42 i42Var) {
        k12 k12Var = new k12(i42Var);
        k12Var.whjgU = this.rj2oTU;
        k12Var.ezDzCv6 = this.UhKhm3qDn;
        k12Var.ul9uLJUM = this.udFZ2CUi;
        k12Var.UgSSdblux = -1;
        k12Var.l844Z = this.EdgpIq;
        return new k12(k12Var);
    }

    public final void QVd7WzeM(long j) {
        b1 b1Var;
        boolean ezDzCv6 = this.LyrUgTu.ezDzCv6();
        boolean Ads_z = false;
        Net_M1A8Hm7 m1A8Hm7 = this.nRQYckxJL;
        if (ezDzCv6) {
            int i = ((i42) this.LyrUgTu.ezDzCv6).BeCsUfuE;
            b1Var = this.v1apS;
            dx dxVar = (dx) m1A8Hm7.ETXmI;
            float f = b1Var.f6rOkeW;
            dxVar.getClass();
            PoseTrack_ATPsxy9L.IexGxNR(f > TimelineKeyframeEngine.ezDzCv6);
            if (dxVar.ezDzCv6 != f) {
                dxVar.ezDzCv6 = f;
                dxVar.ADIKda = true;
            }
            float f2 = b1Var.whjgU;
            PoseTrack_ATPsxy9L.IexGxNR(f2 > TimelineKeyframeEngine.ezDzCv6);
            if (dxVar.ul9uLJUM != f2) {
                dxVar.ul9uLJUM = f2;
                dxVar.ADIKda = true;
            }
        } else {
            b1Var = b1.ul9uLJUM;
        }
        b1 b1Var2 = b1Var;
        this.v1apS = b1Var2;
        if (this.LyrUgTu.ezDzCv6()) {
            int i2 = ((i42) this.LyrUgTu.ezDzCv6).BeCsUfuE;
            Ads_z = this.LjzdkTaiR;
            ((b42) m1A8Hm7.QVd7WzeM).AAWjF6fH = Ads_z;
        }
        this.LjzdkTaiR = Ads_z;
        this.HFMOOd6dn.add(new u32(b1Var2, Math.max(0L, j), to0.v1apS(((r12) this.LyrUgTu.l844Z).whjgU, yzolvGg())));
        ul9uLJUM(j);
        l10 l10Var = this.ETXmI;
        if (l10Var != null) {
            boolean z2 = this.LjzdkTaiR;
            c62 c62Var = ((MediaCodec_z32) l10Var.AAWjF6fH).Wfzx5PyIL;
            Handler handler = (Handler) c62Var.f6rOkeW;
            if (handler != null) {
                handler.post(new kl(c62Var, z2, 4));
            }
        }
    }

    public final void UgSSdblux() {
        ByteBuffer byteBuffer;
        ADIKda();
        if (this.jFnKp != null) {
            return;
        }
        if (!this.wZgCypW.whjgU()) {
            ByteBuffer byteBuffer2 = this.IexGxNR;
            if (byteBuffer2 != null) {
                pCMOplmOO(byteBuffer2);
                ADIKda();
                return;
            }
            return;
        }
        while (!this.wZgCypW.ezDzCv6()) {
            do {
                zr zrVar = this.wZgCypW;
                if (zrVar.whjgU()) {
                    ByteBuffer byteBuffer3 = zrVar.ezDzCv6[zrVar.l844Z()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        zrVar.ul9uLJUM(qu.f6rOkeW);
                        byteBuffer = zrVar.ezDzCv6[zrVar.l844Z()];
                    }
                } else {
                    byteBuffer = qu.f6rOkeW;
                }
                if (byteBuffer.hasRemaining()) {
                    pCMOplmOO(byteBuffer);
                    ADIKda();
                } else {
                    ByteBuffer byteBuffer4 = this.IexGxNR;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    zr zrVar2 = this.wZgCypW;
                    ByteBuffer byteBuffer5 = this.IexGxNR;
                    if (zrVar2.whjgU() && !zrVar2.ul9uLJUM) {
                        zrVar2.ul9uLJUM(byteBuffer5);
                    }
                }
            } while (this.jFnKp == null);
            return;
        }
    }

    public final void VqSO4Lt(l22 l22Var) {
        zr zrVar;
        int i;
        int i2;
        i42 i42Var;
        t32 t32Var = this.VqSO4Lt;
        p32 p32Var = this.K9OlLG;
        if (t32Var == null && this.f6rOkeW != null) {
            t32 t32Var2 = new t32(this);
            this.VqSO4Lt = t32Var2;
            p32Var.l844Z();
            if (p32Var.ezDzCv6 == null) {
                p32Var.ezDzCv6 = new kc0(Thread.currentThread());
            }
            p32Var.ezDzCv6.f6rOkeW(t32Var2);
        }
        i42 i42Var2 = l22Var.f6rOkeW;
        String str = i42Var2.wZgCypW;
        int i3 = i42Var2.j8bBm6Bc;
        if ("audio/raw".equals(str)) {
            int i4 = i42Var2.BeCsUfuE;
            PoseTrack_ATPsxy9L.IexGxNR(to0.ul9uLJUM(i4));
            i = to0.UgSSdblux(i4) * i3;
            c41 c41Var = new c41(4);
            c41Var.whjgU(this.UgSSdblux);
            c41Var.f6rOkeW(this.ul9uLJUM);
            qu[] quVarArr = (qu[]) this.nRQYckxJL.AAWjF6fH;
            PoseTrack_Ws70Ncn.YjE2wtb2(2, quVarArr);
            c41Var.l844Z(2);
            System.arraycopy(quVarArr, 0, c41Var.f6rOkeW, c41Var.whjgU, 2);
            c41Var.whjgU += 2;
            zrVar = new zr(c41Var.UgSSdblux());
            if (zrVar.equals(this.wZgCypW)) {
                zrVar = this.wZgCypW;
            }
            int i5 = i42Var2.jFnKp;
            int i6 = i42Var2.HyZdy;
            d42 d42Var = this.ezDzCv6;
            d42Var.ADIKda = i5;
            d42Var.AAWjF6fH = i6;
            this.whjgU.ADIKda = l22Var.whjgU;
            try {
                os f6rOkeW = zrVar.f6rOkeW(new os(i42Var2.IexGxNR, i3, i4));
                f32 f32Var = new f32(i42Var2);
                int i7 = f6rOkeW.ezDzCv6;
                f32Var.IexGxNR = i7;
                f32Var.Nz1TwXGk = f6rOkeW.f6rOkeW;
                int Ads_i8 = f6rOkeW.whjgU;
                f32Var.lfEweIeJ = Ads_i8;
                f32Var.j8bBm6Bc = Ads_i8 == i3 ? i42Var2.Nz1TwXGk : -1;
                i42Var = new i42(f32Var);
                i2 = to0.UgSSdblux(i7) * Ads_i8;
            } catch (du e) {
                throw new m22(e, i42Var2);
            }
        } else {
            zrVar = new zr(l51.yzolvGg);
            i = -1;
            i2 = -1;
            i42Var = i42Var2;
        }
        zr zrVar2 = zrVar;
        k12 LyrUgTu = LyrUgTu(i42Var);
        i42 i42Var3 = LyrUgTu.f6rOkeW;
        try {
            r12 whjgU = p32Var.whjgU(LyrUgTu);
            if (whjgU.f6rOkeW == 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(false).length() + 36);
                sb.append("Invalid output encoding (isOffload=false)");
                throw new m22(sb.toString(), i42Var3);
            }
            if (whjgU.ezDzCv6 == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(false).length() + 42);
                sb2.append("Invalid output channel config (isOffload=false)");
                throw new m22(sb2.toString(), i42Var3);
            }
            g8 g8Var = l22Var.ezDzCv6;
            w52 w52Var = l22Var.ul9uLJUM;
            pt ptVar = new pt(i42Var2, i42Var, i, i2, whjgU, zrVar2, g8Var, w52Var != null ? w52Var.f6rOkeW : null);
            if (ETXmI()) {
                this.yzolvGg = ptVar;
            } else {
                this.LyrUgTu = ptVar;
            }
        } catch (j12 e2) {
            throw new m22(e2, i42Var2);
        }
    }

    public final void f6rOkeW() {
        if (ETXmI()) {
            this.kYyJL6z = 0L;
            this.u7AVZt5 = 0L;
            this.nccOKIk2y = 0L;
            this.efpUr = 0L;
            int i = 0;
            this.wG8XtF = 0;
            this.YjE2wtb2 = 0;
            this.wDcZsq = 0L;
            this.O6GpiiET = new u32(this.v1apS, 0L, 0L);
            this.lfEweIeJ = 0L;
            this.rGxYDgGQl = null;
            this.HFMOOd6dn.clear();
            this.IexGxNR = null;
            this.BeCsUfuE = 0;
            this.jFnKp = null;
            this.DeqBrqJkz = false;
            this.HyZdy = false;
            this.nxY6Wnl = false;
            this.ezDzCv6.wZgCypW = 0L;
            ul9uLJUM(-9223372036854775807L);
            this.pCMOplmOO = null;
            pt ptVar = this.yzolvGg;
            if (ptVar != null) {
                this.LyrUgTu = ptVar;
                this.yzolvGg = null;
            }
            n32 n32Var = this.qLct9R1Ik;
            if (n32Var.l844Z.ul9uLJUM.getPlayState() == 3) {
                n32Var.f6rOkeW.pause();
            }
            if (Build.VERSION.SDK_INT >= 29 && n32Var.whjgU()) {
                Net_M1A8Hm7 m1A8Hm7 = n32Var.pCMOplmOO;
                m1A8Hm7.getClass();
                ((n32) m1A8Hm7.ETXmI).f6rOkeW.unregisterStreamEventCallback((k32) m1A8Hm7.QVd7WzeM);
                ((Handler) m1A8Hm7.AAWjF6fH).removeCallbacksAndMessages(null);
            }
            UI_ktUO5n5xH ktuo5n5xh = n32Var.ul9uLJUM;
            if (ktuo5n5xh != null) {
                z22 z22Var = (z22) ktuo5n5xh.yzolvGg;
                z22Var.getClass();
                ((AudioTrack) ktuo5n5xh.AAWjF6fH).removeOnRoutingChangedListener(z22Var);
                ktuo5n5xh.yzolvGg = null;
                n32Var.ul9uLJUM = null;
            }
            AudioTrack audioTrack = n32Var.f6rOkeW;
            kc0 kc0Var = n32Var.ADIKda;
            Handler K9OlLG = to0.K9OlLG();
            synchronized (n32.wZgCypW) {
                try {
                    if (n32.K9OlLG == null) {
                        n32.K9OlLG = Executors.newSingleThreadScheduledExecutor(new fTo5hQ(3));
                    }
                    n32.VqSO4Lt++;
                    n32.K9OlLG.schedule(new v22(i, audioTrack, K9OlLG, kc0Var), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.qLct9R1Ik = null;
        }
        Rpx5juwcg rpx5juwcg = this.AAWjF6fH;
        rpx5juwcg.QVd7WzeM = null;
        rpx5juwcg.ADIKda = -9223372036854775807L;
        rpx5juwcg.AAWjF6fH = -9223372036854775807L;
        Rpx5juwcg rpx5juwcg2 = this.ADIKda;
        rpx5juwcg2.QVd7WzeM = null;
        rpx5juwcg2.ADIKda = -9223372036854775807L;
        rpx5juwcg2.AAWjF6fH = -9223372036854775807L;
        this.A05T2PMh = 0L;
        this.VIhQS3 = 0L;
        Handler handler = this.Je7HgT;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final n32 l844Z(r12 r12Var) {
        try {
            return this.K9OlLG.ezDzCv6(r12Var);
        } catch (o12 e) {
            int i = r12Var.whjgU;
            int i2 = r12Var.ezDzCv6;
            int i3 = r12Var.f6rOkeW;
            int i4 = r12Var.ul9uLJUM;
            String valueOf = String.valueOf((i42) this.LyrUgTu.ezDzCv6);
            int length = String.valueOf(i).length();
            int length2 = String.valueOf(i2).length();
            int length3 = String.valueOf(i3).length();
            StringBuilder sb = new StringBuilder(length + 34 + length2 + 2 + length3 + 2 + String.valueOf(i4).length() + 2 + valueOf.length());
            cJndfciT.O6GpiiET(i, i2, "AudioTrack init failed 0 Config(", ", ", sb);
            cJndfciT.O6GpiiET(i3, i4, ", ", ", ", sb);
            n22 n22Var = new n22(lwH0w.LyrUgTu(") ", valueOf, "", sb), e);
            l10 l10Var = this.ETXmI;
            if (l10Var == null) {
                throw n22Var;
            }
            l10Var.JDp16(n22Var);
            throw n22Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a0, code lost:
    
        if (r3 < defpackage.TimelineKeyframeEngine.ezDzCv6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
    
        if (r3 < 0.0d) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bd, code lost:
    
        r3 = (-r3) * (-2.147483648E9d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00c3, code lost:
    
        r3 = r3 * 2.147483647E9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00e0, code lost:
    
        if (r3 < defpackage.TimelineKeyframeEngine.ezDzCv6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00e2, code lost:
    
        r3 = (-r3) * (-2.1474836E9f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00e8, code lost:
    
        r3 = r3 * 2.1474836E9f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00f9, code lost:
    
        if (r3 < 0.0d) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        long j;
        int i;
        int i2;
        int i3;
        float max;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        double max2;
        double d;
        PoseTrack_ATPsxy9L.QsFrG(this.jFnKp == null);
        if (byteBuffer.hasRemaining()) {
            if (this.LyrUgTu.ezDzCv6()) {
                int LjzdkTaiR = (int) to0.LjzdkTaiR(to0.O6GpiiET(20L), ((r12) this.LyrUgTu.l844Z).whjgU, 1000000L, RoundingMode.UP);
                long yzolvGg = yzolvGg();
                long j2 = LjzdkTaiR;
                if (yzolvGg < j2) {
                    pt ptVar = this.LyrUgTu;
                    int i11 = ((r12) ptVar.l844Z).f6rOkeW;
                    int i12 = ptVar.whjgU;
                    ByteBuffer order = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    int i13 = (int) yzolvGg;
                    while (byteBuffer.hasRemaining() && i13 < LjzdkTaiR) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 != 4) {
                                    if (i11 != 21) {
                                        if (i11 == 22) {
                                            j = j2;
                                            i7 = byteBuffer.get() & 255;
                                            Ads_i8 = (byteBuffer.get() & 255) << 8;
                                            UI_i9 = (byteBuffer.get() & 255) << 16;
                                            i10 = (byteBuffer.get() & 255) << 24;
                                        } else if (i11 == 268435456) {
                                            j = j2;
                                            i = (byteBuffer.get() & 255) << 24;
                                            i2 = (byteBuffer.get() & 255) << 16;
                                        } else if (i11 == 1342177280) {
                                            j = j2;
                                            i4 = (byteBuffer.get() & 255) << 24;
                                            i5 = (byteBuffer.get() & 255) << 16;
                                            i6 = (byteBuffer.get() & 255) << 8;
                                        } else if (i11 != 1610612736) {
                                            j = j2;
                                            if (i11 == 1879048192) {
                                                max2 = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                            } else if (i11 == 1895825408) {
                                                max = Math.max(-1.0f, Math.min(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), 1.0f));
                                            } else {
                                                if (i11 != 1912602624) {
                                                    Analytics_xd5R7wH.ADIKda();
                                                    return;
                                                }
                                                max2 = Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), 1.0d));
                                            }
                                            i3 = (int) d;
                                        } else {
                                            j = j2;
                                            i7 = (byteBuffer.get() & 255) << 24;
                                            Ads_i8 = (byteBuffer.get() & 255) << 16;
                                            UI_i9 = (byteBuffer.get() & 255) << 8;
                                            i10 = byteBuffer.get() & 255;
                                        }
                                        i3 = i7 | Ads_i8 | UI_i9 | i10;
                                    } else {
                                        j = j2;
                                        i4 = (byteBuffer.get() & 255) << 8;
                                        i5 = (byteBuffer.get() & 255) << 16;
                                        i6 = (byteBuffer.get() & 255) << 24;
                                    }
                                    i3 = i4 | i5 | i6;
                                } else {
                                    j = j2;
                                    max = Math.max(-1.0f, Math.min(byteBuffer.getFloat(), 1.0f));
                                }
                                i3 = (int) f;
                            } else {
                                j = j2;
                                i3 = (byteBuffer.get() & 255) << 24;
                            }
                            int i14 = (int) ((i3 * i13) / j);
                            if (i11 != 2) {
                                order.put((byte) (i14 >> 16));
                                order.put((byte) (i14 >> 24));
                            } else if (i11 == 3) {
                                order.put((byte) (i14 >> 24));
                            } else if (i11 != 4) {
                                if (i11 == 21) {
                                    order.put((byte) (i14 >> 8));
                                    order.put((byte) (i14 >> 16));
                                    order.put((byte) (i14 >> 24));
                                } else if (i11 == 22) {
                                    order.put((byte) i14);
                                    order.put((byte) (i14 >> 8));
                                    order.put((byte) (i14 >> 16));
                                    order.put((byte) (i14 >> 24));
                                } else if (i11 == 268435456) {
                                    order.put((byte) (i14 >> 24));
                                    order.put((byte) (i14 >> 16));
                                } else if (i11 == 1342177280) {
                                    order.put((byte) (i14 >> 24));
                                    order.put((byte) (i14 >> 16));
                                    order.put((byte) (i14 >> 8));
                                } else if (i11 == 1610612736) {
                                    order.put((byte) (i14 >> 24));
                                    order.put((byte) (i14 >> 16));
                                    order.put((byte) (i14 >> 8));
                                    order.put((byte) i14);
                                } else if (i11 != 1879048192) {
                                    if (i11 == 1895825408) {
                                        order.putInt(Integer.reverseBytes(Float.floatToIntBits(i14 < 0 ? (-i14) / (-2.1474836E9f) : i14 / 2.1474836E9f)));
                                    } else {
                                        if (i11 != 1912602624) {
                                            Analytics_xd5R7wH.ADIKda();
                                            return;
                                        }
                                        order.putLong(Long.reverseBytes(Double.doubleToLongBits(i14 < 0 ? (-i14) / (-2.147483648E9d) : i14 / 2.147483647E9d)));
                                    }
                                } else if (i14 < 0) {
                                    order.putDouble((-i14) / (-2.147483648E9d));
                                } else {
                                    order.putDouble(i14 / 2.147483647E9d);
                                }
                            } else if (i14 < 0) {
                                order.putFloat((-i14) / (-2.1474836E9f));
                            } else {
                                order.putFloat(i14 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != position + i12) {
                                i13++;
                                position = byteBuffer.position();
                            }
                            j2 = j;
                        } else {
                            j = j2;
                            i = (byteBuffer.get() & 255) << 16;
                            i2 = (byteBuffer.get() & 255) << 24;
                        }
                        i3 = i | i2;
                        int i142 = (int) ((i3 * i13) / j);
                        if (i11 != 2) {
                        }
                        if (byteBuffer.position() != position + i12) {
                        }
                        j2 = j;
                    }
                    order.put(byteBuffer);
                    order.flip();
                    byteBuffer2 = order;
                    this.jFnKp = byteBuffer2;
                }
            }
            byteBuffer2 = byteBuffer;
            this.jFnKp = byteBuffer2;
        }
    }

    public final void qLct9R1Ik() {
        this.vnhhF08tq = true;
        if (ETXmI()) {
            n32 n32Var = this.qLct9R1Ik;
            q32 q32Var = n32Var.l844Z;
            if (q32Var.O6GpiiET != -9223372036854775807L) {
                q32Var.whjgU.getClass();
                q32Var.O6GpiiET = to0.O6GpiiET(SystemClock.elapsedRealtime());
            }
            q32Var.AAWjF6fH = to0.v1apS(q32Var.l844Z, q32Var.ezDzCv6());
            q32Var.pCMOplmOO.f6rOkeW(0);
            if (!n32Var.AAWjF6fH || n32Var.whjgU()) {
                n32Var.f6rOkeW.play();
            }
        }
    }

    public final boolean rGxYDgGQl() {
        if (!ETXmI()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.qLct9R1Ik.whjgU() && this.nxY6Wnl) {
            return false;
        }
        long yzolvGg = yzolvGg();
        long ezDzCv6 = this.qLct9R1Ik.ezDzCv6();
        n32 n32Var = this.qLct9R1Ik;
        n32Var.getClass();
        return yzolvGg > to0.LjzdkTaiR(ezDzCv6, (long) n32Var.f6rOkeW.getSampleRate(), 1000000L, RoundingMode.UP);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x02a5, code lost:
    
        if (r0 != 0) goto L150;
     */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean rj2oTU(ByteBuffer byteBuffer, long j, int i) {
        boolean Ads_z;
        boolean z2;
        int NypfFTf;
        int i2;
        int i3;
        n32 n32Var;
        MediaCodec_khwFzL khwfzl;
        LogSessionId logSessionId;
        boolean equals;
        long j2;
        long j3;
        LogSessionId unused;
        Rpx5juwcg rpx5juwcg = this.ADIKda;
        ByteBuffer byteBuffer2 = this.IexGxNR;
        PoseTrack_ATPsxy9L.IexGxNR(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.yzolvGg != null) {
            if (HFMOOd6dn()) {
                if (this.qLct9R1Ik != null) {
                    r12 r12Var = (r12) this.LyrUgTu.l844Z;
                    LyrUgTu((i42) this.yzolvGg.ul9uLJUM);
                    if (!((r12) this.yzolvGg.l844Z).equals(r12Var)) {
                        wZgCypW();
                        if (!rGxYDgGQl()) {
                            f6rOkeW();
                            QVd7WzeM(j);
                        }
                    }
                }
                this.LyrUgTu = this.yzolvGg;
                this.yzolvGg = null;
                n32 n32Var2 = this.qLct9R1Ik;
                if (n32Var2 != null && n32Var2.whjgU()) {
                    this.LyrUgTu.getClass();
                }
                QVd7WzeM(j);
            }
            return false;
        }
        if (!ETXmI()) {
            try {
                if (((Exception) rpx5juwcg.QVd7WzeM) != null) {
                    synchronized (n32.wZgCypW) {
                        Ads_z = n32.VqSO4Lt > 0;
                    }
                    if (Ads_z || SystemClock.elapsedRealtime() < rpx5juwcg.AAWjF6fH) {
                        z2 = true;
                        if (!z2) {
                            try {
                                n32Var = l844Z((r12) this.LyrUgTu.l844Z);
                            } catch (n22 e) {
                                r12 r12Var2 = (r12) this.LyrUgTu.l844Z;
                                int i4 = r12Var2.ul9uLJUM;
                                boolean ul9uLJUM = to0.ul9uLJUM(r12Var2.f6rOkeW);
                                pt ptVar = this.LyrUgTu;
                                if (ul9uLJUM) {
                                    NypfFTf = ((r12) ptVar.l844Z).whjgU * ptVar.whjgU;
                                } else {
                                    int i5 = ((i42) ptVar.ezDzCv6).AAWjF6fH;
                                    if (i5 != -1) {
                                        NypfFTf = i5 / 8;
                                    } else {
                                        NypfFTf = EffectDef_BglaSBzKQ.NypfFTf(((r12) ptVar.l844Z).f6rOkeW);
                                        if (NypfFTf == -2147483647) {
                                            NypfFTf = 1000000;
                                        }
                                    }
                                }
                                r12 r12Var3 = (r12) this.LyrUgTu.l844Z;
                                int max = Math.max(NypfFTf, AudioTrack.getMinBufferSize(r12Var3.whjgU, r12Var3.ezDzCv6, r12Var3.f6rOkeW));
                                int i6 = this.LyrUgTu.whjgU;
                                if (i6 != -1) {
                                    i3 = i6;
                                    i2 = i4;
                                } else {
                                    i2 = i4;
                                    i3 = 1;
                                }
                                while (i2 > max) {
                                    int max2 = Math.max(max, i2 / 2);
                                    int i7 = max2 % i3;
                                    int Ads_i8 = i7 != 0 ? (i3 - i7) + max2 : max2;
                                    ok2etWaeM ok2etwaem = new ok2etWaeM((r12) this.LyrUgTu.l844Z);
                                    ok2etwaem.ul9uLJUM = Ads_i8;
                                    r12 r12Var4 = new r12(ok2etwaem);
                                    try {
                                        n32 l844Z = l844Z(r12Var4);
                                        this.LyrUgTu = this.LyrUgTu.whjgU(r12Var4);
                                        n32Var = l844Z;
                                    } catch (n22 e2) {
                                        e.addSuppressed(e2);
                                        i2 = Ads_i8;
                                    }
                                }
                                this.LyrUgTu.getClass();
                                throw e;
                            }
                            this.qLct9R1Ik = n32Var;
                            s32 s32Var = new s32(this, (r12) this.LyrUgTu.l844Z);
                            this.pCMOplmOO = s32Var;
                            this.qLct9R1Ik.ADIKda.f6rOkeW(s32Var);
                            if (this.qLct9R1Ik.whjgU()) {
                                this.LyrUgTu.getClass();
                            }
                            s02 s02Var = this.QVd7WzeM;
                            if (s02Var != null) {
                                n32 n32Var3 = this.qLct9R1Ik;
                                n32Var3.getClass();
                                if (Build.VERSION.SDK_INT >= 31) {
                                    synchronized (s02Var) {
                                        l10 l10Var = s02Var.whjgU;
                                        if (l10Var == null) {
                                            throw null;
                                        }
                                        logSessionId = (LogSessionId) l10Var.AAWjF6fH;
                                    }
                                    unused = LogSessionId.LOG_SESSION_ID_NONE;
                                    equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
                                    if (!equals) {
                                        n32Var3.f6rOkeW.setLogSessionId(logSessionId);
                                    }
                                }
                            }
                            if (ETXmI()) {
                                this.qLct9R1Ik.f6rOkeW.setVolume(this.Nz1TwXGk);
                            }
                            this.w1oFEcp8.getClass();
                            AudioDeviceInfo audioDeviceInfo = this.UhKhm3qDn;
                            if (audioDeviceInfo != null) {
                                this.qLct9R1Ik.f6rOkeW.setPreferredDevice(audioDeviceInfo);
                            }
                            this.rDKpR1 = true;
                            int audioSessionId = this.qLct9R1Ik.f6rOkeW.getAudioSessionId();
                            int UI_i9 = this.udFZ2CUi;
                            this.udFZ2CUi = audioSessionId;
                            l10 l10Var2 = this.ETXmI;
                            if (l10Var2 != null) {
                                Object obj = this.LyrUgTu.l844Z;
                                int i10 = 7;
                                iz1 iz1Var = new iz1(i10);
                                c62 c62Var = ((MediaCodec_z32) l10Var2.AAWjF6fH).Wfzx5PyIL;
                                Handler handler = (Handler) c62Var.f6rOkeW;
                                if (handler != null) {
                                    handler.post(new t12(c62Var, iz1Var, i10));
                                }
                                if (audioSessionId != UI_i9) {
                                    this.NypfFTf = true;
                                    pt ptVar2 = this.LyrUgTu;
                                    ok2etWaeM ok2etwaem2 = new ok2etWaeM((r12) ptVar2.l844Z);
                                    ok2etwaem2.l844Z = this.udFZ2CUi;
                                    this.LyrUgTu = ptVar2.whjgU(new r12(ok2etwaem2));
                                    pt ptVar3 = this.yzolvGg;
                                    if (ptVar3 != null) {
                                        ok2etWaeM ok2etwaem3 = new ok2etWaeM((r12) ptVar3.l844Z);
                                        ok2etwaem3.l844Z = this.udFZ2CUi;
                                        this.yzolvGg = ptVar3.whjgU(new r12(ok2etwaem3));
                                    }
                                    l10 l10Var3 = this.ETXmI;
                                    int i11 = this.udFZ2CUi;
                                    if (Build.VERSION.SDK_INT >= 35 && (khwfzl = ((MediaCodec_z32) l10Var3.AAWjF6fH).s58UT5AXy) != null) {
                                        khwfzl.LjzdkTaiR(i11);
                                    }
                                    c62 c62Var2 = ((MediaCodec_z32) l10Var3.AAWjF6fH).Wfzx5PyIL;
                                    Handler handler2 = (Handler) c62Var2.f6rOkeW;
                                    if (handler2 != null) {
                                        handler2.post(new WorkMgr_MmKZ60O(c62Var2, i11, 9));
                                    }
                                }
                            }
                        }
                        return false;
                    }
                }
                z2 = false;
                if (!z2) {
                }
                return false;
            } catch (n22 e3) {
                rpx5juwcg.whjgU(e3);
                return false;
            }
        }
        rpx5juwcg.QVd7WzeM = null;
        rpx5juwcg.ADIKda = -9223372036854775807L;
        rpx5juwcg.AAWjF6fH = -9223372036854775807L;
        if (this.rDKpR1) {
            this.lfEweIeJ = Math.max(0L, j);
            this.JDp16 = false;
            this.rDKpR1 = false;
            QVd7WzeM(j);
            if (this.vnhhF08tq) {
                qLct9R1Ik();
            }
        }
        if (this.IexGxNR == null) {
            PoseTrack_ATPsxy9L.IexGxNR(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                if (!this.LyrUgTu.ezDzCv6() && this.wG8XtF == 0) {
                    int ezDzCv6 = ezDzCv6(byteBuffer, ((r12) this.LyrUgTu.l844Z).f6rOkeW);
                    this.wG8XtF = ezDzCv6;
                }
                if (this.rGxYDgGQl != null) {
                    if (HFMOOd6dn()) {
                        QVd7WzeM(j);
                        this.rGxYDgGQl = null;
                    }
                    return false;
                }
                long j4 = this.lfEweIeJ;
                pt ptVar4 = this.LyrUgTu;
                if (ptVar4.ezDzCv6()) {
                    j2 = -9223372036854775807L;
                    j3 = this.kYyJL6z / this.LyrUgTu.f6rOkeW;
                } else {
                    j2 = -9223372036854775807L;
                    j3 = this.u7AVZt5;
                }
                long v1apS = to0.v1apS(((i42) ptVar4.ezDzCv6).IexGxNR, j3 - this.ezDzCv6.wZgCypW) + j4;
                if (!this.JDp16 && Math.abs(v1apS - j) > 200000) {
                    l10 l10Var4 = this.ETXmI;
                    if (l10Var4 != null) {
                        StringBuilder sb = new StringBuilder(String.valueOf(v1apS).length() + 63 + String.valueOf(j).length());
                        x81uH1X.rGxYDgGQl(sb, "Unexpected audio track timestamp discontinuity: expected ", v1apS, ", got ");
                        sb.append(j);
                        l10Var4.JDp16(new GWv0u(sb.toString(), 13));
                    }
                    this.JDp16 = true;
                }
                if (this.JDp16) {
                    if (HFMOOd6dn()) {
                        long j5 = j - v1apS;
                        this.lfEweIeJ += j5;
                        this.JDp16 = false;
                        QVd7WzeM(j);
                        l10 l10Var5 = this.ETXmI;
                        if (l10Var5 != null && j5 != 0) {
                            ((MediaCodec_z32) l10Var5.AAWjF6fH).WAs82OgJ = true;
                        }
                    }
                    return false;
                }
                if (this.LyrUgTu.ezDzCv6()) {
                    this.kYyJL6z += byteBuffer.remaining();
                } else {
                    this.u7AVZt5 = (this.wG8XtF * i) + this.u7AVZt5;
                }
                this.IexGxNR = byteBuffer;
                this.BeCsUfuE = i;
                this.YjE2wtb2 = byteBuffer.remaining();
                this.wDcZsq = 0L;
            }
            return true;
        }
        j2 = -9223372036854775807L;
        UgSSdblux();
        if (!this.IexGxNR.hasRemaining()) {
            this.IexGxNR = null;
            this.BeCsUfuE = 0;
            return true;
        }
        n32 n32Var4 = this.qLct9R1Ik;
        q32 q32Var = n32Var4.l844Z;
        long ul9uLJUM2 = n32Var4.ul9uLJUM();
        if (q32Var.v1apS != j2 && ul9uLJUM2 > 0) {
            q32Var.whjgU.getClass();
            if (SystemClock.elapsedRealtime() - q32Var.v1apS >= 200) {
                EffectDef_ZbzY8.EdgpIq("Resetting stalled audio output");
                f6rOkeW();
                return true;
            }
        }
        return false;
    }

    public final void ul9uLJUM(long j) {
        long j2;
        pt ptVar = this.LyrUgTu;
        this.wZgCypW = (zr) ptVar.UgSSdblux;
        if (j == -9223372036854775807L) {
            j2 = 0;
        } else {
            j2 = j - this.j8bBm6Bc;
            if (((g8) ptVar.HFMOOd6dn) != g8.f6rOkeW && ptVar.pCMOplmOO != null) {
                a7 a7Var = new a7();
                pt ptVar2 = this.LyrUgTu;
                ((g8) ptVar2.HFMOOd6dn).wZgCypW(ptVar2.pCMOplmOO, a7Var);
            }
        }
        zr zrVar = this.wZgCypW;
        y7TgmE y7tgme = new y7TgmE(3);
        pt ptVar3 = this.LyrUgTu;
        y7tgme.whjgU = (g8) ptVar3.HFMOOd6dn;
        y7tgme.ezDzCv6 = ptVar3.pCMOplmOO;
        y7tgme.f6rOkeW = j2;
        ot l844Z = y7tgme.l844Z();
        ArrayList arrayList = zrVar.whjgU;
        arrayList.clear();
        zrVar.ul9uLJUM = false;
        int i = 0;
        while (true) {
            h41 h41Var = zrVar.f6rOkeW;
            if (i >= h41Var.size()) {
                break;
            }
            qu quVar = (qu) h41Var.get(i);
            quVar.f6rOkeW(l844Z);
            if (quVar.UgSSdblux()) {
                y7TgmE y7tgme2 = new y7TgmE();
                long j3 = l844Z.f6rOkeW;
                y7tgme2.f6rOkeW = j3;
                y7tgme2.whjgU = l844Z.whjgU;
                y7tgme2.ezDzCv6 = l844Z.ezDzCv6;
                y7tgme2.f6rOkeW = quVar.HFMOOd6dn(j3);
                l844Z = y7tgme2.l844Z();
                arrayList.add(quVar);
            }
            i++;
        }
        zrVar.ezDzCv6 = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= zrVar.l844Z(); i2++) {
            zrVar.ezDzCv6[i2] = ((qu) arrayList.get(i2)).ezDzCv6();
        }
    }

    public final void wZgCypW() {
        if (this.DeqBrqJkz) {
            return;
        }
        this.DeqBrqJkz = true;
        if (this.qLct9R1Ik.whjgU()) {
            this.nxY6Wnl = false;
        }
        n32 n32Var = this.qLct9R1Ik;
        if (n32Var.AAWjF6fH) {
            return;
        }
        n32Var.AAWjF6fH = true;
        q32 q32Var = n32Var.l844Z;
        long ul9uLJUM = n32Var.ul9uLJUM();
        q32Var.LjzdkTaiR = q32Var.ezDzCv6();
        q32Var.whjgU.getClass();
        q32Var.O6GpiiET = to0.O6GpiiET(SystemClock.elapsedRealtime());
        q32Var.kYyJL6z = ul9uLJUM;
        n32Var.f6rOkeW.stop();
    }

    public final void whjgU() {
        f6rOkeW();
        l51 l51Var = this.UgSSdblux;
        int i = l51Var.ETXmI;
        for (int i2 = 0; i2 < i; i2++) {
            ((qu) l51Var.get(i2)).pCMOplmOO();
        }
        this.ul9uLJUM.pCMOplmOO();
        this.l844Z.pCMOplmOO();
        zr zrVar = this.wZgCypW;
        if (zrVar != null) {
            int i3 = 0;
            while (true) {
                h41 h41Var = zrVar.f6rOkeW;
                if (i3 >= h41Var.size()) {
                    break;
                }
                qu quVar = (qu) h41Var.get(i3);
                quVar.f6rOkeW(ot.ul9uLJUM);
                quVar.pCMOplmOO();
                i3++;
            }
            zrVar.whjgU.clear();
            zrVar.ezDzCv6 = new ByteBuffer[0];
            os osVar = os.l844Z;
            zrVar.ul9uLJUM = false;
        }
        this.vnhhF08tq = false;
    }

    public final long yzolvGg() {
        if (!this.LyrUgTu.ezDzCv6()) {
            return this.efpUr;
        }
        long j = this.nccOKIk2y;
        long j2 = this.LyrUgTu.whjgU;
        String str = to0.f6rOkeW;
        return ((j + j2) - 1) / j2;
    }
}
