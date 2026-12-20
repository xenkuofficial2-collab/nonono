package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class MediaCodec_z42 implements fy1 {
    public MediaFormat A05T2PMh;
    public final int AAWjF6fH;
    public i42 ABtCvv;
    public final a42 BeCsUfuE;
    public boolean CaRhJh1;
    public boolean DVehOvVpO;
    public i42 DeqBrqJkz;
    public ly1 ETXmI;
    public MediaCodec_r42 EdgpIq;
    public i42 HyZdy;
    public int ICM9sxe;
    public final ArrayDeque IexGxNR;
    public int IlzY9q;
    public final xs1 JDp16;
    public boolean JYycKj;
    public float Je7HgT;
    public boolean Jtx7w0m;
    public long K54fJgGL;
    public int K9OlLG;
    public boolean KGq6Kc274;
    public long Kw4VCW3;
    public boolean LjzdkTaiR;
    public s02 LyrUgTu;
    public int M2b6zB;
    public boolean NrZbcH;
    public final long NypfFTf;
    public final MediaCodec.BufferInfo Nz1TwXGk;
    public final s51 OOSfM96gc;
    public boolean OR3ZV9Ue;
    public MediaCodec_u42 QsFrG;
    public y42 RB9Whqf;
    public boolean RJNeFuOXC;
    public float UhKhm3qDn;
    public boolean VIhQS3;
    public u62 VqSO4Lt;
    public int WfEYtijf;
    public final MediaCodec_ir6TacJiO YjE2wtb2;
    public final at1 ZcicS;
    public int bZnQgG;
    public nMQlWfB efpUr;
    public long fOimT;
    public long hRCPsn;
    public bt1 hnbcH;
    public final p42 j8bBm6Bc;
    public final AtomicInteger jFnKp;
    public boolean krCyMP;
    public final xs1 lfEweIeJ;
    public ByteBuffer nATouEU;
    public ArrayDeque nRQYckxJL;
    public yc0 nxY6Wnl;
    public long oi1me3gJ;
    public boolean qKXwb9;
    public i42[] qLct9R1Ik;
    public final xs1 rDKpR1;
    public long rGxYDgGQl;
    public boolean rhcemTaC;
    public boolean rinpGNjq6;
    public long rj2oTU;
    public long tGbU5au;
    public boolean tbvUv;
    public w52 u7AVZt5;
    public hw1 udFZ2CUi;
    public boolean v1apS;
    public boolean vMWSEP5G;
    public x42 vm8bbaTX;
    public yc0 vnhhF08tq;
    public at1 vw9q9qHLp;
    public float w1oFEcp8;
    public final iz1 wDcZsq;
    public final Context wG8XtF;
    public Timeline_t78RT wZgCypW;
    public boolean y5Wb1RRUB;
    public int yzolvGg;
    public final Object ADIKda = new Object();
    public final ax1 QVd7WzeM = new ax1();
    public long O6GpiiET = Long.MIN_VALUE;
    public g8 kYyJL6z = g8.f6rOkeW;
    public long nccOKIk2y = -9223372036854775807L;

    public MediaCodec_z42(Context context, int i, MediaCodec_ir6TacJiO ir6tacjio, iz1 iz1Var) {
        this.AAWjF6fH = i;
        this.wG8XtF = context.getApplicationContext();
        this.YjE2wtb2 = ir6tacjio;
        iz1Var.getClass();
        this.wDcZsq = iz1Var;
        this.jFnKp = new AtomicInteger();
        this.JDp16 = new xs1(0);
        this.rDKpR1 = new xs1(0);
        this.lfEweIeJ = new xs1(2);
        p42 p42Var = new p42(2);
        p42Var.AAWjF6fH = 32;
        this.j8bBm6Bc = p42Var;
        this.Nz1TwXGk = new MediaCodec.BufferInfo();
        this.w1oFEcp8 = 1.0f;
        this.UhKhm3qDn = 1.0f;
        this.NypfFTf = -9223372036854775807L;
        this.IexGxNR = new ArrayDeque();
        this.RB9Whqf = y42.ADIKda;
        p42Var.ul9uLJUM(0);
        p42Var.ul9uLJUM.order(ByteOrder.nativeOrder());
        a42 a42Var = new a42();
        a42Var.f6rOkeW = qu.f6rOkeW;
        a42Var.ezDzCv6 = 0;
        a42Var.whjgU = 2;
        this.BeCsUfuE = a42Var;
        this.Je7HgT = -1.0f;
        this.IlzY9q = 0;
        this.M2b6zB = -1;
        this.WfEYtijf = -1;
        this.tGbU5au = -9223372036854775807L;
        this.K54fJgGL = -9223372036854775807L;
        this.fOimT = -9223372036854775807L;
        this.Kw4VCW3 = -9223372036854775807L;
        this.oi1me3gJ = -9223372036854775807L;
        this.bZnQgG = 0;
        this.ICM9sxe = 0;
        this.hnbcH = new bt1();
        this.KGq6Kc274 = false;
        this.hRCPsn = 0L;
        int i2 = n41.QVd7WzeM;
        this.OOSfM96gc = s51.qLct9R1Ik;
        at1 at1Var = at1.whjgU;
        this.ZcicS = at1Var;
        this.vw9q9qHLp = at1Var;
    }

    public static boolean BeCsUfuE(int i, boolean Ads_z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return Ads_z && i2 == 3;
        }
        return true;
    }

    public abstract void A05T2PMh(String str);

    public abstract void AAWjF6fH();

    public abstract void ABtCvv(long j, long j2, String str);

    public void ADIKda() {
        this.HyZdy = null;
        IlzY9q(y42.ADIKda);
        this.IexGxNR.clear();
        if (!this.OR3ZV9Ue) {
            WfEYtijf();
        } else {
            this.OR3ZV9Ue = false;
            M2b6zB();
        }
    }

    public abstract void CaRhJh1(at1 at1Var);

    public final void DeqBrqJkz(long j, boolean Ads_z, boolean z2) {
        this.v1apS = false;
        this.rGxYDgGQl = j;
        this.O6GpiiET = j;
        if (!z2) {
            u62 u62Var = this.VqSO4Lt;
            u62Var.getClass();
            z2 = u62Var.f6rOkeW(j - this.rj2oTU) != 0;
        }
        f6rOkeW(j, Ads_z, z2);
    }

    public final void ETXmI() {
        this.ETXmI.getClass();
    }

    public abstract float EdgpIq(float f, i42 i42Var, i42[] i42VarArr);

    public abstract int HyZdy(iz1 iz1Var, i42 i42Var);

    public final boolean ICM9sxe(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        i42 i42Var = this.DeqBrqJkz;
        return i42Var == null || !Objects.equals(i42Var.wZgCypW, "audio/opus") || j - j2 > 80000;
    }

    public abstract boolean IexGxNR();

    public final void IlzY9q(y42 y42Var) {
        this.RB9Whqf = y42Var;
        long j = y42Var.ezDzCv6;
        if (j != -9223372036854775807L) {
            this.NrZbcH = true;
            oi1me3gJ(j);
        }
    }

    public void JDp16(xs1 xs1Var) {
    }

    public final void JYycKj(i42 i42Var) {
        if (this.EdgpIq == null || this.ICM9sxe == 3 || this.K9OlLG == 0) {
            return;
        }
        float f = this.UhKhm3qDn;
        i42Var.getClass();
        i42[] i42VarArr = this.qLct9R1Ik;
        i42VarArr.getClass();
        float EdgpIq = EdgpIq(f, i42Var, i42VarArr);
        float f2 = this.Je7HgT;
        if (f2 == EdgpIq || EdgpIq == -1.0f) {
            return;
        }
        if (f2 != -1.0f || EdgpIq > TimelineKeyframeEngine.ezDzCv6) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", EdgpIq);
            MediaCodec_r42 r42Var = this.EdgpIq;
            r42Var.getClass();
            r42Var.UgSSdblux(bundle);
            this.Je7HgT = EdgpIq;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
    
        if (java.util.Objects.equals(r2, "video/av01") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ce, code lost:
    
        if (RJNeFuOXC() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e3, code lost:
    
        if (RJNeFuOXC() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00f1, code lost:
    
        if (RJNeFuOXC() == false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dt1 Je7HgT(ax1 ax1Var) {
        int i;
        Pair ezDzCv6;
        String str;
        this.qKXwb9 = true;
        i42 i42Var = ax1Var.ADIKda;
        i42Var.getClass();
        String str2 = i42Var.wZgCypW;
        if (str2 == null) {
            throw LyrUgTu(new IllegalArgumentException("Sample MIME type Net_is null."), i42Var, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9") && !str2.equals("audio/eac3") && !str2.equals("audio/eac3-joc")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = q50.f6rOkeW;
                if (str2.equals("video/dolby-vision") && (ezDzCv6 = q50.ezDzCv6(i42Var)) != null) {
                    int intValue = ((Integer) ezDzCv6.first).intValue();
                    if (intValue == 16 || intValue == 32 || intValue == 256) {
                        str = "video/hevc";
                    } else if (intValue == 512) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = null;
            }
            i42 i42Var2 = i42Var;
            this.vnhhF08tq = (yc0) ax1Var.AAWjF6fH;
            this.HyZdy = i42Var2;
            if (!this.OR3ZV9Ue) {
                this.RJNeFuOXC = true;
                return null;
            }
            MediaCodec_r42 r42Var = this.EdgpIq;
            if (r42Var == null) {
                this.nRQYckxJL = null;
                v1apS();
                return null;
            }
            MediaCodec_u42 u42Var = this.QsFrG;
            u42Var.getClass();
            i42 i42Var3 = this.ABtCvv;
            i42Var3.getClass();
            yc0 yc0Var = this.nxY6Wnl;
            yc0 yc0Var2 = this.vnhhF08tq;
            if (yc0Var != yc0Var2) {
                if (this.tbvUv) {
                    this.bZnQgG = 1;
                    this.ICM9sxe = 3;
                } else {
                    kYyJL6z();
                    v1apS();
                }
                return new dt1(u42Var.f6rOkeW, i42Var3, i42Var2, 0, Token.CATCH);
            }
            dt1 w1oFEcp8 = w1oFEcp8(u42Var, i42Var3, i42Var2, bZnQgG().HFMOOd6dn);
            int i2 = w1oFEcp8.ul9uLJUM;
            if (i2 != 0) {
                if (i2 == 1) {
                    JYycKj(i42Var2);
                    this.ABtCvv = i42Var2;
                    if (yc0Var2 == yc0Var) {
                        if (this.tbvUv) {
                            this.bZnQgG = 1;
                            if (u7AVZt5()) {
                                this.ICM9sxe = 3;
                                i = 2;
                            } else {
                                this.ICM9sxe = 1;
                            }
                        }
                    }
                } else if (i2 != 2) {
                    JYycKj(i42Var2);
                    this.ABtCvv = i42Var2;
                    if (yc0Var2 != yc0Var) {
                    }
                } else {
                    JYycKj(i42Var2);
                    this.krCyMP = true;
                    this.IlzY9q = 1;
                    this.ABtCvv = i42Var2;
                    if (yc0Var2 != yc0Var) {
                    }
                }
                return (i2 != 0 || (this.EdgpIq == r42Var && this.ICM9sxe != 3)) ? w1oFEcp8 : new dt1(u42Var.f6rOkeW, i42Var3, i42Var2, 0, i);
            }
            if (this.tbvUv) {
                this.bZnQgG = 1;
                this.ICM9sxe = 3;
            } else {
                kYyJL6z();
                v1apS();
            }
            i = 0;
            if (i2 != 0) {
            }
        }
        if (!i42Var.qLct9R1Ik.isEmpty()) {
            f32 f32Var = new f32(i42Var);
            f32Var.VqSO4Lt = null;
            i42Var = new i42(f32Var);
        }
        i42 i42Var22 = i42Var;
        this.vnhhF08tq = (yc0) ax1Var.AAWjF6fH;
        this.HyZdy = i42Var22;
        if (!this.OR3ZV9Ue) {
        }
    }

    public abstract void Jtx7w0m(boolean Ads_z, boolean z2);

    public gx1 K54fJgGL() {
        return null;
    }

    public abstract String K9OlLG();

    public boolean LjzdkTaiR(MediaCodec_u42 u42Var) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ot1 LyrUgTu(Exception exc, i42 i42Var, boolean Ads_z, int i) {
        int i2;
        if (i42Var != null && !this.LjzdkTaiR) {
            this.LjzdkTaiR = true;
            try {
                i2 = jFnKp(i42Var) & 7;
            } catch (ot1 unused) {
            } finally {
                this.LjzdkTaiR = false;
            }
            return new ot1(1, exc, i, K9OlLG(), this.yzolvGg, i42Var, i42Var != null ? 4 : i2, this.u7AVZt5, Ads_z);
        }
        i2 = 4;
        return new ot1(1, exc, i, K9OlLG(), this.yzolvGg, i42Var, i42Var != null ? 4 : i2, this.u7AVZt5, Ads_z);
    }

    public final void M2b6zB() {
        this.K54fJgGL = -9223372036854775807L;
        this.fOimT = -9223372036854775807L;
        bZnQgG().pCMOplmOO = -9223372036854775807L;
        this.Kw4VCW3 = -9223372036854775807L;
        this.RJNeFuOXC = false;
        this.j8bBm6Bc.f6rOkeW();
        this.lfEweIeJ.f6rOkeW();
        this.JYycKj = false;
        a42 a42Var = this.BeCsUfuE;
        a42Var.getClass();
        a42Var.f6rOkeW = qu.f6rOkeW;
        a42Var.ezDzCv6 = 0;
        a42Var.whjgU = 2;
    }

    public abstract Graphics_VfGLH9F NypfFTf(MediaCodec_u42 u42Var, i42 i42Var, float f);

    public abstract boolean Nz1TwXGk();

    public final boolean O6GpiiET(int i) {
        ax1 ax1Var = this.QVd7WzeM;
        ax1Var.AAWjF6fH = null;
        ax1Var.ADIKda = null;
        xs1 xs1Var = this.JDp16;
        xs1Var.f6rOkeW();
        int wZgCypW = wZgCypW(ax1Var, xs1Var, i | 4);
        if (wZgCypW == -5) {
            Je7HgT(ax1Var);
            return true;
        }
        if (wZgCypW != -4 || !xs1Var.ezDzCv6(4)) {
            return false;
        }
        this.Jtx7w0m = true;
        krCyMP();
        return false;
    }

    public final void OR3ZV9Ue(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.ZcicS.f6rOkeW.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    public abstract void QVd7WzeM();

    public abstract boolean QsFrG(long j, long j2, MediaCodec_r42 r42Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean Ads_z, boolean z2, i42 i42Var);

    public final boolean RJNeFuOXC() {
        if (this.tbvUv) {
            this.bZnQgG = 1;
            if (u7AVZt5()) {
                this.ICM9sxe = 3;
                return false;
            }
            this.ICM9sxe = 2;
            return true;
        }
        yc0 yc0Var = this.vnhhF08tq;
        yc0Var.getClass();
        this.nxY6Wnl = yc0Var;
        this.bZnQgG = 0;
        this.ICM9sxe = 0;
        return true;
    }

    public abstract void UgSSdblux();

    public long UhKhm3qDn(long j) {
        if (this.K9OlLG == 1) {
            return (Nz1TwXGk() || IexGxNR()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    public abstract void VIhQS3(Exception exc);

    public boolean VqSO4Lt(long j) {
        return false;
    }

    public final boolean WfEYtijf() {
        if (this.EdgpIq == null) {
            return false;
        }
        if (u7AVZt5()) {
            kYyJL6z();
            return true;
        }
        if (nccOKIk2y()) {
            rGxYDgGQl();
            return false;
        }
        if (!this.tbvUv) {
            return false;
        }
        this.KGq6Kc274 = true;
        return false;
    }

    public MediaCodec_t42 YjE2wtb2(IllegalStateException illegalStateException, MediaCodec_u42 u42Var) {
        return new MediaCodec_t42(illegalStateException, u42Var);
    }

    public final y42 bZnQgG() {
        ArrayDeque arrayDeque = this.IexGxNR;
        return !arrayDeque.isEmpty() ? (y42) arrayDeque.getLast() : this.RB9Whqf;
    }

    public void efpUr() {
        this.M2b6zB = -1;
        this.rDKpR1.ul9uLJUM = null;
        this.WfEYtijf = -1;
        this.nATouEU = null;
        this.K54fJgGL = -9223372036854775807L;
        this.fOimT = -9223372036854775807L;
        bZnQgG().pCMOplmOO = -9223372036854775807L;
        this.Kw4VCW3 = -9223372036854775807L;
        this.tGbU5au = -9223372036854775807L;
        this.y5Wb1RRUB = false;
        this.oi1me3gJ = -9223372036854775807L;
        this.tbvUv = false;
        this.bZnQgG = 0;
        this.ICM9sxe = 0;
        this.IlzY9q = this.krCyMP ? 1 : 0;
        this.KGq6Kc274 = false;
        this.hRCPsn = 0L;
    }

    public void f6rOkeW(long j, boolean Ads_z, boolean z2) {
        ArrayDeque arrayDeque = this.IexGxNR;
        if (!arrayDeque.isEmpty()) {
            this.RB9Whqf = (y42) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.Jtx7w0m = false;
            this.rhcemTaC = false;
            if (this.OR3ZV9Ue) {
                M2b6zB();
            } else if (WfEYtijf()) {
                v1apS();
            }
            if (this.RB9Whqf.ul9uLJUM.VqSO4Lt() > 0) {
                this.qKXwb9 = true;
            }
            UI_gvdXcGa4 gvdxcga4 = this.RB9Whqf.ul9uLJUM;
            synchronized (gvdxcga4) {
                gvdxcga4.whjgU = 0;
                gvdxcga4.ezDzCv6 = 0;
                Arrays.fill((Object[]) gvdxcga4.l844Z, (Object) null);
            }
            this.RB9Whqf.HFMOOd6dn = false;
        }
    }

    public final void fOimT() {
        synchronized (this.ADIKda) {
            this.efpUr = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:30|(1:32)(1:456)|33|(5:(3:337|338|(2:340|(2:342|(7:344|(4:349|(2:350|(3:352|(1:374)(5:354|355|(1:(2:358|(1:(2:361|(2:366|(1:368)(1:369)))(1:370))(1:371))(1:372))(1:373)|363|364)|365)(1:375))|376|(1:378))|379|81|(2:83|(1:85)(2:86|(2:89|90)(1:88)))|312|(0)(0))(2:380|381))(6:382|383|(1:389)|390|(2:392|(1:394))|395))(13:397|398|399|401|402|(3:435|436|(1:438))|404|(1:406)|407|(1:413)|(1:415)(2:430|(1:434))|416|(4:418|419|420|421)(1:426)))(1:35)|(2:42|(16:44|45|(11:47|48|(1:330)(1:54)|55|56|(1:329)(1:62)|63|64|65|66|(3:68|69|(9:71|(1:73)(1:315)|(1:78)|79|(2:313|314)|81|(0)|312|(0)(0))(3:316|317|318))(3:319|320|321))|331|48|(2:50|51)|330|55|56|(2:58|59)|329|63|64|65|66|(0)(0)))|65|66|(0)(0))|36|37|38|(1:40)(1:333)|332|331|48|(0)|330|55|56|(0)|329|63|64) */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0680, code lost:
    
        if (r2.ezDzCv6(536870912) == false) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x065f, code lost:
    
        if ((r11 - bZnQgG().ezDzCv6) < r7) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0757, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0758, code lost:
    
        r5 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0369, code lost:
    
        r3 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x03f6, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x03f7, code lost:
    
        throw r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0380, code lost:
    
        krCyMP();
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0383, code lost:
    
        r32 = r10;
        r18 = r12;
        r30 = r21;
        r4 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0117, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0090, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0722 A[Catch: CryptoException -> 0x063a, IllegalStateException -> 0x0705, TryCatch #14 {CryptoException -> 0x063a, blocks: (B:24:0x077c, B:172:0x0722, B:180:0x0744, B:202:0x0632, B:204:0x0641, B:244:0x0651, B:247:0x0659, B:209:0x0674, B:212:0x067c, B:214:0x069b, B:216:0x06a6, B:217:0x06a9, B:219:0x06ad, B:221:0x06b3, B:222:0x06bd, B:223:0x06c3, B:227:0x06d4, B:229:0x06f2, B:231:0x06e6, B:233:0x06ea, B:236:0x070a, B:237:0x0685, B:239:0x0693, B:240:0x0698, B:241:0x0696, B:208:0x066c, B:258:0x063e, B:287:0x0715, B:298:0x0743, B:311:0x074c, B:321:0x074e, B:459:0x0762, B:21:0x0763, B:23:0x0779), top: B:16:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0744 A[EDGE_INSN: B:179:0x0744->B:180:0x0744 BREAK  A[LOOP:1: B:92:0x04d5->B:178:0x04d3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x074d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0434 A[Catch: IllegalStateException -> 0x03e6, CryptoException -> 0x03ec, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CryptoException -> 0x03ec, blocks: (B:421:0x03e1, B:37:0x0409, B:42:0x0417, B:44:0x041d, B:48:0x0430, B:50:0x0434, B:55:0x0444, B:58:0x044a, B:63:0x0458, B:428:0x03f7), top: B:420:0x03e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0160 A[Catch: IllegalStateException -> 0x00b4, CryptoException -> 0x00b9, TRY_ENTER, TryCatch #2 {IllegalStateException -> 0x00b4, blocks: (B:496:0x0230, B:484:0x00b1, B:485:0x00c4, B:487:0x00c8, B:492:0x00d9, B:497:0x00e9, B:498:0x00f8, B:570:0x0105, B:572:0x010b, B:542:0x0218, B:544:0x021e, B:545:0x0221, B:547:0x0227, B:549:0x022b, B:502:0x011d, B:567:0x0124, B:504:0x0132, B:506:0x0142, B:509:0x0151, B:510:0x015a, B:513:0x0160, B:515:0x0164, B:517:0x016e, B:519:0x0178, B:520:0x01a3, B:521:0x01ae, B:523:0x01b5, B:525:0x01bd, B:527:0x01c5, B:528:0x01cc, B:532:0x01dd, B:533:0x01e9, B:536:0x0200, B:541:0x020b, B:556:0x01f0, B:563:0x01ab, B:575:0x020e, B:18:0x0246, B:342:0x0282, B:344:0x0288, B:346:0x0292, B:349:0x029a, B:350:0x02a5, B:352:0x02ae, B:355:0x02ba, B:366:0x02cd, B:368:0x02d3, B:369:0x02d7, B:370:0x02ed, B:371:0x02f5, B:372:0x0301, B:373:0x030d, B:376:0x0319, B:378:0x0326, B:379:0x032b, B:381:0x0339, B:383:0x033a, B:385:0x033e, B:387:0x0342, B:389:0x0346, B:390:0x0349, B:392:0x034f, B:394:0x035f), top: B:16:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0207 A[LOOP:5: B:498:0x00f8->B:538:0x0207, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:556:0x01f0 A[Catch: IllegalStateException -> 0x00b4, CryptoException -> 0x00b9, TryCatch #2 {IllegalStateException -> 0x00b4, blocks: (B:496:0x0230, B:484:0x00b1, B:485:0x00c4, B:487:0x00c8, B:492:0x00d9, B:497:0x00e9, B:498:0x00f8, B:570:0x0105, B:572:0x010b, B:542:0x0218, B:544:0x021e, B:545:0x0221, B:547:0x0227, B:549:0x022b, B:502:0x011d, B:567:0x0124, B:504:0x0132, B:506:0x0142, B:509:0x0151, B:510:0x015a, B:513:0x0160, B:515:0x0164, B:517:0x016e, B:519:0x0178, B:520:0x01a3, B:521:0x01ae, B:523:0x01b5, B:525:0x01bd, B:527:0x01c5, B:528:0x01cc, B:532:0x01dd, B:533:0x01e9, B:536:0x0200, B:541:0x020b, B:556:0x01f0, B:563:0x01ab, B:575:0x020e, B:18:0x0246, B:342:0x0282, B:344:0x0288, B:346:0x0292, B:349:0x029a, B:350:0x02a5, B:352:0x02ae, B:355:0x02ba, B:366:0x02cd, B:368:0x02d3, B:369:0x02d7, B:370:0x02ed, B:371:0x02f5, B:372:0x0301, B:373:0x030d, B:376:0x0319, B:378:0x0326, B:379:0x032b, B:381:0x0339, B:383:0x033a, B:385:0x033e, B:387:0x0342, B:389:0x0346, B:390:0x0349, B:392:0x034f, B:394:0x035f), top: B:16:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:564:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x044a A[Catch: IllegalStateException -> 0x03e6, CryptoException -> 0x03ec, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CryptoException -> 0x03ec, blocks: (B:421:0x03e1, B:37:0x0409, B:42:0x0417, B:44:0x041d, B:48:0x0430, B:50:0x0434, B:55:0x0444, B:58:0x044a, B:63:0x0458, B:428:0x03f7), top: B:420:0x03e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04ae A[Catch: CryptoException -> 0x0012, IllegalStateException -> 0x008a, TryCatch #18 {CryptoException -> 0x0012, blocks: (B:3:0x0005, B:5:0x0009, B:8:0x0016, B:10:0x001b, B:14:0x0023, B:470:0x0049, B:472:0x0069, B:474:0x0080, B:579:0x009f, B:590:0x0094, B:83:0x04ae, B:92:0x04d5, B:94:0x04df, B:96:0x04ea, B:98:0x04ef, B:100:0x04f6, B:102:0x04fa, B:104:0x0502, B:105:0x0510, B:300:0x0515, B:302:0x0519, B:303:0x052c, B:108:0x052f, B:112:0x0534, B:114:0x0538, B:116:0x0540, B:118:0x054e, B:120:0x0554, B:122:0x0555, B:124:0x0558, B:149:0x0559, B:151:0x055d, B:154:0x0563, B:156:0x0567, B:159:0x056b, B:160:0x0571, B:276:0x057a, B:278:0x0580, B:280:0x058d, B:281:0x0592, B:282:0x0590, B:165:0x059a, B:167:0x059e, B:168:0x05a3, B:182:0x05ab, B:261:0x05b1, B:263:0x05be, B:264:0x05c3, B:266:0x05ca, B:267:0x05cf, B:269:0x05d5, B:271:0x05da, B:273:0x05de, B:274:0x05c1, B:184:0x05ef, B:186:0x05f3, B:188:0x05f9, B:190:0x0607, B:191:0x060a, B:193:0x0612, B:195:0x0618, B:196:0x061d, B:198:0x0621, B:200:0x062b, B:436:0x037b, B:439:0x0380, B:406:0x039b, B:409:0x03b8, B:411:0x03bc, B:413:0x03c0, B:415:0x03cc, B:69:0x0475, B:71:0x047b, B:75:0x048d, B:78:0x0493, B:79:0x049e, B:314:0x04a6), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04c4 A[LOOP:0: B:28:0x0263->B:88:0x04c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x04c3 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.media.MediaFormat, i42, java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r35v0, types: [java.lang.Object, MediaCodec_z42] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35, types: [i42, java.lang.Object, java.lang.Throwable, java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j8bBm6Bc(long j, long j2) {
        boolean Ads_z;
        ?? r5;
        boolean z2;
        boolean z3;
        ax1 ax1Var;
        xs1 xs1Var;
        ?? r2;
        boolean Ads_z4;
        ax1 ax1Var2;
        xs1 xs1Var2;
        int i;
        char c;
        i42 i42Var;
        boolean z5;
        boolean z6;
        ?? r52;
        Throwable th;
        xs1 xs1Var3;
        long j3;
        ax1 ax1Var3;
        Throwable th2;
        int i2;
        int valueTypeForKey;
        xs1 xs1Var4;
        boolean z7;
        boolean z8;
        boolean z9;
        int i3;
        boolean z10;
        y42 y42Var;
        xs1 xs1Var5;
        boolean z11;
        long j4;
        boolean z12;
        long j5;
        long j6;
        boolean z13;
        boolean z14;
        i42 i42Var2;
        s51 s51Var = this.OOSfM96gc;
        boolean z15 = true;
        try {
            try {
                if (this.rhcemTaC) {
                    rinpGNjq6();
                    return;
                }
                r5 = 2;
                int i4 = 2;
                ?? r53 = 2;
                ?? r54 = 2;
                if (this.HyZdy == null && !O6GpiiET(2)) {
                    return;
                }
                v1apS();
                boolean z16 = this.OR3ZV9Ue;
                char c2 = 0;
                char c3 = 0;
                ax1 ax1Var4 = this.QVd7WzeM;
                char c4 = 65531;
                int i5 = 4;
                xs1 xs1Var6 = this.rDKpR1;
                Throwable th3 = null;
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (z16) {
                                        try {
                                            try {
                                                Trace.beginSection("bypassRender");
                                                while (true) {
                                                    PoseTrack_ATPsxy9L.QsFrG(this.rhcemTaC ^ z15);
                                                    p42 p42Var = this.j8bBm6Bc;
                                                    if (p42Var.ADIKda()) {
                                                        ByteBuffer byteBuffer = p42Var.ul9uLJUM;
                                                        int i6 = this.WfEYtijf;
                                                        int pCMOplmOO = p42Var.pCMOplmOO();
                                                        long j7 = p42Var.l844Z;
                                                        boolean ICM9sxe = ICM9sxe(this.rGxYDgGQl, p42Var.pCMOplmOO);
                                                        boolean ezDzCv6 = p42Var.ezDzCv6(i5);
                                                        i42 i42Var3 = this.DeqBrqJkz;
                                                        if (i42Var3 == null) {
                                                            throw th3;
                                                        }
                                                        xs1Var = xs1Var6;
                                                        ax1Var = ax1Var4;
                                                        if (!QsFrG(j, j2, null, byteBuffer, i6, 0, pCMOplmOO, j7, ICM9sxe, ezDzCv6, i42Var3)) {
                                                            z15 = true;
                                                            break;
                                                        } else {
                                                            nATouEU(p42Var.pCMOplmOO);
                                                            p42Var.f6rOkeW();
                                                            r2 = 0;
                                                        }
                                                    } else {
                                                        ax1Var = ax1Var4;
                                                        xs1Var = xs1Var6;
                                                        r2 = th3;
                                                    }
                                                    try {
                                                        if (this.Jtx7w0m) {
                                                            z15 = true;
                                                            this.rhcemTaC = true;
                                                            break;
                                                        }
                                                        z15 = true;
                                                        boolean z17 = this.JYycKj;
                                                        xs1 xs1Var7 = this.lfEweIeJ;
                                                        if (z17) {
                                                            PoseTrack_ATPsxy9L.QsFrG(p42Var.AAWjF6fH(xs1Var7));
                                                            Ads_z4 = false;
                                                            this.JYycKj = false;
                                                        } else {
                                                            Ads_z4 = false;
                                                        }
                                                        if (this.RJNeFuOXC) {
                                                            if (!p42Var.ADIKda()) {
                                                                this.OR3ZV9Ue = Ads_z4;
                                                                M2b6zB();
                                                                this.RJNeFuOXC = Ads_z4;
                                                                v1apS();
                                                                if (!this.OR3ZV9Ue) {
                                                                    break;
                                                                }
                                                            } else {
                                                                ax1Var2 = ax1Var;
                                                                xs1Var2 = xs1Var;
                                                                i = 4;
                                                                c = 0;
                                                                char c5 = c;
                                                                i5 = i;
                                                                c2 = c5;
                                                                th3 = r2;
                                                                ax1Var4 = ax1Var2;
                                                                xs1Var6 = xs1Var2;
                                                                c3 = 0;
                                                                c4 = 65531;
                                                            }
                                                        }
                                                        PoseTrack_ATPsxy9L.QsFrG(!this.Jtx7w0m);
                                                        ax1Var2 = ax1Var;
                                                        ax1Var2.AAWjF6fH = r2;
                                                        ax1Var2.ADIKda = r2;
                                                        xs1Var7.f6rOkeW();
                                                        while (true) {
                                                            xs1Var7.f6rOkeW();
                                                            int wZgCypW = wZgCypW(ax1Var2, xs1Var7, Ads_z4 ? 1 : 0);
                                                            if (wZgCypW == -5) {
                                                                xs1Var2 = xs1Var;
                                                                i = 4;
                                                                c = 0;
                                                                Je7HgT(ax1Var2);
                                                                break;
                                                            }
                                                            if (wZgCypW != -4) {
                                                                if (vMWSEP5G()) {
                                                                    bZnQgG().ezDzCv6(this.K54fJgGL);
                                                                }
                                                                xs1Var2 = xs1Var;
                                                                i = 4;
                                                            } else {
                                                                i = 4;
                                                                if (xs1Var7.ezDzCv6(4)) {
                                                                    this.Jtx7w0m = true;
                                                                    bZnQgG().ezDzCv6(this.K54fJgGL);
                                                                    xs1Var2 = xs1Var;
                                                                    break;
                                                                }
                                                                this.K54fJgGL = Math.max(this.K54fJgGL, xs1Var7.l844Z);
                                                                if (vMWSEP5G()) {
                                                                    xs1Var2 = xs1Var;
                                                                } else {
                                                                    xs1Var2 = xs1Var;
                                                                    if (xs1Var2.ezDzCv6(536870912)) {
                                                                    }
                                                                    if (this.qKXwb9) {
                                                                        i42 i42Var4 = this.HyZdy;
                                                                        if (i42Var4 == null) {
                                                                            throw r2;
                                                                        }
                                                                        this.DeqBrqJkz = i42Var4;
                                                                        if (Objects.equals(i42Var4.wZgCypW, "audio/opus") && !this.DeqBrqJkz.qLct9R1Ik.isEmpty()) {
                                                                            byte[] bArr = (byte[]) this.DeqBrqJkz.qLct9R1Ik.get(Ads_z4 ? 1 : 0);
                                                                            int i7 = (bArr[10] & 255) | ((bArr[11] & 255) << 8);
                                                                            f32 f6rOkeW = this.DeqBrqJkz.f6rOkeW();
                                                                            f6rOkeW.f6rOkeW(i7);
                                                                            this.DeqBrqJkz = f6rOkeW.whjgU();
                                                                        }
                                                                        nRQYckxJL(this.DeqBrqJkz, r2);
                                                                        this.qKXwb9 = Ads_z4;
                                                                    }
                                                                    xs1Var7.UgSSdblux();
                                                                    i42Var = this.DeqBrqJkz;
                                                                    if (i42Var == null && Objects.equals(i42Var.wZgCypW, "audio/opus")) {
                                                                        c = 0;
                                                                        if (xs1Var7.ezDzCv6(268435456)) {
                                                                            xs1Var7.whjgU = this.DeqBrqJkz;
                                                                            tGbU5au(xs1Var7);
                                                                        }
                                                                        if (this.rGxYDgGQl - xs1Var7.l844Z <= 80000 ? true : Ads_z4 ? 1 : 0) {
                                                                            this.BeCsUfuE.f6rOkeW(xs1Var7, this.DeqBrqJkz.qLct9R1Ik);
                                                                        }
                                                                    } else {
                                                                        c = 0;
                                                                    }
                                                                    if (!p42Var.ADIKda()) {
                                                                        long j8 = this.rGxYDgGQl;
                                                                        if (ICM9sxe(j8, p42Var.pCMOplmOO) != ICM9sxe(j8, xs1Var7.l844Z)) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    if (p42Var.AAWjF6fH(xs1Var7)) {
                                                                        break;
                                                                    } else {
                                                                        xs1Var = xs1Var2;
                                                                    }
                                                                }
                                                                bZnQgG().ezDzCv6(this.K54fJgGL);
                                                                if (this.qKXwb9) {
                                                                }
                                                                xs1Var7.UgSSdblux();
                                                                i42Var = this.DeqBrqJkz;
                                                                if (i42Var == null) {
                                                                }
                                                                c = 0;
                                                                if (!p42Var.ADIKda()) {
                                                                }
                                                                if (p42Var.AAWjF6fH(xs1Var7)) {
                                                                }
                                                            }
                                                        }
                                                        this.JYycKj = true;
                                                        if (p42Var.ADIKda()) {
                                                            p42Var.UgSSdblux();
                                                        }
                                                        if (!p42Var.ADIKda() && !this.Jtx7w0m && !this.RJNeFuOXC) {
                                                            break;
                                                        }
                                                        char c52 = c;
                                                        i5 = i;
                                                        c2 = c52;
                                                        th3 = r2;
                                                        ax1Var4 = ax1Var2;
                                                        xs1Var6 = xs1Var2;
                                                        c3 = 0;
                                                        c4 = 65531;
                                                    } catch (IllegalStateException e) {
                                                        e = e;
                                                        z15 = true;
                                                        z16 = false;
                                                        Ads_z = z15;
                                                        r54 = z16;
                                                        z2 = e instanceof MediaCodec.CodecException;
                                                        if (!z2) {
                                                        }
                                                        VIhQS3(e);
                                                        if (z2) {
                                                        }
                                                        if (z3) {
                                                        }
                                                        MediaCodec_t42 YjE2wtb2 = YjE2wtb2(e, this.QsFrG);
                                                        throw LyrUgTu(YjE2wtb2, this.HyZdy, z3, YjE2wtb2.ADIKda == 1101 ? 4006 : 4003);
                                                    }
                                                }
                                                Trace.endSection();
                                            } catch (IllegalStateException e2) {
                                                e = e2;
                                            }
                                        } catch (MediaCodec.CryptoException e3) {
                                            e = e3;
                                            z16 = false;
                                            r5 = z16;
                                            throw LyrUgTu(e, this.HyZdy, r5, to0.HFMOOd6dn(e.getErrorCode()));
                                        }
                                    } else {
                                        int Ads_i8 = 4;
                                        xs1 xs1Var8 = xs1Var6;
                                        Throwable th4 = null;
                                        boolean z18 = false;
                                        try {
                                            if (this.EdgpIq != null) {
                                                try {
                                                    Timeline_t78RT t78rt = this.wZgCypW;
                                                    t78rt.getClass();
                                                    long WfEYtijf = t78rt.WfEYtijf();
                                                    Trace.beginSection("drainAndFeed");
                                                    ax1 ax1Var5 = ax1Var4;
                                                    while (true) {
                                                        MediaCodec_r42 r42Var = this.EdgpIq;
                                                        if (r42Var == null) {
                                                            throw th4;
                                                        }
                                                        boolean z19 = this.WfEYtijf >= 0 ? z15 : z18;
                                                        long j9 = this.NypfFTf;
                                                        MediaCodec.BufferInfo bufferInfo = this.Nz1TwXGk;
                                                        try {
                                                            if (z19) {
                                                                th = th4;
                                                                z5 = z15;
                                                                z6 = z18;
                                                            } else {
                                                                try {
                                                                    try {
                                                                        int ETXmI = r42Var.ETXmI(bufferInfo);
                                                                        if (ETXmI >= 0) {
                                                                            th = th4;
                                                                            z5 = z15;
                                                                            try {
                                                                                try {
                                                                                    bufferInfo.presentationTimeUs -= this.hRCPsn;
                                                                                    if (bufferInfo.size == 0) {
                                                                                        try {
                                                                                            if ((bufferInfo.flags & Ads_i8) != 0) {
                                                                                                break;
                                                                                            }
                                                                                        } catch (IllegalStateException e4) {
                                                                                            e = e4;
                                                                                            Ads_z = z5;
                                                                                            r54 = 0;
                                                                                            z2 = e instanceof MediaCodec.CodecException;
                                                                                            if (!z2) {
                                                                                            }
                                                                                            VIhQS3(e);
                                                                                            if (z2) {
                                                                                            }
                                                                                            if (z3) {
                                                                                            }
                                                                                            MediaCodec_t42 YjE2wtb22 = YjE2wtb2(e, this.QsFrG);
                                                                                            throw LyrUgTu(YjE2wtb22, this.HyZdy, z3, YjE2wtb22.ADIKda == 1101 ? 4006 : 4003);
                                                                                        }
                                                                                    }
                                                                                    this.WfEYtijf = ETXmI;
                                                                                    ByteBuffer ezDzCv62 = r42Var.ezDzCv6(ETXmI);
                                                                                    this.nATouEU = ezDzCv62;
                                                                                    if (ezDzCv62 != null) {
                                                                                        ezDzCv62.position(bufferInfo.offset);
                                                                                        this.nATouEU.limit(bufferInfo.offset + bufferInfo.size);
                                                                                    }
                                                                                    i42 i42Var5 = (i42) this.RB9Whqf.ul9uLJUM.rGxYDgGQl(bufferInfo.presentationTimeUs);
                                                                                    if (i42Var5 == null && this.NrZbcH && this.A05T2PMh != null) {
                                                                                        i42Var5 = (i42) this.RB9Whqf.ul9uLJUM.rj2oTU();
                                                                                    }
                                                                                    if (i42Var5 != null) {
                                                                                        this.DeqBrqJkz = i42Var5;
                                                                                    } else if (!this.VIhQS3 || this.DeqBrqJkz == null) {
                                                                                        z6 = false;
                                                                                    }
                                                                                    i42 i42Var6 = this.DeqBrqJkz;
                                                                                    if (i42Var6 == null) {
                                                                                        break;
                                                                                    }
                                                                                    nRQYckxJL(i42Var6, this.A05T2PMh);
                                                                                    z6 = false;
                                                                                    try {
                                                                                        try {
                                                                                            this.VIhQS3 = false;
                                                                                            this.NrZbcH = false;
                                                                                        } catch (MediaCodec.CryptoException e5) {
                                                                                            e = e5;
                                                                                            r5 = z6;
                                                                                            throw LyrUgTu(e, this.HyZdy, r5, to0.HFMOOd6dn(e.getErrorCode()));
                                                                                        }
                                                                                    } catch (IllegalStateException PoseTrack_e6) {
                                                                                        e = PoseTrack_e6;
                                                                                        r52 = z6;
                                                                                        Ads_z = z5;
                                                                                        r54 = r52;
                                                                                        z2 = e instanceof MediaCodec.CodecException;
                                                                                        if (!z2) {
                                                                                        }
                                                                                        VIhQS3(e);
                                                                                        if (z2) {
                                                                                        }
                                                                                        if (z3) {
                                                                                        }
                                                                                        MediaCodec_t42 YjE2wtb222 = YjE2wtb2(e, this.QsFrG);
                                                                                        throw LyrUgTu(YjE2wtb222, this.HyZdy, z3, YjE2wtb222.ADIKda == 1101 ? 4006 : 4003);
                                                                                    }
                                                                                } catch (MediaCodec.CryptoException e7) {
                                                                                    e = e7;
                                                                                    z6 = false;
                                                                                } catch (IllegalStateException e8) {
                                                                                    e = e8;
                                                                                    z6 = false;
                                                                                }
                                                                            } catch (IllegalStateException e9) {
                                                                                e = e9;
                                                                                z6 = z18;
                                                                                r52 = z6;
                                                                                Ads_z = z5;
                                                                                r54 = r52;
                                                                                z2 = e instanceof MediaCodec.CodecException;
                                                                                if (!z2) {
                                                                                    StackTraceElement[] stackTrace = e.getStackTrace();
                                                                                    if (stackTrace.length <= 0 || !stackTrace[r54].getClassName().equals("android.media.MediaCodec")) {
                                                                                        throw e;
                                                                                    }
                                                                                }
                                                                                VIhQS3(e);
                                                                                z3 = (z2 || !((MediaCodec.CodecException) e).isRecoverable()) ? r54 : Ads_z;
                                                                                if (z3) {
                                                                                    kYyJL6z();
                                                                                }
                                                                                MediaCodec_t42 YjE2wtb2222 = YjE2wtb2(e, this.QsFrG);
                                                                                throw LyrUgTu(YjE2wtb2222, this.HyZdy, z3, YjE2wtb2222.ADIKda == 1101 ? 4006 : 4003);
                                                                            }
                                                                        } else if (ETXmI == -2) {
                                                                            this.vMWSEP5G = z15;
                                                                            MediaCodec_r42 r42Var2 = this.EdgpIq;
                                                                            if (r42Var2 == null) {
                                                                                throw th4;
                                                                            }
                                                                            MediaFormat l844Z = r42Var2.l844Z();
                                                                            if (Build.VERSION.SDK_INT >= 29 && !s51Var.isEmpty()) {
                                                                                at1 at1Var = at1.whjgU;
                                                                                HashMap hashMap = new HashMap();
                                                                                Iterator it = s51Var.iterator();
                                                                                while (true) {
                                                                                    x21 x21Var = (x21) it;
                                                                                    if (!x21Var.hasNext()) {
                                                                                        break;
                                                                                    }
                                                                                    String str = (String) x21Var.next();
                                                                                    if (l844Z.containsKey(str)) {
                                                                                        valueTypeForKey = l844Z.getValueTypeForKey(str);
                                                                                        if (valueTypeForKey == z15) {
                                                                                            hashMap.put(str, Integer.valueOf(l844Z.getInteger(str)));
                                                                                        } else if (valueTypeForKey == i4) {
                                                                                            hashMap.put(str, Long.valueOf(l844Z.getLong(str)));
                                                                                        } else if (valueTypeForKey == 3) {
                                                                                            hashMap.put(str, Float.valueOf(l844Z.getFloat(str)));
                                                                                        } else if (valueTypeForKey == Ads_i8) {
                                                                                            hashMap.put(str, l844Z.getString(str));
                                                                                        } else if (valueTypeForKey == 5) {
                                                                                            ByteBuffer byteBuffer2 = l844Z.getByteBuffer(str);
                                                                                            if (byteBuffer2 == null) {
                                                                                                hashMap.put(str, th4);
                                                                                            } else {
                                                                                                ByteBuffer allocate = ByteBuffer.allocate(byteBuffer2.remaining());
                                                                                                allocate.put(byteBuffer2.duplicate());
                                                                                                allocate.flip();
                                                                                                hashMap.put(str, allocate);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                at1 at1Var2 = new at1(hashMap);
                                                                                if (!at1Var2.equals(this.vw9q9qHLp)) {
                                                                                    this.vw9q9qHLp = at1Var2;
                                                                                    CaRhJh1(at1Var2);
                                                                                }
                                                                            }
                                                                            this.A05T2PMh = l844Z;
                                                                            this.VIhQS3 = z15;
                                                                            th2 = th4;
                                                                            xs1Var3 = xs1Var8;
                                                                            j3 = j9;
                                                                            ax1Var3 = ax1Var5;
                                                                            i2 = -1;
                                                                            if (j3 != -9223372036854775807L) {
                                                                                this.wZgCypW.getClass();
                                                                                if (SystemClock.elapsedRealtime() - WfEYtijf >= j3) {
                                                                                    z10 = false;
                                                                                    if (!z10) {
                                                                                        break;
                                                                                    }
                                                                                    th4 = th2;
                                                                                    ax1Var5 = ax1Var3;
                                                                                    xs1Var8 = xs1Var3;
                                                                                    z15 = true;
                                                                                    z18 = false;
                                                                                    i4 = 2;
                                                                                }
                                                                            }
                                                                            z10 = true;
                                                                            if (!z10) {
                                                                            }
                                                                        } else {
                                                                            if (this.rinpGNjq6 && (this.Jtx7w0m || this.bZnQgG == i4)) {
                                                                                krCyMP();
                                                                            }
                                                                            long j10 = this.oi1me3gJ;
                                                                            if (j10 != -9223372036854775807L) {
                                                                                long j11 = j10 + 100;
                                                                                this.wZgCypW.getClass();
                                                                                if (j11 < System.currentTimeMillis()) {
                                                                                    krCyMP();
                                                                                }
                                                                            }
                                                                            th2 = th4;
                                                                            xs1Var3 = xs1Var8;
                                                                            j3 = j9;
                                                                            ax1Var3 = ax1Var5;
                                                                        }
                                                                    } catch (MediaCodec.CryptoException e10) {
                                                                        e = e10;
                                                                        z6 = z18;
                                                                    }
                                                                } catch (IllegalStateException UI_e11) {
                                                                    e = UI_e11;
                                                                    z5 = z15;
                                                                }
                                                            }
                                                            if ((y42Var.UgSSdblux & 1) != 0 ? z5 : z6) {
                                                                long j12 = y42Var.l844Z;
                                                                if (j12 != -9223372036854775807L) {
                                                                    xs1Var5 = xs1Var8;
                                                                    if (bufferInfo.presentationTimeUs - y42Var.ezDzCv6 >= j12) {
                                                                        z11 = z5;
                                                                        if (!this.KGq6Kc274 || bufferInfo.presentationTimeUs < this.rGxYDgGQl || z11) {
                                                                            j4 = j9;
                                                                            z12 = z5;
                                                                        } else {
                                                                            j4 = j9;
                                                                            z12 = z6;
                                                                        }
                                                                        j5 = y42Var.pCMOplmOO;
                                                                        if (j5 != -9223372036854775807L || j5 > bufferInfo.presentationTimeUs || z11) {
                                                                            j6 = j4;
                                                                            z13 = z6;
                                                                        } else {
                                                                            j6 = j4;
                                                                            z13 = z5;
                                                                        }
                                                                        ByteBuffer byteBuffer3 = this.nATouEU;
                                                                        int UI_i9 = this.WfEYtijf;
                                                                        int i10 = bufferInfo.flags;
                                                                        long j13 = bufferInfo.presentationTimeUs;
                                                                        z14 = z6;
                                                                        i42Var2 = this.DeqBrqJkz;
                                                                        if (i42Var2 == null) {
                                                                            throw th;
                                                                        }
                                                                        j3 = j6;
                                                                        ax1Var3 = ax1Var5;
                                                                        xs1Var3 = xs1Var5;
                                                                        boolean z20 = z13;
                                                                        if (!QsFrG(j, j2, r42Var, byteBuffer3, UI_i9, i10, 1, j13, z12, z20, i42Var2)) {
                                                                            i2 = -1;
                                                                            th2 = 0;
                                                                            Ads_i8 = 4;
                                                                            break;
                                                                        }
                                                                        nATouEU(bufferInfo.presentationTimeUs);
                                                                        Ads_i8 = 4;
                                                                        boolean z21 = (bufferInfo.flags & 4) != 0;
                                                                        if (!z21 && this.y5Wb1RRUB && z20) {
                                                                            this.wZgCypW.getClass();
                                                                            this.oi1me3gJ = System.currentTimeMillis();
                                                                        }
                                                                        i2 = -1;
                                                                        this.WfEYtijf = -1;
                                                                        th2 = 0;
                                                                        th2 = 0;
                                                                        this.nATouEU = null;
                                                                        if (z21) {
                                                                            krCyMP();
                                                                            break;
                                                                        }
                                                                        if (j3 != -9223372036854775807L) {
                                                                        }
                                                                        z10 = true;
                                                                        if (!z10) {
                                                                        }
                                                                    }
                                                                    z11 = z6;
                                                                    if (this.KGq6Kc274) {
                                                                    }
                                                                    j4 = j9;
                                                                    z12 = z5;
                                                                    j5 = y42Var.pCMOplmOO;
                                                                    if (j5 != -9223372036854775807L) {
                                                                    }
                                                                    j6 = j4;
                                                                    z13 = z6;
                                                                    ByteBuffer byteBuffer32 = this.nATouEU;
                                                                    int i92 = this.WfEYtijf;
                                                                    int i102 = bufferInfo.flags;
                                                                    long j132 = bufferInfo.presentationTimeUs;
                                                                    z14 = z6;
                                                                    i42Var2 = this.DeqBrqJkz;
                                                                    if (i42Var2 == null) {
                                                                    }
                                                                }
                                                            }
                                                            i42Var2 = this.DeqBrqJkz;
                                                            if (i42Var2 == null) {
                                                            }
                                                        } catch (MediaCodec.CryptoException e12) {
                                                            e = e12;
                                                            r5 = z14;
                                                            throw LyrUgTu(e, this.HyZdy, r5, to0.HFMOOd6dn(e.getErrorCode()));
                                                        } catch (IllegalStateException e13) {
                                                            e = e13;
                                                            r53 = z14;
                                                            Ads_z = true;
                                                            r54 = r53;
                                                            z2 = e instanceof MediaCodec.CodecException;
                                                            if (!z2) {
                                                            }
                                                            VIhQS3(e);
                                                            if (z2) {
                                                            }
                                                            if (z3) {
                                                            }
                                                            MediaCodec_t42 YjE2wtb22222 = YjE2wtb2(e, this.QsFrG);
                                                            throw LyrUgTu(YjE2wtb22222, this.HyZdy, z3, YjE2wtb22222.ADIKda == 1101 ? 4006 : 4003);
                                                        }
                                                        y42Var = this.RB9Whqf;
                                                        xs1Var5 = xs1Var8;
                                                        z11 = z6;
                                                        if (this.KGq6Kc274) {
                                                        }
                                                        j4 = j9;
                                                        z12 = z5;
                                                        j5 = y42Var.pCMOplmOO;
                                                        if (j5 != -9223372036854775807L) {
                                                        }
                                                        j6 = j4;
                                                        z13 = z6;
                                                        ByteBuffer byteBuffer322 = this.nATouEU;
                                                        int i922 = this.WfEYtijf;
                                                        int i1022 = bufferInfo.flags;
                                                        long j1322 = bufferInfo.presentationTimeUs;
                                                        z14 = z6;
                                                    }
                                                    while (true) {
                                                        y42 bZnQgG = bZnQgG();
                                                        u62 y5Wb1RRUB = y5Wb1RRUB();
                                                        if (y5Wb1RRUB == null) {
                                                            throw th2;
                                                        }
                                                        bZnQgG.f6rOkeW(y5Wb1RRUB.l844Z());
                                                        MediaCodec_r42 r42Var3 = this.EdgpIq;
                                                        if (r42Var3 == null || this.bZnQgG == 2 || this.Jtx7w0m) {
                                                            break;
                                                        }
                                                        if (this.M2b6zB < 0) {
                                                            int whjgU = r42Var3.whjgU();
                                                            this.M2b6zB = whjgU;
                                                            if (whjgU < 0) {
                                                                break;
                                                            }
                                                            xs1Var4 = xs1Var3;
                                                            xs1Var4.ul9uLJUM = r42Var3.YjE2wtb2(whjgU);
                                                            xs1Var4.f6rOkeW();
                                                        } else {
                                                            xs1Var4 = xs1Var3;
                                                        }
                                                        Ads_z = true;
                                                        if (this.bZnQgG == 1) {
                                                            if (!this.rinpGNjq6) {
                                                                this.y5Wb1RRUB = true;
                                                                r42Var3.wZgCypW(this.M2b6zB, 0, 4, 0L);
                                                                this.M2b6zB = i2;
                                                                xs1Var4.ul9uLJUM = th2;
                                                            }
                                                            this.bZnQgG = 2;
                                                        } else {
                                                            if (this.IlzY9q == 1) {
                                                                int i11 = 0;
                                                                while (true) {
                                                                    try {
                                                                        i42 i42Var7 = this.ABtCvv;
                                                                        if (i42Var7 == null) {
                                                                            throw th2;
                                                                        }
                                                                        if (i11 >= i42Var7.qLct9R1Ik.size()) {
                                                                            this.IlzY9q = 2;
                                                                            break;
                                                                        }
                                                                        byte[] bArr2 = (byte[]) this.ABtCvv.qLct9R1Ik.get(i11);
                                                                        ByteBuffer byteBuffer4 = xs1Var4.ul9uLJUM;
                                                                        if (byteBuffer4 == null) {
                                                                            throw th2;
                                                                        }
                                                                        byteBuffer4.put(bArr2);
                                                                        i11++;
                                                                    } catch (IllegalStateException e14) {
                                                                        e = e14;
                                                                        r54 = 0;
                                                                        z2 = e instanceof MediaCodec.CodecException;
                                                                        if (!z2) {
                                                                        }
                                                                        VIhQS3(e);
                                                                        if (z2) {
                                                                        }
                                                                        if (z3) {
                                                                        }
                                                                        MediaCodec_t42 YjE2wtb222222 = YjE2wtb2(e, this.QsFrG);
                                                                        throw LyrUgTu(YjE2wtb222222, this.HyZdy, z3, YjE2wtb222222.ADIKda == 1101 ? 4006 : 4003);
                                                                    }
                                                                }
                                                            }
                                                            ByteBuffer byteBuffer5 = xs1Var4.ul9uLJUM;
                                                            if (byteBuffer5 == null) {
                                                                throw th2;
                                                            }
                                                            int position = byteBuffer5.position();
                                                            ax1 ax1Var6 = ax1Var3;
                                                            try {
                                                                ax1Var6.AAWjF6fH = th2;
                                                                ax1Var6.ADIKda = th2;
                                                                try {
                                                                } catch (vs1 e15) {
                                                                    e = e15;
                                                                    z7 = false;
                                                                }
                                                                try {
                                                                    r42Var3.K9OlLG(new c51(this, 10, ax1Var6));
                                                                    i3 = this.jFnKp.get();
                                                                } catch (vs1 e16) {
                                                                    e = e16;
                                                                    z7 = false;
                                                                    VIhQS3(e);
                                                                    O6GpiiET(z7 ? 1 : 0);
                                                                    rGxYDgGQl();
                                                                    z8 = z7;
                                                                    if (j3 != -9223372036854775807L) {
                                                                    }
                                                                    z9 = true;
                                                                    if (z9) {
                                                                    }
                                                                }
                                                                if (i3 != -3) {
                                                                    if (i3 == -5) {
                                                                        if (this.IlzY9q == 2) {
                                                                            xs1Var4.f6rOkeW();
                                                                            this.IlzY9q = 1;
                                                                        }
                                                                        Je7HgT(ax1Var6);
                                                                    } else if (xs1Var4.ezDzCv6(Ads_i8)) {
                                                                        bZnQgG().ezDzCv6((bZnQgG().UgSSdblux & 1) != 0 ? this.fOimT : this.K54fJgGL);
                                                                        if (this.IlzY9q == 2) {
                                                                            xs1Var4.f6rOkeW();
                                                                            this.IlzY9q = 1;
                                                                        }
                                                                        this.Jtx7w0m = true;
                                                                        if (!this.tbvUv) {
                                                                            krCyMP();
                                                                        } else if (!this.rinpGNjq6) {
                                                                            this.y5Wb1RRUB = true;
                                                                            r42Var3.wZgCypW(this.M2b6zB, 0, 4, 0L);
                                                                            this.M2b6zB = i2;
                                                                            xs1Var4.ul9uLJUM = th2;
                                                                        }
                                                                    } else if (this.tbvUv || xs1Var4.whjgU()) {
                                                                        long j14 = xs1Var4.l844Z;
                                                                        if (!lfEweIeJ(xs1Var4)) {
                                                                            boolean l844Z2 = xs1Var4.l844Z();
                                                                            if (l844Z2) {
                                                                                xs1Var4.ezDzCv6.f6rOkeW(position);
                                                                            }
                                                                            if (this.qKXwb9) {
                                                                                y42 bZnQgG2 = bZnQgG();
                                                                                UI_gvdXcGa4 gvdxcga4 = bZnQgG2.ul9uLJUM;
                                                                                i42 i42Var8 = this.HyZdy;
                                                                                if (i42Var8 == null) {
                                                                                    throw th2;
                                                                                }
                                                                                gvdxcga4.wZgCypW(j14, i42Var8);
                                                                                bZnQgG2.whjgU();
                                                                                r52 = 0;
                                                                                this.qKXwb9 = false;
                                                                            } else {
                                                                                r52 = 0;
                                                                            }
                                                                            this.K54fJgGL = Math.max(this.K54fJgGL, j14);
                                                                            long yzolvGg = yzolvGg();
                                                                            if (yzolvGg != -9223372036854775807L) {
                                                                                try {
                                                                                    z5 = true;
                                                                                    try {
                                                                                    } catch (IllegalStateException e17) {
                                                                                        e = e17;
                                                                                        Ads_z = z5;
                                                                                        r54 = r52;
                                                                                        z2 = e instanceof MediaCodec.CodecException;
                                                                                        if (!z2) {
                                                                                        }
                                                                                        VIhQS3(e);
                                                                                        if (z2) {
                                                                                        }
                                                                                        if (z3) {
                                                                                        }
                                                                                        MediaCodec_t42 YjE2wtb2222222 = YjE2wtb2(e, this.QsFrG);
                                                                                        throw LyrUgTu(YjE2wtb2222222, this.HyZdy, z3, YjE2wtb2222222.ADIKda == 1101 ? 4006 : 4003);
                                                                                    }
                                                                                } catch (IllegalStateException e18) {
                                                                                    e = e18;
                                                                                    r54 = r52;
                                                                                    z2 = e instanceof MediaCodec.CodecException;
                                                                                    if (!z2) {
                                                                                    }
                                                                                    VIhQS3(e);
                                                                                    if (z2) {
                                                                                    }
                                                                                    if (z3) {
                                                                                    }
                                                                                    MediaCodec_t42 YjE2wtb22222222 = YjE2wtb2(e, this.QsFrG);
                                                                                    throw LyrUgTu(YjE2wtb22222222, this.HyZdy, z3, YjE2wtb22222222.ADIKda == 1101 ? 4006 : 4003);
                                                                                }
                                                                            } else {
                                                                                z5 = true;
                                                                            }
                                                                            this.fOimT = Math.max(this.fOimT, j14);
                                                                            if (vMWSEP5G()) {
                                                                            }
                                                                            bZnQgG().ezDzCv6((bZnQgG().UgSSdblux & 1) != 0 ? this.fOimT : this.K54fJgGL);
                                                                            xs1Var4.UgSSdblux();
                                                                            if (xs1Var4.ezDzCv6(268435456)) {
                                                                                tGbU5au(xs1Var4);
                                                                            }
                                                                            if (this.KGq6Kc274) {
                                                                                long j15 = this.K54fJgGL;
                                                                                if (j14 <= j15) {
                                                                                    this.hRCPsn = (j15 - j14) + 1 + this.hRCPsn;
                                                                                }
                                                                                this.K54fJgGL = j14;
                                                                                this.fOimT = j14;
                                                                                this.KGq6Kc274 = r52;
                                                                            }
                                                                            JDp16(xs1Var4);
                                                                            int rDKpR1 = rDKpR1(xs1Var4);
                                                                            long j16 = j14 + this.hRCPsn;
                                                                            int i12 = this.M2b6zB;
                                                                            if (l844Z2) {
                                                                                r42Var3.pCMOplmOO(i12, xs1Var4.ezDzCv6, j16, rDKpR1);
                                                                            } else {
                                                                                ByteBuffer byteBuffer6 = xs1Var4.ul9uLJUM;
                                                                                if (byteBuffer6 == null) {
                                                                                    throw null;
                                                                                }
                                                                                r42Var3.wZgCypW(i12, byteBuffer6.limit(), rDKpR1, j16);
                                                                            }
                                                                            i2 = -1;
                                                                            this.M2b6zB = -1;
                                                                            xs1Var4.ul9uLJUM = null;
                                                                            boolean z22 = z5;
                                                                            this.tbvUv = z22;
                                                                            this.IlzY9q = r52;
                                                                            this.hnbcH.ezDzCv6 += z22 ? 1 : 0;
                                                                            z8 = r52;
                                                                            if (j3 != -9223372036854775807L) {
                                                                                this.wZgCypW.getClass();
                                                                                if (SystemClock.elapsedRealtime() - WfEYtijf >= j3) {
                                                                                    z9 = z8;
                                                                                    if (z9) {
                                                                                        break;
                                                                                    }
                                                                                    xs1Var3 = xs1Var4;
                                                                                    ax1Var3 = ax1Var6;
                                                                                    th2 = 0;
                                                                                    Ads_i8 = 4;
                                                                                }
                                                                            }
                                                                            z9 = true;
                                                                            if (z9) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        xs1Var4.f6rOkeW();
                                                                        this.hnbcH.ul9uLJUM++;
                                                                        if (this.IlzY9q == 2) {
                                                                            this.IlzY9q = 1;
                                                                        }
                                                                    }
                                                                    z8 = false;
                                                                    if (j3 != -9223372036854775807L) {
                                                                    }
                                                                    z9 = true;
                                                                    if (z9) {
                                                                    }
                                                                } else if (vMWSEP5G()) {
                                                                    bZnQgG().ezDzCv6((bZnQgG().UgSSdblux & 1) != 0 ? this.fOimT : this.K54fJgGL);
                                                                }
                                                            } catch (IllegalStateException e19) {
                                                                e = e19;
                                                                r53 = 0;
                                                                Ads_z = true;
                                                                r54 = r53;
                                                                z2 = e instanceof MediaCodec.CodecException;
                                                                if (!z2) {
                                                                }
                                                                VIhQS3(e);
                                                                if (z2) {
                                                                }
                                                                if (z3) {
                                                                }
                                                                MediaCodec_t42 YjE2wtb222222222 = YjE2wtb2(e, this.QsFrG);
                                                                throw LyrUgTu(YjE2wtb222222222, this.HyZdy, z3, YjE2wtb222222222.ADIKda == 1101 ? 4006 : 4003);
                                                            }
                                                        }
                                                    }
                                                    Trace.endSection();
                                                } catch (IllegalStateException e20) {
                                                    e = e20;
                                                    r53 = z18;
                                                }
                                            } else {
                                                bt1 bt1Var = this.hnbcH;
                                                int i13 = bt1Var.ul9uLJUM;
                                                u62 u62Var = this.VqSO4Lt;
                                                u62Var.getClass();
                                                bt1Var.ul9uLJUM = i13 + u62Var.f6rOkeW(j - this.rj2oTU);
                                                O6GpiiET(1);
                                            }
                                        } catch (IllegalStateException e21) {
                                            e = e21;
                                        }
                                    }
                                    this.hnbcH.f6rOkeW();
                                } catch (IllegalStateException e22) {
                                    e = e22;
                                }
                            } catch (IllegalStateException e23) {
                                e = e23;
                            }
                        } catch (MediaCodec.CryptoException e24) {
                            e = e24;
                        }
                    } catch (MediaCodec.CryptoException e25) {
                        e = e25;
                    }
                } catch (IllegalStateException e26) {
                    e = e26;
                }
            } catch (MediaCodec.CryptoException e27) {
                e = e27;
                r5 = 0;
            }
        } catch (IllegalStateException e28) {
            e = e28;
            Ads_z = true;
        }
    }

    public final int jFnKp(i42 i42Var) {
        try {
            return HyZdy(this.wDcZsq, i42Var);
        } catch (b52 e) {
            throw this.LyrUgTu(e, i42Var, false, 4002);
        }
    }

    public final void kYyJL6z() {
        try {
            MediaCodec_r42 r42Var = this.EdgpIq;
            if (r42Var != null) {
                r42Var.QVd7WzeM();
                this.hnbcH.whjgU++;
                MediaCodec_u42 u42Var = this.QsFrG;
                if (u42Var == null) {
                    throw null;
                }
                A05T2PMh(u42Var.f6rOkeW);
            }
            this.EdgpIq = null;
            this.nxY6Wnl = null;
            wG8XtF();
        } catch (Throwable th) {
            this.EdgpIq = null;
            this.nxY6Wnl = null;
            wG8XtF();
            throw th;
        }
    }

    public final void krCyMP() {
        int i = this.ICM9sxe;
        if (i == 1) {
            rGxYDgGQl();
            return;
        }
        if (i != 2) {
            if (i != 3) {
                this.rhcemTaC = true;
                rinpGNjq6();
                return;
            } else {
                kYyJL6z();
                v1apS();
                return;
            }
        }
        rGxYDgGQl();
        yc0 yc0Var = this.vnhhF08tq;
        yc0Var.getClass();
        this.nxY6Wnl = yc0Var;
        this.bZnQgG = 0;
        this.ICM9sxe = 0;
    }

    public boolean lfEweIeJ(xs1 xs1Var) {
        return false;
    }

    public void nATouEU(long j) {
        this.Kw4VCW3 = Math.max(j, this.Kw4VCW3);
        while (true) {
            ArrayDeque arrayDeque = this.IexGxNR;
            if (arrayDeque.isEmpty() || j < ((y42) arrayDeque.peek()).f6rOkeW) {
                return;
            }
            y42 y42Var = (y42) arrayDeque.poll();
            y42Var.getClass();
            IlzY9q(y42Var);
            vm8bbaTX();
        }
    }

    public abstract void nRQYckxJL(i42 i42Var, MediaFormat mediaFormat);

    public boolean nccOKIk2y() {
        return this.tbvUv;
    }

    public abstract ArrayList nxY6Wnl(iz1 iz1Var, i42 i42Var);

    public void oi1me3gJ(long j) {
    }

    public void qLct9R1Ik(float f, float f2) {
        this.w1oFEcp8 = f;
        this.UhKhm3qDn = f2;
        JYycKj(this.ABtCvv);
    }

    public int rDKpR1(xs1 xs1Var) {
        return 0;
    }

    public final void rGxYDgGQl() {
        try {
            MediaCodec_r42 r42Var = this.EdgpIq;
            if (r42Var == null) {
                throw null;
            }
            r42Var.ADIKda();
        } finally {
            efpUr();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r2 >= r0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void rhcemTaC(i42[] i42VarArr, long j, long j2, w52 w52Var) {
        long j3 = this.nccOKIk2y;
        u62 u62Var = this.VqSO4Lt;
        u62Var.getClass();
        int l844Z = u62Var.l844Z();
        if (this.RB9Whqf.ezDzCv6 == -9223372036854775807L) {
            IlzY9q(new y42(-9223372036854775807L, j, j2, j3, l844Z));
            if (this.DVehOvVpO) {
                vm8bbaTX();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.IexGxNR;
        if (arrayDeque.isEmpty()) {
            long j4 = this.K54fJgGL;
            if (j4 != -9223372036854775807L) {
                long j5 = this.Kw4VCW3;
                if (j5 != -9223372036854775807L) {
                }
            }
            IlzY9q(new y42(-9223372036854775807L, j, j2, j3, l844Z));
            if (this.RB9Whqf.ezDzCv6 != -9223372036854775807L) {
                vm8bbaTX();
                return;
            }
            return;
        }
        arrayDeque.add(new y42(this.K54fJgGL, j, j2, j3, l844Z));
    }

    public abstract void rinpGNjq6();

    public void rj2oTU() {
    }

    public abstract void tGbU5au(xs1 xs1Var);

    public final void tbvUv(i42[] i42VarArr, u62 u62Var, long j, long j2, w52 w52Var) {
        PoseTrack_ATPsxy9L.QsFrG(!this.v1apS);
        this.VqSO4Lt = u62Var;
        this.u7AVZt5 = w52Var;
        vnhhF08tq();
        if (this.O6GpiiET == Long.MIN_VALUE) {
            this.O6GpiiET = j;
        }
        this.qLct9R1Ik = i42VarArr;
        this.rj2oTU = j2;
        rhcemTaC(i42VarArr, j, j2, w52Var);
    }

    public boolean u7AVZt5() {
        int i = this.ICM9sxe;
        if (i == 3 || (this.CaRhJh1 && !this.vMWSEP5G)) {
            return true;
        }
        if (i == 2) {
            try {
                yc0 yc0Var = this.vnhhF08tq;
                yc0Var.getClass();
                this.nxY6Wnl = yc0Var;
                this.bZnQgG = 0;
                this.ICM9sxe = 0;
            } catch (ot1 e) {
                EffectDef_ZbzY8.ABtCvv("Failed to update the DRM session, releasing the codec instead.", e);
                return true;
            }
        }
        return false;
    }

    public boolean udFZ2CUi(i42 i42Var) {
        return false;
    }

    public abstract void ul9uLJUM();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x028f A[Catch: x42 -> 0x02a9, TryCatch #1 {x42 -> 0x02a9, blocks: (B:127:0x025d, B:129:0x028f, B:131:0x029c, B:133:0x02a6, B:134:0x02c0, B:139:0x02c8, B:140:0x02ca, B:141:0x02ab, B:186:0x02ce, B:188:0x02cf, B:191:0x02d6, B:192:0x02d7, B:193:0x02e1, B:205:0x02e4), top: B:27:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02a6 A[Catch: x42 -> 0x02a9, TryCatch #1 {x42 -> 0x02a9, blocks: (B:127:0x025d, B:129:0x028f, B:131:0x029c, B:133:0x02a6, B:134:0x02c0, B:139:0x02c8, B:140:0x02ca, B:141:0x02ab, B:186:0x02ce, B:188:0x02cf, B:191:0x02d6, B:192:0x02d7, B:193:0x02e1, B:205:0x02e4), top: B:27:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ab A[Catch: x42 -> 0x02a9, TryCatch #1 {x42 -> 0x02a9, blocks: (B:127:0x025d, B:129:0x028f, B:131:0x029c, B:133:0x02a6, B:134:0x02c0, B:139:0x02c8, B:140:0x02ca, B:141:0x02ab, B:186:0x02ce, B:188:0x02cf, B:191:0x02d6, B:192:0x02d7, B:193:0x02e1, B:205:0x02e4), top: B:27:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0299  */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [MediaCodec_z42] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v1apS() {
        i42 i42Var;
        boolean Ads_z;
        ?? r17;
        MediaCodec_z42 z42Var;
        Exception exc;
        x42 x42Var;
        ArrayDeque arrayDeque;
        MediaCodec_z42 z42Var2;
        i42 i42Var2;
        int i;
        long j;
        LogSessionId logSessionId;
        boolean equals;
        String stringId;
        long elapsedRealtime;
        LogSessionId unused;
        MediaCodec_z42 z42Var3 = this;
        s51 s51Var = z42Var3.OOSfM96gc;
        p42 p42Var = z42Var3.j8bBm6Bc;
        if (z42Var3.EdgpIq != null || z42Var3.OR3ZV9Ue || (i42Var = z42Var3.HyZdy) == null) {
            return;
        }
        ?? r9 = 1;
        boolean z2 = true;
        if (z42Var3.vnhhF08tq == null && z42Var3.udFZ2CUi(i42Var)) {
            z42Var3.OR3ZV9Ue = false;
            z42Var3.M2b6zB();
            String str = i42Var.wZgCypW;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                p42Var.AAWjF6fH = 32;
            } else {
                p42Var.AAWjF6fH = 1;
            }
            z42Var3.OR3ZV9Ue = true;
            return;
        }
        yc0 yc0Var = z42Var3.vnhhF08tq;
        z42Var3.nxY6Wnl = yc0Var;
        if (yc0Var != null) {
            HashSet hashSet = rLT2732.f6rOkeW;
        }
        try {
            i42 i42Var3 = z42Var3.HyZdy;
            ArrayDeque arrayDeque2 = null;
            try {
                if (i42Var3 == null) {
                    throw null;
                }
                if (z42Var3.nRQYckxJL == null) {
                    try {
                        ArrayList nxY6Wnl = z42Var3.nxY6Wnl(z42Var3.wDcZsq, i42Var3);
                        nxY6Wnl.isEmpty();
                        z42Var3.nRQYckxJL = new ArrayDeque();
                        if (!nxY6Wnl.isEmpty()) {
                            z42Var3.nRQYckxJL.add((MediaCodec_u42) nxY6Wnl.get(0));
                        }
                        z42Var3.vm8bbaTX = null;
                    } catch (b52 e) {
                        throw new x42(i42Var3, e, -49998);
                    }
                }
                if (z42Var3.nRQYckxJL.isEmpty()) {
                    throw new x42(i42Var3, null, -49999);
                }
                ArrayDeque arrayDeque3 = z42Var3.nRQYckxJL;
                if (arrayDeque3 == null) {
                    throw null;
                }
                while (z42Var3.EdgpIq == null) {
                    MediaCodec_u42 u42Var = (MediaCodec_u42) arrayDeque3.peekFirst();
                    if (u42Var == null) {
                        throw arrayDeque2;
                    }
                    z42Var3.wDcZsq(i42Var3);
                    if (!z42Var3.LjzdkTaiR(u42Var)) {
                        return;
                    }
                    try {
                        z42Var3.QsFrG = u42Var;
                        i42Var2 = z42Var3.HyZdy;
                    } catch (Exception e2) {
                        e = e2;
                        Ads_z = z2;
                        r17 = arrayDeque2;
                    }
                    if (i42Var2 == null) {
                        throw arrayDeque2;
                    }
                    String str2 = u42Var.f6rOkeW;
                    float f = z42Var3.UhKhm3qDn;
                    try {
                        i42[] i42VarArr = z42Var3.qLct9R1Ik;
                        i42VarArr.getClass();
                        float EdgpIq = z42Var3.EdgpIq(f, i42Var2, i42VarArr);
                        if (EdgpIq <= TimelineKeyframeEngine.ezDzCv6) {
                            EdgpIq = -1.0f;
                        }
                        z42Var3.wZgCypW.getClass();
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        Ads_z = z2;
                        try {
                            Graphics_VfGLH9F NypfFTf = z42Var3.NypfFTf(u42Var, i42Var2, EdgpIq);
                            i = Build.VERSION.SDK_INT;
                            r17 = arrayDeque2;
                            if (i >= 31) {
                                try {
                                    s02 s02Var = z42Var3.LyrUgTu;
                                    s02Var.getClass();
                                    synchronized (s02Var) {
                                        j = elapsedRealtime2;
                                        l10 l10Var = s02Var.whjgU;
                                        if (l10Var == null) {
                                            throw r17;
                                        }
                                        logSessionId = (LogSessionId) l10Var.AAWjF6fH;
                                    }
                                    unused = LogSessionId.LOG_SESSION_ID_NONE;
                                    equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
                                    if (!equals) {
                                        MediaFormat mediaFormat = (MediaFormat) NypfFTf.QVd7WzeM;
                                        stringId = logSessionId.getStringId();
                                        mediaFormat.setString("log-session-id", stringId);
                                    }
                                } catch (Exception e3) {
                                    exc = e3;
                                    z42Var = z42Var3;
                                    r17 = r17;
                                    EffectDef_ZbzY8.ABtCvv("Failed to initialize decoder: ".concat(u42Var.f6rOkeW), exc);
                                    arrayDeque3.removeFirst();
                                    String str3 = u42Var.f6rOkeW;
                                    int length = str3.length();
                                    String i42Var4 = i42Var3.toString();
                                    x42 x42Var2 = new x42(x81uH1X.wZgCypW(new StringBuilder(length + 23 + i42Var4.length()), "Decoder init failed: ", str3, ", ", i42Var4), exc, i42Var3.wZgCypW, u42Var, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : r17);
                                    z42Var.VIhQS3(x42Var2);
                                    x42Var = z42Var.vm8bbaTX;
                                    if (x42Var == null) {
                                    }
                                    if (arrayDeque3.isEmpty()) {
                                    }
                                }
                            } else {
                                j = elapsedRealtime2;
                            }
                            try {
                                try {
                                    StringBuilder sb = new StringBuilder(str2.length() + 12);
                                    sb.append("createCodec:");
                                    sb.append(str2);
                                    Trace.beginSection(sb.toString());
                                    MediaCodec_r42 whjgU = z42Var3.YjE2wtb2.whjgU(NypfFTf);
                                    z42Var3.EdgpIq = whjgU;
                                    whjgU.yzolvGg(new UI_kt(20, z42Var3));
                                    try {
                                        Trace.endSection();
                                        try {
                                            z42Var3.wZgCypW.getClass();
                                            elapsedRealtime = SystemClock.elapsedRealtime();
                                            if (!u42Var.whjgU(z42Var3.wG8XtF, i42Var2)) {
                                                String ezDzCv6 = i42.ezDzCv6(i42Var2);
                                                String str4 = to0.f6rOkeW;
                                                Locale locale = Locale.US;
                                                EffectDef_ZbzY8.EdgpIq("Format exceeds selected codec's capabilities [" + ezDzCv6 + ", " + str2 + "]");
                                            }
                                            z42Var3.Je7HgT = EdgpIq;
                                            z42Var3.ABtCvv = i42Var2;
                                            HashSet hashSet2 = rLT2732.f6rOkeW;
                                            z42Var3.CaRhJh1 = (i == 29 && "c2.android.aac.decoder".equals(str2)) ? Ads_z : false;
                                            String str5 = u42Var.f6rOkeW;
                                            z42Var3.rinpGNjq6 = ((i > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str5) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str5) || "OMX.bcm.vdec.avc.tunnel".equals(str5) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str5) || "OMX.bcm.vdec.hevc.tunnel".equals(str5) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str5))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && u42Var.UgSSdblux)) ? false : Ads_z;
                                        } catch (Exception e4) {
                                            e = e4;
                                            z42Var2 = z42Var3;
                                            arrayDeque = r17;
                                            exc = e;
                                            z42Var = z42Var2;
                                            r17 = arrayDeque;
                                            EffectDef_ZbzY8.ABtCvv("Failed to initialize decoder: ".concat(u42Var.f6rOkeW), exc);
                                            arrayDeque3.removeFirst();
                                            String str32 = u42Var.f6rOkeW;
                                            int length2 = str32.length();
                                            String i42Var42 = i42Var3.toString();
                                            x42 x42Var22 = new x42(x81uH1X.wZgCypW(new StringBuilder(length2 + 23 + i42Var42.length()), "Decoder init failed: ", str32, ", ", i42Var42), exc, i42Var3.wZgCypW, u42Var, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : r17);
                                            z42Var.VIhQS3(x42Var22);
                                            x42Var = z42Var.vm8bbaTX;
                                            if (x42Var == null) {
                                                z42Var.vm8bbaTX = x42Var22;
                                            } else {
                                                z42Var.vm8bbaTX = new x42(x42Var.getMessage(), x42Var.getCause(), x42Var.ADIKda, x42Var.AAWjF6fH, x42Var.QVd7WzeM);
                                            }
                                            if (arrayDeque3.isEmpty()) {
                                                throw z42Var.vm8bbaTX;
                                            }
                                            z42Var3 = z42Var;
                                            z2 = Ads_z;
                                            arrayDeque2 = r17;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                    }
                                } catch (Throwable th) {
                                    Trace.endSection();
                                    throw th;
                                }
                            } catch (Exception PoseTrack_e6) {
                                e = PoseTrack_e6;
                                z42Var2 = NypfFTf;
                                arrayDeque = r17;
                                exc = e;
                                z42Var = z42Var2;
                                r17 = arrayDeque;
                                EffectDef_ZbzY8.ABtCvv("Failed to initialize decoder: ".concat(u42Var.f6rOkeW), exc);
                                arrayDeque3.removeFirst();
                                String str322 = u42Var.f6rOkeW;
                                int length22 = str322.length();
                                String i42Var422 = i42Var3.toString();
                                x42 x42Var222 = new x42(x81uH1X.wZgCypW(new StringBuilder(length22 + 23 + i42Var422.length()), "Decoder init failed: ", str322, ", ", i42Var422), exc, i42Var3.wZgCypW, u42Var, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : r17);
                                z42Var.VIhQS3(x42Var222);
                                x42Var = z42Var.vm8bbaTX;
                                if (x42Var == null) {
                                }
                                if (arrayDeque3.isEmpty()) {
                                }
                            }
                        } catch (Exception e7) {
                            e = e7;
                            z42Var2 = z42Var3;
                            arrayDeque = arrayDeque2;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        Ads_z = z2;
                        r17 = arrayDeque2;
                    }
                    if (z42Var3.EdgpIq == null) {
                        throw r17;
                    }
                    if (z42Var3.K9OlLG == 2) {
                        z42Var3.wZgCypW.getClass();
                        z42Var3.tGbU5au = SystemClock.elapsedRealtime() + 1000;
                    }
                    z42Var3.hnbcH.f6rOkeW++;
                    long j2 = elapsedRealtime - j;
                    if (i >= 31 && !s51Var.isEmpty()) {
                        MediaCodec_r42 r42Var = z42Var3.EdgpIq;
                        if (r42Var == null) {
                            throw r17;
                        }
                        r42Var.f6rOkeW(new ArrayList(s51Var));
                    }
                    z42Var3.ABtCvv(elapsedRealtime, j2, str2);
                    z42Var = z42Var3;
                    z42Var3 = z42Var;
                    z2 = Ads_z;
                    arrayDeque2 = r17;
                }
                z42Var3.nRQYckxJL = arrayDeque2;
            } catch (x42 e9) {
                e = e9;
                throw r9.LyrUgTu(e, i42Var, false, 4001);
            }
        } catch (x42 e10) {
            e = e10;
            r9 = z42Var3;
            throw r9.LyrUgTu(e, i42Var, false, 4001);
        }
    }

    public final boolean vMWSEP5G() {
        return this.O6GpiiET == Long.MIN_VALUE;
    }

    public abstract void vm8bbaTX();

    public final void vnhhF08tq() {
        w52 w52Var;
        int l844Z;
        if (this.kYyJL6z.HFMOOd6dn() || (w52Var = this.u7AVZt5) == null || (l844Z = this.kYyJL6z.l844Z(w52Var.f6rOkeW)) == -1) {
            this.nccOKIk2y = -9223372036854775807L;
            return;
        }
        a7 ul9uLJUM = this.kYyJL6z.ul9uLJUM(l844Z, new a7(), false);
        this.nccOKIk2y = ul9uLJUM.ul9uLJUM;
        int i = w52Var.whjgU;
        if (i != -1) {
            this.nccOKIk2y = ul9uLJUM.UgSSdblux.f6rOkeW(i).l844Z[w52Var.ezDzCv6];
            return;
        }
        int i2 = w52Var.l844Z;
        if (i2 != -1) {
            ul9uLJUM.UgSSdblux.f6rOkeW(i2).getClass();
            this.nccOKIk2y = 0L;
        }
    }

    public abstract dt1 w1oFEcp8(MediaCodec_u42 u42Var, i42 i42Var, i42 i42Var2, boolean Ads_z);

    public void wDcZsq(i42 i42Var) {
    }

    public final void wG8XtF() {
        efpUr();
        this.nRQYckxJL = null;
        this.QsFrG = null;
        this.ABtCvv = null;
        this.A05T2PMh = null;
        this.VIhQS3 = false;
        this.vMWSEP5G = false;
        this.Je7HgT = -1.0f;
        this.CaRhJh1 = false;
        this.rinpGNjq6 = false;
        this.krCyMP = false;
        this.IlzY9q = 0;
    }

    public final int wZgCypW(ax1 ax1Var, xs1 xs1Var, int i) {
        u62 u62Var = this.VqSO4Lt;
        u62Var.getClass();
        int whjgU = u62Var.whjgU(ax1Var, xs1Var, i);
        if (whjgU == -4) {
            int i2 = i & 1;
            if (xs1Var.ezDzCv6(4)) {
                if (i2 == 0) {
                    this.O6GpiiET = Long.MIN_VALUE;
                }
                return this.v1apS ? -4 : -3;
            }
            long j = xs1Var.l844Z + this.rj2oTU;
            xs1Var.l844Z = j;
            if (i2 == 0) {
                this.O6GpiiET = Math.max(this.O6GpiiET, j);
                return -4;
            }
        } else if (whjgU == -5) {
            i42 i42Var = ax1Var.ADIKda;
            i42Var.getClass();
            long j2 = i42Var.rGxYDgGQl;
            if (j2 != Long.MAX_VALUE) {
                f32 f32Var = new f32(i42Var);
                f32Var.rj2oTU = j2 + this.rj2oTU;
                ax1Var.ADIKda = new i42(f32Var);
                return -5;
            }
        }
        return whjgU;
    }

    public final u62 y5Wb1RRUB() {
        return this.VqSO4Lt;
    }

    public final long yzolvGg() {
        return this.nccOKIk2y;
    }
}
