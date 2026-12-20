package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class MediaCodec_gl4grg extends MediaCodec_z42 {
    public static boolean ElQwYHj;
    public static boolean YOD5Gbn6z;
    public static final int[] oths3 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public gj0 ChGta;
    public int Dvw0y;
    public ZRK4T GzHHoVv;
    public final WQyzhWFgF Iae6nVod2;
    public long JN3AEsbZ;
    public boolean MknLd6D;
    public long NUNRJ;
    public boolean OJjKHmD;
    public int PnSrZ3uQZ;
    public zi R1vdR7EM7;
    public boolean Rp8Yo;
    public boolean SVzd8;
    public int UJwlhs;
    public final WMevd UwABhz;
    public ipqtp VlVBNV4cW;
    public boolean VyNX2;
    public final rFwXNpFs WAs82OgJ;
    public final boolean Wfzx5PyIL;
    public boolean eV98xC0;
    public int eqTAAq9U7;
    public long f14kZkD;
    public final sEvrn f8UnRI8;
    public int gXH4ys8L;
    public Surface i7GiwZz;
    public zi iOwM6EM;
    public final MediaCodec_khwFzL jaf6vzc1U;
    public final v01 jdqpC;
    public C9ZOf8Kr8 kpJ6UDC;
    public int mEMVIKn1G;
    public final PriorityQueue mGCpGuKJ;
    public final Context ofb4fG;
    public boolean pKfbhz1;
    public long pyd8GKq;
    public final boolean s58UT5AXy;
    public py1 soZGydHlB;
    public boolean tDwmhV29;
    public MediaCodec_KO7sLjJW ubMtR;
    public int uvZhFkX;
    public int veVFw0SX;
    public int x54gS;
    public final long xBmcM;
    public int xiLTFQbO;
    public List yAWRFT8N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaCodec_gl4grg(CoGiQC coGiQC) {
        super(r2.getApplicationContext(), 2, r0, r1);
        MediaCodec_ir6TacJiO ir6tacjio = (MediaCodec_ir6TacJiO) coGiQC.ETXmI;
        iz1 iz1Var = (iz1) coGiQC.QVd7WzeM;
        Context context = (Context) coGiQC.AAWjF6fH;
        Context applicationContext = context.getApplicationContext();
        this.ofb4fG = applicationContext;
        this.GzHHoVv = null;
        this.jaf6vzc1U = new MediaCodec_khwFzL((Handler) coGiQC.yzolvGg, (su1) coGiQC.LyrUgTu);
        this.Wfzx5PyIL = this.GzHHoVv == null;
        this.f8UnRI8 = new sEvrn(applicationContext, this);
        this.UwABhz = new WMevd(3);
        this.Iae6nVod2 = new WQyzhWFgF(new UI_uv0(22, this));
        HashSet hashSet = rLT2732.f6rOkeW;
        this.s58UT5AXy = "NVIDIA".equals(Build.MANUFACTURER);
        this.ChGta = gj0.ezDzCv6;
        this.Dvw0y = 1;
        this.mEMVIKn1G = 0;
        this.R1vdR7EM7 = zi.ul9uLJUM;
        this.gXH4ys8L = 0;
        this.iOwM6EM = null;
        this.uvZhFkX = -1000;
        this.pyd8GKq = -9223372036854775807L;
        this.jdqpC = new v01(15);
        this.mGCpGuKJ = new PriorityQueue();
        this.xBmcM = -15000L;
        this.WAs82OgJ = new rFwXNpFs();
        this.soZGydHlB = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        if (r3.equals("video/x-vnd.on2.vp8") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a4, code lost:
    
        if (r3.equals("video/mp4v-es") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bc, code lost:
    
        if (r3.equals("video/av01") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c5, code lost:
    
        if (r3.equals("video/3gpp") != false) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int NrZbcH(MediaCodec_u42 u42Var, i42 i42Var) {
        int i = i42Var.v1apS;
        int i2 = i42Var.LjzdkTaiR;
        if (i != -1 && i2 != -1) {
            String str = i42Var.wZgCypW;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                Pair ezDzCv6 = q50.ezDzCv6(i42Var);
                if (ezDzCv6 != null) {
                    int intValue = ((Integer) ezDzCv6.first).intValue();
                    if (intValue == 512 || intValue == 1 || intValue == 2) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = "video/hevc";
            }
            int i3 = 4;
            switch (str.hashCode()) {
                case -1664118616:
                    break;
                case -1662735862:
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        return Math.max(2097152, ((i * i2) * 3) / 4);
                    }
                    break;
                case 1187890754:
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        HashSet hashSet = rLT2732.f6rOkeW;
                        String str2 = Build.MODEL;
                        if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !u42Var.UgSSdblux)))) {
                            String str3 = to0.f6rOkeW;
                            return ((((i2 + 15) / 16) * ((i + 15) / 16)) * 768) / 4;
                        }
                    }
                    break;
                case 1599127256:
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        i3 = 8;
                        return ((i * i2) * 3) / i3;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002c, code lost:
    
        if (r2.equals("machuca") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0035, code lost:
    
        if (r2.equals("once") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003e, code lost:
    
        if (r2.equals("magnolia") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r2.equals("aquaman") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0050, code lost:
    
        if (r2.equals("oneday") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        if (r2.equals("dangalUHD") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        if (r2.equals("dangalFHD") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006b, code lost:
    
        if (r2.equals("dangal") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0092, code lost:
    
        if (r1.equals("AFTEUFF014") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        if (r1.equals("AFTSO001") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
    
        if (r1.equals("AFTEU014") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ad, code lost:
    
        if (r1.equals("AFTEU011") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b6, code lost:
    
        if (r1.equals("AFTR") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bf, code lost:
    
        if (r1.equals("AFTN") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c8, code lost:
    
        if (r1.equals("AFTA") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d1, code lost:
    
        if (r1.equals("AFTKMST12") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00da, code lost:
    
        if (r1.equals("AFTJMST12") != false) goto L38;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean ZcicS(String str) {
        boolean Ads_z = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodec_gl4grg.class) {
            if (!ElQwYHj) {
                HashSet hashSet = rLT2732.f6rOkeW;
                int i = Build.VERSION.SDK_INT;
                if (i <= 28) {
                    String str2 = Build.DEVICE;
                    switch (str2.hashCode()) {
                        case -1339091551:
                            break;
                        case -1220081023:
                            break;
                        case -1220066608:
                            break;
                        case -1012436106:
                            break;
                        case -760312546:
                            break;
                        case -64886864:
                            break;
                        case 3415681:
                            break;
                        case 825323514:
                            break;
                    }
                    YOD5Gbn6z = Ads_z;
                    ElQwYHj = true;
                }
                if (i > 27 || !"HWEML".equals(Build.DEVICE)) {
                    String str3 = Build.MODEL;
                    switch (str3.hashCode()) {
                        case -349662828:
                            break;
                        case -321033677:
                            break;
                        case 2006354:
                            break;
                        case 2006367:
                            break;
                        case 2006371:
                            break;
                        case 1785421873:
                            break;
                        case 1785421876:
                            break;
                        case 1798172390:
                            break;
                        case 2119412532:
                            break;
                    }
                    YOD5Gbn6z = Ads_z;
                    ElQwYHj = true;
                }
                Ads_z = true;
                YOD5Gbn6z = Ads_z;
                ElQwYHj = true;
            }
        }
        return YOD5Gbn6z;
    }

    public static int hRCPsn(MediaCodec_u42 u42Var, i42 i42Var) {
        int i = i42Var.K9OlLG;
        if (i == -1) {
            return NrZbcH(u42Var, i42Var);
        }
        List list = i42Var.qLct9R1Ik;
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((byte[]) list.get(i3)).length;
        }
        return i + i2;
    }

    public static List vw9q9qHLp(Context context, iz1 iz1Var, i42 i42Var, boolean Ads_z, boolean z2) {
        List f6rOkeW;
        String str = i42Var.wZgCypW;
        if (str == null) {
            return l51.yzolvGg;
        }
        if ("video/dolby-vision".equals(str) && !MediaCodec_L8WylxF6.YjE2wtb2(context)) {
            String ul9uLJUM = MediaCodec_d52.ul9uLJUM(i42Var);
            if (ul9uLJUM == null) {
                f6rOkeW = l51.yzolvGg;
            } else {
                iz1Var.getClass();
                f6rOkeW = MediaCodec_d52.f6rOkeW(ul9uLJUM, Ads_z, z2);
            }
            if (!f6rOkeW.isEmpty()) {
                return f6rOkeW;
            }
        }
        return MediaCodec_d52.whjgU(iz1Var, i42Var, Ads_z, z2);
    }

    @Override // defpackage.MediaCodec_z42
    public final void A05T2PMh(String str) {
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        Handler handler = (Handler) khwfzl.AAWjF6fH;
        if (handler != null) {
            handler.post(new zf5C9vpsr(khwfzl, str, 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.MediaCodec_z42
    public final void AAWjF6fH() {
        try {
            try {
                this.OR3ZV9Ue = false;
                M2b6zB();
                kYyJL6z();
            } finally {
                this.vnhhF08tq = null;
            }
        } finally {
            this.VyNX2 = false;
            this.pyd8GKq = -9223372036854775807L;
            this.MknLd6D = false;
            ipqtp ipqtpVar = this.VlVBNV4cW;
            if (ipqtpVar != null) {
                ipqtpVar.release();
                this.VlVBNV4cW = null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r9.whjgU.equals("video/hevc") != false) goto L28;
     */
    @Override // defpackage.MediaCodec_z42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ABtCvv(long j, long j2, String str) {
        String str2;
        boolean Ads_z;
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        Handler handler = (Handler) khwfzl.AAWjF6fH;
        if (handler != null) {
            str2 = str;
            handler.post(new zf5C9vpsr(khwfzl, str2, j, j2));
        } else {
            str2 = str;
        }
        this.pKfbhz1 = ZcicS(str2);
        MediaCodec_u42 u42Var = this.QsFrG;
        u42Var.getClass();
        boolean z2 = true;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(u42Var.whjgU)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = u42Var.ul9uLJUM.profileLevels;
            if (codecProfileLevelArr == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    Ads_z = true;
                    break;
                }
            }
        }
        Ads_z = false;
        this.tDwmhV29 = Ads_z;
        if (Build.VERSION.SDK_INT < 37) {
            MediaCodec_u42 u42Var2 = this.QsFrG;
            u42Var2.getClass();
            if (!u42Var2.whjgU.equals("video/av01")) {
                MediaCodec_u42 u42Var3 = this.QsFrG;
                u42Var3.getClass();
            }
            this.SVzd8 = z2;
        }
        z2 = false;
        this.SVzd8 = z2;
    }

    @Override // defpackage.MediaCodec_z42
    public final void ADIKda() {
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        this.iOwM6EM = null;
        this.eV98xC0 = false;
        this.Rp8Yo = nccOKIk2y();
        int i = 14;
        try {
            super.ADIKda();
            bt1 bt1Var = this.hnbcH;
            khwfzl.getClass();
            synchronized (bt1Var) {
            }
            Handler handler = (Handler) khwfzl.AAWjF6fH;
            if (handler != null) {
                handler.post(new Ads_z71(khwfzl, i, bt1Var));
            }
            khwfzl.wG8XtF(zi.ul9uLJUM);
        } catch (Throwable th) {
            bt1 bt1Var2 = this.hnbcH;
            khwfzl.getClass();
            synchronized (bt1Var2) {
                Handler handler2 = (Handler) khwfzl.AAWjF6fH;
                if (handler2 != null) {
                    handler2.post(new Ads_z71(khwfzl, i, bt1Var2));
                }
                khwfzl.wG8XtF(zi.ul9uLJUM);
                throw th;
            }
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void CaRhJh1(at1 at1Var) {
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        Handler handler = (Handler) khwfzl.AAWjF6fH;
        if (handler != null) {
            handler.post(new Graphics_d10(khwfzl, 13, at1Var));
        }
    }

    public final boolean DVehOvVpO(MediaCodec_u42 u42Var) {
        if (this.GzHHoVv != null) {
            return true;
        }
        Surface surface = this.i7GiwZz;
        if (surface != null && surface.isValid()) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 35 && u42Var.pCMOplmOO) {
            return true;
        }
        if (ZcicS(u42Var.f6rOkeW)) {
            return false;
        }
        return !u42Var.UgSSdblux || ipqtp.f6rOkeW();
    }

    @Override // defpackage.MediaCodec_z42
    public final float EdgpIq(float f, i42 i42Var, i42[] i42VarArr) {
        MediaCodec_u42 u42Var;
        float f2 = -1.0f;
        for (i42 i42Var2 : i42VarArr) {
            float f3 = i42Var2.nccOKIk2y;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f && this.EdgpIq != null) {
            if (this.Iae6nVod2.whjgU() != -9223372036854775807L) {
                f2 = 1.0E9f / r10.whjgU();
            }
        }
        float f4 = f2 == -1.0f ? -1.0f : f2 * f;
        if (this.soZGydHlB == null || (u42Var = this.QsFrG) == null) {
            return f4;
        }
        int i = i42Var.v1apS;
        int i2 = i42Var.LjzdkTaiR;
        float f5 = -3.4028235E38f;
        if (u42Var.ADIKda) {
            float f6 = u42Var.ETXmI;
            if (f6 != -3.4028235E38f && u42Var.AAWjF6fH == i && u42Var.QVd7WzeM == i2) {
                f5 = f6;
            } else {
                f5 = 1024.0f;
                if (!u42Var.l844Z(1024.0d, i, i2)) {
                    float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                    while (true) {
                        float f8 = f5 - UI_f7;
                        if (Math.abs(f8) <= 5.0f) {
                            break;
                        }
                        float Ads_f9 = (f8 / 2.0f) + UI_f7;
                        boolean l844Z = u42Var.l844Z(Ads_f9, i, i2);
                        if (true == l844Z) {
                            UI_f7 = Ads_f9;
                        }
                        if (true != l844Z) {
                            f5 = Ads_f9;
                        }
                    }
                    f5 = UI_f7;
                }
                u42Var.ETXmI = f5;
                u42Var.AAWjF6fH = i;
                u42Var.QVd7WzeM = i2;
            }
        }
        return f4 != -1.0f ? Math.max(f4, f5) : f5;
    }

    @Override // defpackage.MediaCodec_z42
    public final int HyZdy(iz1 iz1Var, i42 i42Var) {
        boolean Ads_z;
        String str = i42Var.wZgCypW;
        boolean whjgU = n.whjgU(str);
        int i = Token.CATCH;
        if (!whjgU) {
            return Token.CATCH;
        }
        int i2 = 0;
        boolean z2 = i42Var.rj2oTU != null;
        Context context = this.ofb4fG;
        List vw9q9qHLp = vw9q9qHLp(context, iz1Var, i42Var, z2, false);
        if (z2 && vw9q9qHLp.isEmpty()) {
            vw9q9qHLp = vw9q9qHLp(context, iz1Var, i42Var, false, false);
        }
        if (vw9q9qHLp.isEmpty()) {
            return Token.FINALLY;
        }
        if (i42Var.vnhhF08tq != 0) {
            return 130;
        }
        MediaCodec_u42 u42Var = (MediaCodec_u42) vw9q9qHLp.get(0);
        boolean whjgU2 = u42Var.whjgU(context, i42Var);
        if (!whjgU2) {
            for (int i3 = 1; i3 < vw9q9qHLp.size(); i3++) {
                MediaCodec_u42 u42Var2 = (MediaCodec_u42) vw9q9qHLp.get(i3);
                if (u42Var2.whjgU(context, i42Var)) {
                    whjgU2 = true;
                    Ads_z = false;
                    u42Var = u42Var2;
                    break;
                }
            }
        }
        Ads_z = true;
        int i4 = true != whjgU2 ? 3 : 4;
        int i5 = true != u42Var.ezDzCv6(i42Var) ? 8 : 16;
        int i6 = true != u42Var.HFMOOd6dn ? 0 : 64;
        if (true != Ads_z) {
            i = 0;
        }
        if ("video/dolby-vision".equals(str) && !MediaCodec_L8WylxF6.YjE2wtb2(context)) {
            i = 256;
        }
        if (whjgU2) {
            List vw9q9qHLp2 = vw9q9qHLp(context, iz1Var, i42Var, z2, true);
            if (!vw9q9qHLp2.isEmpty()) {
                HashMap hashMap = MediaCodec_d52.f6rOkeW;
                ArrayList arrayList = new ArrayList(vw9q9qHLp2);
                Collections.sort(arrayList, new pLeqNID(21, new ax1(context, i42Var)));
                MediaCodec_u42 u42Var3 = (MediaCodec_u42) arrayList.get(0);
                if (u42Var3.whjgU(context, i42Var) && u42Var3.ezDzCv6(i42Var)) {
                    i2 = 32;
                }
            }
        }
        return i4 | i5 | i2 | i6 | i;
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean IexGxNR() {
        if (!this.rhcemTaC) {
            return false;
        }
        ZRK4T zrk4t = this.GzHHoVv;
        return zrk4t == null || zrk4t.pCMOplmOO();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0052, code lost:
    
        if (r4 != false) goto L28;
     */
    @Override // defpackage.MediaCodec_z42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void JDp16(xs1 xs1Var) {
        v01 v01Var;
        ak1 ak1Var;
        MediaCodec_u42 u42Var = this.QsFrG;
        u42Var.getClass();
        String str = u42Var.whjgU;
        ByteBuffer byteBuffer = xs1Var.ul9uLJUM;
        if (byteBuffer != null) {
            boolean equals = str.equals("video/av01");
            if (!byteBuffer.isReadOnly()) {
                i42 i42Var = this.ABtCvv;
                boolean Ads_z = (i42Var == null || (ak1Var = i42Var.rDKpR1) == null || ak1Var.l844Z <= 8) ? false : true;
                boolean equals2 = str.equals("video/hevc");
                if (this.MknLd6D) {
                    if (equals) {
                        EffectDef_swMCD5Wa.BeCsUfuE(byteBuffer, false);
                        v01Var = this.jdqpC;
                        if (v01Var != null && xs1Var.ezDzCv6(1)) {
                            int position = byteBuffer.position();
                            int limit = byteBuffer.limit();
                            byteBuffer.limit(Math.min(limit, position + 500));
                            ByteBuffer byteBuffer2 = (ByteBuffer) v01Var.AAWjF6fH;
                            byteBuffer2.clear();
                            byteBuffer2.put(byteBuffer);
                            byteBuffer2.flip();
                            byteBuffer.position(position);
                            byteBuffer.limit(limit);
                        }
                    } else if (equals2) {
                        EffectDef_t4HKSl2w.kYyJL6z(byteBuffer, false);
                    }
                } else if (Ads_z && this.SVzd8) {
                    if (equals) {
                        EffectDef_swMCD5Wa.BeCsUfuE(byteBuffer, true);
                        v01Var = this.jdqpC;
                        if (v01Var != null) {
                            int position2 = byteBuffer.position();
                            int limit2 = byteBuffer.limit();
                            byteBuffer.limit(Math.min(limit2, position2 + 500));
                            ByteBuffer byteBuffer22 = (ByteBuffer) v01Var.AAWjF6fH;
                            byteBuffer22.clear();
                            byteBuffer22.put(byteBuffer);
                            byteBuffer22.flip();
                            byteBuffer.position(position2);
                            byteBuffer.limit(limit2);
                        }
                    } else if (equals2) {
                        EffectDef_t4HKSl2w.kYyJL6z(byteBuffer, true);
                    }
                }
            }
        }
        this.UJwlhs = 0;
        int rDKpR1 = rDKpR1(xs1Var);
        if (Build.VERSION.SDK_INT < 34 || (rDKpR1 & 32) == 0) {
            this.x54gS++;
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final dt1 Je7HgT(ax1 ax1Var) {
        dt1 Je7HgT = super.Je7HgT(ax1Var);
        this.MknLd6D = false;
        i42 i42Var = ax1Var.ADIKda;
        i42Var.getClass();
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        Handler handler = (Handler) khwfzl.AAWjF6fH;
        if (handler != null) {
            handler.post(new WorkMgr_Kbtp3P(7, khwfzl, i42Var, Je7HgT));
        }
        rFwXNpFs rfwxnpfs = this.WAs82OgJ;
        if (rfwxnpfs != null) {
            rfwxnpfs.ezDzCv6();
        }
        return Je7HgT;
    }

    @Override // defpackage.MediaCodec_z42
    public final void Jtx7w0m(boolean Ads_z, boolean z2) {
        ZRK4T zrk4t;
        this.hnbcH = new bt1();
        ETXmI();
        bt1 bt1Var = this.hnbcH;
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        Handler handler = (Handler) khwfzl.AAWjF6fH;
        if (handler != null) {
            handler.post(new zf5C9vpsr(khwfzl, bt1Var, 4));
        }
        boolean z3 = this.VyNX2;
        sEvrn sevrn = this.f8UnRI8;
        if (!z3) {
            if (this.yAWRFT8N != null && this.GzHHoVv == null) {
                By9Yzc9 by9Yzc9 = new By9Yzc9(this.ofb4fG, sevrn);
                by9Yzc9.ul9uLJUM = true;
                by9Yzc9.HFMOOd6dn = -this.xBmcM;
                Timeline_t78RT t78rt = this.wZgCypW;
                t78rt.getClass();
                by9Yzc9.l844Z = t78rt;
                PoseTrack_ATPsxy9L.QsFrG(!by9Yzc9.UgSSdblux);
                if (by9Yzc9.ezDzCv6 == null) {
                    by9Yzc9.ezDzCv6 = new SLZn4();
                }
                GNFWC3 gnfwc3 = new GNFWC3(by9Yzc9);
                by9Yzc9.UgSSdblux = true;
                gnfwc3.K9OlLG = 1;
                SparseArray sparseArray = gnfwc3.ezDzCv6;
                if (sparseArray.indexOfKey(0) >= 0) {
                    zrk4t = (ZRK4T) sparseArray.get(0);
                } else {
                    DH0NorEy dH0NorEy = new DH0NorEy(gnfwc3, gnfwc3.f6rOkeW);
                    gnfwc3.HFMOOd6dn.add(dH0NorEy);
                    sparseArray.put(0, dH0NorEy);
                    zrk4t = dH0NorEy;
                }
                this.GzHHoVv = zrk4t;
            }
            this.VyNX2 = true;
        }
        int i = !z2 ? 1 : 0;
        ZRK4T zrk4t2 = this.GzHHoVv;
        if (zrk4t2 == null) {
            Timeline_t78RT t78rt2 = this.wZgCypW;
            t78rt2.getClass();
            sevrn.pCMOplmOO = t78rt2;
            sevrn.f6rOkeW(i);
            return;
        }
        zrk4t2.IlzY9q(new CWrIdC(this));
        MediaCodec_KO7sLjJW kO7sLjJW = this.ubMtR;
        if (kO7sLjJW != null) {
            this.GzHHoVv.tbvUv(kO7sLjJW);
        }
        if (this.i7GiwZz != null && !this.ChGta.equals(gj0.ezDzCv6)) {
            this.GzHHoVv.ICM9sxe(this.i7GiwZz, this.ChGta);
        }
        this.GzHHoVv.K54fJgGL(this.mEMVIKn1G);
        this.GzHHoVv.krCyMP(this.w1oFEcp8);
        List list = this.yAWRFT8N;
        if (list != null) {
            this.GzHHoVv.fOimT(list);
        }
        this.eqTAAq9U7 = i;
        this.DVehOvVpO = true;
    }

    @Override // defpackage.MediaCodec_z42
    public final String K9OlLG() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface KGq6Kc274(MediaCodec_u42 u42Var) {
        boolean Ads_z;
        DWshJdXV6 dWshJdXV6;
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            return zrk4t.ADIKda();
        }
        Surface surface = this.i7GiwZz;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && u42Var.pCMOplmOO) {
            return null;
        }
        boolean z2 = false;
        PoseTrack_ATPsxy9L.QsFrG(!ZcicS(u42Var.f6rOkeW) && (!u42Var.UgSSdblux || ipqtp.f6rOkeW()));
        ipqtp ipqtpVar = this.VlVBNV4cW;
        if (ipqtpVar != null) {
            if (ipqtpVar.ADIKda != u42Var.UgSSdblux && ipqtpVar != null) {
                ipqtpVar.release();
                this.VlVBNV4cW = null;
            }
        }
        if (this.VlVBNV4cW == null) {
            boolean z3 = u42Var.UgSSdblux;
            if (!z3) {
                int i = ipqtp.ETXmI;
            } else if (!ipqtp.f6rOkeW()) {
                Ads_z = false;
                PoseTrack_ATPsxy9L.QsFrG(Ads_z);
                dWshJdXV6 = new DWshJdXV6("ExoPlayer:PlaceholderSurface");
                int i2 = !z3 ? ipqtp.ETXmI : 0;
                dWshJdXV6.start();
                Handler handler = new Handler(dWshJdXV6.getLooper(), dWshJdXV6);
                dWshJdXV6.AAWjF6fH = handler;
                dWshJdXV6.ADIKda = new GLRender_x70(handler);
                synchronized (dWshJdXV6) {
                    dWshJdXV6.AAWjF6fH.obtainMessage(1, i2, 0).sendToTarget();
                    while (dWshJdXV6.yzolvGg == null && dWshJdXV6.ETXmI == null && dWshJdXV6.QVd7WzeM == null) {
                        try {
                            dWshJdXV6.wait();
                        } catch (InterruptedException unused) {
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                RuntimeException runtimeException = dWshJdXV6.ETXmI;
                if (runtimeException != null) {
                    throw runtimeException;
                }
                Error error = dWshJdXV6.QVd7WzeM;
                if (error != null) {
                    throw error;
                }
                ipqtp ipqtpVar2 = dWshJdXV6.yzolvGg;
                ipqtpVar2.getClass();
                this.VlVBNV4cW = ipqtpVar2;
            }
            Ads_z = true;
            PoseTrack_ATPsxy9L.QsFrG(Ads_z);
            dWshJdXV6 = new DWshJdXV6("ExoPlayer:PlaceholderSurface");
            if (!z3) {
            }
            dWshJdXV6.start();
            Handler handler2 = new Handler(dWshJdXV6.getLooper(), dWshJdXV6);
            dWshJdXV6.AAWjF6fH = handler2;
            dWshJdXV6.ADIKda = new GLRender_x70(handler2);
            synchronized (dWshJdXV6) {
            }
        }
        return this.VlVBNV4cW;
    }

    public final boolean Kw4VCW3(long j, long j2, boolean Ads_z, boolean z2) {
        if (this.GzHHoVv != null && this.Wfzx5PyIL) {
            j2 -= -this.pyd8GKq;
        }
        if (j < -500000 && !Ads_z) {
            u62 u62Var = this.VqSO4Lt;
            u62Var.getClass();
            int f6rOkeW = u62Var.f6rOkeW(j2 - this.rj2oTU);
            if (f6rOkeW != 0) {
                this.JN3AEsbZ = j2;
                this.f8UnRI8.getClass();
                PriorityQueue priorityQueue = this.mGCpGuKJ;
                Iterator it = priorityQueue.iterator();
                int i = 0;
                int i2 = 0;
                while (it.hasNext()) {
                    if (((Long) it.next()).longValue() >= this.rGxYDgGQl) {
                        i++;
                    } else {
                        i2++;
                    }
                }
                priorityQueue.clear();
                bt1 bt1Var = this.hnbcH;
                if (z2) {
                    int i3 = bt1Var.ul9uLJUM + f6rOkeW;
                    bt1Var.UgSSdblux += this.x54gS;
                    bt1Var.ul9uLJUM = i3 + i + i2;
                } else {
                    bt1Var.AAWjF6fH++;
                    qKXwb9(f6rOkeW + i, this.x54gS);
                    this.hnbcH.ul9uLJUM += i2;
                }
                if (WfEYtijf()) {
                    v1apS();
                }
                ZRK4T zrk4t = this.GzHHoVv;
                if (zrk4t != null) {
                    zrk4t.RJNeFuOXC(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean LjzdkTaiR(MediaCodec_u42 u42Var) {
        return DVehOvVpO(u42Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x00e9, code lost:
    
        r2 = null;
     */
    @Override // defpackage.MediaCodec_z42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Graphics_VfGLH9F NypfFTf(MediaCodec_u42 u42Var, i42 i42Var, float f) {
        C9ZOf8Kr8 c9ZOf8Kr8;
        Point point;
        int i;
        int i2;
        int i3;
        boolean Ads_z;
        int i4;
        int i5;
        char c;
        int i6;
        Pair ezDzCv6;
        int NrZbcH;
        i42[] i42VarArr = this.qLct9R1Ik;
        i42VarArr.getClass();
        int length = i42VarArr.length;
        int hRCPsn = hRCPsn(u42Var, i42Var);
        float f2 = i42Var.nccOKIk2y;
        ak1 ak1Var = i42Var.rDKpR1;
        int i7 = i42Var.LjzdkTaiR;
        int Ads_i8 = i42Var.v1apS;
        if (length == 1) {
            if (hRCPsn != -1 && (NrZbcH = NrZbcH(u42Var, i42Var)) != -1) {
                hRCPsn = Math.min((int) (hRCPsn * 1.5f), NrZbcH);
            }
            c9ZOf8Kr8 = new C9ZOf8Kr8(Ads_i8, i7, hRCPsn, false);
        } else {
            int UI_i9 = i7;
            int i10 = 0;
            boolean z2 = false;
            int i11 = Ads_i8;
            while (i10 < length) {
                i42 i42Var2 = i42VarArr[i10];
                if (ak1Var != null && i42Var2.rDKpR1 == null) {
                    f32 f32Var = new f32(i42Var2);
                    f32Var.JDp16 = ak1Var;
                    i42Var2 = new i42(f32Var);
                }
                dt1 ul9uLJUM = u42Var.ul9uLJUM(i42Var, i42Var2);
                i42[] i42VarArr2 = i42VarArr;
                int i12 = i42Var2.LjzdkTaiR;
                if (ul9uLJUM.ul9uLJUM != 0) {
                    int i13 = i42Var2.v1apS;
                    i5 = length;
                    c = 65535;
                    z2 |= i13 == -1 || i12 == -1;
                    i11 = Math.max(i11, i13);
                    UI_i9 = Math.max(UI_i9, i12);
                    hRCPsn = Math.max(hRCPsn, hRCPsn(u42Var, i42Var2));
                } else {
                    i5 = length;
                    c = 65535;
                }
                i10++;
                i42VarArr = i42VarArr2;
                length = i5;
            }
            if (z2) {
                StringBuilder sb = new StringBuilder(String.valueOf(i11).length() + 44 + String.valueOf(UI_i9).length());
                sb.append("Resolutions unknown. Codec max resolution: ");
                sb.append(i11);
                sb.append("x");
                sb.append(UI_i9);
                EffectDef_ZbzY8.EdgpIq(sb.toString());
                boolean z3 = i7 > Ads_i8;
                int i14 = z3 ? i7 : Ads_i8;
                int i15 = true != z3 ? i7 : Ads_i8;
                int i16 = 0;
                while (true) {
                    if (i16 >= 9) {
                        break;
                    }
                    float f3 = i15;
                    float f4 = i14;
                    int i17 = oths3[i16];
                    int i18 = i16;
                    float f5 = i17;
                    if (i17 <= i14 || (i = (int) (f5 * (f3 / f4))) <= i15) {
                        break;
                    }
                    if (true != z3) {
                        i2 = i14;
                        i3 = i17;
                    } else {
                        i2 = i14;
                        i3 = i;
                    }
                    int i19 = true == z3 ? i17 : i;
                    MediaCodecInfo.VideoCapabilities videoCapabilities = u42Var.ul9uLJUM.getVideoCapabilities();
                    point = videoCapabilities != null ? MediaCodec_u42.pCMOplmOO(videoCapabilities, i3, i19) : null;
                    if (point != null) {
                        Ads_z = z3;
                        i4 = i15;
                        if (u42Var.l844Z(f2, point.x, point.y)) {
                            break;
                        }
                    } else {
                        Ads_z = z3;
                        i4 = i15;
                    }
                    i16 = i18 + 1;
                    z3 = Ads_z;
                    i14 = i2;
                    i15 = i4;
                }
                if (point != null) {
                    i11 = Math.max(i11, point.x);
                    UI_i9 = Math.max(UI_i9, point.y);
                    f32 f32Var2 = new f32(i42Var);
                    f32Var2.O6GpiiET = i11;
                    f32Var2.v1apS = UI_i9;
                    hRCPsn = Math.max(hRCPsn, NrZbcH(u42Var, new i42(f32Var2)));
                    StringBuilder sb2 = new StringBuilder(np0.ezDzCv6(i11, 35) + String.valueOf(UI_i9).length());
                    sb2.append("Codec max resolution adjusted to: ");
                    sb2.append(i11);
                    sb2.append("x");
                    sb2.append(UI_i9);
                    EffectDef_ZbzY8.EdgpIq(sb2.toString());
                }
            }
            c9ZOf8Kr8 = new C9ZOf8Kr8(i11, UI_i9, hRCPsn, false);
        }
        String str = u42Var.ezDzCv6;
        this.kpJ6UDC = c9ZOf8Kr8;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", Ads_i8);
        mediaFormat.setInteger("height", i7);
        MediaCodec_L8WylxF6.wG8XtF(mediaFormat, i42Var.qLct9R1Ik);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "rotation-degrees", i42Var.efpUr);
        if (ak1Var != null) {
            MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "color-transfer", ak1Var.ezDzCv6);
            MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "color-standard", ak1Var.f6rOkeW);
            MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "color-range", ak1Var.whjgU);
            byte[] bArr = ak1Var.ul9uLJUM;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(i42Var.wZgCypW) && (ezDzCv6 = q50.ezDzCv6(i42Var)) != null) {
            MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "profile", ((Integer) ezDzCv6.first).intValue());
        }
        mediaFormat.setInteger("max-width", c9ZOf8Kr8.f6rOkeW);
        mediaFormat.setInteger("max-height", c9ZOf8Kr8.whjgU);
        MediaCodec_L8WylxF6.rDKpR1(mediaFormat, "max-input-size", c9ZOf8Kr8.ezDzCv6);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.s58UT5AXy) {
            mediaFormat.setInteger("Ads_no-post-process", 1);
            i6 = 0;
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            i6 = 0;
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(i6, -this.uvZhFkX));
        }
        OR3ZV9Ue(mediaFormat);
        Surface KGq6Kc274 = KGq6Kc274(u42Var);
        if (this.GzHHoVv != null && !to0.ETXmI(this.ofb4fG)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new Graphics_VfGLH9F(u42Var, mediaFormat, i42Var, KGq6Kc274, null, 21);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() >= r7.tGbU5au) goto L16;
     */
    @Override // defpackage.MediaCodec_z42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Nz1TwXGk() {
        boolean UgSSdblux;
        boolean Ads_z = false;
        if (this.HyZdy != null) {
            if (vMWSEP5G()) {
                UgSSdblux = this.v1apS;
            } else {
                u62 u62Var = this.VqSO4Lt;
                u62Var.getClass();
                UgSSdblux = u62Var.UgSSdblux();
            }
            if (!UgSSdblux && this.WfEYtijf < 0) {
                if (this.tGbU5au != -9223372036854775807L) {
                    this.wZgCypW.getClass();
                }
            }
            Ads_z = true;
        }
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            return zrk4t.VIhQS3(Ads_z);
        }
        if (Ads_z && this.EdgpIq == null) {
            return true;
        }
        return this.f8UnRI8.ul9uLJUM(Ads_z);
    }

    public final void OOSfM96gc(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.i7GiwZz;
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        if (surface2 == surface) {
            if (surface != null) {
                zi ziVar = this.iOwM6EM;
                if (ziVar != null) {
                    khwfzl.wG8XtF(ziVar);
                }
                Surface surface3 = this.i7GiwZz;
                if (surface3 == null || !this.eV98xC0 || (handler = (Handler) khwfzl.AAWjF6fH) == null) {
                    return;
                }
                handler.post(new q0KJGIhJB(khwfzl, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        this.i7GiwZz = surface;
        ZRK4T zrk4t = this.GzHHoVv;
        sEvrn sevrn = this.f8UnRI8;
        if (zrk4t == null) {
            sevrn.ezDzCv6(surface);
        }
        boolean Ads_z = false;
        this.eV98xC0 = false;
        int i = this.K9OlLG;
        MediaCodec_r42 r42Var = this.EdgpIq;
        if (r42Var != null) {
            if (this.GzHHoVv == null) {
                MediaCodec_u42 u42Var = this.QsFrG;
                u42Var.getClass();
                if (!DVehOvVpO(u42Var) || this.pKfbhz1) {
                    kYyJL6z();
                    v1apS();
                } else {
                    Surface KGq6Kc274 = KGq6Kc274(u42Var);
                    if (KGq6Kc274 != null) {
                        r42Var.HFMOOd6dn(KGq6Kc274);
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            Analytics_xd5R7wH.ADIKda();
                            return;
                        }
                        r42Var.qLct9R1Ik();
                    }
                }
            }
            Ads_z = true;
        }
        if (surface != null) {
            zi ziVar2 = this.iOwM6EM;
            if (ziVar2 != null) {
                khwfzl.wG8XtF(ziVar2);
            }
        } else {
            this.iOwM6EM = null;
            ZRK4T zrk4t2 = this.GzHHoVv;
            if (zrk4t2 != null) {
                zrk4t2.LyrUgTu();
            }
        }
        if (i == 2) {
            ZRK4T zrk4t3 = this.GzHHoVv;
            if (zrk4t3 != null) {
                zrk4t3.Jtx7w0m(Ads_z);
            } else {
                sevrn.getClass();
            }
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void QVd7WzeM() {
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t == null || !this.Wfzx5PyIL) {
            return;
        }
        zrk4t.j8bBm6Bc();
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean QsFrG(long j, long j2, MediaCodec_r42 r42Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean Ads_z, boolean z2, i42 i42Var) {
        WQyzhWFgF wQyzhWFgF;
        r42Var.getClass();
        long j4 = j3 - this.RB9Whqf.ezDzCv6;
        sEvrn sevrn = this.f8UnRI8;
        sevrn.getClass();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.mGCpGuKJ;
            Long l = (Long) priorityQueue.peek();
            wQyzhWFgF = this.Iae6nVod2;
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            wQyzhWFgF.f6rOkeW(1000 * l.longValue());
            if (l.longValue() >= this.rGxYDgGQl) {
                i4++;
            } else {
                i5++;
            }
        }
        qKXwb9(i4, 0);
        this.hnbcH.ul9uLJUM += i5;
        wQyzhWFgF.f6rOkeW(j3 * 1000);
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            if (!Ads_z || z2) {
                return zrk4t.vMWSEP5G(j3, new v4y6Ng(this, r42Var, i, j4));
            }
            Trace.beginSection("skipVideoBuffer");
            r42Var.AAWjF6fH(i);
            Trace.endSection();
            this.hnbcH.UgSSdblux++;
            return true;
        }
        long j5 = this.RB9Whqf.whjgU;
        long whjgU = wQyzhWFgF.whjgU();
        long j6 = wQyzhWFgF.UgSSdblux;
        WMevd wMevd = this.UwABhz;
        int l844Z = sevrn.l844Z(j3, j, j2, j5, Ads_z, z2, whjgU, j6, wMevd);
        rFwXNpFs rfwxnpfs = this.WAs82OgJ;
        if (rfwxnpfs != null) {
            if (l844Z == 5 || l844Z == 4) {
                return false;
            }
            rfwxnpfs.f6rOkeW(j3, wMevd.f6rOkeW);
        }
        if (l844Z == 0) {
            this.wZgCypW.getClass();
            long nanoTime = System.nanoTime();
            MediaCodec_KO7sLjJW kO7sLjJW = this.ubMtR;
            if (kO7sLjJW != null) {
                kO7sLjJW.f6rOkeW(j4, nanoTime, i42Var, this.A05T2PMh);
            }
            RB9Whqf(r42Var, i, nanoTime);
            hnbcH(wMevd.f6rOkeW);
            return true;
        }
        if (l844Z == 1) {
            long j7 = wMevd.whjgU;
            long j8 = wMevd.f6rOkeW;
            MediaCodec_KO7sLjJW kO7sLjJW2 = this.ubMtR;
            if (kO7sLjJW2 != null) {
                kO7sLjJW2.f6rOkeW(j4, j7, i42Var, this.A05T2PMh);
            }
            RB9Whqf(r42Var, i, j7);
            hnbcH(j8);
            return true;
        }
        if (l844Z == 2) {
            Trace.beginSection("dropVideoBuffer");
            r42Var.AAWjF6fH(i);
            Trace.endSection();
            qKXwb9(0, 1);
            hnbcH(wMevd.f6rOkeW);
            return true;
        }
        if (l844Z != 3) {
            return false;
        }
        Trace.beginSection("skipVideoBuffer");
        r42Var.AAWjF6fH(i);
        Trace.endSection();
        this.hnbcH.UgSSdblux++;
        hnbcH(wMevd.f6rOkeW);
        return true;
    }

    public final void RB9Whqf(MediaCodec_r42 r42Var, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        r42Var.VqSO4Lt(i, j);
        Trace.endSection();
        this.hnbcH.l844Z++;
        this.PnSrZ3uQZ = 0;
        if (this.GzHHoVv == null) {
            zi ziVar = this.R1vdR7EM7;
            boolean equals = ziVar.equals(zi.ul9uLJUM);
            MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
            if (!equals && !ziVar.equals(this.iOwM6EM)) {
                this.iOwM6EM = ziVar;
                khwfzl.wG8XtF(ziVar);
            }
            sEvrn sevrn = this.f8UnRI8;
            int i2 = sevrn.ul9uLJUM;
            sevrn.ul9uLJUM = 3;
            sevrn.pCMOplmOO.getClass();
            sevrn.UgSSdblux = to0.O6GpiiET(SystemClock.elapsedRealtime());
            if (i2 == 3 || (surface = this.i7GiwZz) == null) {
                return;
            }
            Handler handler = (Handler) khwfzl.AAWjF6fH;
            if (handler != null) {
                handler.post(new q0KJGIhJB(khwfzl, surface, SystemClock.elapsedRealtime()));
            }
            this.eV98xC0 = true;
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void UgSSdblux() {
        int i = this.veVFw0SX;
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        if (i > 0) {
            this.wZgCypW.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.f14kZkD;
            int i2 = this.veVFw0SX;
            Handler handler = (Handler) khwfzl.AAWjF6fH;
            if (handler != null) {
                handler.post(new ieazIlAfS(i2, 1, j, khwfzl));
            }
            this.veVFw0SX = 0;
            this.f14kZkD = elapsedRealtime;
        }
        int i3 = this.xiLTFQbO;
        if (i3 != 0) {
            long j2 = this.NUNRJ;
            Handler handler2 = (Handler) khwfzl.AAWjF6fH;
            if (handler2 != null) {
                handler2.post(new zf5C9vpsr(khwfzl, j2, i3));
            }
            this.NUNRJ = 0L;
            this.xiLTFQbO = 0;
        }
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            zrk4t.ul9uLJUM();
        } else {
            sEvrn sevrn = this.f8UnRI8;
            sevrn.ezDzCv6 = false;
            pQ4PwL pq4pwl = sevrn.whjgU;
            pq4pwl.ul9uLJUM = false;
            K1Vd47E k1Vd47E = pq4pwl.ezDzCv6;
            if (k1Vd47E != null) {
                k1Vd47E.whjgU();
            }
            pq4pwl.ezDzCv6();
            sevrn.QVd7WzeM = -9223372036854775807L;
            sevrn.ETXmI = -9223372036854775807L;
            sevrn.yzolvGg = -9223372036854775807L;
            sevrn.LyrUgTu = -9223372036854775807L;
        }
        rFwXNpFs rfwxnpfs = this.WAs82OgJ;
        if (rfwxnpfs != null) {
            rfwxnpfs.ezDzCv6();
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void VIhQS3(Exception exc) {
        EffectDef_ZbzY8.VIhQS3("Video codec error", exc);
        MediaCodec_khwFzL khwfzl = this.jaf6vzc1U;
        Handler handler = (Handler) khwfzl.AAWjF6fH;
        if (handler != null) {
            handler.post(new zf5C9vpsr(khwfzl, exc, 3));
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean VqSO4Lt(long j) {
        if (this.K54fJgGL == -9223372036854775807L || j < this.JN3AEsbZ) {
            return false;
        }
        long j2 = this.Kw4VCW3;
        return j2 == -9223372036854775807L || j > j2;
    }

    @Override // defpackage.MediaCodec_z42
    public final MediaCodec_t42 YjE2wtb2(IllegalStateException illegalStateException, MediaCodec_u42 u42Var) {
        Surface surface = this.i7GiwZz;
        j9r7FjZN0 j9r7fjzn0 = new j9r7FjZN0(illegalStateException, u42Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return j9r7fjzn0;
    }

    @Override // defpackage.MediaCodec_z42
    public final void efpUr() {
        super.efpUr();
        this.mGCpGuKJ.clear();
        this.x54gS = 0;
        this.UJwlhs = 0;
        this.Rp8Yo = false;
        v01 v01Var = this.jdqpC;
        if (v01Var != null) {
            v01Var.QVd7WzeM = null;
            ByteBuffer byteBuffer = (ByteBuffer) v01Var.AAWjF6fH;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // defpackage.fy1
    public final void ezDzCv6(int i, Object obj) {
        if (i == 1) {
            OOSfM96gc(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            MediaCodec_KO7sLjJW kO7sLjJW = (MediaCodec_KO7sLjJW) obj;
            this.ubMtR = kO7sLjJW;
            ZRK4T zrk4t = this.GzHHoVv;
            if (zrk4t != null) {
                zrk4t.tbvUv(kO7sLjJW);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.gXH4ys8L != intValue) {
                this.gXH4ys8L = intValue;
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.Dvw0y = intValue2;
            MediaCodec_r42 r42Var = this.EdgpIq;
            if (r42Var != null) {
                r42Var.LyrUgTu(intValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.mEMVIKn1G = intValue3;
            ZRK4T zrk4t2 = this.GzHHoVv;
            if (zrk4t2 != null) {
                zrk4t2.K54fJgGL(intValue3);
                return;
            }
            pQ4PwL pq4pwl = this.f8UnRI8.whjgU;
            if (pq4pwl.ADIKda == intValue3) {
                return;
            }
            pq4pwl.ADIKda = intValue3;
            pq4pwl.whjgU(true);
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(ch.f6rOkeW)) {
                ZRK4T zrk4t3 = this.GzHHoVv;
                if (zrk4t3 == null || !zrk4t3.whjgU()) {
                    return;
                }
                zrk4t3.ezDzCv6();
                return;
            }
            this.yAWRFT8N = list;
            ZRK4T zrk4t4 = this.GzHHoVv;
            if (zrk4t4 != null) {
                zrk4t4.fOimT(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            gj0 gj0Var = (gj0) obj;
            if (gj0Var.f6rOkeW == 0 || gj0Var.whjgU == 0) {
                return;
            }
            this.ChGta = gj0Var;
            ZRK4T zrk4t5 = this.GzHHoVv;
            if (zrk4t5 != null) {
                Surface surface = this.i7GiwZz;
                surface.getClass();
                zrk4t5.ICM9sxe(surface, gj0Var);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.uvZhFkX = ((Integer) obj).intValue();
                MediaCodec_r42 r42Var2 = this.EdgpIq;
                if (r42Var2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.uvZhFkX));
                    r42Var2.UgSSdblux(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.i7GiwZz;
                OOSfM96gc(null);
                obj.getClass();
                ((MediaCodec_gl4grg) obj).ezDzCv6(1, surface2);
                break;
            case 18:
                boolean Ads_z = this.soZGydHlB != null;
                py1 py1Var = (py1) obj;
                this.soZGydHlB = py1Var;
                if (Ads_z != (py1Var != null)) {
                    JYycKj(this.ABtCvv);
                    break;
                }
                break;
            default:
                if (i == 11) {
                    hw1 hw1Var = (hw1) obj;
                    hw1Var.getClass();
                    this.udFZ2CUi = hw1Var;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void f6rOkeW(long j, boolean Ads_z, boolean z2) {
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null && !Ads_z) {
            zrk4t.RJNeFuOXC(true);
        }
        if (z2) {
            this.JN3AEsbZ = j;
        }
        super.f6rOkeW(j, Ads_z, z2);
        ZRK4T zrk4t2 = this.GzHHoVv;
        sEvrn sevrn = this.f8UnRI8;
        if (zrk4t2 == null) {
            sevrn.whjgU.f6rOkeW();
            sevrn.l844Z = -9223372036854775807L;
            sevrn.ul9uLJUM = Math.min(sevrn.ul9uLJUM, 1);
            sevrn.AAWjF6fH = false;
            sevrn.QVd7WzeM = -9223372036854775807L;
            sevrn.ETXmI = -9223372036854775807L;
            sevrn.yzolvGg = -9223372036854775807L;
            sevrn.LyrUgTu = -9223372036854775807L;
        }
        rFwXNpFs rfwxnpfs = this.WAs82OgJ;
        if (rfwxnpfs != null) {
            rfwxnpfs.ezDzCv6();
        }
        if (Ads_z) {
            ZRK4T zrk4t3 = this.GzHHoVv;
            if (zrk4t3 != null) {
                zrk4t3.Jtx7w0m(false);
            } else {
                sevrn.getClass();
            }
        }
        this.PnSrZ3uQZ = 0;
    }

    public final void hnbcH(long j) {
        bt1 bt1Var = this.hnbcH;
        bt1Var.QVd7WzeM += j;
        bt1Var.ETXmI++;
        this.NUNRJ += j;
        this.xiLTFQbO++;
    }

    @Override // defpackage.MediaCodec_z42
    public final void j8bBm6Bc(long j, long j2) {
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            try {
                zrk4t.y5Wb1RRUB(j, j2);
            } catch (h79g99M e) {
                throw LyrUgTu(e, e.ADIKda, false, 7001);
            }
        }
        super.j8bBm6Bc(j, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    @Override // defpackage.MediaCodec_z42
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean lfEweIeJ(xs1 xs1Var) {
        boolean Ads_z;
        ByteBuffer byteBuffer;
        f51 f51Var;
        pR1mssnZ pr1mssnz;
        boolean z2 = false;
        if (!ofb4fG(xs1Var)) {
            boolean z3 = xs1Var.l844Z < this.rGxYDgGQl;
            rFwXNpFs rfwxnpfs = this.WAs82OgJ;
            if (rfwxnpfs != null) {
                long j = rfwxnpfs.f6rOkeW == -9223372036854775807L ? -9223372036854775807L : (long) (((r2 - UI_r6) * rfwxnpfs.ezDzCv6) + rfwxnpfs.whjgU);
                if (j != -9223372036854775807L && j < this.xBmcM) {
                    Ads_z = true;
                    if ((!z3 || Ads_z) && !xs1Var.ezDzCv6(268435456)) {
                        if (xs1Var.ezDzCv6(67108864)) {
                            v01 v01Var = this.jdqpC;
                            if (v01Var != null) {
                                ByteBuffer byteBuffer2 = (ByteBuffer) v01Var.AAWjF6fH;
                                MediaCodec_u42 u42Var = this.QsFrG;
                                u42Var.getClass();
                                if (u42Var.whjgU.equals("video/av01") && (byteBuffer = xs1Var.ul9uLJUM) != null) {
                                    boolean Ads_z4 = z3 || this.UJwlhs <= 0;
                                    ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                                    asReadOnlyBuffer.flip();
                                    if (byteBuffer2.hasRemaining()) {
                                        v01Var.VqSO4Lt(PoseTrack_hIZMnwM.wG8XtF(byteBuffer2));
                                        byteBuffer2.position(byteBuffer2.limit());
                                    }
                                    ArrayList wG8XtF = PoseTrack_hIZMnwM.wG8XtF(asReadOnlyBuffer);
                                    v01Var.VqSO4Lt(wG8XtF);
                                    int size = wG8XtF.size() - 1;
                                    int i = 0;
                                    while (size >= 0) {
                                        f41 f41Var = (f41) wG8XtF.get(size);
                                        int i2 = f41Var.f6rOkeW;
                                        if (i2 != 2 && i2 != 15) {
                                            if (i2 == 3) {
                                                if (!Ads_z4) {
                                                    break;
                                                }
                                                i2 = 3;
                                            }
                                            if ((i2 != 6 && i2 != 3) || (f51Var = (f51) v01Var.QVd7WzeM) == null) {
                                                break;
                                            }
                                            try {
                                                pr1mssnz = new pR1mssnZ(f51Var, f41Var);
                                            } catch (q31 unused) {
                                                pr1mssnz = null;
                                            }
                                            if (pr1mssnz != null) {
                                                if (pr1mssnz.AAWjF6fH) {
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                        if (((f41) wG8XtF.get(size)).f6rOkeW == 6 || ((f41) wG8XtF.get(size)).f6rOkeW == 3) {
                                            i++;
                                        }
                                        size--;
                                    }
                                    int limit = (i > 1 || size + 1 >= 8) ? asReadOnlyBuffer.limit() : size >= 0 ? ((f41) wG8XtF.get(size)).whjgU.limit() : asReadOnlyBuffer.position();
                                    if (limit == 0) {
                                        xs1Var.f6rOkeW();
                                    } else if (limit != asReadOnlyBuffer.limit()) {
                                        C9ZOf8Kr8 c9ZOf8Kr8 = this.kpJ6UDC;
                                        c9ZOf8Kr8.getClass();
                                        if (c9ZOf8Kr8.ezDzCv6 + limit < asReadOnlyBuffer.capacity() && !xs1Var.ezDzCv6(1073741824)) {
                                            ByteBuffer byteBuffer3 = xs1Var.ul9uLJUM;
                                            byteBuffer3.getClass();
                                            byteBuffer3.position(limit);
                                        }
                                    }
                                }
                            }
                            if (z2) {
                                if (!z3) {
                                    this.UJwlhs++;
                                }
                                this.mGCpGuKJ.add(Long.valueOf(xs1Var.l844Z));
                            }
                            return z2;
                        }
                        xs1Var.f6rOkeW();
                        z2 = true;
                        if (z2) {
                        }
                        return z2;
                    }
                }
            }
            Ads_z = false;
            if (!z3) {
            }
            if (xs1Var.ezDzCv6(67108864)) {
            }
            z2 = true;
            if (z2) {
            }
            return z2;
        }
        return false;
    }

    @Override // defpackage.MediaCodec_z42
    public final void nATouEU(long j) {
        super.nATouEU(j);
        this.x54gS--;
    }

    @Override // defpackage.MediaCodec_z42
    public final void nRQYckxJL(i42 i42Var, MediaFormat mediaFormat) {
        MediaCodec_r42 r42Var = this.EdgpIq;
        if (r42Var != null) {
            r42Var.LyrUgTu(this.Dvw0y);
        }
        mediaFormat.getClass();
        boolean Ads_z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = Ads_z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = Ads_z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f = i42Var.YjE2wtb2;
        int i = i42Var.efpUr;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.R1vdR7EM7 = new zi(f, integer, integer2);
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t == null || !this.OJjKHmD) {
            float f2 = i42Var.nccOKIk2y;
            WQyzhWFgF wQyzhWFgF = this.Iae6nVod2;
            wQyzhWFgF.ul9uLJUM = f2;
            ((PTko0LKo) wQyzhWFgF.HFMOOd6dn).f6rOkeW();
            ((PTko0LKo) wQyzhWFgF.pCMOplmOO).f6rOkeW();
            wQyzhWFgF.f6rOkeW = false;
            wQyzhWFgF.whjgU = -9223372036854775807L;
            wQyzhWFgF.ezDzCv6 = 0;
            wQyzhWFgF.ezDzCv6();
        } else {
            if (integer <= 0 || integer2 <= 0) {
                return;
            }
            f32 f32Var = new f32(i42Var);
            f32Var.O6GpiiET = integer;
            f32Var.v1apS = integer2;
            f32Var.wG8XtF = f;
            i42 i42Var2 = new i42(f32Var);
            int i3 = this.eqTAAq9U7;
            List list = this.yAWRFT8N;
            if (list == null) {
                list = l51.yzolvGg;
            }
            zrk4t.bZnQgG(i42Var2, this.RB9Whqf.whjgU, i3, list);
            this.eqTAAq9U7 = 2;
        }
        this.OJjKHmD = false;
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean nccOKIk2y() {
        boolean Ads_z;
        if (this.tbvUv) {
            i42 i42Var = this.ABtCvv;
            long j = this.nccOKIk2y;
            if (j != -9223372036854775807L) {
                if (this.hRCPsn + 1 + j <= Long.MAX_VALUE - (this.RB9Whqf.ezDzCv6 + j)) {
                    Ads_z = false;
                    if (this.soZGydHlB != null || this.Rp8Yo || ((i42Var != null && i42Var.VqSO4Lt > 0) || Ads_z || this.RB9Whqf.pCMOplmOO != -9223372036854775807L)) {
                        return true;
                    }
                }
            }
            Ads_z = true;
            if (this.soZGydHlB != null) {
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.MediaCodec_z42
    public final ArrayList nxY6Wnl(iz1 iz1Var, i42 i42Var) {
        Context context = this.ofb4fG;
        List vw9q9qHLp = vw9q9qHLp(context, iz1Var, i42Var, false, false);
        HashMap hashMap = MediaCodec_d52.f6rOkeW;
        ArrayList arrayList = new ArrayList(vw9q9qHLp);
        Collections.sort(arrayList, new pLeqNID(21, new ax1(context, i42Var)));
        return arrayList;
    }

    public final boolean ofb4fG(xs1 xs1Var) {
        if (vMWSEP5G() || xs1Var.ezDzCv6(536870912)) {
            return true;
        }
        long j = this.nccOKIk2y;
        return j == -9223372036854775807L || j - (xs1Var.l844Z - this.RB9Whqf.ezDzCv6) <= 100000;
    }

    public final void qKXwb9(int i, int i2) {
        bt1 bt1Var = this.hnbcH;
        bt1Var.pCMOplmOO += i;
        int i3 = i + i2;
        bt1Var.HFMOOd6dn += i3;
        this.veVFw0SX += i3;
        int i4 = this.PnSrZ3uQZ + i3;
        this.PnSrZ3uQZ = i4;
        bt1Var.ADIKda = Math.max(i4, bt1Var.ADIKda);
    }

    @Override // defpackage.MediaCodec_z42
    public final void qLct9R1Ik(float f, float f2) {
        super.qLct9R1Ik(f, f2);
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            zrk4t.krCyMP(f);
        } else {
            this.f8UnRI8.UgSSdblux(f);
        }
        rFwXNpFs rfwxnpfs = this.WAs82OgJ;
        if (rfwxnpfs != null) {
            rfwxnpfs.whjgU(f);
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final int rDKpR1(xs1 xs1Var) {
        return (Build.VERSION.SDK_INT < 34 || this.soZGydHlB == null || xs1Var.l844Z >= this.rGxYDgGQl || ofb4fG(xs1Var)) ? 0 : 32;
    }

    @Override // defpackage.MediaCodec_z42
    public final void rhcemTaC(i42[] i42VarArr, long j, long j2, w52 w52Var) {
        super.rhcemTaC(i42VarArr, j, j2, w52Var);
        rFwXNpFs rfwxnpfs = this.WAs82OgJ;
        if (rfwxnpfs != null) {
            rfwxnpfs.ezDzCv6();
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void rinpGNjq6() {
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            zrk4t.AAWjF6fH();
        } else {
            long j = this.RB9Whqf.pCMOplmOO;
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void rj2oTU() {
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t == null) {
            sEvrn sevrn = this.f8UnRI8;
            if (sevrn.ul9uLJUM == 0) {
                sevrn.ul9uLJUM = 1;
                return;
            }
            return;
        }
        int i = this.eqTAAq9U7;
        if (i == 0 || i == 1) {
            this.eqTAAq9U7 = 0;
        } else {
            zrk4t.HyZdy();
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void tGbU5au(xs1 xs1Var) {
        ByteBuffer byteBuffer = xs1Var.UgSSdblux;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte Ads_b = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b2 = byteBuffer.get();
            byte b3 = byteBuffer.get();
            byteBuffer.position(0);
            if (Ads_b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
                if (this.tDwmhV29) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    MediaCodec_r42 r42Var = this.EdgpIq;
                    r42Var.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    r42Var.UgSSdblux(bundle);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT >= 37) {
                byte[] bArr2 = q50.f6rOkeW;
                int remaining = byteBuffer.remaining();
                byte[] bArr3 = q50.l844Z;
                int length = bArr3.length;
                if (remaining < 5) {
                    return;
                }
                int position = byteBuffer.position();
                for (int i = 0; i < 5; i++) {
                    if (byteBuffer.get(position + i) != bArr3[i]) {
                        return;
                    }
                }
                byteBuffer.position(5);
                int remaining2 = byteBuffer.remaining();
                byte[] bArr4 = new byte[remaining2];
                byteBuffer.get(bArr4);
                byteBuffer.position(0);
                boolean Ads_z = remaining2 > 0;
                this.MknLd6D = Ads_z;
                if (Ads_z) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                    MediaCodec_r42 r42Var2 = this.EdgpIq;
                    r42Var2.getClass();
                    r42Var2.UgSSdblux(bundle2);
                }
            }
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final boolean u7AVZt5() {
        MediaCodec_u42 u42Var = this.QsFrG;
        if (this.GzHHoVv != null && u42Var != null) {
            String str = u42Var.f6rOkeW;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.u7AVZt5();
    }

    @Override // defpackage.MediaCodec_z42
    public final void ul9uLJUM() {
        this.veVFw0SX = 0;
        this.wZgCypW.getClass();
        this.f14kZkD = SystemClock.elapsedRealtime();
        this.NUNRJ = 0L;
        this.xiLTFQbO = 0;
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            zrk4t.f6rOkeW();
        } else {
            this.f8UnRI8.whjgU();
        }
    }

    @Override // defpackage.MediaCodec_z42
    public final void vm8bbaTX() {
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t != null) {
            zrk4t.AAWjF6fH();
            long j = this.pyd8GKq;
            if (j == -9223372036854775807L) {
                j = this.RB9Whqf.whjgU;
                this.pyd8GKq = j;
            }
            this.GzHHoVv.rhcemTaC(-j);
        } else {
            this.f8UnRI8.f6rOkeW(2);
        }
        this.OJjKHmD = true;
    }

    @Override // defpackage.MediaCodec_z42
    public final dt1 w1oFEcp8(MediaCodec_u42 u42Var, i42 i42Var, i42 i42Var2, boolean Ads_z) {
        int i;
        int i2;
        int i3;
        dt1 ul9uLJUM = u42Var.ul9uLJUM(i42Var, i42Var2);
        int i4 = ul9uLJUM.l844Z;
        C9ZOf8Kr8 c9ZOf8Kr8 = this.kpJ6UDC;
        c9ZOf8Kr8.getClass();
        if (i42Var2.v1apS > c9ZOf8Kr8.f6rOkeW || i42Var2.LjzdkTaiR > c9ZOf8Kr8.whjgU) {
            i4 |= 256;
        }
        if (hRCPsn(u42Var, i42Var2) > c9ZOf8Kr8.ezDzCv6) {
            i4 |= 64;
        }
        if (this.mEMVIKn1G != Integer.MIN_VALUE && (i3 = Build.VERSION.SDK_INT) < 31 && (i3 != 30 || Build.MODEL.startsWith("MiTV"))) {
            float f = i42Var.nccOKIk2y;
            if (f != -1.0f) {
                float f2 = i42Var2.nccOKIk2y;
                if (f2 != -1.0f && (!u42Var.UgSSdblux || !Ads_z)) {
                    if (Math.abs((Math.max(f2, f) / Math.min(f2, f)) - Math.round(r12)) > 0.01f) {
                        i4 |= Parser.ARGC_LIMIT;
                    }
                }
            }
        }
        String str = u42Var.f6rOkeW;
        if (i4 != 0) {
            i2 = 0;
            i = i4;
        } else {
            i = 0;
            i2 = ul9uLJUM.ul9uLJUM;
        }
        return new dt1(str, i42Var, i42Var2, i2, i);
    }

    @Override // defpackage.MediaCodec_z42
    public final void wDcZsq(i42 i42Var) {
        ZRK4T zrk4t = this.GzHHoVv;
        if (zrk4t == null || zrk4t.whjgU()) {
            return;
        }
        try {
            zrk4t.qKXwb9(i42Var);
        } catch (h79g99M e) {
            throw LyrUgTu(e, i42Var, false, 7000);
        }
    }
}
