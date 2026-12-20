package defpackage;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.SystemClock;
import java.Ads_io.File;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_q04aYW implements AutoCloseable {
    public final xTCUf4aI A05T2PMh;
    public final OeH2scV0n AAWjF6fH;
    public gSV5U ABtCvv;
    public final OeH2scV0n ADIKda;
    public final y7TgmE BeCsUfuE;
    public long CaRhJh1;
    public final UI_un0 DeqBrqJkz;
    public final File ETXmI;
    public final g50 EdgpIq;
    public final GLRender_y6W7x HyZdy;
    public final GLRender_lg0 IexGxNR;
    public final boolean[] IlzY9q;
    public long JDp16;
    public final xTCUf4aI JYycKj;
    public long Je7HgT;
    public final GLRender_lv1 K9OlLG;
    public long LjzdkTaiR;
    public final long LyrUgTu;
    public SM6IXxI M2b6zB;
    public final GLRender_SrdR2Jx6 NypfFTf;
    public final boolean Nz1TwXGk;
    public final HashMap O6GpiiET;
    public boolean OR3ZV9Ue;
    public final rQxAQQ QVd7WzeM;
    public String QsFrG;
    public long RJNeFuOXC;
    public final g50 UhKhm3qDn;
    public KEWwzdu VIhQS3;
    public final NUDm3ByB VqSO4Lt;
    public long WfEYtijf;
    public long YjE2wtb2;
    public final HashSet efpUr;
    public final yvIgG j8bBm6Bc;
    public final GWVbJ jFnKp;
    public boolean kYyJL6z;
    public final FloatBuffer krCyMP;
    public long lfEweIeJ;
    public long nATouEU;
    public final GLRender_HBgMvx nRQYckxJL;
    public GWVbJ nccOKIk2y;
    public final GLRender_GAGLBUT nxY6Wnl;
    public Integer oi1me3gJ;
    public Set qLct9R1Ik;
    public long rDKpR1;
    public final HashMap rGxYDgGQl;
    public Long rinpGNjq6;
    public final GLRender_NOXDWhz rj2oTU;
    public boolean tGbU5au;
    public PoseTrack_j7IickiQ u7AVZt5;
    public final GLRender_iAknp udFZ2CUi;
    public final int[] v1apS;
    public final g50 vm8bbaTX;
    public final WorkMgr_w0 vnhhF08tq;
    public final g50 w1oFEcp8;
    public long wDcZsq;
    public boolean wG8XtF;
    public final AW1fgN wZgCypW;
    public final String yzolvGg;
    public static final float[] bZnQgG = {1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] ICM9sxe = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};

    public GLRender_q04aYW(OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, rQxAQQ rqxaqq, File file, String str) {
        rqxaqq.getClass();
        this.ADIKda = oeH2scV0n;
        this.AAWjF6fH = oeH2scV0n2;
        this.QVd7WzeM = rqxaqq;
        this.ETXmI = file;
        this.yzolvGg = str;
        long j = rqxaqq.HFMOOd6dn;
        this.LyrUgTu = j;
        bEFdO whjgU = Graphics_ucfY3hUbt.whjgU();
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        AW1fgN whjgU2 = EffectDef_VVuLd.whjgU(EffectDef_P7QN3tBz.IexGxNR(whjgU, Mw1GEbyG.QVd7WzeM));
        this.wZgCypW = whjgU2;
        this.K9OlLG = new GLRender_lv1(whjgU2, oeH2scV0n);
        int i = 0;
        this.VqSO4Lt = new NUDm3ByB(0);
        this.qLct9R1Ik = u3kuG.ADIKda;
        GLRender_NOXDWhz nOXDWhz = new GLRender_NOXDWhz(0);
        this.rj2oTU = nOXDWhz;
        this.rGxYDgGQl = new HashMap();
        this.O6GpiiET = new HashMap();
        this.v1apS = new int[4];
        this.efpUr = new HashSet();
        this.j8bBm6Bc = new yvIgG(0);
        String glGetString = GLES20.glGetString(7938);
        int i2 = 1;
        boolean Ads_z = glGetString != null && FrFCZD.UhKhm3qDn(glGetString, "OpenGL ES 3.", false);
        this.Nz1TwXGk = Ads_z;
        GLRender_lg0 lg0Var = new GLRender_lg0(nOXDWhz, Ads_z);
        this.IexGxNR = lg0Var;
        y7TgmE y7tgme = new y7TgmE();
        y7tgme.whjgU = lg0Var;
        y7tgme.f6rOkeW = j / 2;
        y7tgme.ezDzCv6 = new LinkedHashMap();
        this.BeCsUfuE = y7tgme;
        this.jFnKp = new GWVbJ(lg0Var);
        GLRender_y6W7x y6w7x = new GLRender_y6W7x(lg0Var, Ads_z);
        this.HyZdy = y6w7x;
        this.DeqBrqJkz = new UI_un0(y6w7x);
        this.nxY6Wnl = new GLRender_GAGLBUT(nOXDWhz, Ads_z);
        this.vnhhF08tq = new WorkMgr_w0(i2, nOXDWhz);
        this.udFZ2CUi = new GLRender_iAknp();
        this.NypfFTf = new GLRender_SrdR2Jx6(nOXDWhz, Ads_z);
        this.w1oFEcp8 = new g50();
        this.UhKhm3qDn = new g50();
        this.EdgpIq = new g50();
        this.A05T2PMh = new xTCUf4aI(new GLRender_PvFTkx0(19));
        this.nRQYckxJL = new GLRender_HBgMvx(lg0Var);
        this.vm8bbaTX = new g50();
        this.tGbU5au = true;
        this.JYycKj = new xTCUf4aI(new GLRender_UDlHfB1nZ(this, i));
        this.krCyMP = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.IlzY9q = new boolean[8];
    }

    public static edw6U7 AAWjF6fH(GLRender_q04aYW q04ayw, kwxop kwxopVar, boolean Ads_z, boolean z2, boolean z3, boolean Ads_z4, boolean z5, boolean z6, int i) {
        int i2 = 0;
        boolean z7 = (i & 16) != 0 ? false : Ads_z4;
        boolean z8 = (i & 32) != 0 ? false : z5;
        boolean z9 = (i & 64) != 0 ? false : z6;
        q04ayw.getClass();
        sMwJ4Pnp smwj4pnp = z8 ? new sMwJ4Pnp("unlit", false, false, false, false, Token.BREAK) : ZPrliLyIL.whjgU(kwxopVar);
        boolean z10 = z2 && oq9Xze3p.w1oFEcp8("standard", "toon").contains(kwxopVar.ezDzCv6);
        boolean z11 = z7 && oq9Xze3p.w1oFEcp8("standard", "toon").contains(kwxopVar.ezDzCv6);
        String str = smwj4pnp.f6rOkeW;
        boolean z12 = smwj4pnp.whjgU;
        str.getClass();
        sMwJ4Pnp smwj4pnp2 = new sMwJ4Pnp(str, z12, Ads_z, z10, z3, z11, z8);
        HashMap hashMap = z9 ? q04ayw.O6GpiiET : q04ayw.rGxYDgGQl;
        edw6U7 edw6u7 = (edw6U7) hashMap.get(smwj4pnp2);
        if (edw6u7 != null) {
            return edw6u7;
        }
        if (hashMap.size() >= 96) {
            Analytics_xd5R7wH.UgSSdblux("Model shader variant limit exceeded");
            return null;
        }
        int glCreateShader = GLES20.glCreateShader(35633);
        int glCreateShader2 = GLES20.glCreateShader(35632);
        int glCreateProgram = GLES20.glCreateProgram();
        try {
            DataModel_yluye yluyeVar = new DataModel_yluye(Integer.valueOf(glCreateShader), ZPrliLyIL.ezDzCv6(smwj4pnp2));
            Integer valueOf = Integer.valueOf(glCreateShader2);
            String f6rOkeW = ZPrliLyIL.f6rOkeW(smwj4pnp2);
            if (z9) {
                List list = frIjI.f6rOkeW;
                if (FrFCZD.K54fJgGL(f6rOkeW, new String[]{"void main() {"}).size() != 2 || !FrFCZD.UhKhm3qDn(f6rOkeW, "gl_FragColor = vec4(clamp(displayColor(color), 0.0, 1.0) * base.a, base.a);", false)) {
                    throw new IllegalArgumentException("Surface fragment anchors changed");
                }
                f6rOkeW = T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(f6rOkeW, "void main() {", "uniform vec4 uScenePlane; // view-space floor plane, unit normal toward the objects' side\nuniform vec4 uSceneFade; // fade amount 0..1, fade distance in px, unused, unused\nvoid main() {\n    // The mirrored point lies below the floor exactly when the object point stands above it.\n    float sceneHeight = -dot(uScenePlane, vec4(vPosition, 1.0));\n    if (sceneHeight < 0.0) discard;"), "gl_FragColor = vec4(clamp(displayColor(color), 0.0, 1.0) * base.a, base.a);", "gl_FragColor = vec4(clamp(displayColor(color), 0.0, 1.0) * base.a, base.a);\n            gl_FragColor *= 1.0 - uSceneFade.x * smoothstep(0.0, uSceneFade.y, sceneHeight);");
            }
            for (DataModel_yluye yluyeVar2 : oq9Xze3p.w1oFEcp8(yluyeVar, new DataModel_yluye(valueOf, f6rOkeW))) {
                int intValue = ((Number) yluyeVar2.ADIKda).intValue();
                GLES20.glShaderSource(intValue, (String) yluyeVar2.AAWjF6fH);
                GLES20.glCompileShader(intValue);
                int[] iArr = new int[1];
                GLES20.glGetShaderiv(intValue, 35713, iArr, 0);
                if (iArr[0] == 0) {
                    String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(intValue);
                    glGetShaderInfoLog.getClass();
                    throw new IllegalStateException(glGetShaderInfoLog.toString());
                }
                GLES20.glAttachShader(glCreateProgram, intValue);
            }
            GLES20.glBindAttribLocation(glCreateProgram, 0, "aPosition");
            GLES20.glBindAttribLocation(glCreateProgram, 1, "aColor");
            GLES20.glBindAttribLocation(glCreateProgram, 2, "aUv");
            GLES20.glBindAttribLocation(glCreateProgram, 3, "aNormal");
            GLES20.glBindAttribLocation(glCreateProgram, 4, "aTangent");
            if (z3) {
                GLES20.glBindAttribLocation(glCreateProgram, 7, "aMorphRow");
            }
            if (Ads_z) {
                GLES20.glBindAttribLocation(glCreateProgram, 5, "aJoints");
                GLES20.glBindAttribLocation(glCreateProgram, 6, "aWeights");
            }
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
            if (iArr2[0] == 0) {
                String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
                glGetProgramInfoLog.getClass();
                throw new IllegalStateException(glGetProgramInfoLog.toString());
            }
            ArrayList UwABhz = BVWVeKmIb.UwABhz(ZPrliLyIL.whjgU, BVWVeKmIb.UwABhz(ZPrliLyIL.ul9uLJUM, ZPrliLyIL.f6rOkeW));
            boolean z13 = smwj4pnp2.ul9uLJUM;
            List list2 = iSrlW8ZYG.ADIKda;
            ArrayList UwABhz2 = BVWVeKmIb.UwABhz(z9 ? frIjI.f6rOkeW : list2, BVWVeKmIb.UwABhz(z8 ? CpocdM.f6rOkeW : list2, BVWVeKmIb.UwABhz(z3 ? r99vT6sc.f6rOkeW : list2, BVWVeKmIb.UwABhz(smwj4pnp2.UgSSdblux ? bL9hEy.f6rOkeW : list2, BVWVeKmIb.UwABhz(z13 ? Gz2WjOltY.f6rOkeW : list2, UwABhz)))));
            if (Ads_z) {
                list2 = ZPrliLyIL.ezDzCv6;
            }
            ArrayList UwABhz3 = BVWVeKmIb.UwABhz(list2, UwABhz2);
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(UwABhz3, 10));
            if (ABtCvv < 16) {
                ABtCvv = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
            int size = UwABhz3.size();
            while (i2 < size) {
                Object obj = UwABhz3.get(i2);
                i2++;
                linkedHashMap.put(obj, Integer.valueOf(GLES20.glGetUniformLocation(glCreateProgram, (String) obj)));
            }
            edw6U7 edw6u72 = new edw6U7(glCreateProgram, linkedHashMap);
            hashMap.put(smwj4pnp2, edw6u72);
            return edw6u72;
        } finally {
        }
    }

    public static void BeCsUfuE(uIPuN uipun, float f, PoseTrack_oXtxfp9 oxtxfp9) {
        if (EffectDef_kpF3wsvz.u7AVZt5(uipun.rj2oTU, f) && EffectDef_kpF3wsvz.efpUr(uipun.rGxYDgGQl, oxtxfp9)) {
            return;
        }
        GIicG gIicG = uipun.yzolvGg;
        if (gIicG == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return;
        }
        oxtxfp9.getClass();
        float[] ul9uLJUM = gIicG.ul9uLJUM(f, oxtxfp9.f6rOkeW, oxtxfp9.whjgU);
        QdZT73 qdZT73 = uipun.kYyJL6z;
        if (qdZT73 == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return;
        }
        x2H0KUDb1 f6rOkeW = qdZT73.f6rOkeW(ul9uLJUM);
        uipun.O6GpiiET = ul9uLJUM;
        uipun.u7AVZt5 = f6rOkeW;
        uipun.rj2oTU = Float.valueOf(f);
        uipun.rGxYDgGQl = oxtxfp9;
    }

    public static void DeqBrqJkz(GLRender_q04aYW q04ayw, bRV89UL brv89ul, eCWVYlLI ecwvylli, float[] fArr, boolean Ads_z, float[] fArr2, Map map, dLG4I dlg4i) {
        q04ayw.HyZdy(brv89ul, ecwvylli, fArr, Ads_z, fArr2, map, dlg4i, null, brv89ul.f6rOkeW.ezDzCv6);
    }

    public static /* synthetic */ DataModel_yluye ETXmI(GLRender_q04aYW q04ayw, int i, int i2, ArrayList arrayList, long j, int i3) {
        return q04ayw.QVd7WzeM(i, i2, arrayList, j, i3, null);
    }

    public static boolean HFMOOd6dn(PoseTrack_gUo9vfan guo9vfan) {
        vIMA6 vima6 = guo9vfan.v1apS;
        if (vima6 == null || !vima6.AAWjF6fH) {
            if ((vima6 != null ? vima6.QVd7WzeM : null) == null) {
                BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
                if ((bNCXrIt != null ? bNCXrIt.AAWjF6fH : null) == null) {
                    return false;
                }
            }
        }
        return true;
    }

    public static x2H0KUDb1 JDp16(uIPuN uipun, PoseTrack_gUo9vfan guo9vfan) {
        float[] fArr;
        if (guo9vfan.v1apS == null || guo9vfan.O6GpiiET == null || (fArr = uipun.O6GpiiET) == null) {
            return uipun.u7AVZt5;
        }
        x2H0KUDb1 x2h0kudb1 = guo9vfan.ul9uLJUM;
        x2h0kudb1.getClass();
        H2ruV h2ruV = x2h0kudb1.whjgU;
        H2ruV h2ruV2 = x2h0kudb1.f6rOkeW;
        Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(vgE25n5N.ICM9sxe(fArr), 16);
        ArrayList arrayList = new ArrayList();
        Iterator it = QsFrG.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return EffectDef_IbZHUkiv.EdgpIq(arrayList);
            }
            int nextInt = vga4y9fVar.nextInt();
            yLL1s yll1s = new yLL1s(0, 7, 1);
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
            Iterator it2 = yll1s.iterator();
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                if (vga4y9fVar2.QVd7WzeM) {
                    int nextInt2 = vga4y9fVar2.nextInt();
                    float f = (nextInt2 & 1) == 0 ? h2ruV2.f6rOkeW : h2ruV.f6rOkeW;
                    float f2 = (nextInt2 & 2) == 0 ? h2ruV2.whjgU : h2ruV.whjgU;
                    float f3 = ((nextInt2 & 4) == 0 ? h2ruV2 : h2ruV).ezDzCv6;
                    arrayList2.add(new H2ruV((fArr[nextInt + 8] * f3) + (fArr[nextInt + 4] * f2) + (fArr[nextInt] * f) + fArr[nextInt + 12], (fArr[nextInt + 9] * f3) + (fArr[nextInt + 5] * f2) + (fArr[nextInt + 1] * f) + fArr[nextInt + 13], (fArr[nextInt + 10] * f3) + (fArr[nextInt + 6] * f2) + (fArr[nextInt + 2] * f) + fArr[nextInt + 14]));
                }
            }
            kD6XDyk.rinpGNjq6(arrayList2, arrayList);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(53:19|(2:431|432)(1:21)|22|(1:24)(2:(1:426)(1:430)|(1:428)(1:429))|25|(4:27|(2:29|(2:31|32))|419|32)(1:(3:421|422|423)(1:424))|33|(6:(7:(17:(16:(1:410)(1:413)|(1:412)|(1:37)(2:402|403)|38|39|40|(1:374)(1:45)|46|47|(1:49)(1:373)|50|51|(1:372)(1:55)|56|57|(55:65|(1:67)|68|(1:70)(1:371)|71|72|73|(22:290|291|(2:(1:294)(1:298)|(1:296))|299|(2:300|(6:302|303|304|305|306|(1:309)(1:308))(2:360|361))|310|311|312|(1:314)|316|317|318|319|320|321|322|323|324|325|326|327|328)(1:75)|(1:77)(3:287|288|289)|78|(5:80|81|82|(1:84)(1:280)|(48:86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|(1:104)(1:249)|105|106|107|(6:109|110|111|112|113|(5:115|116|117|118|(3:120|121|122)(2:229|230))(2:237|238))(1:244)|(1:124)(8:216|217|218|(1:220)(1:227)|221|222|223|224)|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|(1:144)|145|(2:147|(1:151))|152|(4:158|(2:161|159)|162|163)|156|157)(1:277))(1:283)|278|279|96|97|98|99|100|101|102|(0)(0)|105|106|107|(0)(0)|(0)(0)|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|(0)|145|(0)|152|(1:154)|158|(1:159)|162|163|156|157)(2:63|64))|138|139|140|141|142|(0)|145|(0)|152|(0)|158|(1:159)|162|163|156|157)|132|133|134|135|136|137)|127|128|129|130|131)|35|(0)(0)|38|39|40|(0)|374|46|47|(0)(0)|50|51|(0)|372|56|57|(1:59)|65|(0)|68|(0)(0)|71|72|73|(0)(0)|(0)(0)|78|(0)(0)|278|279|96|97|98|99|100|101|102|(0)(0)|105|106|107|(0)(0)|(0)(0)|125|126) */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x06c1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x06da, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x06db, code lost:
    
        r1 = r94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x06df, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x06d5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0266, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0267, code lost:
    
        r5 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x026e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x026f, code lost:
    
        r5 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x076f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0770, code lost:
    
        r66 = r10;
        r2 = r12;
        r5 = r13;
        r1 = r61;
        r4 = r62;
        r3 = r63;
        UI_r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x078d, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x07a8, code lost:
    
        defpackage.EffectDef_kpF3wsvz.EdgpIq(new defpackage.Lo1wW3vo(r4, new defpackage.VF0DVqz("GPU_target", UI_r6, UI_r6)), r3);
        r2.QVd7WzeM = true;
        r66.f6rOkeW();
        UI_r6 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x07bc, code lost:
    
        if (r43 != false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x07c7, code lost:
    
        throw new defpackage.j1bB5("3D model target allocation failed", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x078f, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x077d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x077e, code lost:
    
        r66 = r10;
        r2 = r12;
        r5 = r13;
        r7 = UI_r60;
        r3 = r63;
        UI_r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x07cc, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x07e8, code lost:
    
        r1 = defpackage.PoseTrack_enhMgvW.f6rOkeW;
        defpackage.PoseTrack_enhMgvW.f6rOkeW();
        defpackage.EffectDef_kpF3wsvz.EdgpIq(defpackage.EffectDef_kpF3wsvz.UhKhm3qDn(), r3);
        r2.QVd7WzeM = true;
        r66.f6rOkeW();
        UI_r6 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x07f9, code lost:
    
        if (r43 != false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0805, code lost:
    
        throw new defpackage.j1bB5("3D model target ran out Ads_of memory", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x07ce, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0655 A[LOOP:0: B:159:0x064f->B:161:0x0655, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x070b A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0554 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x025d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0124 A[Catch: Exception -> 0x00de, OutOfMemoryError -> 0x00eb, TRY_LEAVE, TryCatch #46 {Exception -> 0x00de, OutOfMemoryError -> 0x00eb, blocks: (B:33:0x00ff, B:35:0x0103, B:402:0x0124, B:410:0x010c, B:423:0x00d7), top: B:422:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03eb  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LPY1tlpd LjzdkTaiR(final GLRender_q04aYW q04ayw, final PoseTrack_gUo9vfan guo9vfan, final float[] fArr, int i, int i2, float f, float f2, final float f3, final float f4, final boolean Ads_z, Map map, boolean z2, JPznM1 jPznM1, Float f5, iBO9FsVB ibo9fsvb, int i3, DataModel_yluye yluyeVar, boolean z3, int i4) {
        KEWwzdu qLct9R1Ik;
        String str;
        OeH2scV0n oeH2scV0n;
        uIPuN uipun;
        uIPuN uipun2;
        gSV5U gsv5u;
        e1tzrtY e1tzrty;
        String str2;
        OeH2scV0n oeH2scV0n2;
        uIPuN uipun3;
        uIPuN uipun4;
        Long l;
        e1tzrtY e1tzrty2;
        boolean Ads_z4;
        boolean z5;
        gSV5U gsv5u2;
        JPznM1 jPznM12;
        Long l2;
        long longValue;
        ODAl9zR2E oDAl9zR2E;
        String str3;
        long j;
        JPznM1 jPznM13;
        gSV5U gsv5u3;
        ArrayList arrayList;
        GWVbJ gWVbJ;
        PoseTrack_gUo9vfan guo9vfan2;
        gSV5U gsv5u4;
        int i5;
        int i6;
        ArrayList arrayList2;
        SM6IXxI sM6IXxI;
        iBO9FsVB ibo9fsvb2;
        PoseTrack_WS0kg wS0kg;
        float[] fArr2;
        List Wfzx5PyIL;
        OeH2scV0n oeH2scV0n3;
        iBO9FsVB ibo9fsvb3;
        GLRender_GAGLBUT gaglbut;
        uIPuN uipun5;
        JPznM1 jPznM14;
        SM6IXxI sM6IXxI2;
        GLRender_SrdR2Jx6 srdR2Jx6;
        List list;
        uIPuN uipun6;
        ArrayList arrayList3;
        ArrayList arrayList4;
        GLRender_q04aYW q04ayw2;
        PoseTrack_gUo9vfan guo9vfan3;
        boolean z6;
        F6ohoFf f6ohoFf;
        PoseTrack_j7IickiQ j7iickiq;
        float f6;
        Nt31MBi nt31MBi;
        uIPuN uipun7;
        String str4;
        uIPuN uipun8;
        gSV5U gsv5u5;
        boolean z7;
        boolean z8;
        GLRender_q04aYW q04ayw3;
        uIPuN uipun9;
        KEWwzdu kEWwzdu;
        final uIPuN uipun10;
        gSV5U gsv5u6;
        boolean z9;
        gSV5U gsv5u7;
        uIPuN uipun11;
        iBO9FsVB ibo9fsvb4;
        w3fDSVV w3fdsvv;
        float[] u7AVZt5;
        ArrayList arrayList5;
        ArrayList arrayList6;
        GLRender_GAGLBUT gaglbut2;
        Nt31MBi nt31MBi2;
        final PoseTrack_oXtxfp9 oxtxfp9;
        GWVbJ gWVbJ2;
        gSV5U gsv5u8;
        final DataModel_fWKegs fwkegs;
        final float UI_f7;
        Map map2;
        final A9fVfH659 a9fVfH659;
        JPznM1 f6rOkeW;
        GLRender_SrdR2Jx6 srdR2Jx62;
        GLRender_GAGLBUT gaglbut3;
        GWVbJ gWVbJ3;
        int i7;
        int Ads_i8;
        PoseTrack_j7IickiQ j7iickiq2;
        final ArrayList arrayList7;
        PoseTrack_gUo9vfan guo9vfan4;
        List list2;
        AyzSnuX ayzSnuX;
        boolean z10;
        char c;
        char c2;
        float[] fArr3;
        float f8;
        float[] fArr4;
        GLRender_q04aYW q04ayw4;
        DataModel_yluye yluyeVar2;
        GLRender_q04aYW q04ayw5;
        final uIPuN uipun12;
        long j2;
        Iterator it;
        boolean z11;
        Object obj;
        boolean z12 = (i4 & 1024) != 0 ? false : z2;
        int UI_i9 = (i4 & 16384) != 0 ? 0 : i3;
        DataModel_yluye yluyeVar3 = (32768 & i4) != 0 ? null : yluyeVar;
        boolean z13 = (i4 & Parser.ARGC_LIMIT) != 0 ? false : z3;
        GLRender_GAGLBUT gaglbut4 = q04ayw.nxY6Wnl;
        OeH2scV0n oeH2scV0n4 = q04ayw.AAWjF6fH;
        GLRender_SrdR2Jx6 srdR2Jx63 = q04ayw.NypfFTf;
        guo9vfan.getClass();
        map.getClass();
        if (q04ayw.kYyJL6z) {
            Analytics_xd5R7wH.UgSSdblux("Model renderer closed");
            return null;
        }
        R09Vmb.f6rOkeW();
        daMj3 whjgU = q04ayw.whjgU(guo9vfan, f5, map, z12, jPznM1);
        boolean z14 = z12;
        if (whjgU == null) {
            return null;
        }
        uIPuN uipun13 = whjgU.f6rOkeW;
        uIPuN uipun14 = whjgU.ezDzCv6;
        ArrayList arrayList8 = whjgU.l844Z;
        JPznM1 jPznM15 = whjgU.UgSSdblux;
        e1tzrtY e1tzrty3 = e1tzrtY.ETXmI;
        ODAl9zR2E oDAl9zR2E2 = ODAl9zR2E.qLct9R1Ik;
        e1tzrtY e1tzrty4 = e1tzrtY.yzolvGg;
        if (yluyeVar3 == null) {
            try {
                qLct9R1Ik = q04ayw.qLct9R1Ik(guo9vfan, jPznM15, arrayList8);
            } catch (Exception e) {
                e = e;
                str2 = "unknown";
                oeH2scV0n2 = oeH2scV0n4;
                uipun3 = uipun13;
                uipun4 = uipun14;
                l = 0;
                e1tzrty2 = e1tzrty4;
                if (uipun4.wG8XtF != null) {
                }
                gsv5u2 = l;
                if (!q04ayw.IexGxNR(uipun3, z5, e1tzrty2, "GPU target bytes", uipun4.AAWjF6fH)) {
                }
                return gsv5u2;
            } catch (OutOfMemoryError e2) {
                e = e2;
                str = "unknown";
                oeH2scV0n = oeH2scV0n4;
                uipun = uipun13;
                uipun2 = uipun14;
                gsv5u = null;
                e1tzrty = e1tzrty3;
                if (uipun2.wG8XtF != null) {
                }
                gsv5u2 = gsv5u;
                if (!q04ayw.IexGxNR(uipun, Ads_z4, e1tzrty, "GPU target bytes", uipun2.AAWjF6fH)) {
                }
                return gsv5u2;
            }
        } else {
            qLct9R1Ik = null;
        }
        q04ayw.VIhQS3 = qLct9R1Ik;
        Long l3 = q04ayw.rinpGNjq6;
        if (l3 != null) {
            longValue = l3.longValue();
            jPznM12 = jPznM15;
        } else {
            if (qLct9R1Ik != null) {
                jPznM12 = jPznM15;
                l2 = Long.valueOf(qLct9R1Ik.ezDzCv6);
            } else {
                jPznM12 = jPznM15;
                l2 = null;
            }
            longValue = l2 != null ? l2.longValue() : q04ayw.LyrUgTu;
        }
        if (q04ayw.rinpGNjq6 != null) {
            gsv5u3 = q04ayw.ABtCvv;
            if (gsv5u3 != null) {
                if (EffectDef_uz.UhKhm3qDn(guo9vfan)) {
                    oDAl9zR2E = oDAl9zR2E2;
                    str3 = "unknown";
                    j = longValue;
                    jPznM13 = jPznM12;
                }
            }
            oDAl9zR2E = oDAl9zR2E2;
            str3 = "unknown";
            gsv5u3 = null;
            j = longValue;
            jPznM13 = jPznM12;
        } else if (yluyeVar3 == null) {
            oDAl9zR2E = oDAl9zR2E2;
            str3 = "unknown";
            j = longValue;
            jPznM13 = jPznM12;
            try {
                gsv5u3 = q04ayw.yzolvGg(guo9vfan, i, i2, j);
            } catch (Exception e3) {
                e = e3;
                oeH2scV0n2 = oeH2scV0n4;
                uipun3 = uipun13;
                uipun4 = uipun14;
                l = 0;
                e1tzrty2 = e1tzrty4;
                oDAl9zR2E2 = oDAl9zR2E;
                str2 = str3;
                if (uipun4.wG8XtF != null) {
                }
                gsv5u2 = l;
                if (!q04ayw.IexGxNR(uipun3, z5, e1tzrty2, "GPU target bytes", uipun4.AAWjF6fH)) {
                }
                return gsv5u2;
            } catch (OutOfMemoryError e4) {
                e = e4;
                oeH2scV0n = oeH2scV0n4;
                uipun = uipun13;
                uipun2 = uipun14;
                gsv5u = null;
                e1tzrty = e1tzrty3;
                str = str3;
                if (uipun2.wG8XtF != null) {
                }
                gsv5u2 = gsv5u;
                if (!q04ayw.IexGxNR(uipun, Ads_z4, e1tzrty, "GPU target bytes", uipun2.AAWjF6fH)) {
                }
                return gsv5u2;
            }
        } else {
            oDAl9zR2E = oDAl9zR2E2;
            str3 = "unknown";
            j = longValue;
            jPznM13 = jPznM12;
            gsv5u3 = null;
        }
        Long l4 = q04ayw.rinpGNjq6;
        try {
            try {
                try {
                    try {
                        try {
                            if (l4 == null) {
                                l4 = gsv5u3 != null ? Long.valueOf(gsv5u3.ul9uLJUM) : null;
                                if (l4 != null) {
                                }
                                if (yluyeVar3 != null) {
                                    arrayList = arrayList8;
                                    gWVbJ = null;
                                    i6 = i2;
                                    gsv5u4 = gsv5u3;
                                    guo9vfan2 = guo9vfan;
                                    i5 = i;
                                } else {
                                    arrayList = arrayList8;
                                    gWVbJ = q04ayw.jFnKp;
                                    guo9vfan2 = guo9vfan;
                                    gsv5u4 = gsv5u3;
                                    i5 = i;
                                    i6 = i2;
                                }
                                DataModel_yluye QVd7WzeM = q04ayw.QVd7WzeM(i5, i6, arrayList, j, UI_i9, gWVbJ);
                                arrayList2 = arrayList;
                                sM6IXxI = (SM6IXxI) QVd7WzeM.ADIKda;
                                GWVbJ gWVbJ4 = (GWVbJ) QVd7WzeM.AAWjF6fH;
                                int i10 = sM6IXxI.f6rOkeW;
                                int i11 = sM6IXxI.whjgU;
                                ibo9fsvb2 = (guo9vfan2.rj2oTU == null && uipun14 == uipun13 && uipun14.ETXmI == null) ? ibo9fsvb : null;
                                wS0kg = uipun14.f6rOkeW;
                                jPznM13.getClass();
                                fArr2 = jPznM13.f6rOkeW;
                                cGMDuv8 cgmduv8 = jPznM13.ezDzCv6;
                                List list3 = cgmduv8.whjgU;
                                List Wfzx5PyIL2 = vgE25n5N.Wfzx5PyIL(fArr);
                                Wfzx5PyIL = vgE25n5N.Wfzx5PyIL(fArr2);
                                List Wfzx5PyIL3 = vgE25n5N.Wfzx5PyIL(jPznM13.whjgU);
                                float Ads_f9 = jPznM13.ul9uLJUM;
                                Integer num = wS0kg.LyrUgTu;
                                Float f10 = num == null ? f5 : null;
                                if (wS0kg.wZgCypW == null && num == null && ibo9fsvb2 != null) {
                                    ArrayList arrayList9 = ibo9fsvb2.ezDzCv6;
                                    oeH2scV0n3 = oeH2scV0n4;
                                    ibo9fsvb3 = ibo9fsvb2;
                                    gaglbut = gaglbut4;
                                    uipun5 = uipun14;
                                    jPznM14 = jPznM13;
                                    sM6IXxI2 = sM6IXxI;
                                    srdR2Jx6 = srdR2Jx63;
                                    list = Wfzx5PyIL;
                                    uipun6 = uipun13;
                                    arrayList3 = arrayList2;
                                    q04ayw2 = q04ayw;
                                    guo9vfan3 = guo9vfan;
                                    z6 = Ads_z;
                                    arrayList4 = arrayList9;
                                } else {
                                    oeH2scV0n3 = oeH2scV0n4;
                                    ibo9fsvb3 = ibo9fsvb2;
                                    gaglbut = gaglbut4;
                                    uipun5 = uipun14;
                                    jPznM14 = jPznM13;
                                    sM6IXxI2 = sM6IXxI;
                                    srdR2Jx6 = srdR2Jx63;
                                    list = Wfzx5PyIL;
                                    uipun6 = uipun13;
                                    arrayList3 = arrayList2;
                                    arrayList4 = null;
                                    q04ayw2 = q04ayw;
                                    guo9vfan3 = guo9vfan;
                                    z6 = Ads_z;
                                }
                                PoseTrack_j7IickiQ j7iickiq3 = new PoseTrack_j7IickiQ(wS0kg, guo9vfan3, Wfzx5PyIL2, list, Wfzx5PyIL3, cgmduv8, Ads_f9, z6, i10, i11, f10, arrayList4);
                                if (yluyeVar3 != null && EffectDef_kpF3wsvz.efpUr(q04ayw2.u7AVZt5, j7iickiq3) && q04ayw2.nccOKIk2y == gWVbJ4) {
                                    int UgSSdblux = gWVbJ4.UgSSdblux();
                                    long j3 = q04ayw2.LjzdkTaiR + 1;
                                    q04ayw2.LjzdkTaiR = j3;
                                    return new LPY1tlpd(UgSSdblux, i10, i11, f, f2, f3, f4, j3);
                                }
                                long nanoTime = System.nanoTime();
                                iBO9FsVB ibo9fsvb5 = ibo9fsvb3;
                                PXmJg rGxYDgGQl = rGxYDgGQl(whjgU, guo9vfan, fArr, fArr2, f5, ibo9fsvb5);
                                List list4 = rGxYDgGQl.f6rOkeW;
                                Map map3 = rGxYDgGQl.whjgU;
                                R6Iu8 r6Iu8 = rGxYDgGQl.ezDzCv6;
                                float f11 = rGxYDgGQl.ul9uLJUM;
                                PoseTrack_oXtxfp9 oxtxfp92 = rGxYDgGQl.l844Z;
                                final float f12 = rGxYDgGQl.HFMOOd6dn;
                                if (yluyeVar3 == null) {
                                    q04ayw2.u7AVZt5 = null;
                                }
                                long nanoTime2 = System.nanoTime();
                                uIPuN uipun15 = uipun5;
                                f6ohoFf = uipun15.ETXmI;
                                final R6Iu8 r6Iu82 = r6Iu8;
                                if (f6ohoFf == null) {
                                    j7iickiq = j7iickiq3;
                                    f6 = f11;
                                    nt31MBi = new Nt31MBi(uipun15.LyrUgTu, ((int[]) f6ohoFf.f6rOkeW.K9OlLG).length, uipun15.qLct9R1Ik);
                                } else {
                                    j7iickiq = j7iickiq3;
                                    f6 = f11;
                                    nt31MBi = null;
                                }
                                DataModel_fWKegs fwkegs2 = new DataModel_fWKegs();
                                kEWwzdu = q04ayw2.VIhQS3;
                                if (kEWwzdu == null) {
                                    try {
                                        x2H0KUDb1 x2h0kudb1 = uipun15.u7AVZt5;
                                        if (x2h0kudb1 == null) {
                                            x2h0kudb1 = ibo9fsvb5 != null ? ibo9fsvb5.whjgU : null;
                                            if (x2h0kudb1 == null) {
                                                x2h0kudb1 = guo9vfan.ul9uLJUM;
                                            }
                                        }
                                        Iterator it2 = list3.iterator();
                                        int i12 = 0;
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                uipun11 = uipun15;
                                                ibo9fsvb4 = ibo9fsvb5;
                                                i12 = -1;
                                                break;
                                            }
                                            try {
                                                uipun11 = uipun15;
                                                try {
                                                    ibo9fsvb4 = ibo9fsvb5;
                                                    if (EffectDef_kpF3wsvz.efpUr(((KluSSK) it2.next()).f6rOkeW, "key")) {
                                                        break;
                                                    }
                                                    i12++;
                                                    uipun15 = uipun11;
                                                    ibo9fsvb5 = ibo9fsvb4;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    uipun7 = uipun11;
                                                    q04ayw3 = q04ayw2;
                                                    z7 = true;
                                                    z8 = false;
                                                    uipun9 = uipun6;
                                                    if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                    }
                                                } catch (OutOfMemoryError PoseTrack_e6) {
                                                    e = PoseTrack_e6;
                                                    uipun7 = uipun11;
                                                    str4 = str3;
                                                    uipun8 = uipun6;
                                                    gsv5u5 = null;
                                                    z7 = true;
                                                    z8 = false;
                                                    gsv5u2 = gsv5u5;
                                                    if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                    }
                                                    return gsv5u2;
                                                }
                                            } catch (Exception e7) {
                                                e = e7;
                                                uipun11 = uipun15;
                                                uipun7 = uipun11;
                                                q04ayw3 = q04ayw2;
                                                z7 = true;
                                                z8 = false;
                                                uipun9 = uipun6;
                                                if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                }
                                            } catch (OutOfMemoryError e8) {
                                                e = e8;
                                                uipun11 = uipun15;
                                                uipun7 = uipun11;
                                                str4 = str3;
                                                uipun8 = uipun6;
                                                gsv5u5 = null;
                                                z7 = true;
                                                z8 = false;
                                                gsv5u2 = gsv5u5;
                                                if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                }
                                                return gsv5u2;
                                            }
                                        }
                                        int i13 = i12;
                                        try {
                                            KluSSK kluSSK = (KluSSK) list3.get(i13);
                                            w3fdsvv = cgmduv8.ul9uLJUM;
                                            if (w3fdsvv == null) {
                                                w3fdsvv = guo9vfan.ETXmI.HFMOOd6dn;
                                            }
                                            u7AVZt5 = Timeline_xc1.u7AVZt5(x2h0kudb1, fArr2, kluSSK.whjgU, w3fdsvv);
                                            System.nanoTime();
                                            arrayList5 = arrayList3;
                                            arrayList6 = arrayList5;
                                        } catch (Exception e9) {
                                            e = e9;
                                            uipun10 = uipun11;
                                        } catch (OutOfMemoryError e10) {
                                            e = e10;
                                            uipun10 = uipun11;
                                        }
                                        try {
                                            Graphics_k91.RJNeFuOXC(q04ayw2.rj2oTU, BVWVeKmIb.tDwmhV29(arrayList5, 5), 1, new A6KEFT(q04ayw2, kEWwzdu, 0));
                                            GLRender_NOXDWhz nOXDWhz = q04ayw2.rj2oTU;
                                            try {
                                                gaglbut2 = gaglbut;
                                                int i14 = gaglbut2.ul9uLJUM;
                                                int i15 = gaglbut2.l844Z;
                                                int i16 = gaglbut2.UgSSdblux;
                                                int i17 = gaglbut2.HFMOOd6dn;
                                                eCWVYlLI ecwvylli = new eCWVYlLI(i14, i15, i16, i17, i17);
                                                float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(u7AVZt5, fArr2);
                                                cOKyi cokyi = new cOKyi(map3, q04ayw2, nt31MBi);
                                                Nt31MBi nt31MBi3 = nt31MBi;
                                                CHU9Wek cHU9Wek = new CHU9Wek(nt31MBi3, fwkegs2, q04ayw2, uipun11, f6, oxtxfp92, 1);
                                                nt31MBi2 = nt31MBi3;
                                                uipun10 = uipun11;
                                                oxtxfp9 = oxtxfp92;
                                                gWVbJ2 = gWVbJ4;
                                                gsv5u8 = gsv5u4;
                                                gsv5u6 = null;
                                                z9 = false;
                                                fwkegs = fwkegs2;
                                                UI_f7 = f6;
                                                try {
                                                    try {
                                                        Graphics_yhKfRoIU.j8bBm6Bc(nOXDWhz, arrayList6, ecwvylli, BeCsUfuE, jPznM14, r6Iu82, Ads_z, cokyi, nt31MBi2, ibo9fsvb4, f12, map3, true, (r36 & 8192) != 0 ? new float[]{1.0f, 1.0f, 1.0f, 1.0f} : null, (r36 & 16384) != 0 ? null : null, 1.0f, cHU9Wek);
                                                        map2 = map3;
                                                        System.nanoTime();
                                                        a9fVfH659 = new A9fVfH659(gaglbut2.l844Z, u7AVZt5, kEWwzdu.f6rOkeW, gaglbut2.whjgU, w3fdsvv, i13);
                                                    } catch (Exception UI_e11) {
                                                        e = UI_e11;
                                                        q04ayw3 = q04ayw;
                                                        z8 = z9;
                                                        uipun7 = uipun10;
                                                        z7 = true;
                                                        uipun9 = uipun6;
                                                        if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                            return null;
                                                        }
                                                        gsv5u2 = null;
                                                        EffectDef_kpF3wsvz.EdgpIq(new Lo1wW3vo(oDAl9zR2E, new VF0DVqz("GPU_draw", null, null)), str3);
                                                        uipun9.QVd7WzeM = z7;
                                                        oeH2scV0n3.f6rOkeW();
                                                        if (z14) {
                                                            throw new j1bB5("3D model drawing failed", e);
                                                        }
                                                        return gsv5u2;
                                                    }
                                                } catch (OutOfMemoryError e12) {
                                                    e = e12;
                                                    gsv5u7 = gsv5u6;
                                                    z8 = z9;
                                                    uipun7 = uipun10;
                                                    str4 = str3;
                                                    uipun8 = uipun6;
                                                    z7 = true;
                                                    gsv5u5 = gsv5u7;
                                                    gsv5u2 = gsv5u5;
                                                    if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                        PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
                                                        PoseTrack_enhMgvW.f6rOkeW();
                                                        EffectDef_kpF3wsvz.EdgpIq(EffectDef_kpF3wsvz.UhKhm3qDn(), str4);
                                                        uipun8.QVd7WzeM = z7;
                                                        oeH2scV0n3.f6rOkeW();
                                                        gsv5u2 = gsv5u5;
                                                        if (z14) {
                                                            throw new j1bB5("3D model drawing ran out Ads_of memory", e);
                                                        }
                                                    }
                                                    return gsv5u2;
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                uipun10 = uipun11;
                                                z9 = false;
                                                q04ayw3 = q04ayw;
                                                z8 = z9;
                                                uipun7 = uipun10;
                                                z7 = true;
                                                uipun9 = uipun6;
                                                if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                }
                                            } catch (OutOfMemoryError e14) {
                                                e = e14;
                                                uipun10 = uipun11;
                                                gsv5u6 = null;
                                                z9 = false;
                                                gsv5u7 = gsv5u6;
                                                z8 = z9;
                                                uipun7 = uipun10;
                                                str4 = str3;
                                                uipun8 = uipun6;
                                                z7 = true;
                                                gsv5u5 = gsv5u7;
                                                gsv5u2 = gsv5u5;
                                                if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                }
                                                return gsv5u2;
                                            }
                                        } catch (Exception e15) {
                                            e = e15;
                                            uipun10 = uipun11;
                                            z9 = false;
                                            q04ayw3 = q04ayw;
                                            z8 = z9;
                                            uipun7 = uipun10;
                                            z7 = true;
                                            uipun9 = uipun6;
                                            if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                            }
                                        } catch (OutOfMemoryError e16) {
                                            e = e16;
                                            uipun10 = uipun11;
                                            z9 = false;
                                            gsv5u6 = null;
                                        }
                                    } catch (Exception e17) {
                                        e = e17;
                                        uipun10 = uipun15;
                                    } catch (OutOfMemoryError e18) {
                                        e = e18;
                                        uipun10 = uipun15;
                                    }
                                } else {
                                    fwkegs = fwkegs2;
                                    gWVbJ2 = gWVbJ4;
                                    uipun10 = uipun15;
                                    nt31MBi2 = nt31MBi;
                                    ibo9fsvb4 = ibo9fsvb5;
                                    map2 = map3;
                                    oxtxfp9 = oxtxfp92;
                                    gsv5u8 = gsv5u4;
                                    gaglbut2 = gaglbut;
                                    arrayList6 = arrayList3;
                                    gsv5u6 = null;
                                    z9 = false;
                                    UI_f7 = f6;
                                    a9fVfH659 = null;
                                }
                                if (a9fVfH659 != null) {
                                    f6rOkeW = jPznM14;
                                } else {
                                    try {
                                        f6rOkeW = JPznM1.f6rOkeW(jPznM14, null, null, null, TimelineKeyframeEngine.ezDzCv6, null, a9fVfH659, 31);
                                    } catch (OutOfMemoryError e19) {
                                        e = e19;
                                        z8 = z9;
                                        uipun7 = uipun10;
                                        z7 = true;
                                        str4 = str3;
                                        uipun8 = uipun6;
                                        gsv5u5 = null;
                                        gsv5u2 = gsv5u5;
                                        if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                        }
                                        return gsv5u2;
                                    }
                                }
                                final DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                                if (gsv5u8 == null) {
                                    GLRender_SrdR2Jx6 srdR2Jx64 = srdR2Jx6;
                                    try {
                                        final gSV5U gsv5u9 = srdR2Jx64.yzolvGg == null ? gsv5u8 : gsv5u6;
                                        if (gsv5u9 != null) {
                                            List list5 = rDGqU.f6rOkeW;
                                            gaglbut3 = gaglbut2;
                                            gWVbJ3 = gWVbJ2;
                                            z8 = z9;
                                            i7 = i10;
                                            Ads_i8 = i11;
                                            j7iickiq2 = j7iickiq;
                                            final Map map4 = map2;
                                            arrayList7 = arrayList6;
                                            final JPznM1 jPznM16 = jPznM14;
                                            final Nt31MBi nt31MBi4 = nt31MBi2;
                                            final iBO9FsVB ibo9fsvb6 = ibo9fsvb4;
                                            list2 = list4;
                                            try {
                                                OeH2scV0n oeH2scV0n5 = new OeH2scV0n() { // from class: BA6DIAsnJ
                                                    @Override // defpackage.OeH2scV0n
                                                    public final Object f6rOkeW() {
                                                        ArrayList arrayList10;
                                                        boolean z15;
                                                        final Nt31MBi nt31MBi5 = Nt31MBi.this;
                                                        int i18 = nt31MBi5 != null ? 9 : 6;
                                                        int[] iArr = new int[1];
                                                        GLES20.glGetIntegerv(35661, iArr, 0);
                                                        int i19 = iArr[0];
                                                        final GLRender_q04aYW q04ayw6 = q04ayw;
                                                        if (!((Boolean) q04ayw6.A05T2PMh.getValue()).booleanValue() || i19 <= i18) {
                                                            MLInfer_w0AmcI.UgSSdblux(lwH0w.pCMOplmOO(i18, "AO requires fragment highp and texture unit "));
                                                            return null;
                                                        }
                                                        float[] fArr5 = new float[16];
                                                        JPznM1 jPznM17 = jPznM16;
                                                        if (!Matrix.invertM(fArr5, 0, jPznM17.f6rOkeW, 0)) {
                                                            Analytics_xd5R7wH.UgSSdblux("Singular model view");
                                                            return null;
                                                        }
                                                        float[] fArr6 = fArr;
                                                        float[] BeCsUfuE2 = DepthMeshTextureRenderer.BeCsUfuE(fArr6, fArr5);
                                                        final float[] fArr7 = new float[16];
                                                        if (!Matrix.invertM(fArr7, 0, BeCsUfuE2, 0)) {
                                                            Analytics_xd5R7wH.UgSSdblux("Singular projection");
                                                            return null;
                                                        }
                                                        eyVXRY.ADIKda = new float[]{BeCsUfuE2[10], BeCsUfuE2[14], BeCsUfuE2[11], BeCsUfuE2[15]};
                                                        final PoseTrack_gUo9vfan guo9vfan5 = guo9vfan;
                                                        List list6 = guo9vfan5.ADIKda;
                                                        ArrayList arrayList11 = new ArrayList();
                                                        for (Object obj2 : list6) {
                                                            if (oq9Xze3p.w1oFEcp8("standard", "toon").contains(((kwxop) obj2).ezDzCv6)) {
                                                                arrayList11.add(obj2);
                                                            }
                                                        }
                                                        int size = arrayList11.size();
                                                        int i20 = 0;
                                                        float[] fArr8 = fArr6;
                                                        while (true) {
                                                            final Map map5 = map4;
                                                            if (i20 >= size) {
                                                                final JPznM1 jPznM18 = jPznM17;
                                                                final float[] fArr9 = fArr8;
                                                                GLRender_NOXDWhz nOXDWhz2 = q04ayw6.rj2oTU;
                                                                Boolean bool = Boolean.FALSE;
                                                                final ArrayList arrayList12 = arrayList7;
                                                                final R6Iu8 r6Iu83 = r6Iu82;
                                                                final boolean z16 = Ads_z;
                                                                int DataModel_i21 = i18;
                                                                final iBO9FsVB ibo9fsvb7 = ibo9fsvb6;
                                                                final float f13 = f12;
                                                                final gSV5U gsv5u10 = gsv5u9;
                                                                final DataModel_fWKegs fwkegs3 = fwkegs;
                                                                final uIPuN uipun16 = uipun10;
                                                                final float f14 = UI_f7;
                                                                final PoseTrack_oXtxfp9 oxtxfp93 = oxtxfp9;
                                                                final float f15 = f3;
                                                                final float f16 = f4;
                                                                EffectDef_dw.WfEYtijf(nOXDWhz2, bool, new OeH2scV0n() { // from class: t4Bv6iT
                                                                    @Override // defpackage.OeH2scV0n
                                                                    public final Object f6rOkeW() {
                                                                        final GLRender_q04aYW q04ayw7 = GLRender_q04aYW.this;
                                                                        GLRender_NOXDWhz nOXDWhz3 = q04ayw7.rj2oTU;
                                                                        ArrayList arrayList13 = arrayList12;
                                                                        Graphics_k91.RJNeFuOXC(nOXDWhz3, BVWVeKmIb.tDwmhV29(arrayList13, 5), 1, new NEo5Cd(q04ayw7, gsv5u10, 1));
                                                                        GLRender_NOXDWhz nOXDWhz4 = q04ayw7.rj2oTU;
                                                                        GLRender_SrdR2Jx6 srdR2Jx65 = q04ayw7.NypfFTf;
                                                                        gSV5U gsv5u11 = srdR2Jx65.ezDzCv6;
                                                                        if (gsv5u11 == null) {
                                                                            Analytics_hLre3N.wZgCypW("Required value was null.");
                                                                            return null;
                                                                        }
                                                                        eCWVYlLI ecwvylli2 = new eCWVYlLI(srdR2Jx65.UgSSdblux, srdR2Jx65.ul9uLJUM, srdR2Jx65.l844Z, gsv5u11.f6rOkeW, gsv5u11.whjgU);
                                                                        Nt31MBi nt31MBi6 = nt31MBi5;
                                                                        Map map6 = map5;
                                                                        Graphics_yhKfRoIU.j8bBm6Bc(nOXDWhz4, arrayList13, ecwvylli2, fArr9, jPznM18, r6Iu83, z16, new cOKyi(q04ayw7, nt31MBi6, map6), nt31MBi6, ibo9fsvb7, f13, map6, true, (r36 & 8192) != 0 ? new float[]{1.0f, 1.0f, 1.0f, 1.0f} : null, (r36 & 16384) != 0 ? null : null, 1.0f, new CHU9Wek(nt31MBi6, fwkegs3, q04ayw7, uipun16, f14, oxtxfp93, 0));
                                                                        GLRender_NOXDWhz nOXDWhz5 = q04ayw7.rj2oTU;
                                                                        List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList13, 5);
                                                                        final float[] fArr10 = fArr7;
                                                                        final PoseTrack_gUo9vfan guo9vfan6 = guo9vfan5;
                                                                        final float f17 = f15;
                                                                        final float f18 = f16;
                                                                        Graphics_k91.RJNeFuOXC(nOXDWhz5, tDwmhV29, 1, new OeH2scV0n() { // from class: khdB6RhsZ
                                                                            @Override // defpackage.OeH2scV0n
                                                                            public final Object f6rOkeW() {
                                                                                GLRender_q04aYW.this.NypfFTf.HFMOOd6dn(guo9vfan6.ETXmI.AAWjF6fH.ezDzCv6, f17, f18, fArr10);
                                                                                return RHta768t.f6rOkeW;
                                                                            }
                                                                        });
                                                                        return RHta768t.f6rOkeW;
                                                                    }
                                                                });
                                                                gUgBW1mY gugbw1my = sSFW472l.f6rOkeW;
                                                                sSFW472l.f6rOkeW(guo9vfan5, q04ayw6.yzolvGg, new zeXYztq(IYQy8QpL.AAWjF6fH));
                                                                return new AyzSnuX(guo9vfan5.ETXmI.AAWjF6fH.whjgU, q04ayw6.NypfFTf.HFMOOd6dn[0], DataModel_i21);
                                                            }
                                                            int i22 = i20 + 1;
                                                            kwxop kwxopVar = (kwxop) arrayList11.get(i20);
                                                            boolean z17 = nt31MBi5 != null;
                                                            if (a9fVfH659 != null) {
                                                                arrayList10 = arrayList11;
                                                                z15 = true;
                                                            } else {
                                                                arrayList10 = arrayList11;
                                                                z15 = false;
                                                            }
                                                            ArrayList arrayList13 = arrayList10;
                                                            GLRender_q04aYW.AAWjF6fH(q04ayw6, kwxopVar, z17, z15, map5 != null, true, false, false, 96);
                                                            i20 = i22;
                                                            arrayList11 = arrayList13;
                                                            fArr8 = fArr8;
                                                            jPznM17 = jPznM17;
                                                        }
                                                    }
                                                };
                                                nt31MBi2 = nt31MBi4;
                                                q04ayw3 = q04ayw;
                                                jPznM14 = jPznM16;
                                                guo9vfan4 = guo9vfan;
                                                map2 = map4;
                                                r6Iu82 = r6Iu82;
                                                ibo9fsvb4 = ibo9fsvb6;
                                                try {
                                                    obj = oeH2scV0n5.f6rOkeW();
                                                    srdR2Jx62 = srdR2Jx64;
                                                } catch (Throwable th) {
                                                    srdR2Jx62 = srdR2Jx64;
                                                    try {
                                                        try {
                                                            srdR2Jx62.l844Z(th);
                                                            gUgBW1mY gugbw1my = sSFW472l.f6rOkeW;
                                                            String str5 = q04ayw3.yzolvGg;
                                                            IYQy8QpL iYQy8QpL = IYQy8QpL.ETXmI;
                                                            String str6 = srdR2Jx62.yzolvGg;
                                                            if (str6 == null) {
                                                                str6 = "";
                                                            }
                                                            sSFW472l.f6rOkeW(guo9vfan4, str5, new zeXYztq(iYQy8QpL, str6));
                                                            obj = null;
                                                        } catch (OutOfMemoryError e20) {
                                                            e = e20;
                                                            uipun7 = uipun10;
                                                            str4 = str3;
                                                            uipun8 = uipun6;
                                                            gsv5u7 = null;
                                                            z7 = true;
                                                            gsv5u5 = gsv5u7;
                                                            gsv5u2 = gsv5u5;
                                                            if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                            }
                                                            return gsv5u2;
                                                        }
                                                    } catch (Exception e21) {
                                                        e = e21;
                                                        uipun7 = uipun10;
                                                        z7 = true;
                                                        uipun9 = uipun6;
                                                        if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                        }
                                                    }
                                                }
                                                ayzSnuX = (AyzSnuX) obj;
                                                List list6 = Model3D_skFP3.f6rOkeW;
                                                GLRender_lg0 lg0Var = q04ayw3.IexGxNR;
                                                final PoseTrack_oXtxfp9 oxtxfp93 = oxtxfp9;
                                                eCWVYlLI l844Z = gWVbJ3.l844Z();
                                                GLRender_q04aYW q04ayw6 = q04ayw3;
                                                SLua6ZE sLua6ZE = new SLua6ZE(1, q04ayw6, GLRender_q04aYW.class, "ensureMatcap", "ensureMatcap(I)I", 0, 0, 27);
                                                yvIgG yvigg = q04ayw3.j8bBm6Bc;
                                                boolean z15 = sM6IXxI2.ezDzCv6 > 0 ? true : z8 ? 1 : 0;
                                                float[] fArr5 = (float[]) eyVXRY.ADIKda;
                                                if (ayzSnuX != null) {
                                                    c = 3;
                                                    float f13 = 1.0f / i7;
                                                    int i18 = Ads_i8;
                                                    c2 = 2;
                                                    float f14 = 1.0f / i18;
                                                    try {
                                                        gSV5U gsv5u10 = srdR2Jx62.ezDzCv6;
                                                        try {
                                                            if (gsv5u10 == null) {
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            Ads_i8 = i18;
                                                            try {
                                                                float f15 = (gsv5u10.f6rOkeW + 1) / 2;
                                                                if (gsv5u10 == null) {
                                                                    throw new IllegalArgumentException("Required value was null.");
                                                                }
                                                                float f16 = (gsv5u10.whjgU + 1) / 2;
                                                                z10 = true;
                                                                float[] fArr6 = new float[4];
                                                                fArr6[z8 ? 1 : 0] = f13;
                                                                fArr6[1] = f14;
                                                                fArr6[2] = f15;
                                                                fArr6[3] = f16;
                                                                fArr3 = fArr6;
                                                            } catch (Exception e22) {
                                                                e = e22;
                                                                z10 = true;
                                                                uipun7 = uipun10;
                                                                z7 = z10;
                                                                uipun9 = uipun6;
                                                                if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                                }
                                                            } catch (OutOfMemoryError e23) {
                                                                e = e23;
                                                                z11 = true;
                                                                uipun7 = uipun10;
                                                                str4 = str3;
                                                                z7 = z11;
                                                                uipun8 = uipun6;
                                                                gsv5u5 = null;
                                                                gsv5u2 = gsv5u5;
                                                                if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                                }
                                                                return gsv5u2;
                                                            }
                                                        } catch (OutOfMemoryError e24) {
                                                            e = e24;
                                                        }
                                                    } catch (Exception e25) {
                                                        e = e25;
                                                        z10 = true;
                                                    } catch (OutOfMemoryError e26) {
                                                        e = e26;
                                                        z11 = true;
                                                    }
                                                } else {
                                                    c = 3;
                                                    c2 = 2;
                                                    z10 = true;
                                                    fArr3 = null;
                                                }
                                                if (yluyeVar3 == null) {
                                                    fArr4 = null;
                                                } else {
                                                    try {
                                                        ArrayList arrayList10 = CpocdM.f6rOkeW;
                                                        f8 = z13 ? 1.0f : 0.0f;
                                                    } catch (OutOfMemoryError e27) {
                                                        e = e27;
                                                    }
                                                    try {
                                                        float[] fArr7 = new float[4];
                                                        fArr7[z8 ? 1 : 0] = 0.0f;
                                                        fArr7[z10 ? 1 : 0] = 0.0f;
                                                        fArr7[c2] = 0.0f;
                                                        fArr7[c] = f8;
                                                        fArr4 = fArr7;
                                                    } catch (OutOfMemoryError e28) {
                                                        e = e28;
                                                        uipun7 = uipun10;
                                                        z7 = z10 ? 1 : 0;
                                                        str4 = str3;
                                                        uipun8 = uipun6;
                                                        gsv5u5 = null;
                                                        gsv5u2 = gsv5u5;
                                                        if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                        }
                                                        return gsv5u2;
                                                    }
                                                }
                                                q04ayw4 = q04ayw3;
                                                yluyeVar2 = yluyeVar3;
                                                Graphics_In05yeQw in05yeQw = new Graphics_In05yeQw(q04ayw4, nt31MBi2, a9fVfH659, map2, ayzSnuX, yluyeVar2, 9);
                                                JPznM1 jPznM17 = f6rOkeW;
                                                Boolean valueOf = Boolean.valueOf(z15);
                                                GWVbJ gWVbJ5 = gWVbJ3;
                                                Billing_d7QC5z58 d7qc5z58 = new Billing_d7QC5z58(gWVbJ5, 16, q04ayw3);
                                                int i19 = 2;
                                                q04ayw5 = q04ayw3;
                                                final A9fVfH659 a9fVfH6592 = a9fVfH659;
                                                JPznM1 jPznM18 = jPznM14;
                                                iBO9FsVB ibo9fsvb7 = ibo9fsvb4;
                                                z7 = z10 ? 1 : 0;
                                                uipun7 = uipun10;
                                                GLRender_jjUPB9 jjupb9 = new GLRender_jjUPB9(jPznM18, guo9vfan4, yluyeVar2, q04ayw5, uipun7, ibo9fsvb7, fArr, a9fVfH6592, arrayList7, i19);
                                                final DataModel_fWKegs fwkegs3 = fwkegs;
                                                uipun12 = uipun10;
                                                final float f17 = UI_f7;
                                                final Nt31MBi nt31MBi5 = nt31MBi2;
                                                q04ayw3 = q04ayw;
                                                uipun7 = uipun12;
                                                Model3D_skFP3.f6rOkeW(lg0Var, arrayList7, l844Z, fArr, jPznM17, r6Iu82, Ads_z, in05yeQw, sLua6ZE, yvigg, nt31MBi5, ibo9fsvb4, f12, valueOf, d7qc5z58, fArr4, jjupb9, map2, ayzSnuX, fArr3, fArr5, yluyeVar2, false, TimelineKeyframeEngine.ezDzCv6, null, new OeH2scV0n() { // from class: VycVkI
                                                    @Override // defpackage.OeH2scV0n
                                                    public final Object f6rOkeW() {
                                                        if (Nt31MBi.this != null && a9fVfH6592 == null) {
                                                            q04ayw.getClass();
                                                            fwkegs3.ADIKda = GLRender_q04aYW.udFZ2CUi(uipun12, f17, oxtxfp93);
                                                        }
                                                        GLES20.glActiveTexture(33984);
                                                        return RHta768t.f6rOkeW;
                                                    }
                                                }, 117637120);
                                                if (yluyeVar2 == null) {
                                                    q04ayw3.u7AVZt5 = j7iickiq2;
                                                    q04ayw3.nccOKIk2y = gWVbJ5;
                                                }
                                                if (q04ayw3.VIhQS3 != null) {
                                                    long j4 = q04ayw3.Je7HgT + 1;
                                                    q04ayw3.Je7HgT = j4;
                                                    if (j4 == 1 || j4 % 120 == 0) {
                                                        boolean z16 = gaglbut3.whjgU;
                                                    }
                                                }
                                                q04ayw3.YjE2wtb2++;
                                                long nanoTime3 = (System.nanoTime() - nanoTime2) / 1000;
                                                q04ayw3.wDcZsq = Math.max(q04ayw3.wDcZsq, nanoTime3);
                                                q04ayw3.JDp16 += nanoTime3;
                                                q04ayw3.rDKpR1++;
                                                q04ayw3.lfEweIeJ = Math.max(q04ayw3.lfEweIeJ, (nanoTime2 - nanoTime) / 1000);
                                                j2 = q04ayw3.YjE2wtb2;
                                                if (j2 != 1 || j2 % 120 == 0) {
                                                    it = list2.iterator();
                                                    while (it.hasNext()) {
                                                        kwxop kwxopVar = ((tCjCjJDw9) it.next()).ul9uLJUM;
                                                    }
                                                    long j5 = q04ayw3.JDp16;
                                                    long j6 = q04ayw3.rDKpR1;
                                                    long j7 = j5 / j6;
                                                    int i20 = q04ayw3.j8bBm6Bc.AAWjF6fH;
                                                    long j8 = q04ayw3.nATouEU / j6;
                                                    q04ayw3.wDcZsq = 0L;
                                                    q04ayw3.JDp16 = 0L;
                                                    q04ayw3.rDKpR1 = 0L;
                                                    q04ayw3.lfEweIeJ = 0L;
                                                    q04ayw3.WfEYtijf = 0L;
                                                    q04ayw3.nATouEU = 0L;
                                                }
                                                int UgSSdblux2 = gWVbJ5.UgSSdblux();
                                                long j9 = q04ayw3.LjzdkTaiR + 1;
                                                q04ayw3.LjzdkTaiR = j9;
                                                return new LPY1tlpd(UgSSdblux2, i7, Ads_i8, f, f2, f3, f4, j9);
                                            } catch (Exception e29) {
                                                e = e29;
                                                q04ayw3 = q04ayw;
                                                uipun7 = uipun10;
                                                z7 = true;
                                                uipun9 = uipun6;
                                                if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                                                }
                                            } catch (OutOfMemoryError e30) {
                                                e = e30;
                                            }
                                        } else {
                                            srdR2Jx62 = srdR2Jx64;
                                            gaglbut3 = gaglbut2;
                                            gWVbJ3 = gWVbJ2;
                                            z8 = z9;
                                            i7 = i10;
                                            Ads_i8 = i11;
                                            j7iickiq2 = j7iickiq;
                                            arrayList7 = arrayList6;
                                            q04ayw3 = q04ayw;
                                        }
                                    } catch (OutOfMemoryError e31) {
                                        e = e31;
                                        z8 = z9;
                                    }
                                } else {
                                    srdR2Jx62 = srdR2Jx6;
                                    q04ayw3 = q04ayw;
                                    gaglbut3 = gaglbut2;
                                    gWVbJ3 = gWVbJ2;
                                    z8 = z9;
                                    i7 = i10;
                                    Ads_i8 = i11;
                                    j7iickiq2 = j7iickiq;
                                    arrayList7 = arrayList6;
                                }
                                guo9vfan4 = guo9vfan;
                                list2 = list4;
                                ayzSnuX = null;
                                List list62 = Model3D_skFP3.f6rOkeW;
                                GLRender_lg0 lg0Var2 = q04ayw3.IexGxNR;
                                final PoseTrack_oXtxfp9 oxtxfp932 = oxtxfp9;
                                eCWVYlLI l844Z2 = gWVbJ3.l844Z();
                                GLRender_q04aYW q04ayw62 = q04ayw3;
                                SLua6ZE sLua6ZE2 = new SLua6ZE(1, q04ayw62, GLRender_q04aYW.class, "ensureMatcap", "ensureMatcap(I)I", 0, 0, 27);
                                yvIgG yvigg2 = q04ayw3.j8bBm6Bc;
                                if (sM6IXxI2.ezDzCv6 > 0) {
                                }
                                float[] fArr52 = (float[]) eyVXRY.ADIKda;
                                if (ayzSnuX != null) {
                                }
                                if (yluyeVar3 == null) {
                                }
                                q04ayw4 = q04ayw3;
                                yluyeVar2 = yluyeVar3;
                                Graphics_In05yeQw in05yeQw2 = new Graphics_In05yeQw(q04ayw4, nt31MBi2, a9fVfH659, map2, ayzSnuX, yluyeVar2, 9);
                                JPznM1 jPznM172 = f6rOkeW;
                                Boolean valueOf2 = Boolean.valueOf(z15);
                                GWVbJ gWVbJ52 = gWVbJ3;
                                Billing_d7QC5z58 d7qc5z582 = new Billing_d7QC5z58(gWVbJ52, 16, q04ayw3);
                                int i192 = 2;
                                q04ayw5 = q04ayw3;
                                final A9fVfH659 a9fVfH65922 = a9fVfH659;
                                JPznM1 jPznM182 = jPznM14;
                                iBO9FsVB ibo9fsvb72 = ibo9fsvb4;
                                z7 = z10 ? 1 : 0;
                                uipun7 = uipun10;
                                GLRender_jjUPB9 jjupb92 = new GLRender_jjUPB9(jPznM182, guo9vfan4, yluyeVar2, q04ayw5, uipun7, ibo9fsvb72, fArr, a9fVfH65922, arrayList7, i192);
                                final DataModel_fWKegs fwkegs32 = fwkegs;
                                uipun12 = uipun10;
                                final float f172 = UI_f7;
                                final Nt31MBi nt31MBi52 = nt31MBi2;
                                q04ayw3 = q04ayw;
                                uipun7 = uipun12;
                                Model3D_skFP3.f6rOkeW(lg0Var2, arrayList7, l844Z2, fArr, jPznM172, r6Iu82, Ads_z, in05yeQw2, sLua6ZE2, yvigg2, nt31MBi52, ibo9fsvb4, f12, valueOf2, d7qc5z582, fArr4, jjupb92, map2, ayzSnuX, fArr3, fArr52, yluyeVar2, false, TimelineKeyframeEngine.ezDzCv6, null, new OeH2scV0n() { // from class: VycVkI
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        if (Nt31MBi.this != null && a9fVfH65922 == null) {
                                            q04ayw.getClass();
                                            fwkegs32.ADIKda = GLRender_q04aYW.udFZ2CUi(uipun12, f172, oxtxfp932);
                                        }
                                        GLES20.glActiveTexture(33984);
                                        return RHta768t.f6rOkeW;
                                    }
                                }, 117637120);
                                if (yluyeVar2 == null) {
                                }
                                if (q04ayw3.VIhQS3 != null) {
                                }
                                q04ayw3.YjE2wtb2++;
                                long nanoTime32 = (System.nanoTime() - nanoTime2) / 1000;
                                q04ayw3.wDcZsq = Math.max(q04ayw3.wDcZsq, nanoTime32);
                                q04ayw3.JDp16 += nanoTime32;
                                q04ayw3.rDKpR1++;
                                q04ayw3.lfEweIeJ = Math.max(q04ayw3.lfEweIeJ, (nanoTime2 - nanoTime) / 1000);
                                j2 = q04ayw3.YjE2wtb2;
                                if (j2 != 1) {
                                }
                                it = list2.iterator();
                                while (it.hasNext()) {
                                }
                                long j52 = q04ayw3.JDp16;
                                long j62 = q04ayw3.rDKpR1;
                                long j72 = j52 / j62;
                                int i202 = q04ayw3.j8bBm6Bc.AAWjF6fH;
                                long j82 = q04ayw3.nATouEU / j62;
                                q04ayw3.wDcZsq = 0L;
                                q04ayw3.JDp16 = 0L;
                                q04ayw3.rDKpR1 = 0L;
                                q04ayw3.lfEweIeJ = 0L;
                                q04ayw3.WfEYtijf = 0L;
                                q04ayw3.nATouEU = 0L;
                                int UgSSdblux22 = gWVbJ52.UgSSdblux();
                                long j92 = q04ayw3.LjzdkTaiR + 1;
                                q04ayw3.LjzdkTaiR = j92;
                                return new LPY1tlpd(UgSSdblux22, i7, Ads_i8, f, f2, f3, f4, j92);
                            }
                            Model3D_skFP3.f6rOkeW(lg0Var2, arrayList7, l844Z2, fArr, jPznM172, r6Iu82, Ads_z, in05yeQw2, sLua6ZE2, yvigg2, nt31MBi52, ibo9fsvb4, f12, valueOf2, d7qc5z582, fArr4, jjupb92, map2, ayzSnuX, fArr3, fArr52, yluyeVar2, false, TimelineKeyframeEngine.ezDzCv6, null, new OeH2scV0n() { // from class: VycVkI
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    if (Nt31MBi.this != null && a9fVfH65922 == null) {
                                        q04ayw.getClass();
                                        fwkegs32.ADIKda = GLRender_q04aYW.udFZ2CUi(uipun12, f172, oxtxfp932);
                                    }
                                    GLES20.glActiveTexture(33984);
                                    return RHta768t.f6rOkeW;
                                }
                            }, 117637120);
                            if (yluyeVar2 == null) {
                            }
                            if (q04ayw3.VIhQS3 != null) {
                            }
                            q04ayw3.YjE2wtb2++;
                            long nanoTime322 = (System.nanoTime() - nanoTime2) / 1000;
                            q04ayw3.wDcZsq = Math.max(q04ayw3.wDcZsq, nanoTime322);
                            q04ayw3.JDp16 += nanoTime322;
                            q04ayw3.rDKpR1++;
                            q04ayw3.lfEweIeJ = Math.max(q04ayw3.lfEweIeJ, (nanoTime2 - nanoTime) / 1000);
                            j2 = q04ayw3.YjE2wtb2;
                            if (j2 != 1) {
                            }
                            it = list2.iterator();
                            while (it.hasNext()) {
                            }
                            long j522 = q04ayw3.JDp16;
                            long j622 = q04ayw3.rDKpR1;
                            long j722 = j522 / j622;
                            int i2022 = q04ayw3.j8bBm6Bc.AAWjF6fH;
                            long j822 = q04ayw3.nATouEU / j622;
                            q04ayw3.wDcZsq = 0L;
                            q04ayw3.JDp16 = 0L;
                            q04ayw3.rDKpR1 = 0L;
                            q04ayw3.lfEweIeJ = 0L;
                            q04ayw3.WfEYtijf = 0L;
                            q04ayw3.nATouEU = 0L;
                            int UgSSdblux222 = gWVbJ52.UgSSdblux();
                            long j922 = q04ayw3.LjzdkTaiR + 1;
                            q04ayw3.LjzdkTaiR = j922;
                            return new LPY1tlpd(UgSSdblux222, i7, Ads_i8, f, f2, f3, f4, j922);
                        } catch (Exception e32) {
                            e = e32;
                            uipun9 = uipun6;
                            if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
                            }
                        } catch (OutOfMemoryError e33) {
                            e = e33;
                            str4 = str3;
                            uipun8 = uipun6;
                            gsv5u5 = null;
                            gsv5u2 = gsv5u5;
                            if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
                            }
                            return gsv5u2;
                        }
                        q04ayw3 = q04ayw;
                        uipun7 = uipun12;
                    } catch (Exception e34) {
                        e = e34;
                        q04ayw3 = q04ayw;
                        uipun7 = uipun12;
                    } catch (OutOfMemoryError e35) {
                        e = e35;
                        uipun7 = uipun12;
                    }
                    final DataModel_fWKegs fwkegs322 = fwkegs;
                    uipun12 = uipun10;
                    final float f1722 = UI_f7;
                    final Nt31MBi nt31MBi522 = nt31MBi2;
                } catch (Exception e36) {
                    e = e36;
                    q04ayw3 = q04ayw;
                    uipun7 = uipun10;
                } catch (OutOfMemoryError e37) {
                    e = e37;
                    uipun7 = uipun10;
                }
                GLRender_jjUPB9 jjupb922 = new GLRender_jjUPB9(jPznM182, guo9vfan4, yluyeVar2, q04ayw5, uipun7, ibo9fsvb72, fArr, a9fVfH65922, arrayList7, i192);
            } catch (Exception e38) {
                e = e38;
                q04ayw3 = q04ayw5;
            } catch (OutOfMemoryError e39) {
                e = e39;
            }
            Graphics_In05yeQw in05yeQw22 = new Graphics_In05yeQw(q04ayw4, nt31MBi2, a9fVfH659, map2, ayzSnuX, yluyeVar2, 9);
            JPznM1 jPznM1722 = f6rOkeW;
            Boolean valueOf22 = Boolean.valueOf(z15);
            GWVbJ gWVbJ522 = gWVbJ3;
            Billing_d7QC5z58 d7qc5z5822 = new Billing_d7QC5z58(gWVbJ522, 16, q04ayw3);
            int i1922 = 2;
            q04ayw5 = q04ayw3;
            final A9fVfH659 a9fVfH659222 = a9fVfH659;
            JPznM1 jPznM1822 = jPznM14;
            iBO9FsVB ibo9fsvb722 = ibo9fsvb4;
            z7 = z10 ? 1 : 0;
            uipun7 = uipun10;
        } catch (Exception e40) {
            e = e40;
            q04ayw3 = q04ayw4;
            uipun7 = uipun10;
            z7 = z10;
            uipun9 = uipun6;
            if (q04ayw3.IexGxNR(uipun9, uipun7.wG8XtF != null ? z7 : z8, e1tzrty4, "GPU draw bytes", uipun7.AAWjF6fH)) {
            }
        } catch (OutOfMemoryError e41) {
            e = e41;
            uipun7 = uipun10;
            z7 = z10 ? 1 : 0;
            str4 = str3;
            uipun8 = uipun6;
            gsv5u5 = null;
            gsv5u2 = gsv5u5;
            if (!q04ayw.IexGxNR(uipun8, uipun7.wG8XtF != null ? z7 : z8, e1tzrty3, "GPU draw bytes", uipun7.AAWjF6fH)) {
            }
            return gsv5u2;
        }
        j = l4.longValue();
        if (yluyeVar3 != null) {
        }
        DataModel_yluye QVd7WzeM2 = q04ayw.QVd7WzeM(i5, i6, arrayList, j, UI_i9, gWVbJ);
        arrayList2 = arrayList;
        sM6IXxI = (SM6IXxI) QVd7WzeM2.ADIKda;
        GWVbJ gWVbJ42 = (GWVbJ) QVd7WzeM2.AAWjF6fH;
        int i102 = sM6IXxI.f6rOkeW;
        int i112 = sM6IXxI.whjgU;
        if (guo9vfan2.rj2oTU == null) {
        }
        wS0kg = uipun14.f6rOkeW;
        jPznM13.getClass();
        fArr2 = jPznM13.f6rOkeW;
        cGMDuv8 cgmduv82 = jPznM13.ezDzCv6;
        List list32 = cgmduv82.whjgU;
        List Wfzx5PyIL22 = vgE25n5N.Wfzx5PyIL(fArr);
        Wfzx5PyIL = vgE25n5N.Wfzx5PyIL(fArr2);
        List Wfzx5PyIL32 = vgE25n5N.Wfzx5PyIL(jPznM13.whjgU);
        float f92 = jPznM13.ul9uLJUM;
        Integer num2 = wS0kg.LyrUgTu;
        if (num2 == null) {
        }
        if (wS0kg.wZgCypW == null) {
        }
        oeH2scV0n3 = oeH2scV0n4;
        ibo9fsvb3 = ibo9fsvb2;
        gaglbut = gaglbut4;
        uipun5 = uipun14;
        jPznM14 = jPznM13;
        sM6IXxI2 = sM6IXxI;
        srdR2Jx6 = srdR2Jx63;
        list = Wfzx5PyIL;
        uipun6 = uipun13;
        arrayList3 = arrayList2;
        arrayList4 = null;
        q04ayw2 = q04ayw;
        guo9vfan3 = guo9vfan;
        z6 = Ads_z;
        PoseTrack_j7IickiQ j7iickiq32 = new PoseTrack_j7IickiQ(wS0kg, guo9vfan3, Wfzx5PyIL22, list, Wfzx5PyIL32, cgmduv82, f92, z6, i102, i112, f10, arrayList4);
        if (yluyeVar3 != null) {
        }
        long nanoTime4 = System.nanoTime();
        iBO9FsVB ibo9fsvb52 = ibo9fsvb3;
        PXmJg rGxYDgGQl2 = rGxYDgGQl(whjgU, guo9vfan, fArr, fArr2, f5, ibo9fsvb52);
        List list42 = rGxYDgGQl2.f6rOkeW;
        Map map32 = rGxYDgGQl2.whjgU;
        R6Iu8 r6Iu83 = rGxYDgGQl2.ezDzCv6;
        float f112 = rGxYDgGQl2.ul9uLJUM;
        PoseTrack_oXtxfp9 oxtxfp922 = rGxYDgGQl2.l844Z;
        final float f122 = rGxYDgGQl2.HFMOOd6dn;
        if (yluyeVar3 == null) {
        }
        long nanoTime22 = System.nanoTime();
        uIPuN uipun152 = uipun5;
        f6ohoFf = uipun152.ETXmI;
        final R6Iu8 r6Iu822 = r6Iu83;
        if (f6ohoFf == null) {
        }
        DataModel_fWKegs fwkegs22 = new DataModel_fWKegs();
        kEWwzdu = q04ayw2.VIhQS3;
        if (kEWwzdu == null) {
        }
        if (a9fVfH659 != null) {
        }
        final DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
        if (gsv5u8 == null) {
        }
        guo9vfan4 = guo9vfan;
        list2 = list42;
        ayzSnuX = null;
        List list622 = Model3D_skFP3.f6rOkeW;
        GLRender_lg0 lg0Var22 = q04ayw3.IexGxNR;
        final PoseTrack_oXtxfp9 oxtxfp9322 = oxtxfp9;
        eCWVYlLI l844Z22 = gWVbJ3.l844Z();
        GLRender_q04aYW q04ayw622 = q04ayw3;
        SLua6ZE sLua6ZE22 = new SLua6ZE(1, q04ayw622, GLRender_q04aYW.class, "ensureMatcap", "ensureMatcap(I)I", 0, 0, 27);
        yvIgG yvigg22 = q04ayw3.j8bBm6Bc;
        if (sM6IXxI2.ezDzCv6 > 0) {
        }
        float[] fArr522 = (float[]) eyVXRY2.ADIKda;
        if (ayzSnuX != null) {
        }
        if (yluyeVar3 == null) {
        }
        q04ayw4 = q04ayw3;
        yluyeVar2 = yluyeVar3;
    }

    public static boolean NypfFTf(PoseTrack_gUo9vfan guo9vfan, JPznM1 jPznM1) {
        if (!guo9vfan.ETXmI.HFMOOd6dn.f6rOkeW) {
            return false;
        }
        List<KluSSK> list = jPznM1.ezDzCv6.whjgU;
        if (list.isEmpty()) {
            return false;
        }
        for (KluSSK kluSSK : list) {
            if (EffectDef_kpF3wsvz.efpUr(kluSSK.f6rOkeW, "key") && kluSSK.ezDzCv6 > TimelineKeyframeEngine.ezDzCv6) {
                return true;
            }
        }
        return false;
    }

    public static final int UgSSdblux(int i, int i2) {
        int[] iArr = new int[1];
        GLES20.glGetVertexAttribiv(i, i2, iArr, 0);
        return iArr[0];
    }

    public static final yWXPk YjE2wtb2(GLRender_q04aYW q04ayw, List list, DataModel_EyVXRY eyVXRY, DataModel_xFIPftT xfipftt, DataModel_TXEfk3 tXEfk3, int i) {
        yWXPk efpUr = q04ayw.efpUr((gBIdZl) list.get(i), true, i == list.size() - 1);
        if (efpUr == null) {
            return null;
        }
        eyVXRY.ADIKda = efpUr;
        xfipftt.ADIKda = i;
        if (efpUr.l844Z) {
            tXEfk3.ADIKda = true;
        }
        return efpUr;
    }

    public static final int f6rOkeW(GLRender_q04aYW q04ayw, int i) {
        H2ruV h2ruV;
        int[] iArr = q04ayw.v1apS;
        int i2 = iArr[i];
        if (i2 != 0) {
            return i2;
        }
        List list = S4q1P296.f6rOkeW;
        if (i < 0 || i >= S4q1P296.f6rOkeW.size()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return 0;
        }
        int i3 = 16384;
        byte[] bArr = new byte[16384];
        for (int i4 = 0; i4 < 64; i4++) {
            int i5 = 0;
            while (i5 < 64) {
                float f = (((i4 + 0.5f) / 64.0f) * 2.0f) - 1.0f;
                int i6 = i3;
                float max = Math.max(TimelineKeyframeEngine.ezDzCv6, (0.76f * ((float) Math.sqrt(Math.max(TimelineKeyframeEngine.ezDzCv6, (1.0f - (r8 * r8)) - (f * f))))) + ((0.4f * (-((((i5 + 0.5f) / 64.0f) * 2.0f) - 1.0f))) - (f * 0.5f)));
                float f2 = 1.0f;
                float pow = (float) Math.pow(Math.max(TimelineKeyframeEngine.ezDzCv6, (r2 * 0.9f) + ((r3 * 0.25f) - (0.35f * f))), 48.0d);
                float f3 = 0.2f;
                if (i == 0) {
                    if (Math.abs(0.68f) > Float.MAX_VALUE || Math.abs(0.38f) > Float.MAX_VALUE || Math.abs(0.22f) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    float f4 = (max * 0.8f) + 0.2f;
                    float f5 = 0.68f * f4;
                    float f6 = 0.38f * f4;
                    float UI_f7 = 0.22f * f4;
                    if (Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE || Math.abs(UI_f7) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    if (Math.abs(1.0f) > Float.MAX_VALUE || Math.abs(1.0f) > Float.MAX_VALUE || Math.abs(1.0f) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    float f8 = pow * 1.0f;
                    if (Math.abs(f8) > Float.MAX_VALUE || Math.abs(f8) > Float.MAX_VALUE || Math.abs(f8) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    float Ads_f9 = f8 * 0.2f;
                    if (Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    h2ruV = new H2ruV(f5 + Ads_f9, f6 + Ads_f9, UI_f7 + Ads_f9);
                } else if (i == 1) {
                    float max2 = (Math.max(TimelineKeyframeEngine.ezDzCv6, 1.0f - (Math.abs(f + 0.25f) * 7.0f)) * 0.8f) + 0.12f + pow;
                    if (max2 > 1.0f) {
                        max2 = 1.0f;
                    }
                    h2ruV = new H2ruV(max2, max2, max2);
                } else if (i != 2) {
                    if (Math.abs(1.0f) > Float.MAX_VALUE || Math.abs(0.75f) > Float.MAX_VALUE || Math.abs(0.32f) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    if (max > 0.65f) {
                        f3 = 0.95f;
                    } else if (max > 0.3f) {
                        f3 = 0.55f;
                    }
                    h2ruV = new H2ruV(1.0f * f3, 0.75f * f3, 0.32f * f3);
                } else {
                    if (Math.abs(0.12f) > Float.MAX_VALUE || Math.abs(0.65f) > Float.MAX_VALUE || Math.abs(0.32f) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    float f10 = (max * 0.8f) + 0.2f;
                    float f11 = 0.12f * f10;
                    float f12 = 0.65f * f10;
                    float f13 = 0.32f * f10;
                    if (Math.abs(f11) > Float.MAX_VALUE || Math.abs(f12) > Float.MAX_VALUE || Math.abs(f13) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    if (Math.abs(1.0f) > Float.MAX_VALUE || Math.abs(1.0f) > Float.MAX_VALUE || Math.abs(1.0f) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    float f14 = pow * 1.0f;
                    if (Math.abs(f14) > Float.MAX_VALUE || Math.abs(f14) > Float.MAX_VALUE || Math.abs(f14) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    float f15 = f14 * 0.6f;
                    if (Math.abs(f15) > Float.MAX_VALUE || Math.abs(f15) > Float.MAX_VALUE || Math.abs(f15) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Nonfinite model vector");
                        return 0;
                    }
                    h2ruV = new H2ruV(f11 + f15, f12 + f15, f13 + f15);
                }
                int ul9uLJUM = lwH0w.ul9uLJUM(i4, 64, i5, 4);
                int i7 = 0;
                for (Object obj : oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV.f6rOkeW), Float.valueOf(h2ruV.whjgU), Float.valueOf(h2ruV.ezDzCv6))) {
                    int Ads_i8 = i7 + 1;
                    if (i7 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    bArr[i7 + ul9uLJUM] = (byte) ((EffectDef_p54LN8d.j8bBm6Bc(((Number) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, r14) * 255.0f) + 0.5f);
                    i7 = Ads_i8;
                    f2 = f2;
                }
                bArr[ul9uLJUM + 3] = -1;
                i5++;
                i3 = i6;
            }
        }
        int UI_i9 = i3;
        new lSDO98(bArr, 64, 64);
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        int i10 = iArr2[0];
        try {
            GLES20.glBindTexture(3553, i10);
            ByteBuffer put = ByteBuffer.allocateDirect(UI_i9).put(bArr);
            put.position(0);
            GLES20.glTexImage2D(3553, 0, 6408, 64, 64, 0, 6408, 5121, put);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            if (GLES20.glGetError() != 0) {
                throw new IllegalStateException("Matcap upload failed");
            }
            iArr[i] = i10;
            return i10;
        } catch (Throwable th) {
            GLES20.glDeleteTextures(1, new int[]{i10}, 0);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jFnKp(GLRender_q04aYW q04ayw, bRV89UL brv89ul, eCWVYlLI ecwvylli, float[] fArr, JPznM1 jPznM1, boolean Ads_z, boolean z2, boolean z3, Map map, AyzSnuX ayzSnuX, float[] fArr2, float[] fArr3, DataModel_yluye yluyeVar, boolean Ads_z4, int i) {
        yvIgG yvigg;
        Nt31MBi nt31MBi;
        iBO9FsVB ibo9fsvb;
        M6ZM7EjC m6ZM7EjC;
        AyzSnuX ayzSnuX2 = (i & 256) != 0 ? null : ayzSnuX;
        float[] fArr4 = (i & 512) != 0 ? null : fArr2;
        float[] fArr5 = (i & 1024) != 0 ? null : fArr3;
        DataModel_yluye yluyeVar2 = (i & 2048) != 0 ? null : yluyeVar;
        boolean z5 = (i & 4096) != 0 ? false : Ads_z4;
        q04ayw.getClass();
        daMj3 damj3 = brv89ul.whjgU;
        float[] fArr6 = fArr5;
        ArrayList arrayList = damj3.l844Z;
        PXmJg pXmJg = brv89ul.ezDzCv6;
        A9fVfH659 a9fVfH659 = jPznM1.UgSSdblux;
        q04ayw.rj2oTU.AAWjF6fH(arrayList, q04ayw.ADIKda(arrayList, map));
        List list = Model3D_skFP3.f6rOkeW;
        float[] fArr7 = fArr4;
        GLRender_lg0 lg0Var = q04ayw.IexGxNR;
        R6Iu8 r6Iu8 = pXmJg.ezDzCv6;
        SLua6ZE sLua6ZE = new SLua6ZE(1, q04ayw, GLRender_q04aYW.class, "ensureMatcap", "ensureMatcap(I)I", 0, 0, 29);
        yvIgG yvigg2 = q04ayw.j8bBm6Bc;
        Nt31MBi nt31MBi2 = pXmJg.ADIKda;
        iBO9FsVB ibo9fsvb2 = pXmJg.pCMOplmOO;
        float f = pXmJg.HFMOOd6dn;
        Map map2 = pXmJg.whjgU;
        float[] fArr8 = (fArr6 == null || ayzSnuX2 == null) ? null : fArr6;
        float[] fArr9 = (fArr7 == null || ayzSnuX2 == null) ? null : fArr7;
        float f2 = brv89ul.f6rOkeW.ezDzCv6;
        if (yluyeVar2 != null) {
            yvigg = yvigg2;
            nt31MBi = nt31MBi2;
            ibo9fsvb = ibo9fsvb2;
            m6ZM7EjC = new M6ZM7EjC(20, q04ayw, (float[]) yluyeVar2.ADIKda, (float[]) yluyeVar2.AAWjF6fH);
        } else {
            yvigg = yvigg2;
            nt31MBi = nt31MBi2;
            ibo9fsvb = ibo9fsvb2;
            m6ZM7EjC = null;
        }
        yvIgG yvigg3 = yvigg;
        Model3D_skFP3.f6rOkeW(lg0Var, arrayList, ecwvylli, fArr, jPznM1, r6Iu8, Ads_z, new QdmiphM(q04ayw, pXmJg, a9fVfH659, ayzSnuX2, yluyeVar2, 10), sLua6ZE, yvigg3, nt31MBi, ibo9fsvb, f, Boolean.valueOf(z3), null, null, new pVwZaQTG3(z5, a9fVfH659, q04ayw, damj3, pXmJg, fArr, jPznM1, brv89ul, 2), map2, ayzSnuX2, fArr8, fArr9, null, z2, f2, m6ZM7EjC, new GLRender_p0i3W26S(22, pXmJg, q04ayw, damj3), 8634368);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02e4  */
    /* JADX WARN: Type inference failed for: r2v1, types: [R6Iu8] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PXmJg rGxYDgGQl(daMj3 damj3, PoseTrack_gUo9vfan guo9vfan, float[] fArr, float[] fArr2, Float f, iBO9FsVB ibo9fsvb) {
        qkDvyY qkdvyy;
        LinkedHashMap linkedHashMap;
        R7ZJN r7zjn;
        ?? r4;
        BNCXrIt bNCXrIt;
        x2H0KUDb1 x2h0kudb1;
        List list;
        x2H0KUDb1 x2h0kudb12;
        R6Iu8 r6Iu8;
        Nt31MBi nt31MBi;
        LinkedHashMap linkedHashMap2;
        iBO9FsVB ibo9fsvb2;
        float f2;
        Object obj;
        R7ZJN r7zjn2;
        Object obj2;
        uIPuN uipun = damj3.ezDzCv6;
        List<tCjCjJDw9> list2 = damj3.ul9uLJUM;
        PoseTrack_gUo9vfan guo9vfan2 = damj3.whjgU;
        List list3 = guo9vfan2.VqSO4Lt;
        HsZSY hsZSY = guo9vfan2.qLct9R1Ik;
        List list4 = uipun.UgSSdblux;
        List list5 = guo9vfan.ADIKda;
        vIMA6 vima6 = guo9vfan.v1apS;
        if (!EffectDef_kpF3wsvz.efpUr(list4, list5)) {
            int i = BTBzqpI.f6rOkeW;
            list2.getClass();
            list5.getClass();
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list5, 10));
            if (ABtCvv < 16) {
                ABtCvv = 16;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(ABtCvv);
            for (Object obj3 : list5) {
                linkedHashMap3.put(((kwxop) obj3).f6rOkeW, obj3);
            }
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
            for (tCjCjJDw9 tcjcjjdw9 : list2) {
                kwxop kwxopVar = (kwxop) P70L5.EdgpIq(tcjcjjdw9.ul9uLJUM.f6rOkeW, linkedHashMap3);
                if (kwxopVar != tcjcjjdw9.ul9uLJUM) {
                    tcjcjjdw9 = tCjCjJDw9.f6rOkeW(tcjcjjdw9, kwxopVar);
                }
                arrayList.add(tcjcjjdw9);
            }
            uipun.HFMOOd6dn = arrayList;
            uipun.UgSSdblux = list5;
        }
        if (vima6 == null || (qkdvyy = vima6.wZgCypW) == null || !qkdvyy.whjgU.equals("relief")) {
            qkdvyy = null;
        }
        List<tCjCjJDw9> list6 = uipun.HFMOOd6dn;
        if (qkdvyy != null) {
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list6, 10));
            for (tCjCjJDw9 tcjcjjdw92 : list6) {
                kwxop kwxopVar2 = tcjcjjdw92.ul9uLJUM;
                arrayList2.add(tCjCjJDw9.f6rOkeW(tcjcjjdw92, kwxop.f6rOkeW(kwxopVar2, null, null, null, H6OWkXZ5h.u7AVZt5("_photoReliefStrength", Float.valueOf(qkdvyy.ul9uLJUM), kwxopVar2.ul9uLJUM), null, null, false, Token.CASE)));
            }
            list6 = arrayList2;
        }
        faUi95Od faui95od = uipun.wG8XtF;
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        if (faui95od != null) {
            Integer num = hsZSY.f6rOkeW;
            if (num != null) {
                int intValue = num.intValue();
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (((R7ZJN) obj2).f6rOkeW == intValue) {
                        break;
                    }
                }
                r7zjn2 = (R7ZJN) obj2;
            } else {
                r7zjn2 = null;
            }
            linkedHashMap = faui95od.whjgU((r7zjn2 == null || guo9vfan.O6GpiiET != null) ? null : f, guo9vfan.LjzdkTaiR);
            Map map = faui95od.ezDzCv6;
            if (!map.isEmpty()) {
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(P70L5.ABtCvv(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    String str = (String) entry.getKey();
                    float floatValue = ((Number) entry.getValue()).floatValue();
                    Float f4 = (Float) map.get(str);
                    linkedHashMap4.put(key, Float.valueOf(floatValue - (f4 != null ? f4.floatValue() : 0.0f)));
                }
                linkedHashMap = linkedHashMap4;
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null && !uipun.YjE2wtb2 && (list6 == null || !list6.isEmpty())) {
            Iterator it2 = list6.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                nYA1WYP nya1wyp = ((tCjCjJDw9) it2.next()).AAWjF6fH;
                if (nya1wyp != null) {
                    List list7 = nya1wyp.UgSSdblux;
                    int i2 = 0;
                    if (!list7.isEmpty()) {
                        Iterator it3 = list7.iterator();
                        while (it3.hasNext()) {
                            if (!EffectDef_kpF3wsvz.u7AVZt5((Float) linkedHashMap.get((String) it3.next()), TimelineKeyframeEngine.ezDzCv6) && (i2 = i2 + 1) < 0) {
                                oq9Xze3p.VIhQS3();
                                throw null;
                            }
                        }
                    }
                    if (i2 > 8) {
                        uipun.YjE2wtb2 = true;
                        break;
                    }
                }
            }
        }
        R6Iu8 r6Iu82 = uipun.pCMOplmOO;
        if (r6Iu82 == null) {
            r6Iu82 = new R6Iu8(list2.size());
            uipun.pCMOplmOO = r6Iu82;
        }
        ?? r2 = r6Iu82;
        Integer num2 = hsZSY.f6rOkeW;
        if (num2 != null) {
            int intValue2 = num2.intValue();
            Iterator it4 = list3.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it4.next();
                if (((R7ZJN) obj).f6rOkeW == intValue2) {
                    break;
                }
            }
            r7zjn = (R7ZJN) obj;
        } else {
            r7zjn = null;
        }
        float floatValue2 = (r7zjn == null || f == null) ? guo9vfan2.LyrUgTu.whjgU : f.floatValue();
        PoseTrack_oXtxfp9 AAWjF6fH = QZ1oqTZB.AAWjF6fH(guo9vfan);
        if (uipun.ETXmI != null) {
            BeCsUfuE(uipun, floatValue2, AAWjF6fH);
            uipun.u7AVZt5 = JDp16(uipun, guo9vfan);
        }
        if (uipun.ETXmI != null && (list6 == null || !list6.isEmpty())) {
            Iterator it5 = list6.iterator();
            while (it5.hasNext()) {
                if (EffectDef_kpF3wsvz.efpUr(((tCjCjJDw9) it5.next()).ul9uLJUM.UgSSdblux, "BLEND")) {
                    if (!EffectDef_kpF3wsvz.u7AVZt5(uipun.nccOKIk2y, floatValue2) || !EffectDef_kpF3wsvz.efpUr(uipun.efpUr, AAWjF6fH)) {
                        List<QdZT73> list8 = uipun.v1apS;
                        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list8, 10));
                        for (QdZT73 qdZT73 : list8) {
                            float[] fArr3 = uipun.O6GpiiET;
                            if (fArr3 == null) {
                                Analytics_hLre3N.wZgCypW("Required value was null.");
                                return null;
                            }
                            arrayList3.add(qdZT73.f6rOkeW(fArr3));
                        }
                        uipun.LjzdkTaiR = arrayList3;
                        uipun.nccOKIk2y = Float.valueOf(floatValue2);
                        uipun.efpUr = AAWjF6fH;
                    }
                    List list9 = uipun.LjzdkTaiR;
                    r4 = new ArrayList(vughN.nRQYckxJL(list9, 10));
                    Iterator it6 = list9.iterator();
                    while (it6.hasNext()) {
                        r4.add(((x2H0KUDb1) it6.next()).whjgU());
                    }
                    PoseTrack_WS0kg wS0kg = uipun.f6rOkeW;
                    bNCXrIt = wS0kg.wZgCypW;
                    if (bNCXrIt == null) {
                        float f5 = bNCXrIt.HFMOOd6dn;
                        BNCXrIt bNCXrIt2 = guo9vfan.rj2oTU;
                        if (bNCXrIt2 != null) {
                            List list10 = Model3D_kWqxv.f6rOkeW;
                            f2 = EffectDef_p54LN8d.j8bBm6Bc(bNCXrIt2.HFMOOd6dn, bNCXrIt2.pCMOplmOO * 2.0f * bNCXrIt2.UgSSdblux, 4000.0f);
                        } else {
                            f2 = f5;
                        }
                        f3 = (f2 - f5) / 2.0f;
                    } else {
                        vIMA6 vima62 = wS0kg.qLct9R1Ik;
                        if (vima62 != null) {
                            float f6 = vima62.l844Z;
                            float UI_f7 = vima62.ul9uLJUM;
                            f3 = ((vima6 != null ? Math.max(vima6.ul9uLJUM, vima6.l844Z * 2.0f) : Math.max(UI_f7, f6 * 2.0f)) - Math.max(UI_f7, f6 * 2.0f)) / 2.0f;
                        }
                    }
                    List list11 = list6;
                    float f8 = f3;
                    r2.UgSSdblux(list11, r4, fArr, ibo9fsvb, fArr2, f8);
                    F6ohoFf f6ohoFf = uipun.ETXmI;
                    Nt31MBi nt31MBi2 = f6ohoFf == null ? new Nt31MBi(uipun.LyrUgTu, ((int[]) f6ohoFf.f6rOkeW.K9OlLG).length, uipun.qLct9R1Ik) : null;
                    List list12 = r4;
                    float Ads_f9 = floatValue2;
                    x2h0kudb1 = uipun.u7AVZt5;
                    if (x2h0kudb1 == null) {
                        x2h0kudb12 = ibo9fsvb != null ? ibo9fsvb.whjgU : null;
                        if (x2h0kudb12 != null) {
                            list = list11;
                            nt31MBi = nt31MBi2;
                            r6Iu8 = r2;
                            ibo9fsvb2 = ibo9fsvb;
                            linkedHashMap2 = linkedHashMap;
                            return new PXmJg(list, linkedHashMap2, r6Iu8, Ads_f9, AAWjF6fH, list12, f8, ibo9fsvb2, nt31MBi, x2h0kudb12);
                        }
                        x2h0kudb1 = guo9vfan.ul9uLJUM;
                    }
                    list = list11;
                    x2h0kudb12 = x2h0kudb1;
                    r6Iu8 = r2;
                    nt31MBi = nt31MBi2;
                    linkedHashMap2 = linkedHashMap;
                    ibo9fsvb2 = ibo9fsvb;
                    return new PXmJg(list, linkedHashMap2, r6Iu8, Ads_f9, AAWjF6fH, list12, f8, ibo9fsvb2, nt31MBi, x2h0kudb12);
                }
            }
        }
        r4 = uipun.ADIKda;
        PoseTrack_WS0kg wS0kg2 = uipun.f6rOkeW;
        bNCXrIt = wS0kg2.wZgCypW;
        if (bNCXrIt == null) {
        }
        List list112 = list6;
        float f82 = f3;
        r2.UgSSdblux(list112, r4, fArr, ibo9fsvb, fArr2, f82);
        F6ohoFf f6ohoFf2 = uipun.ETXmI;
        if (f6ohoFf2 == null) {
        }
        List list122 = r4;
        float f92 = floatValue2;
        x2h0kudb1 = uipun.u7AVZt5;
        if (x2h0kudb1 == null) {
        }
        list = list112;
        x2h0kudb12 = x2h0kudb1;
        r6Iu8 = r2;
        nt31MBi = nt31MBi2;
        linkedHashMap2 = linkedHashMap;
        ibo9fsvb2 = ibo9fsvb;
        return new PXmJg(list, linkedHashMap2, r6Iu8, f92, AAWjF6fH, list122, f82, ibo9fsvb2, nt31MBi, x2h0kudb12);
    }

    public static long udFZ2CUi(uIPuN uipun, float f, PoseTrack_oXtxfp9 oxtxfp9) {
        if (EffectDef_kpF3wsvz.u7AVZt5(uipun.K9OlLG, f) && EffectDef_kpF3wsvz.efpUr(uipun.VqSO4Lt, oxtxfp9)) {
            return 0L;
        }
        long nanoTime = System.nanoTime();
        F6ohoFf f6ohoFf = uipun.ETXmI;
        if (f6ohoFf == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return 0L;
        }
        FloatBuffer floatBuffer = uipun.wZgCypW;
        if (floatBuffer == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return 0L;
        }
        floatBuffer.position(0);
        BeCsUfuE(uipun, f, oxtxfp9);
        float[] fArr = uipun.O6GpiiET;
        if (fArr == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return 0L;
        }
        floatBuffer.put(fArr).position(0);
        GLES20.glActiveTexture(33990);
        GLES20.glBindTexture(3553, uipun.LyrUgTu);
        int length = ((int[]) f6ohoFf.f6rOkeW.K9OlLG).length;
        int i = uipun.qLct9R1Ik;
        GLES20.glTexSubImage2D(3553, 0, 0, 0, i * 4, ((length + i) - 1) / i, 6408, 5126, floatBuffer);
        if (GLES20.glGetError() != 0) {
            Analytics_xd5R7wH.UgSSdblux("Joint palette upload failed");
            return 0L;
        }
        uipun.K9OlLG = Float.valueOf(f);
        uipun.VqSO4Lt = oxtxfp9;
        return (System.nanoTime() - nanoTime) / 1000;
    }

    public static /* synthetic */ ArrayList ul9uLJUM(GLRender_q04aYW q04ayw, Map map) {
        return q04ayw.ezDzCv6(map, false, false);
    }

    public static final yWXPk wDcZsq(DataModel_xFIPftT xfipftt, List list, GLRender_q04aYW q04ayw, yWXPk ywxpk) {
        return (xfipftt.ADIKda == list.size() - 1 || !((gBIdZl) list.get(xfipftt.ADIKda)).QVd7WzeM) ? ywxpk : q04ayw.efpUr((gBIdZl) BVWVeKmIb.Kw4VCW3(list), true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    public static final void wG8XtF(ArrayList arrayList, DataModel_EyVXRY eyVXRY, A9fVfH659[] a9fVfH659Arr, GLRender_q04aYW q04ayw, KEWwzdu kEWwzdu, ArrayList arrayList2, gBIdZl gbidzl, DataModel_TXEfk3 tXEfk3, GWVbJ gWVbJ, DataModel_TXEfk3 tXEfk32, SM6IXxI sM6IXxI, DataModel_EyVXRY eyVXRY2, float[] fArr, int i) {
        boolean Ads_z;
        ?? r25;
        AyzSnuX ayzSnuX;
        bRV89UL brv89ul = (bRV89UL) arrayList.get(i);
        eyVXRY.ADIKda = brv89ul;
        A9fVfH659 a9fVfH659 = a9fVfH659Arr[i];
        int i2 = 1;
        if (a9fVfH659 == null) {
            Map map = gbidzl.ADIKda;
            GLRender_GAGLBUT gaglbut = q04ayw.nxY6Wnl;
            if (kEWwzdu != null) {
                PoseTrack_gUo9vfan f6rOkeW = brv89ul.f6rOkeW();
                JPznM1 jPznM1 = brv89ul.whjgU.UgSSdblux;
                if (NypfFTf(f6rOkeW, jPznM1)) {
                    cGMDuv8 cgmduv8 = jPznM1.ezDzCv6;
                    float[] fArr2 = jPznM1.f6rOkeW;
                    cGMDuv8 cgmduv82 = jPznM1.ezDzCv6;
                    Iterator it = cgmduv8.whjgU.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        } else if (EffectDef_kpF3wsvz.efpUr(((KluSSK) it.next()).f6rOkeW, "key")) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    int i4 = i3;
                    w3fDSVV w3fdsvv = cgmduv82.ul9uLJUM;
                    if (w3fdsvv == null) {
                        w3fdsvv = brv89ul.f6rOkeW().ETXmI.HFMOOd6dn;
                    }
                    float[] u7AVZt5 = Timeline_xc1.u7AVZt5(brv89ul.ezDzCv6.AAWjF6fH, fArr2, ((KluSSK) cgmduv82.whjgU.get(i4)).whjgU, w3fdsvv);
                    r25 = 0;
                    Graphics_k91.RJNeFuOXC(q04ayw.rj2oTU, arrayList2, 1, new A6KEFT(q04ayw, kEWwzdu, i2));
                    int i5 = gaglbut.ul9uLJUM;
                    int i6 = gaglbut.l844Z;
                    int i7 = gaglbut.UgSSdblux;
                    int Ads_i8 = gaglbut.HFMOOd6dn;
                    Ads_z = true;
                    q04ayw.HyZdy(brv89ul, new eCWVYlLI(i5, i6, i7, Ads_i8, Ads_i8), DepthMeshTextureRenderer.BeCsUfuE(u7AVZt5, fArr2), true, bZnQgG, map, new fhVIOSq(brv89ul, q04ayw, 1), null, brv89ul.f6rOkeW.ezDzCv6);
                    a9fVfH659 = new A9fVfH659(gaglbut.l844Z, u7AVZt5, kEWwzdu.f6rOkeW, gaglbut.whjgU, w3fdsvv, i4);
                }
            }
            Ads_z = true;
            r25 = 0;
            a9fVfH659 = null;
        } else {
            Ads_z = true;
            r25 = 0;
        }
        A9fVfH659 a9fVfH6592 = a9fVfH659;
        TeyuR teyuR = brv89ul.f6rOkeW;
        DPBdyMu dPBdyMu = teyuR.whjgU;
        daMj3 damj3 = brv89ul.whjgU;
        brv89ul.l844Z(teyuR.whjgU.whjgU, damj3.UgSSdblux.f6rOkeW);
        if (tXEfk3.ADIKda && EffectDef_uz.UhKhm3qDn(brv89ul.f6rOkeW())) {
            ayzSnuX = new AyzSnuX(brv89ul.f6rOkeW().ETXmI.AAWjF6fH.whjgU, q04ayw.NypfFTf.HFMOOd6dn[r25], brv89ul.ezDzCv6.ADIKda != null ? 9 : 6);
        } else {
            ayzSnuX = null;
        }
        jFnKp(q04ayw, brv89ul, gWVbJ.l844Z(), dPBdyMu.whjgU, JPznM1.f6rOkeW(damj3.UgSSdblux, null, null, null, TimelineKeyframeEngine.ezDzCv6, null, a9fVfH6592, 31), dPBdyMu.ul9uLJUM, !tXEfk32.ADIKda, sM6IXxI.ezDzCv6 > 0 ? Ads_z : r25, gbidzl.ADIKda, ayzSnuX, (float[]) eyVXRY2.ADIKda, fArr, null, brv89ul.HFMOOd6dn, 2048);
        eyVXRY.ADIKda = null;
        tXEfk32.ADIKda = true;
    }

    public final LinkedHashMap ADIKda(ArrayList arrayList, Map map) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((tSE6O) obj).whjgU == 0) {
                arrayList2.add(obj);
            }
        }
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList2, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            tSE6O tse6o = (tSE6O) obj2;
            Integer valueOf = Integer.valueOf(tse6o.f6rOkeW);
            Object obj3 = (Buffer) map.get(Integer.valueOf(tse6o.f6rOkeW));
            if (obj3 == null) {
                obj3 = this.krCyMP;
            }
            linkedHashMap.put(valueOf, obj3);
        }
        return linkedHashMap;
    }

    public final void HyZdy(bRV89UL brv89ul, eCWVYlLI ecwvylli, float[] fArr, boolean Ads_z, float[] fArr2, Map map, dLG4I dlg4i, M6ZM7EjC m6ZM7EjC, float f) {
        daMj3 damj3 = brv89ul.whjgU;
        PXmJg pXmJg = brv89ul.ezDzCv6;
        DPBdyMu dPBdyMu = brv89ul.f6rOkeW.whjgU;
        brv89ul.l844Z(dPBdyMu.whjgU, damj3.UgSSdblux.f6rOkeW);
        ArrayList arrayList = damj3.l844Z;
        this.rj2oTU.AAWjF6fH(arrayList, ADIKda(arrayList, map));
        Graphics_yhKfRoIU.j8bBm6Bc(this.rj2oTU, arrayList, ecwvylli, fArr, damj3.UgSSdblux, pXmJg.ezDzCv6, dPBdyMu.ul9uLJUM, dlg4i, pXmJg.ADIKda, pXmJg.pCMOplmOO, pXmJg.HFMOOd6dn, pXmJg.whjgU, Ads_z, fArr2, m6ZM7EjC, f, new Billing_d7QC5z58(pXmJg, this, damj3, 18));
    }

    public final boolean IexGxNR(uIPuN uipun, boolean Ads_z, e1tzrtY e1tzrty, String str, long j) {
        if (!Ads_z || uipun.wDcZsq) {
            return false;
        }
        uipun.wDcZsq = true;
        v1apS(uipun);
        PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
        PoseTrack_enhMgvW.f6rOkeW();
        O9qLqebju.f6rOkeW.whjgU(uipun.whjgU, new VJErO4(e1tzrty, str, j, (this.LyrUgTu * 3) / 4));
        for (int i = 0; i < 16; i++) {
            GLES20.glGetError();
        }
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        uipun.ul9uLJUM = EffectDef_kpF3wsvz.udFZ2CUi(this.wZgCypW, null, null, new Graphics_lwI86kj(uipun, Math.min(2048, iArr[0]), this, null), 3);
        this.ADIKda.f6rOkeW();
        return true;
    }

    public final KEWwzdu LyrUgTu(ArrayList arrayList) {
        Graphics_k91.RJNeFuOXC(this.rj2oTU, arrayList, 1, new GLRender_UDlHfB1nZ(this, 1));
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        try {
            KEWwzdu A05T2PMh = EffectDef_AzTh91e.A05T2PMh(this.LyrUgTu, iArr[0], this.nxY6Wnl.whjgU);
            this.w1oFEcp8.whjgU();
            return A05T2PMh;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final void Nz1TwXGk() {
        NUDm3ByB nUDm3ByB = this.VqSO4Lt;
        Collection whjgU = nUDm3ByB.whjgU();
        ArrayList arrayList = new ArrayList();
        for (Object obj : whjgU) {
            if (((uIPuN) obj).QVd7WzeM) {
                arrayList.add(obj);
            }
        }
        Iterator it = BVWVeKmIb.ChGta(arrayList).iterator();
        while (it.hasNext()) {
            uIPuN uipun = (uIPuN) nUDm3ByB.f6rOkeW.remove(((uIPuN) it.next()).f6rOkeW);
            if (uipun != null) {
                O6GpiiET(uipun);
            }
        }
        this.QsFrG = null;
    }

    public final void O6GpiiET(uIPuN uipun) {
        uipun.ezDzCv6.K9OlLG();
        gmEdy1 gmedy1 = uipun.ul9uLJUM;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        v1apS(uipun);
    }

    public final DataModel_yluye QVd7WzeM(int i, int i2, ArrayList arrayList, long j, int i3, GWVbJ gWVbJ) {
        GLRender_lg0 lg0Var;
        SM6IXxI udFZ2CUi;
        GLRender_lg0 lg0Var2;
        GWVbJ gWVbJ2;
        Integer num = this.oi1me3gJ;
        GLRender_lg0 lg0Var3 = this.IexGxNR;
        if (num == null) {
            Integer num2 = (Integer) BVWVeKmIb.DVehOvVpO((List) ((xTCUf4aI) lg0Var3.yzolvGg).getValue());
            this.oi1me3gJ = Integer.valueOf(num2 != null ? num2.intValue() : 0);
        }
        while (true) {
            Integer num3 = this.oi1me3gJ;
            num3.getClass();
            int intValue = num3.intValue();
            boolean Ads_z = this.tGbU5au;
            List list = (List) ((xTCUf4aI) lg0Var3.yzolvGg).getValue();
            list.getClass();
            if (i3 == 0) {
                udFZ2CUi = EffectDef_dw.udFZ2CUi(i, i2, j, intValue, Ads_z, list);
                lg0Var = lg0Var3;
            } else {
                long j2 = (6 * j) / (i3 + 6);
                if (j2 < 24) {
                    j2 = 24;
                }
                DataModel_yluye VIhQS3 = EffectDef_AzTh91e.VIhQS3(j2, i, i2);
                int intValue2 = ((Number) VIhQS3.ADIKda).intValue();
                int intValue3 = ((Number) VIhQS3.AAWjF6fH).intValue();
                lg0Var = lg0Var3;
                udFZ2CUi = EffectDef_dw.udFZ2CUi(intValue2, intValue3, j - (((intValue2 * intValue3) * i3) * 4), intValue, Ads_z, list);
            }
            SM6IXxI sM6IXxI = udFZ2CUi;
            int i4 = sM6IXxI.ezDzCv6;
            y7TgmE y7tgme = this.BeCsUfuE;
            if (gWVbJ == null) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) y7tgme.ezDzCv6;
                s2M3Pjp s2m3pjp = (s2M3Pjp) linkedHashMap.remove(sM6IXxI);
                if (s2m3pjp != null) {
                    linkedHashMap.put(sM6IXxI, s2m3pjp);
                    s2m3pjp.whjgU.whjgU();
                    gWVbJ2 = s2m3pjp.f6rOkeW;
                } else {
                    gWVbJ2 = null;
                }
                if (gWVbJ2 != null) {
                    return new DataModel_yluye(sM6IXxI, gWVbJ2);
                }
            } else if (EffectDef_kpF3wsvz.efpUr(gWVbJ.ezDzCv6, sM6IXxI)) {
                return new DataModel_yluye(sM6IXxI, gWVbJ);
            }
            try {
                lg0Var2 = lg0Var;
            } catch (Throwable th) {
                th = th;
                lg0Var2 = lg0Var;
            }
            try {
                GWVbJ gWVbJ3 = (GWVbJ) Graphics_k91.RJNeFuOXC(lg0Var2, BVWVeKmIb.tDwmhV29(arrayList, 5), 1, new GLRender_p0i3W26S(20, gWVbJ, this, sM6IXxI));
                if (gWVbJ == null && !EffectDef_kpF3wsvz.efpUr(this.M2b6zB, sM6IXxI)) {
                    this.M2b6zB = sM6IXxI;
                    ((LinkedHashMap) y7tgme.ezDzCv6).size();
                }
                return new DataModel_yluye(sM6IXxI, gWVbJ3);
            } catch (Throwable th2) {
                th = th2;
                if (!(th instanceof Exception) && !(th instanceof OutOfMemoryError)) {
                    throw th;
                }
                if (i4 == 0 && !sM6IXxI.ul9uLJUM) {
                    throw th;
                }
                for (int i5 = 0; i5 < 16 && GLES20.glGetError() != 0; i5++) {
                }
                if (i4 > 0) {
                    this.oi1me3gJ = Integer.valueOf(i4 - 1);
                } else {
                    this.tGbU5au = false;
                }
                lg0Var3 = lg0Var2;
            }
            lg0Var3 = lg0Var2;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.kYyJL6z) {
            return;
        }
        this.kYyJL6z = true;
        EffectDef_VVuLd.pCMOplmOO(this.wZgCypW, null);
        HashMap hashMap = (HashMap) this.K9OlLG.ETXmI;
        Collection values = hashMap.values();
        values.getClass();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            GLRender_lv1.JDp16((hCqrQxGr) it.next());
        }
        hashMap.clear();
        NUDm3ByB nUDm3ByB = this.VqSO4Lt;
        Iterator it2 = nUDm3ByB.whjgU().iterator();
        while (it2.hasNext()) {
            O6GpiiET((uIPuN) it2.next());
        }
        nUDm3ByB.f6rOkeW.clear();
        this.BeCsUfuE.ezDzCv6();
        this.nccOKIk2y = null;
        this.jFnKp.whjgU();
        this.nxY6Wnl.f6rOkeW();
        WorkMgr_w0 w0Var = this.vnhhF08tq;
        edw6U7 edw6u7 = (edw6U7) w0Var.ETXmI;
        if (edw6u7 != null) {
            GLES20.glDeleteProgram(edw6u7.f6rOkeW);
        }
        int i = w0Var.AAWjF6fH;
        if (i != 0) {
            GLES20.glDeleteBuffers(1, new int[]{i}, 0);
        }
        w0Var.ETXmI = null;
        w0Var.AAWjF6fH = 0;
        this.NypfFTf.whjgU();
        GLRender_lg0 lg0Var = this.IexGxNR;
        int i2 = lg0Var.AAWjF6fH;
        if (i2 != 0) {
            GLES20.glDeleteProgram(i2);
        }
        lg0Var.AAWjF6fH = 0;
        ((HashMap) lg0Var.ETXmI).clear();
        UI_un0 un0Var = this.DeqBrqJkz;
        un0Var.ETXmI = null;
        ((WorkMgr_w0) un0Var.QVd7WzeM).HFMOOd6dn();
        GLRender_y6W7x y6w7x = this.HyZdy;
        int i3 = y6w7x.QVd7WzeM;
        if (i3 != 0) {
            GLES20.glDeleteProgram(i3);
        }
        y6w7x.QVd7WzeM = 0;
        ((HashMap) y6w7x.yzolvGg).clear();
        HashMap hashMap2 = this.rGxYDgGQl;
        Collection values2 = hashMap2.values();
        values2.getClass();
        Iterator it3 = values2.iterator();
        while (it3.hasNext()) {
            GLES20.glDeleteProgram(((edw6U7) it3.next()).f6rOkeW);
        }
        HashMap hashMap3 = this.O6GpiiET;
        Collection values3 = hashMap3.values();
        values3.getClass();
        Iterator it4 = values3.iterator();
        while (it4.hasNext()) {
            GLES20.glDeleteProgram(((edw6U7) it4.next()).f6rOkeW);
        }
        GLRender_HBgMvx hBgMvx = this.nRQYckxJL;
        hBgMvx.ADIKda = null;
        HashMap hashMap4 = hBgMvx.l844Z;
        hBgMvx.AAWjF6fH = null;
        hBgMvx.HFMOOd6dn.HFMOOd6dn();
        hBgMvx.pCMOplmOO.HFMOOd6dn();
        ArrayList krCyMP = vgE25n5N.krCyMP(new Xj59WMR[]{hBgMvx.whjgU, hBgMvx.ezDzCv6, hBgMvx.ul9uLJUM});
        int size = krCyMP.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = krCyMP.get(i4);
            i4++;
            GLES20.glDeleteProgram(((Xj59WMR) obj).f6rOkeW);
        }
        Collection values4 = hashMap4.values();
        values4.getClass();
        Iterator it5 = values4.iterator();
        while (it5.hasNext()) {
            GLES20.glDeleteProgram(((edw6U7) it5.next()).f6rOkeW);
        }
        int i5 = hBgMvx.UgSSdblux;
        if (i5 != 0) {
            GLES20.glDeleteBuffers(1, new int[]{i5}, 0);
        }
        hBgMvx.whjgU = null;
        hBgMvx.ezDzCv6 = null;
        hBgMvx.ul9uLJUM = null;
        hashMap4.clear();
        hBgMvx.UgSSdblux = 0;
        HashMap hashMap5 = this.udFZ2CUi.f6rOkeW;
        Collection values5 = hashMap5.values();
        values5.getClass();
        Iterator it6 = values5.iterator();
        while (it6.hasNext()) {
            GLES20.glDeleteProgram(((edw6U7) it6.next()).f6rOkeW);
        }
        hashMap5.clear();
        hashMap2.clear();
        hashMap3.clear();
        int[] iArr = this.v1apS;
        GLES20.glDeleteTextures(iArr.length, iArr, 0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:(30:(4:840|(2:841|(2:843|(1:846)(1:845))(2:851|852))|847|(119:849|850|(1:839)(4:64|65|66|(114:68|(1:70)(1:834)|(2:72|73)(2:832|833)|74|(7:75|(4:77|78|(2:80|81)(1:83)|82)(1:95)|85|86|87|88|89)|96|97|98|(5:813|814|815|816|817)(1:100)|(1:812)(3:104|(2:107|105)|108)|(1:110)(1:811)|111|(1:810)(1:121)|122|123|124|(1:126)(2:801|(95:803|804|128|(1:130)(7:790|(1:792)(1:800)|793|(1:795)|796|(1:798)|799)|131|(1:133)(3:782|783|(1:785)(1:786))|134|135|(2:777|778)(1:137)|(1:776)(8:140|(1:142)(1:775)|143|(1:145)|146|(1:148)|149|150)|151|(13:155|(1:176)(1:161)|162|(1:164)|165|(1:167)(1:175)|168|(2:171|169)|172|173|174|152|153)|177|178|179|180|(1:182)|183|184|185|(1:187)|188|189|190|(2:192|197)|198|199|200|(1:771)(5:203|(3:206|(8:209|210|(1:767)(2:213|(5:215|216|(3:218|219|(2:220|(2:222|(4:224|(1:226)(1:229)|227|228)(3:230|231|232))(5:233|234|(2:236|(5:238|(2:239|(2:241|(1:244)(1:243))(2:255|256))|245|(4:247|(1:249)|250|251)(2:253|254)|252)(3:257|258|259))|260|(3:262|(1:264)|265))))(1:765)|764|266))|766|216|(0)(0)|764|266)(1:208)|204)|768|769|770)|267|268|(1:763)(13:273|274|275|276|277|278|279|280|281|282|283|284|285)|286|(1:290)|(4:(1:295)|296|(5:298|(1:300)(1:308)|301|(2:303|304)(2:306|307)|305)|309)|310|311|(6:(2:314|(1:316))(1:743)|317|318|(3:320|321|(7:323|(2:326|324)|327|328|(10:331|(1:333)(1:345)|334|(1:336)(1:344)|337|(1:339)(1:343)|340|341|342|329)|346|347)(4:348|349|350|351))|354|355)(1:744)|356|357|358|(2:361|(13:364|365|366|367|368|369|370|371|372|373|374|375|(12:377|378|379|(9:381|382|383|384|(14:386|387|388|389|390|391|392|393|(1:395)(1:407)|396|397|398|399|400)(7:422|423|424|425|426|427|428)|405|406|88|89)|444|445|446|447|(2:449|(6:451|452|453|454|455|456)(2:710|711))(1:712)|457|458|(48:460|461|462|463|464|(3:466|467|(1:469)(2:699|700))(1:701)|(2:471|(1:473)(2:696|697))(1:698)|474|475|476|477|478|479|480|481|(8:483|484|485|486|487|488|(2:490|491)(1:493)|492)|501|502|503|504|(6:506|507|508|509|510|511)|523|524|(13:526|527|528|529|530|531|(1:533)(1:681)|534|535|(1:537)|538|(1:540)(1:680)|541)(1:691)|542|543|544|(4:546|547|(2:549|550)(1:552)|551)|554|555|556|557|(6:559|560|561|562|563|564)|573|574|575|576|577|(1:579)|580|581|(8:(3:584|(1:586)|587)(1:674)|(1:589)|590|591|(1:593)(1:673)|594|595|(8:597|598|(4:600|601|(2:603|604)(1:606)|605)|607|608|609|610|(2:611|(2:613|(4:615|(1:617)(1:620)|618|619)(3:621|622|623))(6:624|625|626|(3:628|(1:630)|631)(2:668|(1:670))|632|(1:634)(2:666|667))))(2:671|672))(1:675)|635|(5:645|(1:647)(3:653|(2:655|(1:663)(3:659|660|661))|665)|(1:649)|(1:651)|652)|639|(1:641)(1:644)|642|643)(2:703|704))(2:717|718)))|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(1:637)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(2:288|290)|(0)|310|311|(0)(0)|356|357|358|(2:361|(13:364|365|366|367|368|369|370|371|372|373|374|375|(0)(0)))|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|835|(0)(0)|(0)(0)|74|(8:75|(0)(0)|85|86|87|88|89|82)|96|97|98|(0)(0)|(1:102)|812|(0)(0)|111|(1:113)|810|122|123|124|(0)(0)|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(0)|(0)|310|311|(0)(0)|356|357|358|(0)|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643)|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(30:(4:840|(2:841|(2:843|(1:846)(1:845))(2:851|852))|847|(119:849|850|(1:839)(4:64|65|66|(114:68|(1:70)(1:834)|(2:72|73)(2:832|833)|74|(7:75|(4:77|78|(2:80|81)(1:83)|82)(1:95)|85|86|87|88|89)|96|97|98|(5:813|814|815|816|817)(1:100)|(1:812)(3:104|(2:107|105)|108)|(1:110)(1:811)|111|(1:810)(1:121)|122|123|124|(1:126)(2:801|(95:803|804|128|(1:130)(7:790|(1:792)(1:800)|793|(1:795)|796|(1:798)|799)|131|(1:133)(3:782|783|(1:785)(1:786))|134|135|(2:777|778)(1:137)|(1:776)(8:140|(1:142)(1:775)|143|(1:145)|146|(1:148)|149|150)|151|(13:155|(1:176)(1:161)|162|(1:164)|165|(1:167)(1:175)|168|(2:171|169)|172|173|174|152|153)|177|178|179|180|(1:182)|183|184|185|(1:187)|188|189|190|(2:192|197)|198|199|200|(1:771)(5:203|(3:206|(8:209|210|(1:767)(2:213|(5:215|216|(3:218|219|(2:220|(2:222|(4:224|(1:226)(1:229)|227|228)(3:230|231|232))(5:233|234|(2:236|(5:238|(2:239|(2:241|(1:244)(1:243))(2:255|256))|245|(4:247|(1:249)|250|251)(2:253|254)|252)(3:257|258|259))|260|(3:262|(1:264)|265))))(1:765)|764|266))|766|216|(0)(0)|764|266)(1:208)|204)|768|769|770)|267|268|(1:763)(13:273|274|275|276|277|278|279|280|281|282|283|284|285)|286|(1:290)|(4:(1:295)|296|(5:298|(1:300)(1:308)|301|(2:303|304)(2:306|307)|305)|309)|310|311|(6:(2:314|(1:316))(1:743)|317|318|(3:320|321|(7:323|(2:326|324)|327|328|(10:331|(1:333)(1:345)|334|(1:336)(1:344)|337|(1:339)(1:343)|340|341|342|329)|346|347)(4:348|349|350|351))|354|355)(1:744)|356|357|358|(2:361|(13:364|365|366|367|368|369|370|371|372|373|374|375|(12:377|378|379|(9:381|382|383|384|(14:386|387|388|389|390|391|392|393|(1:395)(1:407)|396|397|398|399|400)(7:422|423|424|425|426|427|428)|405|406|88|89)|444|445|446|447|(2:449|(6:451|452|453|454|455|456)(2:710|711))(1:712)|457|458|(48:460|461|462|463|464|(3:466|467|(1:469)(2:699|700))(1:701)|(2:471|(1:473)(2:696|697))(1:698)|474|475|476|477|478|479|480|481|(8:483|484|485|486|487|488|(2:490|491)(1:493)|492)|501|502|503|504|(6:506|507|508|509|510|511)|523|524|(13:526|527|528|529|530|531|(1:533)(1:681)|534|535|(1:537)|538|(1:540)(1:680)|541)(1:691)|542|543|544|(4:546|547|(2:549|550)(1:552)|551)|554|555|556|557|(6:559|560|561|562|563|564)|573|574|575|576|577|(1:579)|580|581|(8:(3:584|(1:586)|587)(1:674)|(1:589)|590|591|(1:593)(1:673)|594|595|(8:597|598|(4:600|601|(2:603|604)(1:606)|605)|607|608|609|610|(2:611|(2:613|(4:615|(1:617)(1:620)|618|619)(3:621|622|623))(6:624|625|626|(3:628|(1:630)|631)(2:668|(1:670))|632|(1:634)(2:666|667))))(2:671|672))(1:675)|635|(5:645|(1:647)(3:653|(2:655|(1:663)(3:659|660|661))|665)|(1:649)|(1:651)|652)|639|(1:641)(1:644)|642|643)(2:703|704))(2:717|718)))|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(1:637)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(2:288|290)|(0)|310|311|(0)(0)|356|357|358|(2:361|(13:364|365|366|367|368|369|370|371|372|373|374|375|(0)(0)))|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|835|(0)(0)|(0)(0)|74|(8:75|(0)(0)|85|86|87|88|89|82)|96|97|98|(0)(0)|(1:102)|812|(0)(0)|111|(1:113)|810|122|123|124|(0)(0)|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(0)|(0)|310|311|(0)(0)|356|357|358|(0)|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643) */
    /* JADX WARN: Can't wrap try/catch for region: R(76:(5:51|52|53|(1:55)(5:854|855|(3:856|857|(4:859|(3:863|(3:866|(1:875)(1:871)|864)|877)|861|862)(2:878|879))|872|873)|(2:57|58)(1:853))|(46:(4:840|(2:841|(2:843|(1:846)(1:845))(2:851|852))|847|(119:849|850|(1:839)(4:64|65|66|(114:68|(1:70)(1:834)|(2:72|73)(2:832|833)|74|(7:75|(4:77|78|(2:80|81)(1:83)|82)(1:95)|85|86|87|88|89)|96|97|98|(5:813|814|815|816|817)(1:100)|(1:812)(3:104|(2:107|105)|108)|(1:110)(1:811)|111|(1:810)(1:121)|122|123|124|(1:126)(2:801|(95:803|804|128|(1:130)(7:790|(1:792)(1:800)|793|(1:795)|796|(1:798)|799)|131|(1:133)(3:782|783|(1:785)(1:786))|134|135|(2:777|778)(1:137)|(1:776)(8:140|(1:142)(1:775)|143|(1:145)|146|(1:148)|149|150)|151|(13:155|(1:176)(1:161)|162|(1:164)|165|(1:167)(1:175)|168|(2:171|169)|172|173|174|152|153)|177|178|179|180|(1:182)|183|184|185|(1:187)|188|189|190|(2:192|197)|198|199|200|(1:771)(5:203|(3:206|(8:209|210|(1:767)(2:213|(5:215|216|(3:218|219|(2:220|(2:222|(4:224|(1:226)(1:229)|227|228)(3:230|231|232))(5:233|234|(2:236|(5:238|(2:239|(2:241|(1:244)(1:243))(2:255|256))|245|(4:247|(1:249)|250|251)(2:253|254)|252)(3:257|258|259))|260|(3:262|(1:264)|265))))(1:765)|764|266))|766|216|(0)(0)|764|266)(1:208)|204)|768|769|770)|267|268|(1:763)(13:273|274|275|276|277|278|279|280|281|282|283|284|285)|286|(1:290)|(4:(1:295)|296|(5:298|(1:300)(1:308)|301|(2:303|304)(2:306|307)|305)|309)|310|311|(6:(2:314|(1:316))(1:743)|317|318|(3:320|321|(7:323|(2:326|324)|327|328|(10:331|(1:333)(1:345)|334|(1:336)(1:344)|337|(1:339)(1:343)|340|341|342|329)|346|347)(4:348|349|350|351))|354|355)(1:744)|356|357|358|(2:361|(13:364|365|366|367|368|369|370|371|372|373|374|375|(12:377|378|379|(9:381|382|383|384|(14:386|387|388|389|390|391|392|393|(1:395)(1:407)|396|397|398|399|400)(7:422|423|424|425|426|427|428)|405|406|88|89)|444|445|446|447|(2:449|(6:451|452|453|454|455|456)(2:710|711))(1:712)|457|458|(48:460|461|462|463|464|(3:466|467|(1:469)(2:699|700))(1:701)|(2:471|(1:473)(2:696|697))(1:698)|474|475|476|477|478|479|480|481|(8:483|484|485|486|487|488|(2:490|491)(1:493)|492)|501|502|503|504|(6:506|507|508|509|510|511)|523|524|(13:526|527|528|529|530|531|(1:533)(1:681)|534|535|(1:537)|538|(1:540)(1:680)|541)(1:691)|542|543|544|(4:546|547|(2:549|550)(1:552)|551)|554|555|556|557|(6:559|560|561|562|563|564)|573|574|575|576|577|(1:579)|580|581|(8:(3:584|(1:586)|587)(1:674)|(1:589)|590|591|(1:593)(1:673)|594|595|(8:597|598|(4:600|601|(2:603|604)(1:606)|605)|607|608|609|610|(2:611|(2:613|(4:615|(1:617)(1:620)|618|619)(3:621|622|623))(6:624|625|626|(3:628|(1:630)|631)(2:668|(1:670))|632|(1:634)(2:666|667))))(2:671|672))(1:675)|635|(5:645|(1:647)(3:653|(2:655|(1:663)(3:659|660|661))|665)|(1:649)|(1:651)|652)|639|(1:641)(1:644)|642|643)(2:703|704))(2:717|718)))|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(1:637)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(2:288|290)|(0)|310|311|(0)(0)|356|357|358|(2:361|(13:364|365|366|367|368|369|370|371|372|373|374|375|(0)(0)))|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|835|(0)(0)|(0)(0)|74|(8:75|(0)(0)|85|86|87|88|89|82)|96|97|98|(0)(0)|(1:102)|812|(0)(0)|111|(1:113)|810|122|123|124|(0)(0)|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(0)|(0)|310|311|(0)(0)|356|357|358|(0)|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643)|60|(0)|839|835|(0)(0)|(0)(0)|74|(8:75|(0)(0)|85|86|87|88|89|82)|96|97|98|(0)(0)|(0)|812|(0)(0)|111|(0)|810|122|123|124|(0)(0)|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(0)|(0)|310|311|(0)(0)|356|357|358|(0)|733|461|462|463|464|(0)(0)|(0)(0)|474) */
    /* JADX WARN: Can't wrap try/catch for region: R(80:51|52|53|(1:55)(5:854|855|(3:856|857|(4:859|(3:863|(3:866|(1:875)(1:871)|864)|877)|861|862)(2:878|879))|872|873)|(2:57|58)(1:853)|(46:(4:840|(2:841|(2:843|(1:846)(1:845))(2:851|852))|847|(119:849|850|(1:839)(4:64|65|66|(114:68|(1:70)(1:834)|(2:72|73)(2:832|833)|74|(7:75|(4:77|78|(2:80|81)(1:83)|82)(1:95)|85|86|87|88|89)|96|97|98|(5:813|814|815|816|817)(1:100)|(1:812)(3:104|(2:107|105)|108)|(1:110)(1:811)|111|(1:810)(1:121)|122|123|124|(1:126)(2:801|(95:803|804|128|(1:130)(7:790|(1:792)(1:800)|793|(1:795)|796|(1:798)|799)|131|(1:133)(3:782|783|(1:785)(1:786))|134|135|(2:777|778)(1:137)|(1:776)(8:140|(1:142)(1:775)|143|(1:145)|146|(1:148)|149|150)|151|(13:155|(1:176)(1:161)|162|(1:164)|165|(1:167)(1:175)|168|(2:171|169)|172|173|174|152|153)|177|178|179|180|(1:182)|183|184|185|(1:187)|188|189|190|(2:192|197)|198|199|200|(1:771)(5:203|(3:206|(8:209|210|(1:767)(2:213|(5:215|216|(3:218|219|(2:220|(2:222|(4:224|(1:226)(1:229)|227|228)(3:230|231|232))(5:233|234|(2:236|(5:238|(2:239|(2:241|(1:244)(1:243))(2:255|256))|245|(4:247|(1:249)|250|251)(2:253|254)|252)(3:257|258|259))|260|(3:262|(1:264)|265))))(1:765)|764|266))|766|216|(0)(0)|764|266)(1:208)|204)|768|769|770)|267|268|(1:763)(13:273|274|275|276|277|278|279|280|281|282|283|284|285)|286|(1:290)|(4:(1:295)|296|(5:298|(1:300)(1:308)|301|(2:303|304)(2:306|307)|305)|309)|310|311|(6:(2:314|(1:316))(1:743)|317|318|(3:320|321|(7:323|(2:326|324)|327|328|(10:331|(1:333)(1:345)|334|(1:336)(1:344)|337|(1:339)(1:343)|340|341|342|329)|346|347)(4:348|349|350|351))|354|355)(1:744)|356|357|358|(2:361|(13:364|365|366|367|368|369|370|371|372|373|374|375|(12:377|378|379|(9:381|382|383|384|(14:386|387|388|389|390|391|392|393|(1:395)(1:407)|396|397|398|399|400)(7:422|423|424|425|426|427|428)|405|406|88|89)|444|445|446|447|(2:449|(6:451|452|453|454|455|456)(2:710|711))(1:712)|457|458|(48:460|461|462|463|464|(3:466|467|(1:469)(2:699|700))(1:701)|(2:471|(1:473)(2:696|697))(1:698)|474|475|476|477|478|479|480|481|(8:483|484|485|486|487|488|(2:490|491)(1:493)|492)|501|502|503|504|(6:506|507|508|509|510|511)|523|524|(13:526|527|528|529|530|531|(1:533)(1:681)|534|535|(1:537)|538|(1:540)(1:680)|541)(1:691)|542|543|544|(4:546|547|(2:549|550)(1:552)|551)|554|555|556|557|(6:559|560|561|562|563|564)|573|574|575|576|577|(1:579)|580|581|(8:(3:584|(1:586)|587)(1:674)|(1:589)|590|591|(1:593)(1:673)|594|595|(8:597|598|(4:600|601|(2:603|604)(1:606)|605)|607|608|609|610|(2:611|(2:613|(4:615|(1:617)(1:620)|618|619)(3:621|622|623))(6:624|625|626|(3:628|(1:630)|631)(2:668|(1:670))|632|(1:634)(2:666|667))))(2:671|672))(1:675)|635|(5:645|(1:647)(3:653|(2:655|(1:663)(3:659|660|661))|665)|(1:649)|(1:651)|652)|639|(1:641)(1:644)|642|643)(2:703|704))(2:717|718)))|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(1:637)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(2:288|290)|(0)|310|311|(0)(0)|356|357|358|(2:361|(13:364|365|366|367|368|369|370|371|372|373|374|375|(0)(0)))|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|835|(0)(0)|(0)(0)|74|(8:75|(0)(0)|85|86|87|88|89|82)|96|97|98|(0)(0)|(1:102)|812|(0)(0)|111|(1:113)|810|122|123|124|(0)(0)|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(0)|(0)|310|311|(0)(0)|356|357|358|(0)|733|461|462|463|464|(0)(0)|(0)(0)|474|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643))|475|476|477|478|479|480|481|(0)|501|502|503|504|(0)|523|524|(0)(0)|542|543|544|(0)|554|555|556|557|(0)|573|574|575|576|577|(0)|580|581|(0)(0)|635|(0)|645|(0)(0)|(0)|(0)|652|639|(0)(0)|642|643)|60|(0)|839|835|(0)(0)|(0)(0)|74|(8:75|(0)(0)|85|86|87|88|89|82)|96|97|98|(0)(0)|(0)|812|(0)(0)|111|(0)|810|122|123|124|(0)(0)|127|128|(0)(0)|131|(0)(0)|134|135|(0)(0)|(0)|776|151|(2:152|153)|177|178|179|180|(0)|183|184|185|(0)|188|189|190|(0)|198|199|200|(0)|771|267|268|(0)|763|286|(0)|(0)|310|311|(0)(0)|356|357|358|(0)|733|461|462|463|464|(0)(0)|(0)(0)|474) */
    /* JADX WARN: Code restructure failed: missing block: B:676:0x100c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:694:0x0de2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:702:0x12b0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:734:0x0d0d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:736:0x0ce6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:745:0x100f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:779:0x0745, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:780:0x052c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:781:0x052d, code lost:
    
        r11 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:808:0x12b9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:809:0x12ba, code lost:
    
        r11 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:824:0x12bd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:825:0x12be, code lost:
    
        r1 = r89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03a3 A[Catch: Exception -> 0x036e, OutOfMemoryError -> 0x0374, TryCatch #0 {Exception -> 0x036e, blocks: (B:817:0x0367, B:102:0x03a3, B:104:0x03a9, B:105:0x03d4, B:107:0x03da, B:110:0x03fe, B:113:0x0408, B:117:0x0412, B:119:0x0418, B:124:0x0429, B:131:0x04e4, B:782:0x04f7, B:790:0x0490, B:793:0x04af, B:796:0x04d2, B:799:0x04d8, B:801:0x0442, B:803:0x0460), top: B:816:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03fe A[Catch: Exception -> 0x036e, OutOfMemoryError -> 0x0374, TryCatch #0 {Exception -> 0x036e, blocks: (B:817:0x0367, B:102:0x03a3, B:104:0x03a9, B:105:0x03d4, B:107:0x03da, B:110:0x03fe, B:113:0x0408, B:117:0x0412, B:119:0x0418, B:124:0x0429, B:131:0x04e4, B:782:0x04f7, B:790:0x0490, B:793:0x04af, B:796:0x04d2, B:799:0x04d8, B:801:0x0442, B:803:0x0460), top: B:816:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0408 A[Catch: Exception -> 0x036e, OutOfMemoryError -> 0x0374, TryCatch #0 {Exception -> 0x036e, blocks: (B:817:0x0367, B:102:0x03a3, B:104:0x03a9, B:105:0x03d4, B:107:0x03da, B:110:0x03fe, B:113:0x0408, B:117:0x0412, B:119:0x0418, B:124:0x0429, B:131:0x04e4, B:782:0x04f7, B:790:0x0490, B:793:0x04af, B:796:0x04d2, B:799:0x04d8, B:801:0x0442, B:803:0x0460), top: B:816:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0538 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0597 A[Catch: Exception -> 0x052c, OutOfMemoryError -> 0x0530, TRY_ENTER, TryCatch #32 {Exception -> 0x052c, blocks: (B:135:0x050c, B:778:0x0521, B:140:0x053a, B:143:0x0547, B:146:0x0563, B:149:0x056e, B:151:0x057b, B:153:0x058e, B:155:0x0597, B:157:0x05b8, B:159:0x05c0, B:161:0x05c8, B:162:0x05d5, B:164:0x0609, B:165:0x060d, B:167:0x0622, B:168:0x0628, B:169:0x064d, B:171:0x0653, B:173:0x065f, B:179:0x068d, B:182:0x06a0, B:184:0x06b2, B:187:0x06c5, B:189:0x06d9, B:192:0x06ea, B:200:0x06fc, B:203:0x0708, B:204:0x0720, B:206:0x0726, B:210:0x0735, B:213:0x073b, B:216:0x0752, B:218:0x075a, B:222:0x0784, B:224:0x078e, B:228:0x07c3, B:231:0x07fb, B:232:0x0800, B:234:0x0801, B:236:0x0820, B:238:0x082a, B:239:0x083c, B:241:0x0842, B:247:0x085e, B:249:0x0876, B:250:0x087e, B:243:0x0855, B:258:0x0891, B:259:0x0896, B:262:0x0899, B:264:0x08a9, B:265:0x08bb, B:267:0x0900, B:271:0x0910, B:273:0x0916, B:769:0x08e6, B:770:0x08ed), top: B:134:0x050c }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x06a0 A[Catch: Exception -> 0x052c, OutOfMemoryError -> 0x0530, LOOP:7: B:181:0x069e->B:182:0x06a0, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #32 {Exception -> 0x052c, blocks: (B:135:0x050c, B:778:0x0521, B:140:0x053a, B:143:0x0547, B:146:0x0563, B:149:0x056e, B:151:0x057b, B:153:0x058e, B:155:0x0597, B:157:0x05b8, B:159:0x05c0, B:161:0x05c8, B:162:0x05d5, B:164:0x0609, B:165:0x060d, B:167:0x0622, B:168:0x0628, B:169:0x064d, B:171:0x0653, B:173:0x065f, B:179:0x068d, B:182:0x06a0, B:184:0x06b2, B:187:0x06c5, B:189:0x06d9, B:192:0x06ea, B:200:0x06fc, B:203:0x0708, B:204:0x0720, B:206:0x0726, B:210:0x0735, B:213:0x073b, B:216:0x0752, B:218:0x075a, B:222:0x0784, B:224:0x078e, B:228:0x07c3, B:231:0x07fb, B:232:0x0800, B:234:0x0801, B:236:0x0820, B:238:0x082a, B:239:0x083c, B:241:0x0842, B:247:0x085e, B:249:0x0876, B:250:0x087e, B:243:0x0855, B:258:0x0891, B:259:0x0896, B:262:0x0899, B:264:0x08a9, B:265:0x08bb, B:267:0x0900, B:271:0x0910, B:273:0x0916, B:769:0x08e6, B:770:0x08ed), top: B:134:0x050c }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06c5 A[Catch: Exception -> 0x052c, OutOfMemoryError -> 0x0530, LOOP:8: B:186:0x06c3->B:187:0x06c5, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #32 {Exception -> 0x052c, blocks: (B:135:0x050c, B:778:0x0521, B:140:0x053a, B:143:0x0547, B:146:0x0563, B:149:0x056e, B:151:0x057b, B:153:0x058e, B:155:0x0597, B:157:0x05b8, B:159:0x05c0, B:161:0x05c8, B:162:0x05d5, B:164:0x0609, B:165:0x060d, B:167:0x0622, B:168:0x0628, B:169:0x064d, B:171:0x0653, B:173:0x065f, B:179:0x068d, B:182:0x06a0, B:184:0x06b2, B:187:0x06c5, B:189:0x06d9, B:192:0x06ea, B:200:0x06fc, B:203:0x0708, B:204:0x0720, B:206:0x0726, B:210:0x0735, B:213:0x073b, B:216:0x0752, B:218:0x075a, B:222:0x0784, B:224:0x078e, B:228:0x07c3, B:231:0x07fb, B:232:0x0800, B:234:0x0801, B:236:0x0820, B:238:0x082a, B:239:0x083c, B:241:0x0842, B:247:0x085e, B:249:0x0876, B:250:0x087e, B:243:0x0855, B:258:0x0891, B:259:0x0896, B:262:0x0899, B:264:0x08a9, B:265:0x08bb, B:267:0x0900, B:271:0x0910, B:273:0x0916, B:769:0x08e6, B:770:0x08ed), top: B:134:0x050c }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x06ea A[Catch: Exception -> 0x052c, OutOfMemoryError -> 0x0530, TRY_ENTER, TRY_LEAVE, TryCatch #32 {Exception -> 0x052c, blocks: (B:135:0x050c, B:778:0x0521, B:140:0x053a, B:143:0x0547, B:146:0x0563, B:149:0x056e, B:151:0x057b, B:153:0x058e, B:155:0x0597, B:157:0x05b8, B:159:0x05c0, B:161:0x05c8, B:162:0x05d5, B:164:0x0609, B:165:0x060d, B:167:0x0622, B:168:0x0628, B:169:0x064d, B:171:0x0653, B:173:0x065f, B:179:0x068d, B:182:0x06a0, B:184:0x06b2, B:187:0x06c5, B:189:0x06d9, B:192:0x06ea, B:200:0x06fc, B:203:0x0708, B:204:0x0720, B:206:0x0726, B:210:0x0735, B:213:0x073b, B:216:0x0752, B:218:0x075a, B:222:0x0784, B:224:0x078e, B:228:0x07c3, B:231:0x07fb, B:232:0x0800, B:234:0x0801, B:236:0x0820, B:238:0x082a, B:239:0x083c, B:241:0x0842, B:247:0x085e, B:249:0x0876, B:250:0x087e, B:243:0x0855, B:258:0x0891, B:259:0x0896, B:262:0x0899, B:264:0x08a9, B:265:0x08bb, B:267:0x0900, B:271:0x0910, B:273:0x0916, B:769:0x08e6, B:770:0x08ed), top: B:134:0x050c }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0706 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x075a A[Catch: Exception -> 0x052c, OutOfMemoryError -> 0x0745, TRY_LEAVE, TryCatch #29 {OutOfMemoryError -> 0x0745, blocks: (B:135:0x050c, B:151:0x057b, B:179:0x068d, B:184:0x06b2, B:189:0x06d9, B:200:0x06fc, B:203:0x0708, B:204:0x0720, B:206:0x0726, B:210:0x0735, B:213:0x073b, B:216:0x0752, B:218:0x075a, B:222:0x0784, B:224:0x078e, B:228:0x07c3, B:231:0x07fb, B:232:0x0800, B:234:0x0801, B:236:0x0820, B:238:0x082a, B:239:0x083c, B:241:0x0842, B:247:0x085e, B:249:0x0876, B:250:0x087e, B:243:0x0855, B:258:0x0891, B:259:0x0896, B:262:0x0899, B:264:0x08a9, B:265:0x08bb, B:267:0x0900, B:271:0x0910, B:273:0x0916, B:769:0x08e6, B:770:0x08ed), top: B:134:0x050c }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x090e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0991 A[Catch: Exception -> 0x095b, OutOfMemoryError -> 0x095e, TRY_ENTER, TryCatch #8 {Exception -> 0x095b, blocks: (B:285:0x094e, B:288:0x0991, B:290:0x0995, B:293:0x09a7, B:295:0x09ab, B:296:0x09b9, B:298:0x09c1, B:301:0x09d3, B:305:0x09db, B:314:0x09ea, B:316:0x0a06, B:323:0x0a20, B:324:0x0a36, B:326:0x0a3c, B:328:0x0a48, B:329:0x0a50, B:331:0x0a56, B:334:0x0a6a, B:337:0x0a76, B:341:0x0a83, B:351:0x0ab0), top: B:284:0x094e }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0acc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0b12 A[Catch: Exception -> 0x0d28, OutOfMemoryError -> 0x0d2b, TRY_ENTER, TRY_LEAVE, TryCatch #46 {Exception -> 0x0d28, blocks: (B:368:0x0b04, B:370:0x0b06, B:373:0x0b0a, B:374:0x0b0c, B:377:0x0b12), top: B:367:0x0b04 }] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0d6d  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0d85 A[Catch: Exception -> 0x0ce6, OutOfMemoryError -> 0x0d0d, TryCatch #2 {OutOfMemoryError -> 0x0d0d, blocks: (B:456:0x0cd5, B:458:0x0cfe, B:460:0x0d02, B:467:0x0d6f, B:469:0x0d73, B:471:0x0d85, B:473:0x0d89, B:696:0x0d95, B:697:0x0d9a, B:699:0x0d7a, B:700:0x0d7f, B:703:0x0d0f, B:704:0x0d14, B:710:0x0cef, B:711:0x0cf7, B:717:0x0d1e, B:718:0x0d27), top: B:358:0x0aca }] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0db9  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0e00 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0e8b  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0f54  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0f8a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0ff4 A[Catch: Exception -> 0x100c, OutOfMemoryError -> 0x100f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {OutOfMemoryError -> 0x100f, blocks: (B:351:0x0ab0, B:579:0x0ff4, B:584:0x1032, B:586:0x1049, B:589:0x105d, B:593:0x1067, B:601:0x10b1, B:603:0x10cb, B:613:0x10e4, B:615:0x10ee, B:619:0x1103, B:622:0x1149, B:623:0x114c), top: B:311:0x09e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:583:0x1030  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x120a A[Catch: OutOfMemoryError -> 0x095e, Exception -> 0x100c, TryCatch #17 {Exception -> 0x100c, blocks: (B:576:0x0fee, B:579:0x0ff4, B:580:0x1012, B:584:0x1032, B:586:0x1049, B:589:0x105d, B:591:0x1061, B:593:0x1067, B:594:0x106e, B:597:0x109e, B:601:0x10b1, B:603:0x10cb, B:609:0x10d7, B:613:0x10e4, B:615:0x10ee, B:619:0x1103, B:622:0x1149, B:623:0x114c, B:626:0x1160, B:628:0x1164, B:630:0x1195, B:631:0x11a3, B:632:0x11de, B:634:0x11e2, B:635:0x1200, B:637:0x120a, B:639:0x1268, B:642:0x12a5, B:645:0x1211, B:649:0x1247, B:651:0x1257, B:652:0x1265, B:653:0x1221, B:655:0x122a, B:657:0x1238, B:660:0x123f, B:661:0x1244, B:666:0x11e8, B:667:0x11ef, B:668:0x11cb, B:670:0x11d3, B:671:0x11f0, B:672:0x11f6), top: B:575:0x0fee }] */
    /* JADX WARN: Removed duplicated region for block: B:641:0x12a1  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x12a3  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x1220  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x1247 A[Catch: OutOfMemoryError -> 0x095e, Exception -> 0x100c, TryCatch #17 {Exception -> 0x100c, blocks: (B:576:0x0fee, B:579:0x0ff4, B:580:0x1012, B:584:0x1032, B:586:0x1049, B:589:0x105d, B:591:0x1061, B:593:0x1067, B:594:0x106e, B:597:0x109e, B:601:0x10b1, B:603:0x10cb, B:609:0x10d7, B:613:0x10e4, B:615:0x10ee, B:619:0x1103, B:622:0x1149, B:623:0x114c, B:626:0x1160, B:628:0x1164, B:630:0x1195, B:631:0x11a3, B:632:0x11de, B:634:0x11e2, B:635:0x1200, B:637:0x120a, B:639:0x1268, B:642:0x12a5, B:645:0x1211, B:649:0x1247, B:651:0x1257, B:652:0x1265, B:653:0x1221, B:655:0x122a, B:657:0x1238, B:660:0x123f, B:661:0x1244, B:666:0x11e8, B:667:0x11ef, B:668:0x11cb, B:670:0x11d3, B:671:0x11f0, B:672:0x11f6), top: B:575:0x0fee }] */
    /* JADX WARN: Removed duplicated region for block: B:651:0x1257 A[Catch: OutOfMemoryError -> 0x095e, Exception -> 0x100c, TryCatch #17 {Exception -> 0x100c, blocks: (B:576:0x0fee, B:579:0x0ff4, B:580:0x1012, B:584:0x1032, B:586:0x1049, B:589:0x105d, B:591:0x1061, B:593:0x1067, B:594:0x106e, B:597:0x109e, B:601:0x10b1, B:603:0x10cb, B:609:0x10d7, B:613:0x10e4, B:615:0x10ee, B:619:0x1103, B:622:0x1149, B:623:0x114c, B:626:0x1160, B:628:0x1164, B:630:0x1195, B:631:0x11a3, B:632:0x11de, B:634:0x11e2, B:635:0x1200, B:637:0x120a, B:639:0x1268, B:642:0x12a5, B:645:0x1211, B:649:0x1247, B:651:0x1257, B:652:0x1265, B:653:0x1221, B:655:0x122a, B:657:0x1238, B:660:0x123f, B:661:0x1244, B:666:0x11e8, B:667:0x11ef, B:668:0x11cb, B:670:0x11d3, B:671:0x11f0, B:672:0x11f6), top: B:575:0x0fee }] */
    /* JADX WARN: Removed duplicated region for block: B:653:0x1221 A[Catch: OutOfMemoryError -> 0x095e, Exception -> 0x100c, TryCatch #17 {Exception -> 0x100c, blocks: (B:576:0x0fee, B:579:0x0ff4, B:580:0x1012, B:584:0x1032, B:586:0x1049, B:589:0x105d, B:591:0x1061, B:593:0x1067, B:594:0x106e, B:597:0x109e, B:601:0x10b1, B:603:0x10cb, B:609:0x10d7, B:613:0x10e4, B:615:0x10ee, B:619:0x1103, B:622:0x1149, B:623:0x114c, B:626:0x1160, B:628:0x1164, B:630:0x1195, B:631:0x11a3, B:632:0x11de, B:634:0x11e2, B:635:0x1200, B:637:0x120a, B:639:0x1268, B:642:0x12a5, B:645:0x1211, B:649:0x1247, B:651:0x1257, B:652:0x1265, B:653:0x1221, B:655:0x122a, B:657:0x1238, B:660:0x123f, B:661:0x1244, B:666:0x11e8, B:667:0x11ef, B:668:0x11cb, B:670:0x11d3, B:671:0x11f0, B:672:0x11f6), top: B:575:0x0fee }] */
    /* JADX WARN: Removed duplicated region for block: B:675:0x11f7  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x0f3d  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x0d9b  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x0d80  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0d1e A[Catch: Exception -> 0x0ce6, OutOfMemoryError -> 0x0d0d, TryCatch #2 {OutOfMemoryError -> 0x0d0d, blocks: (B:456:0x0cd5, B:458:0x0cfe, B:460:0x0d02, B:467:0x0d6f, B:469:0x0d73, B:471:0x0d85, B:473:0x0d89, B:696:0x0d95, B:697:0x0d9a, B:699:0x0d7a, B:700:0x0d7f, B:703:0x0d0f, B:704:0x0d14, B:710:0x0cef, B:711:0x0cf7, B:717:0x0d1e, B:718:0x0d27), top: B:358:0x0aca }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02cd A[Catch: Exception -> 0x0211, OutOfMemoryError -> 0x0219, TRY_ENTER, TRY_LEAVE, TryCatch #24 {Exception -> 0x0211, blocks: (B:52:0x0199, B:57:0x0238, B:65:0x02b6, B:72:0x02cd, B:74:0x02dc, B:75:0x02e9, B:833:0x02da, B:840:0x0245, B:841:0x024d, B:843:0x0256, B:847:0x028a, B:849:0x028e, B:855:0x01af, B:857:0x01b7, B:859:0x01c1, B:863:0x01ea, B:864:0x01ee, B:866:0x01f4, B:868:0x0208, B:872:0x0231), top: B:51:0x0199 }] */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x0521 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:782:0x04f7 A[Catch: Exception -> 0x036e, OutOfMemoryError -> 0x12b9, TRY_LEAVE, TryCatch #0 {Exception -> 0x036e, blocks: (B:817:0x0367, B:102:0x03a3, B:104:0x03a9, B:105:0x03d4, B:107:0x03da, B:110:0x03fe, B:113:0x0408, B:117:0x0412, B:119:0x0418, B:124:0x0429, B:131:0x04e4, B:782:0x04f7, B:790:0x0490, B:793:0x04af, B:796:0x04d2, B:799:0x04d8, B:801:0x0442, B:803:0x0460), top: B:816:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0490 A[Catch: Exception -> 0x036e, OutOfMemoryError -> 0x12b9, TRY_ENTER, TryCatch #0 {Exception -> 0x036e, blocks: (B:817:0x0367, B:102:0x03a3, B:104:0x03a9, B:105:0x03d4, B:107:0x03da, B:110:0x03fe, B:113:0x0408, B:117:0x0412, B:119:0x0418, B:124:0x0429, B:131:0x04e4, B:782:0x04f7, B:790:0x0490, B:793:0x04af, B:796:0x04d2, B:799:0x04d8, B:801:0x0442, B:803:0x0460), top: B:816:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0442 A[Catch: Exception -> 0x036e, OutOfMemoryError -> 0x12b9, TRY_LEAVE, TryCatch #0 {Exception -> 0x036e, blocks: (B:817:0x0367, B:102:0x03a3, B:104:0x03a9, B:105:0x03d4, B:107:0x03da, B:110:0x03fe, B:113:0x0408, B:117:0x0412, B:119:0x0418, B:124:0x0429, B:131:0x04e4, B:782:0x04f7, B:790:0x0490, B:793:0x04af, B:796:0x04d2, B:799:0x04d8, B:801:0x0442, B:803:0x0460), top: B:816:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:811:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:813:0x033d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:832:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:834:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x032f A[EDGE_INSN: B:95:0x032f->B:96:0x032f BREAK  A[LOOP:3: B:75:0x02e9->B:82:0x031c], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v28, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r7v29, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yWXPk efpUr(gBIdZl gbidzl, boolean Ads_z, boolean z2) {
        int i;
        DataModel_EyVXRY eyVXRY;
        boolean z3;
        boolean Ads_z4;
        boolean z5;
        ArrayList arrayList;
        int i2;
        GLRender_NOXDWhz nOXDWhz;
        float f;
        Object obj;
        Integer num;
        KEWwzdu LyrUgTu;
        Object obj2;
        KEWwzdu qLct9R1Ik;
        boolean z6;
        KEWwzdu kEWwzdu;
        ArrayList arrayList2;
        long j;
        Iterator it;
        vga4y9f vga4y9fVar;
        Integer num2;
        ArrayList arrayList3;
        Integer num3;
        HbXNwAu hbXNwAu;
        int i3;
        KEWwzdu kEWwzdu2;
        GLRender_NOXDWhz nOXDWhz2;
        boolean z7;
        int i4;
        float[] fArr;
        long j2;
        int i5;
        gSV5U yzolvGg;
        long j3;
        ArrayList arrayList4;
        boolean z8;
        DataModel_yluye yluyeVar;
        int i6;
        long intValue;
        xKk1A xkk1a;
        KEWwzdu kEWwzdu3;
        long j4;
        int i7;
        long j5;
        long longValue;
        DataModel_EyVXRY eyVXRY2;
        ArrayList arrayList5;
        int Ads_i8;
        int UI_i9;
        int i10;
        ArrayList arrayList6;
        DataModel_yluye udFZ2CUi;
        DataModel_yluye yluyeVar2;
        ArrayList arrayList7;
        Iterator it2;
        SM6IXxI sM6IXxI;
        float[] fArr2;
        int size;
        int i11;
        int size2;
        int i12;
        ArrayList QVd7WzeM;
        ArrayList arrayList8;
        int size3;
        int i13;
        A9fVfH659[] a9fVfH659Arr;
        A9fVfH659[] a9fVfH659Arr2;
        DataModel_yluye yluyeVar3;
        ArrayList arrayList9;
        ArrayList arrayList10;
        SM6IXxI sM6IXxI2;
        xKk1A xkk1a2;
        GLRender_NOXDWhz nOXDWhz3;
        ArrayList arrayList11;
        A9fVfH659 a9fVfH659;
        DataModel_EyVXRY eyVXRY3;
        GLRender_SrdR2Jx6 srdR2Jx6;
        DataModel_EyVXRY eyVXRY4;
        GLRender_SrdR2Jx6 srdR2Jx62;
        ArrayList arrayList12;
        float[] fArr3;
        ArrayList arrayList13;
        ArrayList arrayList14;
        GLRender_HBgMvx hBgMvx;
        float f2;
        DataModel_yluye yluyeVar4;
        float[] fArr4;
        ArrayList arrayList15;
        GLRender_HBgMvx hBgMvx2;
        ArrayList arrayList16;
        ArrayList arrayList17;
        DataModel_TXEfk3 tXEfk3;
        GLRender_NOXDWhz nOXDWhz4;
        float f3;
        char c;
        xKk1A xkk1a3;
        int i14;
        int i15;
        DataModel_TXEfk3 tXEfk32;
        boolean z9;
        GLRender_SrdR2Jx6 srdR2Jx63;
        float f4;
        float f5;
        int size4;
        int i16;
        int size5;
        int i17;
        DataModel_EyVXRY eyVXRY5;
        float[] fArr5;
        float[] fArr6;
        GLRender_lg0 lg0Var;
        GLRender_HBgMvx hBgMvx3;
        int size6;
        int i18;
        int size7;
        int i19;
        DataModel_yluye yluyeVar5;
        ArrayList arrayList18;
        DataModel_yluye yluyeVar6;
        GWVbJ gWVbJ;
        DataModel_aPtHE apthe;
        int i20;
        long j6;
        ?? r7;
        float[] fArr7;
        boolean z10;
        int DataModel_i21;
        int intValue2;
        A9fVfH659[] a9fVfH659Arr3;
        int i22;
        ArrayList arrayList19;
        GLRender_HBgMvx hBgMvx4;
        xKk1A xkk1a4;
        float[] fArr8;
        ArrayList arrayList20;
        DataModel_EyVXRY eyVXRY6;
        int i23;
        int intValue3;
        GLRender_lg0 lg0Var2;
        GLRender_HBgMvx hBgMvx5;
        ArrayList arrayList21;
        A9fVfH659[] a9fVfH659Arr4;
        int i24;
        GWVbJ gWVbJ2;
        ArrayList arrayList22;
        SM6IXxI sM6IXxI3;
        DataModel_EyVXRY eyVXRY7;
        KEWwzdu kEWwzdu4;
        DataModel_EyVXRY eyVXRY8;
        int i25;
        ArrayList arrayList23;
        ArrayList arrayList24;
        int i26;
        float f6;
        int intValue4;
        int intValue5;
        float[] nxY6Wnl;
        float[] fArr9;
        GLRender_NOXDWhz nOXDWhz5;
        float[] fArr10;
        GLRender_BgcmFTZeR bgcmFTZeR;
        String str;
        DataModel_EyVXRY eyVXRY9;
        ?? r14;
        String str2;
        boolean z11;
        float UI_f7;
        ArrayList arrayList25;
        kwxop kwxopVar;
        boolean z12;
        int i27;
        boolean z13;
        bRV89UL brv89ul;
        boolean z14;
        GLRender_wD1oe4 wd1oe4;
        A9fVfH659[] a9fVfH659Arr5;
        ArrayList arrayList26;
        xKk1A xkk1a5;
        float[] fArr11;
        x2H0KUDb1 nRQYckxJL;
        A9fVfH659 a9fVfH6592;
        int i28;
        String str3 = this.yzolvGg;
        gbidzl.getClass();
        float[] fArr12 = gbidzl.UgSSdblux;
        float[] fArr13 = gbidzl.pCMOplmOO;
        float[] fArr14 = gbidzl.HFMOOd6dn;
        boolean z15 = gbidzl.QVd7WzeM;
        BC2Y2x bC2Y2x = gbidzl.l844Z;
        if (this.kYyJL6z) {
            Analytics_xd5R7wH.UgSSdblux("Model renderer closed");
            return null;
        }
        boolean l844Z = gbidzl.l844Z();
        String str4 = this.QsFrG;
        int i29 = 0;
        if (str4 != null) {
            if (l844Z) {
                throw new j1bB5("3D scene unavailable: ".concat(str4), 0);
            }
            return null;
        }
        S3jQSesO ul9uLJUM = gbidzl.ul9uLJUM();
        xKk1A whjgU = ul9uLJUM.whjgU();
        if (!whjgU.whjgU()) {
            whjgU = null;
        }
        List ezDzCv6 = gbidzl.ezDzCv6();
        ArrayList arrayList27 = new ArrayList();
        ArrayList arrayList28 = (ArrayList) ezDzCv6;
        int size8 = arrayList28.size();
        boolean z16 = false;
        while (i29 < size8) {
            Object obj3 = arrayList28.get(i29);
            i29++;
            if (((TeyuR) obj3).ezDzCv6 > 0.001f) {
                arrayList27.add(obj3);
            }
        }
        yWXPk ywxpk = null;
        r17 = 0;
        r17 = 0;
        ?? r17 = 0;
        ArrayList arrayList29 = new ArrayList(vughN.nRQYckxJL(arrayList27, 10));
        int i30 = 0;
        for (int size9 = arrayList27.size(); i30 < size9; size9 = size9) {
            TeyuR teyuR = (TeyuR) arrayList27.get(i30);
            arrayList29.add(whjgU(teyuR.f6rOkeW().f6rOkeW(), teyuR.f6rOkeW().l844Z, gbidzl.f6rOkeW(), l844Z, teyuR.f6rOkeW().ezDzCv6()));
            whjgU = whjgU;
            i30++;
            arrayList27 = arrayList27;
        }
        GLRender_q04aYW q04ayw = this;
        xKk1A xkk1a6 = whjgU;
        ArrayList arrayList30 = arrayList27;
        boolean z17 = l844Z;
        int size10 = arrayList30.size();
        if (arrayList29.isEmpty()) {
            i = 0;
        } else {
            int size11 = arrayList29.size();
            i = 0;
            int i31 = 0;
            while (i31 < size11) {
                Object obj4 = arrayList29.get(i31);
                i31++;
                if (((daMj3) obj4) != null && (i = i + 1) < 0) {
                    oq9Xze3p.VIhQS3();
                    throw null;
                }
            }
        }
        boolean z18 = xkk1a6 != null;
        PoseTrack_SidGeT8 sidGeT8 = HbXNwAu.ADIKda;
        sidGeT8.getClass();
        HbXNwAu VqSO4Lt = PoseTrack_SidGeT8.VqSO4Lt(size10, i, z17, z18, z15);
        if (VqSO4Lt == HbXNwAu.ETXmI) {
            return null;
        }
        ArrayList arrayList31 = new ArrayList();
        int size12 = arrayList30.size();
        int i32 = 0;
        int i33 = 0;
        while (i32 < size12) {
            BC2Y2x bC2Y2x2 = bC2Y2x;
            ArrayList arrayList32 = arrayList30;
            boolean z19 = z17;
            Object obj5 = arrayList32.get(i32);
            i32++;
            int i34 = i33 + 1;
            if (i33 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            if (arrayList29.get(i33) != null) {
                arrayList31.add(obj5);
            }
            z17 = z19;
            i33 = i34;
            arrayList30 = arrayList32;
            bC2Y2x = bC2Y2x2;
        }
        BC2Y2x bC2Y2x3 = bC2Y2x;
        ArrayList arrayList33 = arrayList30;
        boolean z20 = z17;
        ArrayList y5Wb1RRUB = BVWVeKmIb.y5Wb1RRUB(arrayList29);
        ArrayList ul9uLJUM2 = ul9uLJUM(q04ayw, gbidzl.f6rOkeW());
        LinkedHashMap ADIKda = q04ayw.ADIKda(ul9uLJUM2, gbidzl.f6rOkeW());
        GLRender_NOXDWhz nOXDWhz6 = q04ayw.rj2oTU;
        nOXDWhz6.AAWjF6fH(ul9uLJUM2, ADIKda);
        int wDcZsq = EffectDef_p54LN8d.wDcZsq(gbidzl.UgSSdblux(), 1);
        int wDcZsq2 = EffectDef_p54LN8d.wDcZsq(gbidzl.whjgU(), 1);
        float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(fArr14, fArr13);
        float[] BeCsUfuE2 = DepthMeshTextureRenderer.BeCsUfuE(fArr12, fArr13);
        float[] jFnKp = xkk1a6 != null ? BitmapEffectRenderer_Merged.jFnKp(xkk1a6.ezDzCv6(), BeCsUfuE) : null;
        float[] DeqBrqJkz = BitmapEffectRenderer_Merged.DeqBrqJkz(fArr12, fArr14);
        System.nanoTime();
        q04ayw.vm8bbaTX.whjgU();
        DataModel_EyVXRY eyVXRY10 = new DataModel_EyVXRY();
        try {
            try {
                arrayList = arrayList33;
                if (ul9uLJUM.ezDzCv6()) {
                    try {
                        Iterator it3 = oq9Xze3p.udFZ2CUi(arrayList31).iterator();
                        loop28: while (true) {
                            try {
                                vga4y9f vga4y9fVar2 = (vga4y9f) it3;
                                if (!vga4y9fVar2.hasNext()) {
                                    i2 = wDcZsq2;
                                    nOXDWhz = nOXDWhz6;
                                    f = TimelineKeyframeEngine.ezDzCv6;
                                    obj = null;
                                    break;
                                }
                                obj = vga4y9fVar2.next();
                                f = TimelineKeyframeEngine.ezDzCv6;
                                List<KluSSK> list = ((daMj3) y5Wb1RRUB.get(((Number) obj).intValue())).whjgU().whjgU().whjgU;
                                if (!list.isEmpty()) {
                                    for (KluSSK kluSSK : list) {
                                        i2 = wDcZsq2;
                                        nOXDWhz = nOXDWhz6;
                                        if (EffectDef_kpF3wsvz.efpUr(kluSSK.f6rOkeW, "key") && kluSSK.whjgU() > TimelineKeyframeEngine.ezDzCv6) {
                                            break loop28;
                                        }
                                        nOXDWhz6 = nOXDWhz;
                                        wDcZsq2 = i2;
                                    }
                                }
                                nOXDWhz6 = nOXDWhz6;
                                wDcZsq2 = wDcZsq2;
                            } catch (OutOfMemoryError e) {
                                e = e;
                                eyVXRY = eyVXRY10;
                                z5 = z20;
                                z3 = z5;
                                ywxpk = null;
                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                return ywxpk;
                            }
                        }
                        num = (Integer) obj;
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                        eyVXRY = eyVXRY10;
                        z5 = z20;
                        z3 = z5;
                        ywxpk = null;
                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                        return ywxpk;
                    }
                } else {
                    i2 = wDcZsq2;
                    nOXDWhz = nOXDWhz6;
                    num = null;
                    f = TimelineKeyframeEngine.ezDzCv6;
                }
                LyrUgTu = num != null ? q04ayw.LyrUgTu(ul9uLJUM2) : null;
            } catch (Exception e3) {
                e = e3;
            }
            try {
                try {
                    if (num == null) {
                        Iterator it4 = oq9Xze3p.udFZ2CUi(arrayList31).iterator();
                        while (true) {
                            vga4y9f vga4y9fVar3 = (vga4y9f) it4;
                            if (!vga4y9fVar3.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            Object next = vga4y9fVar3.next();
                            Iterator it5 = it4;
                            int intValue6 = ((Number) next).intValue();
                            obj2 = next;
                            if (NypfFTf(((TeyuR) arrayList31.get(intValue6)).f6rOkeW().f6rOkeW(), ((daMj3) y5Wb1RRUB.get(intValue6)).whjgU())) {
                                break;
                            }
                            it4 = it5;
                        }
                        Integer num4 = (Integer) obj2;
                        if (num4 != null) {
                            int intValue7 = num4.intValue();
                            qLct9R1Ik = q04ayw.qLct9R1Ik(((TeyuR) arrayList31.get(intValue7)).f6rOkeW().f6rOkeW(), ((daMj3) y5Wb1RRUB.get(intValue7)).whjgU(), ul9uLJUM2);
                            if (LyrUgTu == null && jFnKp != null && xkk1a6 != null) {
                                try {
                                    if (xkk1a6.ADIKda) {
                                        z6 = true;
                                        kEWwzdu = LyrUgTu == null ? qLct9R1Ik : LyrUgTu;
                                        if (kEWwzdu != null) {
                                            arrayList2 = arrayList31;
                                            j = kEWwzdu.f6rOkeW();
                                        } else {
                                            arrayList2 = arrayList31;
                                            j = q04ayw.LyrUgTu;
                                        }
                                        yLL1s udFZ2CUi2 = oq9Xze3p.udFZ2CUi(arrayList2);
                                        ArrayList arrayList34 = new ArrayList();
                                        it = udFZ2CUi2.iterator();
                                        while (true) {
                                            vga4y9fVar = (vga4y9f) it;
                                            if (!vga4y9fVar.hasNext()) {
                                                break;
                                            }
                                            try {
                                                try {
                                                    Object next2 = vga4y9fVar.next();
                                                    ArrayList arrayList35 = ul9uLJUM2;
                                                    boolean z21 = z6;
                                                    ArrayList arrayList36 = arrayList2;
                                                    if (EffectDef_uz.UhKhm3qDn(((TeyuR) arrayList36.get(((Number) next2).intValue())).f6rOkeW().f6rOkeW())) {
                                                        arrayList34.add(next2);
                                                    }
                                                    q04ayw = this;
                                                    arrayList2 = arrayList36;
                                                    z6 = z21;
                                                    ul9uLJUM2 = arrayList35;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    q04ayw = this;
                                                }
                                            } catch (OutOfMemoryError e5) {
                                                e = e5;
                                                q04ayw = this;
                                                eyVXRY = eyVXRY10;
                                                z3 = z20;
                                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                return ywxpk;
                                            }
                                            e = e4;
                                            q04ayw = this;
                                            eyVXRY = eyVXRY10;
                                            Ads_z4 = false;
                                            z5 = z20;
                                            q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                            return null;
                                        }
                                        ArrayList arrayList37 = ul9uLJUM2;
                                        boolean z22 = z6;
                                        ArrayList arrayList38 = arrayList2;
                                        num2 = (Integer) BVWVeKmIb.Jtx7w0m(arrayList34);
                                        if (num2 != null) {
                                            try {
                                                PoseTrack_gUo9vfan f6rOkeW = ((TeyuR) arrayList38.get(num2.intValue())).f6rOkeW().f6rOkeW();
                                                q04ayw = this;
                                                arrayList3 = arrayList38;
                                                num3 = num;
                                                z5 = z20;
                                                hbXNwAu = VqSO4Lt;
                                                i3 = wDcZsq;
                                                kEWwzdu2 = qLct9R1Ik;
                                                nOXDWhz2 = nOXDWhz;
                                                z7 = z22;
                                                i4 = 1;
                                                fArr = BeCsUfuE;
                                                j2 = j;
                                                i5 = i2;
                                                try {
                                                    try {
                                                        yzolvGg = q04ayw.yzolvGg(f6rOkeW, i3, i5, j2);
                                                    } catch (Exception PoseTrack_e6) {
                                                        e = PoseTrack_e6;
                                                        eyVXRY = eyVXRY10;
                                                        Ads_z4 = false;
                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                        return null;
                                                    }
                                                } catch (OutOfMemoryError e7) {
                                                    e = e7;
                                                    eyVXRY = eyVXRY10;
                                                    z3 = z5;
                                                    ywxpk = r17;
                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                    return ywxpk;
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                q04ayw = this;
                                                z5 = z20;
                                                eyVXRY = eyVXRY10;
                                                Ads_z4 = false;
                                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                return null;
                                            } catch (OutOfMemoryError e9) {
                                                e = e9;
                                                q04ayw = this;
                                                z5 = z20;
                                                eyVXRY = eyVXRY10;
                                                z3 = z5;
                                                ywxpk = r17;
                                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                return ywxpk;
                                            }
                                        } else {
                                            q04ayw = this;
                                            arrayList3 = arrayList38;
                                            num3 = num;
                                            z5 = z20;
                                            hbXNwAu = VqSO4Lt;
                                            i3 = wDcZsq;
                                            kEWwzdu2 = qLct9R1Ik;
                                            nOXDWhz2 = nOXDWhz;
                                            z7 = z22;
                                            i4 = 1;
                                            fArr = BeCsUfuE;
                                            j2 = j;
                                            i5 = i2;
                                            yzolvGg = null;
                                        }
                                        if (yzolvGg == null || arrayList34.size() <= i4) {
                                            j3 = j2;
                                            arrayList4 = arrayList3;
                                        } else {
                                            gUgBW1mY gugbw1my = sSFW472l.f6rOkeW;
                                            arrayList4 = arrayList3;
                                            zeXYztq whjgU2 = sSFW472l.whjgU(((TeyuR) arrayList4.get(((Number) BVWVeKmIb.K54fJgGL(arrayList34)).intValue())).f6rOkeW().f6rOkeW(), str3);
                                            j3 = j2;
                                            Iterator it6 = BVWVeKmIb.ICM9sxe(arrayList34, 1).iterator();
                                            while (it6.hasNext()) {
                                                int intValue8 = ((Number) it6.next()).intValue();
                                                gUgBW1mY gugbw1my2 = sSFW472l.f6rOkeW;
                                                sSFW472l.f6rOkeW(((TeyuR) arrayList4.get(intValue8)).f6rOkeW().f6rOkeW(), str3, whjgU2);
                                            }
                                        }
                                        long f6rOkeW2 = yzolvGg != null ? yzolvGg.f6rOkeW() : j3;
                                        z8 = xkk1a6 == null && xkk1a6.UgSSdblux > f && jFnKp != null && DeqBrqJkz != null && jFnKp[3] > f && !arrayList4.isEmpty();
                                        long j7 = f6rOkeW2 / 32;
                                        long j8 = f6rOkeW2 / 16;
                                        DataModel_yluye VIhQS3 = EffectDef_AzTh91e.VIhQS3(f6rOkeW2, i3, i5);
                                        if (z8) {
                                            yluyeVar = VIhQS3;
                                            i6 = i3;
                                            DataModel_yluye udFZ2CUi3 = BitmapEffectRenderer_Merged.udFZ2CUi(j7, ((Number) VIhQS3.ezDzCv6()).intValue(), ((Number) yluyeVar.ul9uLJUM()).intValue());
                                            if (udFZ2CUi3 != null) {
                                                intValue = ((Number) udFZ2CUi3.ezDzCv6()).intValue() * ((Number) udFZ2CUi3.ul9uLJUM()).longValue() * 10;
                                                xkk1a = xkk1a6;
                                                kEWwzdu3 = LyrUgTu;
                                                if (z15) {
                                                    j4 = intValue;
                                                    i7 = i5;
                                                    j5 = f6rOkeW2;
                                                    longValue = 0;
                                                } else {
                                                    int intValue9 = ((Number) yluyeVar.ezDzCv6()).intValue();
                                                    int intValue10 = ((Number) yluyeVar.ul9uLJUM()).intValue();
                                                    j4 = intValue;
                                                    i7 = i5;
                                                    j5 = f6rOkeW2;
                                                    double min = Math.min(1.0d, Math.sqrt((j8 < 1 ? 1L : j8) / ((intValue10 * intValue9) * 6)));
                                                    int i35 = (int) (intValue9 * min);
                                                    if (i35 < 1) {
                                                        i35 = 1;
                                                    }
                                                    int i36 = (int) (intValue10 * min);
                                                    if (i36 < 1) {
                                                        i36 = 1;
                                                    }
                                                    longValue = i35 * Integer.valueOf(i36).longValue() * 6;
                                                }
                                                long j9 = j5 - ((j4 + longValue) * 4);
                                                if (Ads_z) {
                                                    eyVXRY2 = eyVXRY10;
                                                    i10 = 0;
                                                    arrayList5 = arrayList37;
                                                    Ads_i8 = i7;
                                                    UI_i9 = i6;
                                                } else {
                                                    eyVXRY2 = eyVXRY10;
                                                    arrayList5 = arrayList37;
                                                    Ads_i8 = i7;
                                                    if (q04ayw.HyZdy.f6rOkeW()) {
                                                        UI_i9 = i6;
                                                        i10 = 8;
                                                    } else {
                                                        UI_i9 = i6;
                                                        i10 = 4;
                                                    }
                                                }
                                                DataModel_yluye ETXmI = ETXmI(q04ayw, UI_i9, Ads_i8, arrayList5, j9, i10);
                                                arrayList6 = arrayList5;
                                                SM6IXxI sM6IXxI4 = (SM6IXxI) ETXmI.f6rOkeW();
                                                GWVbJ gWVbJ3 = (GWVbJ) ETXmI.whjgU();
                                                if (z8) {
                                                    udFZ2CUi = null;
                                                } else {
                                                    try {
                                                        udFZ2CUi = BitmapEffectRenderer_Merged.udFZ2CUi(j7, sM6IXxI4.f6rOkeW, sM6IXxI4.whjgU);
                                                    } catch (OutOfMemoryError e10) {
                                                        e = e10;
                                                        eyVXRY = eyVXRY2;
                                                        z3 = z5;
                                                        ywxpk = r17;
                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                        return ywxpk;
                                                    }
                                                }
                                                if (z15 || !z2) {
                                                    yluyeVar2 = null;
                                                } else {
                                                    int i37 = sM6IXxI4.f6rOkeW;
                                                    int i38 = sM6IXxI4.whjgU;
                                                    double min2 = Math.min(1.0d, Math.sqrt((j8 < 1 ? 1L : j8) / ((i37 * i38) * 6)));
                                                    int i39 = (int) (i37 * min2);
                                                    if (i39 < 1) {
                                                        i39 = 1;
                                                    }
                                                    Integer valueOf = Integer.valueOf(i39);
                                                    int i40 = (int) (i38 * min2);
                                                    if (i40 < 1) {
                                                        i40 = 1;
                                                    }
                                                    yluyeVar2 = new DataModel_yluye(valueOf, Integer.valueOf(i40));
                                                }
                                                yLL1s udFZ2CUi4 = oq9Xze3p.udFZ2CUi(arrayList4);
                                                arrayList7 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi4, 10));
                                                it2 = udFZ2CUi4.iterator();
                                                while (((vga4y9f) it2).hasNext()) {
                                                    try {
                                                        int nextInt = ((vga4y9f) it2).nextInt();
                                                        TeyuR teyuR2 = (TeyuR) arrayList4.get(nextInt);
                                                        daMj3 damj3 = (daMj3) y5Wb1RRUB.get(nextInt);
                                                        PoseTrack_gUo9vfan f6rOkeW3 = teyuR2.f6rOkeW().f6rOkeW();
                                                        iBO9FsVB ul9uLJUM3 = (f6rOkeW3.ezDzCv6() != null && damj3.ezDzCv6 == damj3.f6rOkeW() && damj3.ezDzCv6.f6rOkeW() == null) ? teyuR2.f6rOkeW().ul9uLJUM() : null;
                                                        PXmJg rGxYDgGQl = rGxYDgGQl(damj3, f6rOkeW3, teyuR2.f6rOkeW().whjgU, damj3.whjgU().ezDzCv6(), teyuR2.f6rOkeW().l844Z, ul9uLJUM3);
                                                        iBO9FsVB ibo9fsvb = ul9uLJUM3;
                                                        Iterator it7 = it2;
                                                        x2H0KUDb1 x2h0kudb1 = rGxYDgGQl.AAWjF6fH;
                                                        SM6IXxI sM6IXxI5 = sM6IXxI4;
                                                        w3fDSVV w3fdsvv = damj3.whjgU().whjgU().ul9uLJUM;
                                                        if (w3fdsvv == null) {
                                                            w3fdsvv = f6rOkeW3.ETXmI.HFMOOd6dn;
                                                        }
                                                        float[] fArr15 = jFnKp;
                                                        boolean NypfFTf = NypfFTf(f6rOkeW3, damj3.whjgU());
                                                        sidGeT8.getClass();
                                                        boolean z23 = z7;
                                                        boolean qLct9R1Ik2 = PoseTrack_SidGeT8.qLct9R1Ik(NypfFTf, z23);
                                                        ArrayList JYycKj = EffectDef_wUzRf.JYycKj(qLct9R1Ik2 ? Timeline_xc1.HyZdy(x2h0kudb1, w3fdsvv) : x2h0kudb1, damj3.whjgU().ezDzCv6());
                                                        float f8 = teyuR2.ezDzCv6;
                                                        List list2 = rGxYDgGQl.f6rOkeW;
                                                        ArrayList arrayList39 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                                        Iterator it8 = list2.iterator();
                                                        while (it8.hasNext()) {
                                                            arrayList39.add(((tCjCjJDw9) it8.next()).ul9uLJUM);
                                                        }
                                                        arrayList7.add(new bRV89UL(teyuR2, damj3, rGxYDgGQl, JYycKj, EffectDef_FnJjO.rGxYDgGQl(f8, arrayList39, ibo9fsvb), EffectDef_wUzRf.wZgCypW(EffectDef_wUzRf.JYycKj(x2h0kudb1, damj3.whjgU().ezDzCv6())), qLct9R1Ik2));
                                                        it2 = it7;
                                                        jFnKp = fArr15;
                                                        sM6IXxI4 = sM6IXxI5;
                                                        z7 = z23;
                                                    } catch (OutOfMemoryError UI_e11) {
                                                        e = UI_e11;
                                                        eyVXRY = eyVXRY2;
                                                        z3 = z5;
                                                        ywxpk = null;
                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                        return ywxpk;
                                                    }
                                                }
                                                sM6IXxI = sM6IXxI4;
                                                fArr2 = jFnKp;
                                                ArrayList arrayList40 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
                                                size = arrayList7.size();
                                                i11 = 0;
                                                while (i11 < size) {
                                                    Object obj6 = arrayList7.get(i11);
                                                    i11++;
                                                    arrayList40.add(Boolean.valueOf(((bRV89UL) obj6).l844Z));
                                                }
                                                ArrayList arrayList41 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
                                                size2 = arrayList7.size();
                                                i12 = 0;
                                                while (i12 < size2) {
                                                    Object obj7 = arrayList7.get(i12);
                                                    i12++;
                                                    arrayList41.add(Float.valueOf(((bRV89UL) obj7).whjgU()));
                                                }
                                                QVd7WzeM = EffectDef_FnJjO.QVd7WzeM(arrayList40, arrayList41);
                                                arrayList8 = new ArrayList();
                                                size3 = arrayList7.size();
                                                i13 = 0;
                                                while (i13 < size3) {
                                                    Object obj8 = arrayList7.get(i13);
                                                    i13++;
                                                    kD6XDyk.rinpGNjq6(((bRV89UL) obj8).ul9uLJUM(), arrayList8);
                                                }
                                                q04ayw.u7AVZt5 = null;
                                                a9fVfH659Arr = new A9fVfH659[arrayList7.size()];
                                                if (kEWwzdu3 == null && num3 != null) {
                                                    JPznM1 jPznM1 = ((bRV89UL) arrayList7.get(num3.intValue())).whjgU.UgSSdblux;
                                                    for (Object obj9 : jPznM1.whjgU().whjgU) {
                                                        if (EffectDef_kpF3wsvz.efpUr(((KluSSK) obj9).f6rOkeW, "key")) {
                                                            KluSSK kluSSK2 = (KluSSK) obj9;
                                                            if (fArr2 == null || xkk1a == null) {
                                                                xkk1a5 = xkk1a;
                                                            } else {
                                                                xkk1a5 = xkk1a;
                                                                if (xkk1a5.ADIKda) {
                                                                    fArr11 = fArr2;
                                                                    nRQYckxJL = EffectDef_wUzRf.nRQYckxJL(arrayList8, kluSSK2.whjgU, fArr11);
                                                                    if (nRQYckxJL == null) {
                                                                        float[] DeqBrqJkz2 = EffectDef_wUzRf.DeqBrqJkz(nRQYckxJL, kluSSK2.whjgU);
                                                                        System.nanoTime();
                                                                        a9fVfH659Arr2 = a9fVfH659Arr;
                                                                        yluyeVar3 = yluyeVar2;
                                                                        KEWwzdu kEWwzdu5 = kEWwzdu3;
                                                                        GLRender_NOXDWhz nOXDWhz7 = nOXDWhz2;
                                                                        Graphics_k91.RJNeFuOXC(nOXDWhz7, arrayList6, 1, new A6KEFT(q04ayw, kEWwzdu5, 2));
                                                                        int size13 = arrayList7.size();
                                                                        GLRender_NOXDWhz nOXDWhz8 = nOXDWhz7;
                                                                        arrayList11 = arrayList6;
                                                                        int i41 = 0;
                                                                        int i42 = 0;
                                                                        while (true) {
                                                                            GLRender_GAGLBUT gaglbut = q04ayw.nxY6Wnl;
                                                                            if (i41 < size13) {
                                                                                Object obj10 = arrayList7.get(i41);
                                                                                int i43 = i41 + 1;
                                                                                int i44 = i42 + 1;
                                                                                if (i42 < 0) {
                                                                                    oq9Xze3p.Je7HgT();
                                                                                    throw null;
                                                                                }
                                                                                bRV89UL brv89ul2 = (bRV89UL) obj10;
                                                                                eyVXRY2.ADIKda = brv89ul2;
                                                                                float[] fArr16 = fArr11;
                                                                                int i45 = gaglbut.ul9uLJUM;
                                                                                int i46 = gaglbut.l844Z;
                                                                                int i47 = gaglbut.UgSSdblux;
                                                                                int i48 = gaglbut.HFMOOd6dn;
                                                                                eCWVYlLI ecwvylli = new eCWVYlLI(i45, i46, i47, i48, i48);
                                                                                float[] BeCsUfuE3 = DepthMeshTextureRenderer.BeCsUfuE(DeqBrqJkz2, brv89ul2.whjgU.UgSSdblux.ezDzCv6());
                                                                                JPznM1 jPznM12 = jPznM1;
                                                                                boolean z24 = i42 == 0;
                                                                                xKk1A xkk1a7 = xkk1a5;
                                                                                DeqBrqJkz(q04ayw, brv89ul2, ecwvylli, BeCsUfuE3, z24, bZnQgG, gbidzl.f6rOkeW(), new fhVIOSq(brv89ul2, q04ayw, 2));
                                                                                QVd7WzeM = QVd7WzeM;
                                                                                xkk1a5 = xkk1a7;
                                                                                fArr11 = fArr16;
                                                                                i41 = i43;
                                                                                i42 = i44;
                                                                                size13 = size13;
                                                                                jPznM1 = jPznM12;
                                                                                DeqBrqJkz2 = DeqBrqJkz2;
                                                                                arrayList4 = arrayList4;
                                                                                sM6IXxI = sM6IXxI;
                                                                                nOXDWhz8 = nOXDWhz8;
                                                                            } else {
                                                                                float[] fArr17 = fArr11;
                                                                                JPznM1 jPznM13 = jPznM1;
                                                                                float[] fArr18 = DeqBrqJkz2;
                                                                                arrayList9 = arrayList4;
                                                                                arrayList10 = QVd7WzeM;
                                                                                sM6IXxI2 = sM6IXxI;
                                                                                nOXDWhz3 = nOXDWhz8;
                                                                                xkk1a2 = xkk1a5;
                                                                                eyVXRY2.ADIKda = null;
                                                                                System.nanoTime();
                                                                                int size14 = arrayList7.size();
                                                                                int i49 = 0;
                                                                                int i50 = 0;
                                                                                while (i50 < size14) {
                                                                                    Object obj11 = arrayList7.get(i50);
                                                                                    i50++;
                                                                                    int DataModel_i51 = i49 + 1;
                                                                                    if (i49 < 0) {
                                                                                        oq9Xze3p.Je7HgT();
                                                                                        throw null;
                                                                                    }
                                                                                    bRV89UL brv89ul3 = (bRV89UL) obj11;
                                                                                    Iterator it9 = brv89ul3.whjgU.UgSSdblux.whjgU().whjgU.iterator();
                                                                                    int UI_i52 = 0;
                                                                                    while (true) {
                                                                                        if (!it9.hasNext()) {
                                                                                            UI_i52 = -1;
                                                                                            break;
                                                                                        }
                                                                                        if (EffectDef_kpF3wsvz.efpUr(((KluSSK) it9.next()).f6rOkeW, "key")) {
                                                                                            break;
                                                                                        }
                                                                                        UI_i52++;
                                                                                    }
                                                                                    int i53 = UI_i52;
                                                                                    if (i53 >= 0) {
                                                                                        int i54 = gaglbut.l844Z;
                                                                                        int i55 = kEWwzdu5.f6rOkeW;
                                                                                        i28 = size14;
                                                                                        boolean z25 = gaglbut.whjgU;
                                                                                        w3fDSVV w3fdsvv2 = brv89ul3.whjgU.UgSSdblux.whjgU().ul9uLJUM;
                                                                                        if (w3fdsvv2 == null) {
                                                                                            w3fdsvv2 = brv89ul3.f6rOkeW().ETXmI.HFMOOd6dn;
                                                                                        }
                                                                                        a9fVfH659Arr2[i49] = new A9fVfH659(i54, fArr18, i55, z25, w3fdsvv2, i53);
                                                                                    } else {
                                                                                        i28 = size14;
                                                                                    }
                                                                                    i49 = DataModel_i51;
                                                                                    size14 = i28;
                                                                                }
                                                                                if (fArr17 != null) {
                                                                                    int i56 = gaglbut.l844Z;
                                                                                    int i57 = kEWwzdu5.f6rOkeW;
                                                                                    boolean z26 = gaglbut.whjgU;
                                                                                    w3fDSVV w3fdsvv3 = jPznM13.whjgU().ul9uLJUM;
                                                                                    if (w3fdsvv3 == null) {
                                                                                        w3fdsvv3 = ((bRV89UL) arrayList7.get(num3.intValue())).f6rOkeW().ETXmI.HFMOOd6dn;
                                                                                    }
                                                                                    a9fVfH6592 = new A9fVfH659(i56, fArr18, i57, z26, w3fdsvv3, 0);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        a9fVfH659Arr2 = a9fVfH659Arr;
                                                                        arrayList11 = arrayList6;
                                                                        yluyeVar3 = yluyeVar2;
                                                                        arrayList9 = arrayList4;
                                                                        arrayList10 = QVd7WzeM;
                                                                        sM6IXxI2 = sM6IXxI;
                                                                        nOXDWhz3 = nOXDWhz2;
                                                                        xkk1a2 = xkk1a5;
                                                                    }
                                                                    a9fVfH6592 = null;
                                                                    a9fVfH659 = a9fVfH6592;
                                                                }
                                                            }
                                                            fArr11 = null;
                                                            nRQYckxJL = EffectDef_wUzRf.nRQYckxJL(arrayList8, kluSSK2.whjgU, fArr11);
                                                            if (nRQYckxJL == null) {
                                                            }
                                                            a9fVfH6592 = null;
                                                            a9fVfH659 = a9fVfH6592;
                                                        }
                                                    }
                                                    throw new NoSuchElementException("Collection contains Ads_no element matching the predicate.");
                                                }
                                                a9fVfH659Arr2 = a9fVfH659Arr;
                                                yluyeVar3 = yluyeVar2;
                                                arrayList9 = arrayList4;
                                                arrayList10 = QVd7WzeM;
                                                sM6IXxI2 = sM6IXxI;
                                                xkk1a2 = xkk1a;
                                                nOXDWhz3 = nOXDWhz2;
                                                arrayList11 = arrayList6;
                                                a9fVfH659 = null;
                                                DataModel_TXEfk3 tXEfk33 = new DataModel_TXEfk3();
                                                eyVXRY3 = new DataModel_EyVXRY();
                                                srdR2Jx6 = q04ayw.NypfFTf;
                                                if (yzolvGg == null && DeqBrqJkz != null && srdR2Jx6.ADIKda() == null) {
                                                    GLRender_q04aYW q04ayw2 = q04ayw;
                                                    DataModel_EyVXRY eyVXRY11 = eyVXRY2;
                                                    ArrayList arrayList42 = arrayList9;
                                                    try {
                                                        wd1oe4 = new GLRender_wD1oe4(eyVXRY11, q04ayw2, arrayList34, arrayList42, 5);
                                                        try {
                                                            srdR2Jx62 = srdR2Jx6;
                                                            a9fVfH659Arr5 = a9fVfH659Arr2;
                                                            arrayList26 = arrayList11;
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            eyVXRY = eyVXRY11;
                                                            q04ayw = this;
                                                        } catch (OutOfMemoryError e13) {
                                                            e = e13;
                                                            eyVXRY = eyVXRY11;
                                                            q04ayw = this;
                                                            z3 = z5;
                                                            ywxpk = null;
                                                            q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                            return ywxpk;
                                                        }
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        eyVXRY = eyVXRY11;
                                                        q04ayw = q04ayw2;
                                                    } catch (OutOfMemoryError e15) {
                                                        e = e15;
                                                        eyVXRY = eyVXRY11;
                                                        q04ayw = q04ayw2;
                                                    }
                                                    try {
                                                        GLRender_yPs1z yps1z = new GLRender_yPs1z(arrayList7, this, DeqBrqJkz, arrayList34, eyVXRY3, a9fVfH659Arr5, arrayList26, eyVXRY11, yzolvGg, gbidzl, arrayList42);
                                                        arrayList12 = arrayList7;
                                                        q04ayw = this;
                                                        fArr3 = DeqBrqJkz;
                                                        eyVXRY4 = eyVXRY3;
                                                        a9fVfH659Arr2 = a9fVfH659Arr5;
                                                        arrayList14 = arrayList42;
                                                        arrayList13 = arrayList26;
                                                        eyVXRY = eyVXRY11;
                                                        try {
                                                            try {
                                                                tXEfk33.ADIKda = EffectDef_kpF3wsvz.efpUr(rDGqU.f6rOkeW(wd1oe4, yps1z), Boolean.TRUE);
                                                            } catch (Exception e16) {
                                                                e = e16;
                                                                Ads_z4 = false;
                                                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                                return null;
                                                            }
                                                        } catch (OutOfMemoryError e17) {
                                                            e = e17;
                                                            z3 = z5;
                                                            ywxpk = null;
                                                            q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                            return ywxpk;
                                                        }
                                                    } catch (Exception e18) {
                                                        e = e18;
                                                        q04ayw = this;
                                                        eyVXRY = eyVXRY11;
                                                        Ads_z4 = false;
                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                        return null;
                                                    } catch (OutOfMemoryError e19) {
                                                        e = e19;
                                                        q04ayw = this;
                                                        eyVXRY = eyVXRY11;
                                                    }
                                                } else {
                                                    eyVXRY4 = eyVXRY3;
                                                    srdR2Jx62 = srdR2Jx6;
                                                    arrayList12 = arrayList7;
                                                    eyVXRY = eyVXRY2;
                                                    fArr3 = DeqBrqJkz;
                                                    arrayList13 = arrayList11;
                                                    arrayList14 = arrayList9;
                                                }
                                                hBgMvx = q04ayw.nRQYckxJL;
                                                if (xkk1a2 != null && hBgMvx.whjgU == null) {
                                                    String str5 = mryGUuGQK.f6rOkeW;
                                                    hBgMvx.whjgU = GLRender_HBgMvx.pCMOplmOO(Gz2WjOltY.ezDzCv6, mryGUuGQK.f6rOkeW, mryGUuGQK.ul9uLJUM);
                                                }
                                                if (yluyeVar3 != null) {
                                                    if (xkk1a2 != null && hBgMvx.ezDzCv6 == null) {
                                                        String str6 = mryGUuGQK.f6rOkeW;
                                                        hBgMvx.ezDzCv6 = GLRender_HBgMvx.pCMOplmOO(Gz2WjOltY.ezDzCv6, mryGUuGQK.whjgU, mryGUuGQK.l844Z);
                                                    }
                                                    int size15 = arrayList12.size();
                                                    int i58 = 0;
                                                    while (i58 < size15) {
                                                        Object obj12 = arrayList12.get(i58);
                                                        i58++;
                                                        PXmJg pXmJg = ((bRV89UL) obj12).ezDzCv6;
                                                        hBgMvx.HFMOOd6dn(pXmJg.ADIKda != null, pXmJg.whjgU != null);
                                                    }
                                                }
                                                if (udFZ2CUi == null) {
                                                    if (xkk1a2 != null) {
                                                        UI_f7 = f;
                                                        if (((EffectDef_p54LN8d.j8bBm6Bc(xkk1a2.HFMOOd6dn, UI_f7, 1.0f) * ((Number) udFZ2CUi.ul9uLJUM()).intValue()) * 0.05f) / 4.0f > UI_f7) {
                                                            hBgMvx.f6rOkeW();
                                                        }
                                                    } else {
                                                        UI_f7 = f;
                                                    }
                                                    try {
                                                        int size16 = arrayList12.size();
                                                        int i59 = 0;
                                                        int i60 = 0;
                                                        while (i59 < size16) {
                                                            Object obj13 = arrayList12.get(i59);
                                                            int i61 = i59 + 1;
                                                            int i62 = i60 + 1;
                                                            if (i60 < 0) {
                                                                oq9Xze3p.Je7HgT();
                                                                throw null;
                                                            }
                                                            bRV89UL brv89ul4 = (bRV89UL) obj13;
                                                            List list3 = brv89ul4.ezDzCv6.f6rOkeW;
                                                            char c2 = '\n';
                                                            ArrayList arrayList43 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                                                            Iterator it10 = list3.iterator();
                                                            while (it10.hasNext()) {
                                                                arrayList43.add(((tCjCjJDw9) it10.next()).ul9uLJUM);
                                                            }
                                                            for (kwxop kwxopVar2 : BVWVeKmIb.bZnQgG(arrayList43)) {
                                                                PXmJg pXmJg2 = brv89ul4.ezDzCv6;
                                                                if (pXmJg2.ADIKda != null) {
                                                                    arrayList25 = arrayList12;
                                                                    kwxopVar = kwxopVar2;
                                                                    z12 = true;
                                                                } else {
                                                                    arrayList25 = arrayList12;
                                                                    kwxopVar = kwxopVar2;
                                                                    z12 = false;
                                                                }
                                                                if (a9fVfH659Arr2[i60] != null) {
                                                                    i27 = size16;
                                                                    z13 = true;
                                                                } else {
                                                                    i27 = size16;
                                                                    z13 = false;
                                                                }
                                                                if (pXmJg2.whjgU != null) {
                                                                    brv89ul = brv89ul4;
                                                                    z14 = true;
                                                                } else {
                                                                    brv89ul = brv89ul4;
                                                                    z14 = false;
                                                                }
                                                                ArrayList arrayList44 = arrayList25;
                                                                char c3 = c2;
                                                                float Ads_f9 = UI_f7;
                                                                bRV89UL brv89ul5 = brv89ul;
                                                                DataModel_TXEfk3 tXEfk34 = tXEfk33;
                                                                AAWjF6fH(q04ayw, kwxopVar, z12, z13, z14, false, false, true, 48);
                                                                arrayList12 = arrayList44;
                                                                c2 = c3;
                                                                size16 = i27;
                                                                UI_f7 = Ads_f9;
                                                                brv89ul4 = brv89ul5;
                                                                tXEfk33 = tXEfk34;
                                                            }
                                                            i59 = i61;
                                                            i60 = i62;
                                                        }
                                                        f2 = UI_f7;
                                                    } catch (Exception e20) {
                                                        e = e20;
                                                        Ads_z4 = false;
                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                        return null;
                                                    } catch (OutOfMemoryError e21) {
                                                        e = e21;
                                                        r17 = 0;
                                                        z3 = z5;
                                                        ywxpk = r17;
                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                        return ywxpk;
                                                    }
                                                } else {
                                                    f2 = f;
                                                }
                                                DataModel_TXEfk3 tXEfk35 = tXEfk33;
                                                r17 = 0;
                                                r17 = 0;
                                                r17 = 0;
                                                r17 = 0;
                                                ArrayList arrayList45 = arrayList12;
                                                final GLRender_lg0 lg0Var3 = q04ayw.IexGxNR;
                                                if (udFZ2CUi != null && xkk1a2 != null) {
                                                    f6 = xkk1a2.pCMOplmOO;
                                                    if (fArr2 != null && fArr3 != null) {
                                                        try {
                                                            intValue4 = ((Number) udFZ2CUi.f6rOkeW()).intValue();
                                                            intValue5 = ((Number) udFZ2CUi.whjgU()).intValue();
                                                            GLRender_NOXDWhz nOXDWhz9 = nOXDWhz3;
                                                            Graphics_k91.RJNeFuOXC(nOXDWhz9, arrayList13, 1, new GLRender_rCug6mX1(q04ayw, intValue4, intValue5, 2));
                                                            nxY6Wnl = BitmapEffectRenderer_Merged.nxY6Wnl(fArr2);
                                                            fArr9 = fArr2;
                                                            float wG8XtF = BitmapEffectRenderer_Merged.wG8XtF(EffectDef_wUzRf.lfEweIeJ(arrayList8, fArr9), f6);
                                                            nOXDWhz5 = nOXDWhz9;
                                                            try {
                                                                try {
                                                                    fArr10 = new float[2];
                                                                    try {
                                                                        fArr10[0] = f6;
                                                                    } catch (OutOfMemoryError e22) {
                                                                        e = e22;
                                                                    }
                                                                } catch (Exception e23) {
                                                                    e = e23;
                                                                }
                                                            } catch (OutOfMemoryError e24) {
                                                                e = e24;
                                                                hBgMvx = null;
                                                            }
                                                            try {
                                                                fArr10[1] = wG8XtF;
                                                                bgcmFTZeR = hBgMvx.ADIKda;
                                                                str = "Scene reflection not ensured";
                                                            } catch (OutOfMemoryError e25) {
                                                                e = e25;
                                                                hBgMvx = null;
                                                                q04ayw = this;
                                                                r17 = hBgMvx;
                                                                z3 = z5;
                                                                ywxpk = r17;
                                                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                return ywxpk;
                                                            }
                                                        } catch (Exception e26) {
                                                            e = e26;
                                                        } catch (OutOfMemoryError e27) {
                                                            e = e27;
                                                        }
                                                        if (bgcmFTZeR != null) {
                                                            throw new IllegalStateException("Scene reflection not ensured");
                                                        }
                                                        eCWVYlLI l844Z2 = bgcmFTZeR.ezDzCv6.l844Z();
                                                        xKk1A xkk1a8 = xkk1a2;
                                                        int size17 = arrayList10.size();
                                                        int i63 = 0;
                                                        int i64 = 0;
                                                        while (i63 < size17) {
                                                            GLRender_lg0 lg0Var4 = lg0Var3;
                                                            ArrayList arrayList46 = arrayList10;
                                                            try {
                                                                Object obj14 = arrayList46.get(i63);
                                                                int i65 = i63 + 1;
                                                                int i66 = i64 + 1;
                                                                if (i64 >= 0) {
                                                                    try {
                                                                        int intValue11 = ((Number) obj14).intValue();
                                                                        bRV89UL brv89ul6 = (bRV89UL) arrayList45.get(intValue11);
                                                                        eyVXRY.ADIKda = brv89ul6;
                                                                        try {
                                                                            JPznM1 IexGxNR = BitmapEffectRenderer_Merged.IexGxNR(JPznM1.f6rOkeW(brv89ul6.whjgU.UgSSdblux, null, null, null, TimelineKeyframeEngine.ezDzCv6, null, a9fVfH659Arr2[intValue11], 31), nxY6Wnl);
                                                                            float[] BeCsUfuE4 = DepthMeshTextureRenderer.BeCsUfuE(fArr3, IexGxNR.ezDzCv6());
                                                                            eCWVYlLI ecwvylli2 = l844Z2;
                                                                            brv89ul6.l844Z(BeCsUfuE4, IexGxNR.ezDzCv6());
                                                                            boolean z27 = !brv89ul6.f6rOkeW.whjgU.whjgU();
                                                                            if (i64 == 0) {
                                                                                str2 = str;
                                                                                z11 = true;
                                                                            } else {
                                                                                str2 = str;
                                                                                z11 = z16;
                                                                            }
                                                                            ArrayList arrayList47 = arrayList45;
                                                                            GLRender_HBgMvx hBgMvx6 = hBgMvx;
                                                                            ArrayList arrayList48 = arrayList8;
                                                                            float[] fArr19 = fArr10;
                                                                            float[] fArr20 = fArr3;
                                                                            int i67 = size17;
                                                                            DataModel_yluye yluyeVar7 = yluyeVar3;
                                                                            int i68 = intValue4;
                                                                            int i69 = intValue5;
                                                                            float[] fArr21 = nxY6Wnl;
                                                                            ArrayList arrayList49 = arrayList;
                                                                            GLRender_NOXDWhz nOXDWhz10 = nOXDWhz5;
                                                                            String str7 = str2;
                                                                            xKk1A xkk1a9 = xkk1a8;
                                                                            DataModel_TXEfk3 tXEfk36 = tXEfk35;
                                                                            eyVXRY9 = eyVXRY;
                                                                            float[] fArr22 = fArr9;
                                                                            arrayList10 = arrayList46;
                                                                            try {
                                                                                try {
                                                                                    jFnKp(this, brv89ul6, ecwvylli2, BeCsUfuE4, IexGxNR, z27, z11, false, gbidzl.f6rOkeW(), null, null, null, MediaCodec_L8WylxF6.LjzdkTaiR(fArr9, fArr10), false, 5888);
                                                                                    arrayList = arrayList49;
                                                                                    nxY6Wnl = fArr21;
                                                                                    fArr9 = fArr22;
                                                                                    lg0Var3 = lg0Var4;
                                                                                    i63 = i65;
                                                                                    i64 = i66;
                                                                                    l844Z2 = ecwvylli2;
                                                                                    hBgMvx = hBgMvx6;
                                                                                    fArr10 = fArr19;
                                                                                    fArr3 = fArr20;
                                                                                    size17 = i67;
                                                                                    xkk1a8 = xkk1a9;
                                                                                    eyVXRY = eyVXRY9;
                                                                                    yluyeVar3 = yluyeVar7;
                                                                                    arrayList45 = arrayList47;
                                                                                    arrayList8 = arrayList48;
                                                                                    tXEfk35 = tXEfk36;
                                                                                    intValue4 = i68;
                                                                                    intValue5 = i69;
                                                                                    str = str7;
                                                                                    nOXDWhz5 = nOXDWhz10;
                                                                                    z16 = false;
                                                                                    r17 = 0;
                                                                                } catch (OutOfMemoryError e28) {
                                                                                    e = e28;
                                                                                    q04ayw = this;
                                                                                    z3 = z5;
                                                                                    eyVXRY = eyVXRY9;
                                                                                    ywxpk = null;
                                                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                                    return ywxpk;
                                                                                }
                                                                            } catch (Exception e29) {
                                                                                e = e29;
                                                                            }
                                                                        } catch (Exception e30) {
                                                                            e = e30;
                                                                            eyVXRY9 = eyVXRY;
                                                                        } catch (OutOfMemoryError e31) {
                                                                            e = e31;
                                                                            eyVXRY9 = eyVXRY;
                                                                        }
                                                                    } catch (Exception e32) {
                                                                        e = e32;
                                                                        Ads_z4 = false;
                                                                        q04ayw = this;
                                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                                        return null;
                                                                    } catch (OutOfMemoryError e33) {
                                                                        e = e33;
                                                                        q04ayw = this;
                                                                        z3 = z5;
                                                                        ywxpk = null;
                                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                        return ywxpk;
                                                                    }
                                                                } else {
                                                                    eyVXRY9 = eyVXRY;
                                                                    try {
                                                                        oq9Xze3p.Je7HgT();
                                                                        r14 = null;
                                                                        try {
                                                                            throw null;
                                                                        } catch (OutOfMemoryError e34) {
                                                                            e = e34;
                                                                            q04ayw = this;
                                                                            ywxpk = r14;
                                                                            z3 = z5;
                                                                            eyVXRY = eyVXRY9;
                                                                            q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                            return ywxpk;
                                                                        }
                                                                    } catch (Exception e35) {
                                                                        e = e35;
                                                                    } catch (OutOfMemoryError e36) {
                                                                        e = e36;
                                                                        r14 = null;
                                                                    }
                                                                }
                                                                e = e29;
                                                                Ads_z4 = false;
                                                                q04ayw = this;
                                                                eyVXRY = eyVXRY9;
                                                            } catch (Exception e37) {
                                                                e = e37;
                                                                Ads_z4 = false;
                                                                q04ayw = this;
                                                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                                return null;
                                                            } catch (OutOfMemoryError e38) {
                                                                e = e38;
                                                                q04ayw = this;
                                                                z3 = z5;
                                                                ywxpk = r17;
                                                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                return ywxpk;
                                                            }
                                                            q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                            return null;
                                                        }
                                                        yluyeVar4 = yluyeVar3;
                                                        GLRender_lg0 lg0Var5 = lg0Var3;
                                                        final eCWVYlLI ecwvylli3 = l844Z2;
                                                        int i70 = intValue4;
                                                        int i71 = intValue5;
                                                        String str8 = str;
                                                        fArr4 = fArr3;
                                                        arrayList15 = arrayList45;
                                                        GLRender_HBgMvx hBgMvx7 = hBgMvx;
                                                        arrayList16 = arrayList8;
                                                        hBgMvx = r17;
                                                        arrayList17 = arrayList;
                                                        nOXDWhz4 = nOXDWhz5;
                                                        xKk1A xkk1a10 = xkk1a8;
                                                        tXEfk3 = tXEfk35;
                                                        c = 2;
                                                        try {
                                                            eyVXRY.ADIKda = hBgMvx;
                                                            xkk1a3 = xkk1a10;
                                                            f3 = 1.0f;
                                                            float f10 = i71;
                                                            float j8bBm6Bc = ((EffectDef_p54LN8d.j8bBm6Bc(xkk1a3.HFMOOd6dn, TimelineKeyframeEngine.ezDzCv6, 1.0f) * f10) * 0.05f) / 4.0f;
                                                            if (j8bBm6Bc > TimelineKeyframeEngine.ezDzCv6) {
                                                                final eCWVYlLI ezDzCv62 = hBgMvx7.ezDzCv6();
                                                                GLRender_BgcmFTZeR bgcmFTZeR2 = hBgMvx7.ADIKda;
                                                                if (bgcmFTZeR2 == null) {
                                                                    throw new IllegalStateException(str8);
                                                                }
                                                                final int UgSSdblux = bgcmFTZeR2.ezDzCv6.UgSSdblux();
                                                                final Xj59WMR f6rOkeW4 = hBgMvx7.f6rOkeW();
                                                                final int l844Z3 = hBgMvx7.l844Z();
                                                                final float f11 = j8bBm6Bc / i70;
                                                                lg0Var5.getClass();
                                                                final float f12 = TimelineKeyframeEngine.ezDzCv6;
                                                                lg0Var3 = lg0Var5;
                                                                try {
                                                                    Graphics_k91.RJNeFuOXC(lg0Var3, arrayList13, 1, new OeH2scV0n() { // from class: pZLxSb
                                                                        @Override // defpackage.OeH2scV0n
                                                                        public final Object f6rOkeW() {
                                                                            rE0U8N re0u8n = rE0U8N.this;
                                                                            Net_bTOPMZH btopmzh = new Net_bTOPMZH(re0u8n);
                                                                            PoseTrack_RG1xsfDXV.AAWjF6fH(re0u8n, ezDzCv62);
                                                                            Iterator it11 = oq9Xze3p.w1oFEcp8(2929, 2884, 3042).iterator();
                                                                            while (it11.hasNext()) {
                                                                                btopmzh.AAWjF6fH(((Number) it11.next()).intValue(), "disable");
                                                                            }
                                                                            Xj59WMR xj59WMR = f6rOkeW4;
                                                                            btopmzh.AAWjF6fH(xj59WMR.f6rOkeW, "useProgram");
                                                                            btopmzh.AAWjF6fH(33984, "activeTexture");
                                                                            btopmzh.QVd7WzeM(3553, UgSSdblux, "bindTexture");
                                                                            btopmzh.QVd7WzeM(xj59WMR.f6rOkeW("uSource"), 0, "sampler");
                                                                            btopmzh.K9OlLG(f11, f12, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, xj59WMR.f6rOkeW("uStep"));
                                                                            PoseTrack_RG1xsfDXV.yzolvGg(re0u8n, btopmzh, l844Z3, new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}, 2);
                                                                            rE0U8N.UgSSdblux(re0u8n, "checkError", null, null, 6);
                                                                            return RHta768t.f6rOkeW;
                                                                        }
                                                                    });
                                                                    final int ul9uLJUM4 = hBgMvx7.ul9uLJUM();
                                                                    final Xj59WMR f6rOkeW5 = hBgMvx7.f6rOkeW();
                                                                    final int l844Z4 = hBgMvx7.l844Z();
                                                                    final float f13 = j8bBm6Bc / f10;
                                                                    final float f14 = TimelineKeyframeEngine.ezDzCv6;
                                                                    i14 = 1;
                                                                    Graphics_k91.RJNeFuOXC(lg0Var3, arrayList13, 1, new OeH2scV0n() { // from class: pZLxSb
                                                                        @Override // defpackage.OeH2scV0n
                                                                        public final Object f6rOkeW() {
                                                                            rE0U8N re0u8n = rE0U8N.this;
                                                                            Net_bTOPMZH btopmzh = new Net_bTOPMZH(re0u8n);
                                                                            PoseTrack_RG1xsfDXV.AAWjF6fH(re0u8n, ecwvylli3);
                                                                            Iterator it11 = oq9Xze3p.w1oFEcp8(2929, 2884, 3042).iterator();
                                                                            while (it11.hasNext()) {
                                                                                btopmzh.AAWjF6fH(((Number) it11.next()).intValue(), "disable");
                                                                            }
                                                                            Xj59WMR xj59WMR = f6rOkeW5;
                                                                            btopmzh.AAWjF6fH(xj59WMR.f6rOkeW, "useProgram");
                                                                            btopmzh.AAWjF6fH(33984, "activeTexture");
                                                                            btopmzh.QVd7WzeM(3553, ul9uLJUM4, "bindTexture");
                                                                            btopmzh.QVd7WzeM(xj59WMR.f6rOkeW("uSource"), 0, "sampler");
                                                                            btopmzh.K9OlLG(f14, f13, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, xj59WMR.f6rOkeW("uStep"));
                                                                            PoseTrack_RG1xsfDXV.yzolvGg(re0u8n, btopmzh, l844Z4, new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}, 2);
                                                                            rE0U8N.UgSSdblux(re0u8n, "checkError", null, null, 6);
                                                                            return RHta768t.f6rOkeW;
                                                                        }
                                                                    });
                                                                    hBgMvx2 = hBgMvx7;
                                                                } catch (OutOfMemoryError e39) {
                                                                    e = e39;
                                                                    q04ayw = this;
                                                                    r17 = hBgMvx;
                                                                    z3 = z5;
                                                                    ywxpk = r17;
                                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                    return ywxpk;
                                                                }
                                                            } else {
                                                                lg0Var3 = lg0Var5;
                                                                i14 = 1;
                                                                hBgMvx2 = hBgMvx7;
                                                            }
                                                            GLRender_BgcmFTZeR bgcmFTZeR3 = hBgMvx2.ADIKda;
                                                            if (bgcmFTZeR3 == null) {
                                                                throw new IllegalStateException(str8);
                                                            }
                                                            i15 = bgcmFTZeR3.ezDzCv6.UgSSdblux();
                                                            float f15 = f3;
                                                            tXEfk32 = new DataModel_TXEfk3();
                                                            SM6IXxI sM6IXxI6 = sM6IXxI2;
                                                            float f16 = f15 / sM6IXxI6.f6rOkeW;
                                                            float f17 = f15 / sM6IXxI6.whjgU;
                                                            DataModel_TXEfk3 tXEfk37 = tXEfk3;
                                                            z9 = tXEfk37.ADIKda;
                                                            if (z9) {
                                                                srdR2Jx63 = srdR2Jx62;
                                                                gSV5U gsv5u = srdR2Jx63.ezDzCv6;
                                                                if (gsv5u == null) {
                                                                    throw new IllegalArgumentException("Required value was null.");
                                                                }
                                                                f4 = (gsv5u.f6rOkeW + i14) / 2;
                                                            } else {
                                                                srdR2Jx63 = srdR2Jx62;
                                                                f4 = TimelineKeyframeEngine.ezDzCv6;
                                                            }
                                                            if (z9) {
                                                                gSV5U gsv5u2 = srdR2Jx63.ezDzCv6;
                                                                if (gsv5u2 == null) {
                                                                    throw new IllegalArgumentException("Required value was null.");
                                                                }
                                                                f5 = (gsv5u2.whjgU + i14) / 2;
                                                            } else {
                                                                f5 = TimelineKeyframeEngine.ezDzCv6;
                                                            }
                                                            int i72 = i14;
                                                            float[] fArr23 = new float[4];
                                                            Ads_z4 = false;
                                                            fArr23[0] = f16;
                                                            fArr23[i72] = f17;
                                                            fArr23[c] = f4;
                                                            int i73 = 3;
                                                            fArr23[3] = f5;
                                                            ArrayList arrayList50 = new ArrayList();
                                                            size4 = arrayList10.size();
                                                            i16 = 0;
                                                            while (i16 < size4) {
                                                                ArrayList arrayList51 = arrayList10;
                                                                try {
                                                                    Object obj15 = arrayList51.get(i16);
                                                                    i16++;
                                                                    r17 = hBgMvx;
                                                                    ArrayList arrayList52 = arrayList15;
                                                                    try {
                                                                        if (!((bRV89UL) arrayList52.get(((Number) obj15).intValue())).l844Z) {
                                                                            arrayList50.add(obj15);
                                                                        }
                                                                        arrayList10 = arrayList51;
                                                                        arrayList15 = arrayList52;
                                                                        hBgMvx = r17;
                                                                    } catch (OutOfMemoryError e40) {
                                                                        e = e40;
                                                                        q04ayw = this;
                                                                        z3 = z5;
                                                                        ywxpk = r17;
                                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                        return ywxpk;
                                                                    }
                                                                } catch (Exception e41) {
                                                                    e = e41;
                                                                    q04ayw = this;
                                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                                    return null;
                                                                } catch (OutOfMemoryError e42) {
                                                                    e = e42;
                                                                    r17 = hBgMvx;
                                                                }
                                                            }
                                                            ArrayList arrayList53 = arrayList10;
                                                            r17 = hBgMvx;
                                                            ArrayList arrayList54 = arrayList15;
                                                            size5 = arrayList50.size();
                                                            i17 = 0;
                                                            while (i17 < size5) {
                                                                try {
                                                                    i23 = i17 + 1;
                                                                    intValue3 = ((Number) arrayList50.get(i17)).intValue();
                                                                    lg0Var2 = lg0Var3;
                                                                    hBgMvx5 = hBgMvx2;
                                                                    arrayList21 = arrayList53;
                                                                    a9fVfH659Arr4 = a9fVfH659Arr2;
                                                                    i24 = i73;
                                                                    gWVbJ2 = gWVbJ3;
                                                                    arrayList22 = arrayList50;
                                                                    sM6IXxI3 = sM6IXxI6;
                                                                    eyVXRY7 = eyVXRY;
                                                                    kEWwzdu4 = kEWwzdu2;
                                                                    eyVXRY8 = eyVXRY4;
                                                                    i25 = size5;
                                                                    arrayList23 = arrayList13;
                                                                    arrayList24 = arrayList54;
                                                                    i26 = i72;
                                                                } catch (Exception e43) {
                                                                    e = e43;
                                                                } catch (OutOfMemoryError e44) {
                                                                    e = e44;
                                                                }
                                                                try {
                                                                    wG8XtF(arrayList24, eyVXRY7, a9fVfH659Arr4, this, kEWwzdu4, arrayList23, gbidzl, tXEfk37, gWVbJ2, tXEfk32, sM6IXxI3, eyVXRY8, fArr23, intValue3);
                                                                    eyVXRY4 = eyVXRY8;
                                                                    i72 = i26;
                                                                    i17 = i23;
                                                                    size5 = i25;
                                                                    hBgMvx2 = hBgMvx5;
                                                                    i73 = i24;
                                                                    arrayList54 = arrayList24;
                                                                    eyVXRY = eyVXRY7;
                                                                    kEWwzdu2 = kEWwzdu4;
                                                                    sM6IXxI6 = sM6IXxI3;
                                                                    arrayList50 = arrayList22;
                                                                    arrayList13 = arrayList23;
                                                                    arrayList53 = arrayList21;
                                                                    a9fVfH659Arr2 = a9fVfH659Arr4;
                                                                    gWVbJ3 = gWVbJ2;
                                                                    lg0Var3 = lg0Var2;
                                                                } catch (Exception e45) {
                                                                    e = e45;
                                                                    eyVXRY = eyVXRY7;
                                                                    q04ayw = this;
                                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                                    return null;
                                                                } catch (OutOfMemoryError e46) {
                                                                    e = e46;
                                                                    eyVXRY = eyVXRY7;
                                                                    z3 = z5;
                                                                    q04ayw = this;
                                                                    ywxpk = r17;
                                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                    return ywxpk;
                                                                }
                                                            }
                                                            final GLRender_lg0 lg0Var6 = lg0Var3;
                                                            GLRender_HBgMvx hBgMvx8 = hBgMvx2;
                                                            ArrayList arrayList55 = arrayList53;
                                                            DataModel_EyVXRY eyVXRY12 = eyVXRY;
                                                            A9fVfH659[] a9fVfH659Arr6 = a9fVfH659Arr2;
                                                            DataModel_EyVXRY eyVXRY13 = eyVXRY4;
                                                            int i74 = i73;
                                                            GWVbJ gWVbJ4 = gWVbJ3;
                                                            final ArrayList arrayList56 = arrayList13;
                                                            SM6IXxI sM6IXxI7 = sM6IXxI6;
                                                            ArrayList arrayList57 = arrayList54;
                                                            KEWwzdu kEWwzdu6 = kEWwzdu2;
                                                            ?? r142 = i72;
                                                            if (xkk1a3 != null) {
                                                                try {
                                                                    float[] rj2oTU = EffectDef_wUzRf.rj2oTU(xkk1a3);
                                                                    final eCWVYlLI l844Z5 = gWVbJ4.l844Z();
                                                                    float f18 = xkk1a3.ezDzCv6;
                                                                    float f19 = xkk1a3.whjgU;
                                                                    float f20 = -f18;
                                                                    eyVXRY5 = eyVXRY12;
                                                                    try {
                                                                        try {
                                                                            float[] fArr24 = new float[12];
                                                                            fArr24[0] = f20;
                                                                            fArr24[r142 == true ? 1 : 0] = f19;
                                                                            fArr24[c] = f20;
                                                                            fArr24[i74] = f18;
                                                                            fArr24[4] = f19;
                                                                            fArr24[5] = f20;
                                                                            fArr24[6] = f20;
                                                                            fArr24[7] = f19;
                                                                            fArr24[8] = f18;
                                                                            fArr24[9] = f18;
                                                                            fArr24[10] = f19;
                                                                            fArr24[11] = f18;
                                                                            final hMFKyvODA hmfkyvoda = new hMFKyvODA(BeCsUfuE2, fArr, fArr24, rj2oTU, i15, xkk1a3.UgSSdblux, a9fVfH659, rj2oTU[i74] >= 0.999f ? r142 == true ? 1 : 0 : false);
                                                                            fArr6 = BeCsUfuE2;
                                                                            fArr5 = fArr;
                                                                            hBgMvx3 = hBgMvx8;
                                                                            Xj59WMR xj59WMR = hBgMvx3.whjgU;
                                                                            if (xj59WMR == null) {
                                                                                String str9 = mryGUuGQK.f6rOkeW;
                                                                                xj59WMR = GLRender_HBgMvx.pCMOplmOO(Gz2WjOltY.ezDzCv6, mryGUuGQK.f6rOkeW, mryGUuGQK.ul9uLJUM);
                                                                                hBgMvx3.whjgU = xj59WMR;
                                                                            }
                                                                            final Xj59WMR xj59WMR2 = xj59WMR;
                                                                            final int l844Z6 = hBgMvx3.l844Z();
                                                                            final boolean z28 = !tXEfk32.ADIKda;
                                                                            Boolean valueOf2 = Boolean.valueOf(sM6IXxI7.whjgU() > 0 ? r142 == true ? 1 : 0 : false);
                                                                            lg0Var6.getClass();
                                                                            OeH2scV0n oeH2scV0n = new OeH2scV0n() { // from class: zzUEa
                                                                                @Override // defpackage.OeH2scV0n
                                                                                public final Object f6rOkeW() {
                                                                                    final rE0U8N re0u8n = rE0U8N.this;
                                                                                    final eCWVYlLI ecwvylli4 = l844Z5;
                                                                                    final boolean z29 = z28;
                                                                                    final Xj59WMR xj59WMR3 = xj59WMR2;
                                                                                    final hMFKyvODA hmfkyvoda2 = hmfkyvoda;
                                                                                    final int i75 = l844Z6;
                                                                                    Graphics_k91.RJNeFuOXC(re0u8n, arrayList56, 6, new OeH2scV0n() { // from class: UKWfVXj
                                                                                        @Override // defpackage.OeH2scV0n
                                                                                        public final Object f6rOkeW() {
                                                                                            rE0U8N re0u8n2 = rE0U8N.this;
                                                                                            Net_bTOPMZH btopmzh = new Net_bTOPMZH(re0u8n2);
                                                                                            PoseTrack_RG1xsfDXV.AAWjF6fH(re0u8n2, ecwvylli4);
                                                                                            if (z29) {
                                                                                                PoseTrack_RG1xsfDXV.ETXmI(re0u8n2, new float[]{TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6});
                                                                                            }
                                                                                            Xj59WMR xj59WMR4 = xj59WMR3;
                                                                                            btopmzh.AAWjF6fH(xj59WMR4.f6rOkeW, "useProgram");
                                                                                            int f6rOkeW6 = xj59WMR4.f6rOkeW("uMvp");
                                                                                            hMFKyvODA hmfkyvoda3 = hmfkyvoda2;
                                                                                            float[] fArr25 = hmfkyvoda3.f6rOkeW;
                                                                                            int i76 = hmfkyvoda3.l844Z;
                                                                                            A9fVfH659 a9fVfH6593 = hmfkyvoda3.HFMOOd6dn;
                                                                                            btopmzh.ETXmI(f6rOkeW6, fArr25);
                                                                                            btopmzh.ETXmI(xj59WMR4.f6rOkeW("uModelView"), hmfkyvoda3.whjgU);
                                                                                            btopmzh.VqSO4Lt(xj59WMR4.f6rOkeW("uFloorColor"), hmfkyvoda3.ul9uLJUM);
                                                                                            int f6rOkeW7 = xj59WMR4.f6rOkeW("uFloorMode");
                                                                                            float f21 = TimelineKeyframeEngine.ezDzCv6;
                                                                                            float f22 = a9fVfH6593 != null ? 1.0f : 0.0f;
                                                                                            if (i76 != 0) {
                                                                                                f21 = EffectDef_p54LN8d.j8bBm6Bc(hmfkyvoda3.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                                                                            }
                                                                                            btopmzh.K9OlLG(f22, f21, 1.0f / r1.ul9uLJUM, 1.0f / r1.l844Z, f6rOkeW7);
                                                                                            btopmzh.AAWjF6fH(33984, "activeTexture");
                                                                                            btopmzh.QVd7WzeM(3553, i76, "bindTexture");
                                                                                            btopmzh.QVd7WzeM(xj59WMR4.f6rOkeW("uReflection"), 0, "sampler");
                                                                                            if (a9fVfH6593 != null) {
                                                                                                List list4 = Gz2WjOltY.f6rOkeW;
                                                                                                Gz2WjOltY.f6rOkeW(re0u8n2, xj59WMR4.whjgU, a9fVfH6593);
                                                                                            } else {
                                                                                                btopmzh.QVd7WzeM(xj59WMR4.f6rOkeW("uShadow"), 5, "sampler");
                                                                                            }
                                                                                            btopmzh.AAWjF6fH(2884, "disable");
                                                                                            btopmzh.AAWjF6fH(2929, "enable");
                                                                                            btopmzh.AAWjF6fH(515, "depthFunction");
                                                                                            btopmzh.AAWjF6fH(hmfkyvoda3.pCMOplmOO ? 1 : 0, "depthMask");
                                                                                            btopmzh.AAWjF6fH(3042, "enable");
                                                                                            rE0U8N.UgSSdblux(re0u8n2, "blendFunction", new int[]{1, 771, 1, 771}, null, 4);
                                                                                            rE0U8N.UgSSdblux(re0u8n2, "blendEquation", new int[]{32774, 32774}, null, 4);
                                                                                            PoseTrack_RG1xsfDXV.yzolvGg(re0u8n2, btopmzh, i75, hmfkyvoda3.ezDzCv6, 3);
                                                                                            rE0U8N.UgSSdblux(re0u8n2, "checkError", null, null, 6);
                                                                                            return RHta768t.f6rOkeW;
                                                                                        }
                                                                                    });
                                                                                    return RHta768t.f6rOkeW;
                                                                                }
                                                                            };
                                                                            lg0Var = lg0Var6;
                                                                            arrayList56 = arrayList56;
                                                                            EffectDef_dw.WfEYtijf(lg0Var, valueOf2, oeH2scV0n);
                                                                            tXEfk32.ADIKda = r142;
                                                                        } catch (Exception e47) {
                                                                            e = e47;
                                                                            q04ayw = this;
                                                                            eyVXRY = eyVXRY5;
                                                                            q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                                            return null;
                                                                        }
                                                                    } catch (OutOfMemoryError e48) {
                                                                        e = e48;
                                                                        q04ayw = this;
                                                                        z3 = z5;
                                                                        eyVXRY = eyVXRY5;
                                                                        ywxpk = r17;
                                                                        q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                        return ywxpk;
                                                                    }
                                                                } catch (Exception e49) {
                                                                    e = e49;
                                                                    eyVXRY5 = eyVXRY12;
                                                                    q04ayw = this;
                                                                    eyVXRY = eyVXRY5;
                                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                                                    return null;
                                                                } catch (OutOfMemoryError e50) {
                                                                    e = e50;
                                                                    eyVXRY5 = eyVXRY12;
                                                                    q04ayw = this;
                                                                    z3 = z5;
                                                                    eyVXRY = eyVXRY5;
                                                                    ywxpk = r17;
                                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                    return ywxpk;
                                                                }
                                                            } else {
                                                                eyVXRY5 = eyVXRY12;
                                                                fArr5 = fArr;
                                                                fArr6 = BeCsUfuE2;
                                                                lg0Var = lg0Var6;
                                                                hBgMvx3 = hBgMvx8;
                                                            }
                                                            ArrayList arrayList58 = new ArrayList();
                                                            size6 = arrayList55.size();
                                                            i18 = 0;
                                                            while (i18 < size6) {
                                                                float[] fArr25 = fArr5;
                                                                ArrayList arrayList59 = arrayList55;
                                                                A9fVfH659[] a9fVfH659Arr7 = a9fVfH659Arr6;
                                                                Object obj16 = arrayList59.get(i18);
                                                                i18++;
                                                                if (((bRV89UL) arrayList57.get(((Number) obj16).intValue())).l844Z) {
                                                                    arrayList58.add(obj16);
                                                                }
                                                                a9fVfH659Arr6 = a9fVfH659Arr7;
                                                                fArr5 = fArr25;
                                                                arrayList55 = arrayList59;
                                                            }
                                                            float[] fArr26 = fArr5;
                                                            A9fVfH659[] a9fVfH659Arr8 = a9fVfH659Arr6;
                                                            size7 = arrayList58.size();
                                                            i19 = 0;
                                                            while (i19 < size7) {
                                                                try {
                                                                    DataModel_i21 = i19 + 1;
                                                                    intValue2 = ((Number) arrayList58.get(i19)).intValue();
                                                                    a9fVfH659Arr3 = a9fVfH659Arr8;
                                                                    i22 = size7;
                                                                    arrayList19 = arrayList58;
                                                                    hBgMvx4 = hBgMvx3;
                                                                    xkk1a4 = xkk1a3;
                                                                    fArr8 = fArr26;
                                                                    arrayList20 = arrayList56;
                                                                    eyVXRY6 = eyVXRY5;
                                                                } catch (OutOfMemoryError e51) {
                                                                    e = e51;
                                                                    q04ayw = this;
                                                                    eyVXRY = eyVXRY5;
                                                                }
                                                                try {
                                                                    wG8XtF(arrayList57, eyVXRY6, a9fVfH659Arr3, this, kEWwzdu6, arrayList20, gbidzl, tXEfk37, gWVbJ4, tXEfk32, sM6IXxI7, eyVXRY13, fArr23, intValue2);
                                                                    arrayList56 = arrayList20;
                                                                    arrayList57 = arrayList57;
                                                                    a9fVfH659Arr8 = a9fVfH659Arr3;
                                                                    eyVXRY5 = eyVXRY6;
                                                                    sM6IXxI7 = sM6IXxI7;
                                                                    gWVbJ4 = gWVbJ4;
                                                                    fArr26 = fArr8;
                                                                    i19 = DataModel_i21;
                                                                    size7 = i22;
                                                                    xkk1a3 = xkk1a4;
                                                                    hBgMvx3 = hBgMvx4;
                                                                    fArr23 = fArr23;
                                                                    eyVXRY13 = eyVXRY13;
                                                                    arrayList58 = arrayList19;
                                                                } catch (Exception e52) {
                                                                    e = e52;
                                                                    eyVXRY = eyVXRY6;
                                                                    q04ayw = this;
                                                                } catch (OutOfMemoryError e53) {
                                                                    e = e53;
                                                                    eyVXRY = eyVXRY6;
                                                                    q04ayw = this;
                                                                    z3 = z5;
                                                                    ywxpk = r17;
                                                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                                    return ywxpk;
                                                                }
                                                            }
                                                            q04ayw = this;
                                                            ArrayList arrayList60 = arrayList57;
                                                            GLRender_HBgMvx hBgMvx9 = hBgMvx3;
                                                            GWVbJ gWVbJ5 = gWVbJ4;
                                                            SM6IXxI sM6IXxI8 = sM6IXxI7;
                                                            xKk1A xkk1a11 = xkk1a3;
                                                            float[] fArr27 = fArr26;
                                                            ArrayList arrayList61 = arrayList56;
                                                            eyVXRY = eyVXRY5;
                                                            int i75 = 15;
                                                            if (!tXEfk32.ADIKda) {
                                                                eCWVYlLI l844Z7 = gWVbJ5.l844Z();
                                                                float[] fArr28 = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
                                                                lg0Var.getClass();
                                                                Graphics_k91.RJNeFuOXC(lg0Var, arrayList61, 1, new GLRender_XMYt1(i75, lg0Var, l844Z7, fArr28));
                                                            }
                                                            System.nanoTime();
                                                            Graphics_k91.RJNeFuOXC(lg0Var, arrayList61, 1, new GLRender_N2FX9(8, gWVbJ5));
                                                            System.nanoTime();
                                                            DataModel_aPtHE apthe2 = new DataModel_aPtHE();
                                                            DataModel_aPtHE apthe3 = new DataModel_aPtHE();
                                                            yluyeVar5 = yluyeVar4;
                                                            if (yluyeVar5 != null) {
                                                                if (xkk1a11 != null) {
                                                                    ArrayList O6GpiiET = EffectDef_wUzRf.O6GpiiET(xkk1a11);
                                                                    r7 = new ArrayList(vughN.nRQYckxJL(O6GpiiET, 10));
                                                                    int size18 = O6GpiiET.size();
                                                                    int i76 = 0;
                                                                    while (i76 < size18) {
                                                                        Object obj17 = O6GpiiET.get(i76);
                                                                        i76++;
                                                                        r7.add(BitmapEffectRenderer_Merged.HyZdy(fArr27, (H2ruV) obj17));
                                                                    }
                                                                } else {
                                                                    r7 = r17;
                                                                }
                                                                if (r7 == 0) {
                                                                    r7 = iSrlW8ZYG.ADIKda;
                                                                }
                                                                DataModel_yluye LjzdkTaiR = EffectDef_wUzRf.LjzdkTaiR(BVWVeKmIb.UwABhz(r7, arrayList16), fArr4 != null ? EffectDef_wUzRf.VqSO4Lt(fArr4) : r17);
                                                                apthe2.ADIKda = ((Number) LjzdkTaiR.ezDzCv6()).floatValue();
                                                                apthe3.ADIKda = ((Number) LjzdkTaiR.ul9uLJUM()).floatValue();
                                                                GLRender_NOXDWhz nOXDWhz11 = nOXDWhz4;
                                                                Graphics_k91.RJNeFuOXC(nOXDWhz11, arrayList61, 1, new Billing_d7QC5z58(q04ayw, 17, yluyeVar5));
                                                                GWVbJ gWVbJ6 = hBgMvx9.AAWjF6fH;
                                                                String str10 = "Scene depth not ensured";
                                                                if (gWVbJ6 == null) {
                                                                    throw new IllegalStateException("Scene depth not ensured");
                                                                }
                                                                eCWVYlLI l844Z8 = gWVbJ6.l844Z();
                                                                ArrayList arrayList62 = new ArrayList();
                                                                int size19 = arrayList60.size();
                                                                int i77 = 0;
                                                                while (i77 < size19) {
                                                                    DataModel_yluye yluyeVar8 = yluyeVar5;
                                                                    Object obj18 = arrayList60.get(i77);
                                                                    i77++;
                                                                    List list4 = lZYtqcA.f6rOkeW;
                                                                    ArrayList arrayList63 = arrayList60;
                                                                    if (lZYtqcA.ul9uLJUM(((bRV89UL) obj18).ezDzCv6().ezDzCv6)) {
                                                                        arrayList62.add(obj18);
                                                                    }
                                                                    yluyeVar5 = yluyeVar8;
                                                                    arrayList60 = arrayList63;
                                                                }
                                                                arrayList18 = arrayList60;
                                                                DataModel_yluye yluyeVar9 = yluyeVar5;
                                                                int size20 = arrayList62.size();
                                                                GLRender_HBgMvx hBgMvx10 = hBgMvx9;
                                                                int i78 = 0;
                                                                int i79 = 0;
                                                                while (true) {
                                                                    float[] fArr29 = ICM9sxe;
                                                                    if (i79 < size20) {
                                                                        Object obj19 = arrayList62.get(i79);
                                                                        int i80 = i79 + 1;
                                                                        int i81 = i78 + 1;
                                                                        if (i78 < 0) {
                                                                            oq9Xze3p.Je7HgT();
                                                                            throw r17;
                                                                        }
                                                                        bRV89UL brv89ul7 = (bRV89UL) obj19;
                                                                        eyVXRY.ADIKda = brv89ul7;
                                                                        float[] fArr30 = brv89ul7.f6rOkeW.whjgU.whjgU;
                                                                        if (i78 == 0) {
                                                                            fArr7 = fArr30;
                                                                            z10 = true;
                                                                        } else {
                                                                            fArr7 = fArr30;
                                                                            z10 = false;
                                                                        }
                                                                        GLRender_NOXDWhz nOXDWhz12 = nOXDWhz11;
                                                                        Map f6rOkeW6 = gbidzl.f6rOkeW();
                                                                        ArrayList arrayList64 = arrayList62;
                                                                        int i82 = size20;
                                                                        fhVIOSq fhviosq = new fhVIOSq(q04ayw, brv89ul7, i74);
                                                                        String str11 = str10;
                                                                        M6ZM7EjC m6ZM7EjC = new M6ZM7EjC(21, q04ayw, apthe2, apthe3);
                                                                        GWVbJ gWVbJ7 = gWVbJ5;
                                                                        DataModel_aPtHE apthe4 = apthe3;
                                                                        eCWVYlLI ecwvylli4 = l844Z8;
                                                                        q04ayw.HyZdy(brv89ul7, ecwvylli4, fArr7, z10, fArr29, f6rOkeW6, fhviosq, m6ZM7EjC, 1.0f);
                                                                        l844Z8 = ecwvylli4;
                                                                        apthe3 = apthe4;
                                                                        hBgMvx10 = hBgMvx10;
                                                                        i79 = i80;
                                                                        i78 = i81;
                                                                        arrayList62 = arrayList64;
                                                                        nOXDWhz11 = nOXDWhz12;
                                                                        size20 = i82;
                                                                        fArr27 = fArr27;
                                                                        yluyeVar9 = yluyeVar9;
                                                                        str10 = str11;
                                                                        i74 = 3;
                                                                        gWVbJ5 = gWVbJ7;
                                                                    } else {
                                                                        yluyeVar6 = yluyeVar9;
                                                                        final GLRender_NOXDWhz nOXDWhz13 = nOXDWhz11;
                                                                        ArrayList arrayList65 = arrayList62;
                                                                        String str12 = str10;
                                                                        gWVbJ = gWVbJ5;
                                                                        final float[] fArr31 = fArr27;
                                                                        GLRender_HBgMvx hBgMvx11 = hBgMvx10;
                                                                        apthe = apthe3;
                                                                        final eCWVYlLI ecwvylli5 = l844Z8;
                                                                        eyVXRY.ADIKda = r17;
                                                                        if (xkk1a11 != null) {
                                                                            float f21 = xkk1a11.ezDzCv6;
                                                                            float f22 = xkk1a11.whjgU;
                                                                            float f23 = -f21;
                                                                            final float[] fArr32 = new float[12];
                                                                            fArr32[0] = f23;
                                                                            fArr32[1] = f22;
                                                                            fArr32[c] = f23;
                                                                            fArr32[3] = f21;
                                                                            fArr32[4] = f22;
                                                                            fArr32[5] = f23;
                                                                            fArr32[6] = f23;
                                                                            fArr32[7] = f22;
                                                                            fArr32[8] = f21;
                                                                            fArr32[9] = f21;
                                                                            fArr32[10] = f22;
                                                                            fArr32[11] = f21;
                                                                            Xj59WMR xj59WMR3 = hBgMvx11.ezDzCv6;
                                                                            if (xj59WMR3 == null) {
                                                                                String str13 = mryGUuGQK.f6rOkeW;
                                                                                xj59WMR3 = GLRender_HBgMvx.pCMOplmOO(Gz2WjOltY.ezDzCv6, mryGUuGQK.whjgU, mryGUuGQK.l844Z);
                                                                                hBgMvx11.ezDzCv6 = xj59WMR3;
                                                                            }
                                                                            final int l844Z9 = hBgMvx11.l844Z();
                                                                            final float f24 = apthe2.ADIKda;
                                                                            final float f25 = apthe.ADIKda;
                                                                            final boolean isEmpty = arrayList65.isEmpty();
                                                                            final float[] fArr33 = fArr6;
                                                                            final Xj59WMR xj59WMR4 = xj59WMR3;
                                                                            Graphics_k91.RJNeFuOXC(nOXDWhz13, arrayList61, 1, new OeH2scV0n() { // from class: VO3F2
                                                                                @Override // defpackage.OeH2scV0n
                                                                                public final Object f6rOkeW() {
                                                                                    rE0U8N re0u8n = rE0U8N.this;
                                                                                    Net_bTOPMZH btopmzh = new Net_bTOPMZH(re0u8n);
                                                                                    PoseTrack_RG1xsfDXV.AAWjF6fH(re0u8n, ecwvylli5);
                                                                                    if (isEmpty) {
                                                                                        PoseTrack_RG1xsfDXV.ETXmI(re0u8n, new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6});
                                                                                    }
                                                                                    Xj59WMR xj59WMR5 = xj59WMR4;
                                                                                    btopmzh.AAWjF6fH(xj59WMR5.f6rOkeW, "useProgram");
                                                                                    btopmzh.ETXmI(xj59WMR5.f6rOkeW("uMvp"), fArr33);
                                                                                    btopmzh.ETXmI(xj59WMR5.f6rOkeW("uModelView"), fArr31);
                                                                                    int f6rOkeW7 = xj59WMR5.f6rOkeW("uSceneDepth");
                                                                                    float f26 = f25;
                                                                                    float f27 = f24;
                                                                                    btopmzh.K9OlLG(f27, 1.0f / (f26 - f27), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW7);
                                                                                    btopmzh.AAWjF6fH(2884, "disable");
                                                                                    btopmzh.AAWjF6fH(3042, "disable");
                                                                                    btopmzh.AAWjF6fH(2929, "enable");
                                                                                    btopmzh.AAWjF6fH(515, "depthFunction");
                                                                                    btopmzh.AAWjF6fH(1, "depthMask");
                                                                                    PoseTrack_RG1xsfDXV.yzolvGg(re0u8n, btopmzh, l844Z9, fArr32, 3);
                                                                                    rE0U8N.UgSSdblux(re0u8n, "checkError", null, null, 6);
                                                                                    return RHta768t.f6rOkeW;
                                                                                }
                                                                            });
                                                                        } else if (arrayList65.isEmpty()) {
                                                                            Graphics_k91.RJNeFuOXC(nOXDWhz13, arrayList61, 1, new GLRender_XMYt1(15, nOXDWhz13, ecwvylli5, fArr29));
                                                                        }
                                                                        GWVbJ gWVbJ8 = hBgMvx11.AAWjF6fH;
                                                                        if (gWVbJ8 == null) {
                                                                            throw new IllegalStateException(str12);
                                                                        }
                                                                        i20 = gWVbJ8.UgSSdblux();
                                                                    }
                                                                }
                                                            } else {
                                                                arrayList18 = arrayList60;
                                                                yluyeVar6 = yluyeVar5;
                                                                gWVbJ = gWVbJ5;
                                                                apthe = apthe3;
                                                                i20 = 0;
                                                            }
                                                            j6 = q04ayw.CaRhJh1 + 1;
                                                            q04ayw.CaRhJh1 = j6;
                                                            if (j6 != 1 || j6 % 120 == 0) {
                                                                arrayList18.size();
                                                                arrayList17.size();
                                                                arrayList14.size();
                                                                if (!arrayList18.isEmpty()) {
                                                                    int size21 = arrayList18.size();
                                                                    int i83 = 0;
                                                                    int i84 = 0;
                                                                    while (i84 < size21) {
                                                                        ArrayList arrayList66 = arrayList18;
                                                                        Object obj20 = arrayList66.get(i84);
                                                                        i84++;
                                                                        if (((bRV89UL) obj20).l844Z && (i83 = i83 + 1) < 0) {
                                                                            oq9Xze3p.VIhQS3();
                                                                            throw null;
                                                                        }
                                                                        arrayList18 = arrayList66;
                                                                    }
                                                                }
                                                                if (udFZ2CUi != null) {
                                                                    Object ezDzCv63 = udFZ2CUi.ezDzCv6();
                                                                    Object ul9uLJUM5 = udFZ2CUi.ul9uLJUM();
                                                                    Objects.toString(ezDzCv63);
                                                                    Objects.toString(ul9uLJUM5);
                                                                }
                                                                if (yluyeVar6 != null) {
                                                                    Object ezDzCv64 = yluyeVar6.ezDzCv6();
                                                                    Object ul9uLJUM6 = yluyeVar6.ul9uLJUM();
                                                                    Objects.toString(ezDzCv64);
                                                                    Objects.toString(ul9uLJUM6);
                                                                }
                                                                System.nanoTime();
                                                            }
                                                            int UgSSdblux2 = gWVbJ.UgSSdblux();
                                                            int i85 = sM6IXxI8.f6rOkeW;
                                                            int i86 = sM6IXxI8.whjgU;
                                                            float whjgU3 = bC2Y2x3.whjgU();
                                                            float ezDzCv65 = bC2Y2x3.ezDzCv6();
                                                            float ul9uLJUM7 = bC2Y2x3.ul9uLJUM();
                                                            float f6rOkeW7 = bC2Y2x3.f6rOkeW();
                                                            long j10 = q04ayw.LjzdkTaiR + 1;
                                                            q04ayw.LjzdkTaiR = j10;
                                                            return new yWXPk(new LPY1tlpd(UgSSdblux2, i85, i86, whjgU3, ezDzCv65, ul9uLJUM7, f6rOkeW7, j10), i20, apthe2.ADIKda, apthe.ADIKda, hbXNwAu == HbXNwAu.QVd7WzeM);
                                                        } catch (OutOfMemoryError e54) {
                                                            e = e54;
                                                            q04ayw = this;
                                                            r17 = hBgMvx;
                                                            z3 = z5;
                                                            ywxpk = r17;
                                                            q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                                            return ywxpk;
                                                        }
                                                    }
                                                }
                                                yluyeVar4 = yluyeVar3;
                                                fArr4 = fArr3;
                                                arrayList15 = arrayList45;
                                                hBgMvx2 = hBgMvx;
                                                arrayList16 = arrayList8;
                                                hBgMvx = null;
                                                arrayList17 = arrayList;
                                                tXEfk3 = tXEfk35;
                                                nOXDWhz4 = nOXDWhz3;
                                                f3 = 1.0f;
                                                c = 2;
                                                xkk1a3 = xkk1a2;
                                                i14 = 1;
                                                i15 = 0;
                                                float f152 = f3;
                                                tXEfk32 = new DataModel_TXEfk3();
                                                SM6IXxI sM6IXxI62 = sM6IXxI2;
                                                float f162 = f152 / sM6IXxI62.f6rOkeW;
                                                float f172 = f152 / sM6IXxI62.whjgU;
                                                DataModel_TXEfk3 tXEfk372 = tXEfk3;
                                                z9 = tXEfk372.ADIKda;
                                                if (z9) {
                                                }
                                                if (z9) {
                                                }
                                                int i722 = i14;
                                                float[] fArr232 = new float[4];
                                                Ads_z4 = false;
                                                fArr232[0] = f162;
                                                fArr232[i722] = f172;
                                                fArr232[c] = f4;
                                                int i732 = 3;
                                                fArr232[3] = f5;
                                                ArrayList arrayList502 = new ArrayList();
                                                size4 = arrayList10.size();
                                                i16 = 0;
                                                while (i16 < size4) {
                                                }
                                                ArrayList arrayList532 = arrayList10;
                                                r17 = hBgMvx;
                                                ArrayList arrayList542 = arrayList15;
                                                size5 = arrayList502.size();
                                                i17 = 0;
                                                while (i17 < size5) {
                                                }
                                                final rE0U8N lg0Var62 = lg0Var3;
                                                GLRender_HBgMvx hBgMvx82 = hBgMvx2;
                                                ArrayList arrayList552 = arrayList532;
                                                DataModel_EyVXRY eyVXRY122 = eyVXRY;
                                                A9fVfH659[] a9fVfH659Arr62 = a9fVfH659Arr2;
                                                DataModel_EyVXRY eyVXRY132 = eyVXRY4;
                                                int i742 = i732;
                                                GWVbJ gWVbJ42 = gWVbJ3;
                                                final ArrayList arrayList562 = arrayList13;
                                                SM6IXxI sM6IXxI72 = sM6IXxI62;
                                                ArrayList arrayList572 = arrayList542;
                                                KEWwzdu kEWwzdu62 = kEWwzdu2;
                                                ?? r1422 = i722;
                                                if (xkk1a3 != null) {
                                                }
                                                ArrayList arrayList582 = new ArrayList();
                                                size6 = arrayList552.size();
                                                i18 = 0;
                                                while (i18 < size6) {
                                                }
                                                float[] fArr262 = fArr5;
                                                A9fVfH659[] a9fVfH659Arr82 = a9fVfH659Arr62;
                                                size7 = arrayList582.size();
                                                i19 = 0;
                                                while (i19 < size7) {
                                                }
                                                q04ayw = this;
                                                ArrayList arrayList602 = arrayList572;
                                                GLRender_HBgMvx hBgMvx92 = hBgMvx3;
                                                GWVbJ gWVbJ52 = gWVbJ42;
                                                SM6IXxI sM6IXxI82 = sM6IXxI72;
                                                xKk1A xkk1a112 = xkk1a3;
                                                float[] fArr272 = fArr262;
                                                ArrayList arrayList612 = arrayList562;
                                                eyVXRY = eyVXRY5;
                                                int i752 = 15;
                                                if (!tXEfk32.ADIKda) {
                                                }
                                                System.nanoTime();
                                                Graphics_k91.RJNeFuOXC(lg0Var, arrayList612, 1, new GLRender_N2FX9(8, gWVbJ52));
                                                System.nanoTime();
                                                DataModel_aPtHE apthe22 = new DataModel_aPtHE();
                                                DataModel_aPtHE apthe32 = new DataModel_aPtHE();
                                                yluyeVar5 = yluyeVar4;
                                                if (yluyeVar5 != null) {
                                                }
                                                j6 = q04ayw.CaRhJh1 + 1;
                                                q04ayw.CaRhJh1 = j6;
                                                if (j6 != 1) {
                                                }
                                                arrayList18.size();
                                                arrayList17.size();
                                                arrayList14.size();
                                                if (!arrayList18.isEmpty()) {
                                                }
                                                if (udFZ2CUi != null) {
                                                }
                                                if (yluyeVar6 != null) {
                                                }
                                                System.nanoTime();
                                                int UgSSdblux22 = gWVbJ.UgSSdblux();
                                                int i852 = sM6IXxI82.f6rOkeW;
                                                int i862 = sM6IXxI82.whjgU;
                                                float whjgU32 = bC2Y2x3.whjgU();
                                                float ezDzCv652 = bC2Y2x3.ezDzCv6();
                                                float ul9uLJUM72 = bC2Y2x3.ul9uLJUM();
                                                float f6rOkeW72 = bC2Y2x3.f6rOkeW();
                                                long j102 = q04ayw.LjzdkTaiR + 1;
                                                q04ayw.LjzdkTaiR = j102;
                                                return new yWXPk(new LPY1tlpd(UgSSdblux22, i852, i862, whjgU32, ezDzCv652, ul9uLJUM72, f6rOkeW72, j102), i20, apthe22.ADIKda, apthe.ADIKda, hbXNwAu == HbXNwAu.QVd7WzeM);
                                            }
                                        } else {
                                            yluyeVar = VIhQS3;
                                            i6 = i3;
                                        }
                                        xkk1a = xkk1a6;
                                        kEWwzdu3 = LyrUgTu;
                                        intValue = 0;
                                        if (z15) {
                                        }
                                        long j92 = j5 - ((j4 + longValue) * 4);
                                        if (Ads_z) {
                                        }
                                        DataModel_yluye ETXmI2 = ETXmI(q04ayw, UI_i9, Ads_i8, arrayList5, j92, i10);
                                        arrayList6 = arrayList5;
                                        SM6IXxI sM6IXxI42 = (SM6IXxI) ETXmI2.f6rOkeW();
                                        GWVbJ gWVbJ32 = (GWVbJ) ETXmI2.whjgU();
                                        if (z8) {
                                        }
                                        if (z15) {
                                        }
                                        yluyeVar2 = null;
                                        yLL1s udFZ2CUi42 = oq9Xze3p.udFZ2CUi(arrayList4);
                                        arrayList7 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi42, 10));
                                        it2 = udFZ2CUi42.iterator();
                                        while (((vga4y9f) it2).hasNext()) {
                                        }
                                        sM6IXxI = sM6IXxI42;
                                        fArr2 = jFnKp;
                                        ArrayList arrayList402 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
                                        size = arrayList7.size();
                                        i11 = 0;
                                        while (i11 < size) {
                                        }
                                        ArrayList arrayList412 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
                                        size2 = arrayList7.size();
                                        i12 = 0;
                                        while (i12 < size2) {
                                        }
                                        QVd7WzeM = EffectDef_FnJjO.QVd7WzeM(arrayList402, arrayList412);
                                        arrayList8 = new ArrayList();
                                        size3 = arrayList7.size();
                                        i13 = 0;
                                        while (i13 < size3) {
                                        }
                                        q04ayw.u7AVZt5 = null;
                                        a9fVfH659Arr = new A9fVfH659[arrayList7.size()];
                                        if (kEWwzdu3 == null) {
                                        }
                                        a9fVfH659Arr2 = a9fVfH659Arr;
                                        yluyeVar3 = yluyeVar2;
                                        arrayList9 = arrayList4;
                                        arrayList10 = QVd7WzeM;
                                        sM6IXxI2 = sM6IXxI;
                                        xkk1a2 = xkk1a;
                                        nOXDWhz3 = nOXDWhz2;
                                        arrayList11 = arrayList6;
                                        a9fVfH659 = null;
                                        DataModel_TXEfk3 tXEfk332 = new DataModel_TXEfk3();
                                        eyVXRY3 = new DataModel_EyVXRY();
                                        srdR2Jx6 = q04ayw.NypfFTf;
                                        if (yzolvGg == null) {
                                        }
                                        eyVXRY4 = eyVXRY3;
                                        srdR2Jx62 = srdR2Jx6;
                                        arrayList12 = arrayList7;
                                        eyVXRY = eyVXRY2;
                                        fArr3 = DeqBrqJkz;
                                        arrayList13 = arrayList11;
                                        arrayList14 = arrayList9;
                                        hBgMvx = q04ayw.nRQYckxJL;
                                        if (xkk1a2 != null) {
                                            String str52 = mryGUuGQK.f6rOkeW;
                                            hBgMvx.whjgU = GLRender_HBgMvx.pCMOplmOO(Gz2WjOltY.ezDzCv6, mryGUuGQK.f6rOkeW, mryGUuGQK.ul9uLJUM);
                                        }
                                        if (yluyeVar3 != null) {
                                        }
                                        if (udFZ2CUi == null) {
                                        }
                                        DataModel_TXEfk3 tXEfk352 = tXEfk332;
                                        r17 = 0;
                                        r17 = 0;
                                        r17 = 0;
                                        r17 = 0;
                                        ArrayList arrayList452 = arrayList12;
                                        final rE0U8N lg0Var32 = q04ayw.IexGxNR;
                                        if (udFZ2CUi != null) {
                                            f6 = xkk1a2.pCMOplmOO;
                                            if (fArr2 != null) {
                                                intValue4 = ((Number) udFZ2CUi.f6rOkeW()).intValue();
                                                intValue5 = ((Number) udFZ2CUi.whjgU()).intValue();
                                                GLRender_NOXDWhz nOXDWhz92 = nOXDWhz3;
                                                Graphics_k91.RJNeFuOXC(nOXDWhz92, arrayList13, 1, new GLRender_rCug6mX1(q04ayw, intValue4, intValue5, 2));
                                                nxY6Wnl = BitmapEffectRenderer_Merged.nxY6Wnl(fArr2);
                                                fArr9 = fArr2;
                                                float wG8XtF2 = BitmapEffectRenderer_Merged.wG8XtF(EffectDef_wUzRf.lfEweIeJ(arrayList8, fArr9), f6);
                                                nOXDWhz5 = nOXDWhz92;
                                                fArr10 = new float[2];
                                                fArr10[0] = f6;
                                                fArr10[1] = wG8XtF2;
                                                bgcmFTZeR = hBgMvx.ADIKda;
                                                str = "Scene reflection not ensured";
                                                if (bgcmFTZeR != null) {
                                                }
                                            }
                                        }
                                        yluyeVar4 = yluyeVar3;
                                        fArr4 = fArr3;
                                        arrayList15 = arrayList452;
                                        hBgMvx2 = hBgMvx;
                                        arrayList16 = arrayList8;
                                        hBgMvx = null;
                                        arrayList17 = arrayList;
                                        tXEfk3 = tXEfk352;
                                        nOXDWhz4 = nOXDWhz3;
                                        f3 = 1.0f;
                                        c = 2;
                                        xkk1a3 = xkk1a2;
                                        i14 = 1;
                                        i15 = 0;
                                        float f1522 = f3;
                                        tXEfk32 = new DataModel_TXEfk3();
                                        SM6IXxI sM6IXxI622 = sM6IXxI2;
                                        float f1622 = f1522 / sM6IXxI622.f6rOkeW;
                                        float f1722 = f1522 / sM6IXxI622.whjgU;
                                        DataModel_TXEfk3 tXEfk3722 = tXEfk3;
                                        z9 = tXEfk3722.ADIKda;
                                        if (z9) {
                                        }
                                        if (z9) {
                                        }
                                        int i7222 = i14;
                                        float[] fArr2322 = new float[4];
                                        Ads_z4 = false;
                                        fArr2322[0] = f1622;
                                        fArr2322[i7222] = f1722;
                                        fArr2322[c] = f4;
                                        int i7322 = 3;
                                        fArr2322[3] = f5;
                                        ArrayList arrayList5022 = new ArrayList();
                                        size4 = arrayList10.size();
                                        i16 = 0;
                                        while (i16 < size4) {
                                        }
                                        ArrayList arrayList5322 = arrayList10;
                                        r17 = hBgMvx;
                                        ArrayList arrayList5422 = arrayList15;
                                        size5 = arrayList5022.size();
                                        i17 = 0;
                                        while (i17 < size5) {
                                        }
                                        final rE0U8N lg0Var622 = lg0Var32;
                                        GLRender_HBgMvx hBgMvx822 = hBgMvx2;
                                        ArrayList arrayList5522 = arrayList5322;
                                        DataModel_EyVXRY eyVXRY1222 = eyVXRY;
                                        A9fVfH659[] a9fVfH659Arr622 = a9fVfH659Arr2;
                                        DataModel_EyVXRY eyVXRY1322 = eyVXRY4;
                                        int i7422 = i7322;
                                        GWVbJ gWVbJ422 = gWVbJ32;
                                        final ArrayList arrayList5622 = arrayList13;
                                        SM6IXxI sM6IXxI722 = sM6IXxI622;
                                        ArrayList arrayList5722 = arrayList5422;
                                        KEWwzdu kEWwzdu622 = kEWwzdu2;
                                        ?? r14222 = i7222;
                                        if (xkk1a3 != null) {
                                        }
                                        ArrayList arrayList5822 = new ArrayList();
                                        size6 = arrayList5522.size();
                                        i18 = 0;
                                        while (i18 < size6) {
                                        }
                                        float[] fArr2622 = fArr5;
                                        A9fVfH659[] a9fVfH659Arr822 = a9fVfH659Arr622;
                                        size7 = arrayList5822.size();
                                        i19 = 0;
                                        while (i19 < size7) {
                                        }
                                        q04ayw = this;
                                        ArrayList arrayList6022 = arrayList5722;
                                        GLRender_HBgMvx hBgMvx922 = hBgMvx3;
                                        GWVbJ gWVbJ522 = gWVbJ422;
                                        SM6IXxI sM6IXxI822 = sM6IXxI722;
                                        xKk1A xkk1a1122 = xkk1a3;
                                        float[] fArr2722 = fArr2622;
                                        ArrayList arrayList6122 = arrayList5622;
                                        eyVXRY = eyVXRY5;
                                        int i7522 = 15;
                                        if (!tXEfk32.ADIKda) {
                                        }
                                        System.nanoTime();
                                        Graphics_k91.RJNeFuOXC(lg0Var, arrayList6122, 1, new GLRender_N2FX9(8, gWVbJ522));
                                        System.nanoTime();
                                        DataModel_aPtHE apthe222 = new DataModel_aPtHE();
                                        DataModel_aPtHE apthe322 = new DataModel_aPtHE();
                                        yluyeVar5 = yluyeVar4;
                                        if (yluyeVar5 != null) {
                                        }
                                        j6 = q04ayw.CaRhJh1 + 1;
                                        q04ayw.CaRhJh1 = j6;
                                        if (j6 != 1) {
                                        }
                                        arrayList18.size();
                                        arrayList17.size();
                                        arrayList14.size();
                                        if (!arrayList18.isEmpty()) {
                                        }
                                        if (udFZ2CUi != null) {
                                        }
                                        if (yluyeVar6 != null) {
                                        }
                                        System.nanoTime();
                                        int UgSSdblux222 = gWVbJ.UgSSdblux();
                                        int i8522 = sM6IXxI822.f6rOkeW;
                                        int i8622 = sM6IXxI822.whjgU;
                                        float whjgU322 = bC2Y2x3.whjgU();
                                        float ezDzCv6522 = bC2Y2x3.ezDzCv6();
                                        float ul9uLJUM722 = bC2Y2x3.ul9uLJUM();
                                        float f6rOkeW722 = bC2Y2x3.f6rOkeW();
                                        long j1022 = q04ayw.LjzdkTaiR + 1;
                                        q04ayw.LjzdkTaiR = j1022;
                                        return new yWXPk(new LPY1tlpd(UgSSdblux222, i8522, i8622, whjgU322, ezDzCv6522, ul9uLJUM722, f6rOkeW722, j1022), i20, apthe222.ADIKda, apthe.ADIKda, hbXNwAu == HbXNwAu.QVd7WzeM);
                                    }
                                } catch (OutOfMemoryError e55) {
                                    e = e55;
                                    eyVXRY = eyVXRY10;
                                    z3 = z20;
                                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                                    return ywxpk;
                                }
                            }
                            z6 = false;
                            if (LyrUgTu == null) {
                            }
                            if (kEWwzdu != null) {
                            }
                            yLL1s udFZ2CUi22 = oq9Xze3p.udFZ2CUi(arrayList2);
                            ArrayList arrayList342 = new ArrayList();
                            it = udFZ2CUi22.iterator();
                            while (true) {
                                vga4y9fVar = (vga4y9f) it;
                                if (!vga4y9fVar.hasNext()) {
                                }
                                e = e4;
                                q04ayw = this;
                                eyVXRY = eyVXRY10;
                                Ads_z4 = false;
                                z5 = z20;
                                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                                return null;
                                q04ayw = this;
                                arrayList2 = arrayList36;
                                z6 = z21;
                                ul9uLJUM2 = arrayList35;
                            }
                            ArrayList arrayList372 = ul9uLJUM2;
                            boolean z222 = z6;
                            ArrayList arrayList382 = arrayList2;
                            num2 = (Integer) BVWVeKmIb.Jtx7w0m(arrayList342);
                            if (num2 != null) {
                            }
                            if (yzolvGg == null) {
                            }
                            j3 = j2;
                            arrayList4 = arrayList3;
                            if (yzolvGg != null) {
                            }
                            if (xkk1a6 == null) {
                            }
                            long j72 = f6rOkeW2 / 32;
                            long j82 = f6rOkeW2 / 16;
                            DataModel_yluye VIhQS32 = EffectDef_AzTh91e.VIhQS3(f6rOkeW2, i3, i5);
                            if (z8) {
                            }
                            xkk1a = xkk1a6;
                            kEWwzdu3 = LyrUgTu;
                            intValue = 0;
                            if (z15) {
                            }
                            long j922 = j5 - ((j4 + longValue) * 4);
                            if (Ads_z) {
                            }
                            DataModel_yluye ETXmI22 = ETXmI(q04ayw, UI_i9, Ads_i8, arrayList5, j922, i10);
                            arrayList6 = arrayList5;
                            SM6IXxI sM6IXxI422 = (SM6IXxI) ETXmI22.f6rOkeW();
                            GWVbJ gWVbJ322 = (GWVbJ) ETXmI22.whjgU();
                            if (z8) {
                            }
                            if (z15) {
                            }
                            yluyeVar2 = null;
                            yLL1s udFZ2CUi422 = oq9Xze3p.udFZ2CUi(arrayList4);
                            arrayList7 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi422, 10));
                            it2 = udFZ2CUi422.iterator();
                            while (((vga4y9f) it2).hasNext()) {
                            }
                            sM6IXxI = sM6IXxI422;
                            fArr2 = jFnKp;
                            ArrayList arrayList4022 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
                            size = arrayList7.size();
                            i11 = 0;
                            while (i11 < size) {
                            }
                            ArrayList arrayList4122 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
                            size2 = arrayList7.size();
                            i12 = 0;
                            while (i12 < size2) {
                            }
                            QVd7WzeM = EffectDef_FnJjO.QVd7WzeM(arrayList4022, arrayList4122);
                            arrayList8 = new ArrayList();
                            size3 = arrayList7.size();
                            i13 = 0;
                            while (i13 < size3) {
                            }
                            q04ayw.u7AVZt5 = null;
                            a9fVfH659Arr = new A9fVfH659[arrayList7.size()];
                            if (kEWwzdu3 == null) {
                            }
                            a9fVfH659Arr2 = a9fVfH659Arr;
                            yluyeVar3 = yluyeVar2;
                            arrayList9 = arrayList4;
                            arrayList10 = QVd7WzeM;
                            sM6IXxI2 = sM6IXxI;
                            xkk1a2 = xkk1a;
                            nOXDWhz3 = nOXDWhz2;
                            arrayList11 = arrayList6;
                            a9fVfH659 = null;
                            DataModel_TXEfk3 tXEfk3322 = new DataModel_TXEfk3();
                            eyVXRY3 = new DataModel_EyVXRY();
                            srdR2Jx6 = q04ayw.NypfFTf;
                            if (yzolvGg == null) {
                            }
                            eyVXRY4 = eyVXRY3;
                            srdR2Jx62 = srdR2Jx6;
                            arrayList12 = arrayList7;
                            eyVXRY = eyVXRY2;
                            fArr3 = DeqBrqJkz;
                            arrayList13 = arrayList11;
                            arrayList14 = arrayList9;
                            hBgMvx = q04ayw.nRQYckxJL;
                            if (xkk1a2 != null) {
                            }
                            if (yluyeVar3 != null) {
                            }
                            if (udFZ2CUi == null) {
                            }
                            DataModel_TXEfk3 tXEfk3522 = tXEfk3322;
                            r17 = 0;
                            r17 = 0;
                            r17 = 0;
                            r17 = 0;
                            ArrayList arrayList4522 = arrayList12;
                            final rE0U8N lg0Var322 = q04ayw.IexGxNR;
                            if (udFZ2CUi != null) {
                            }
                            yluyeVar4 = yluyeVar3;
                            fArr4 = fArr3;
                            arrayList15 = arrayList4522;
                            hBgMvx2 = hBgMvx;
                            arrayList16 = arrayList8;
                            hBgMvx = null;
                            arrayList17 = arrayList;
                            tXEfk3 = tXEfk3522;
                            nOXDWhz4 = nOXDWhz3;
                            f3 = 1.0f;
                            c = 2;
                            xkk1a3 = xkk1a2;
                            i14 = 1;
                            i15 = 0;
                            float f15222 = f3;
                            tXEfk32 = new DataModel_TXEfk3();
                            SM6IXxI sM6IXxI6222 = sM6IXxI2;
                            float f16222 = f15222 / sM6IXxI6222.f6rOkeW;
                            float f17222 = f15222 / sM6IXxI6222.whjgU;
                            DataModel_TXEfk3 tXEfk37222 = tXEfk3;
                            z9 = tXEfk37222.ADIKda;
                            if (z9) {
                            }
                            if (z9) {
                            }
                            int i72222 = i14;
                            float[] fArr23222 = new float[4];
                            Ads_z4 = false;
                            fArr23222[0] = f16222;
                            fArr23222[i72222] = f17222;
                            fArr23222[c] = f4;
                            int i73222 = 3;
                            fArr23222[3] = f5;
                            ArrayList arrayList50222 = new ArrayList();
                            size4 = arrayList10.size();
                            i16 = 0;
                            while (i16 < size4) {
                            }
                            ArrayList arrayList53222 = arrayList10;
                            r17 = hBgMvx;
                            ArrayList arrayList54222 = arrayList15;
                            size5 = arrayList50222.size();
                            i17 = 0;
                            while (i17 < size5) {
                            }
                            final rE0U8N lg0Var6222 = lg0Var322;
                            GLRender_HBgMvx hBgMvx8222 = hBgMvx2;
                            ArrayList arrayList55222 = arrayList53222;
                            DataModel_EyVXRY eyVXRY12222 = eyVXRY;
                            A9fVfH659[] a9fVfH659Arr6222 = a9fVfH659Arr2;
                            DataModel_EyVXRY eyVXRY13222 = eyVXRY4;
                            int i74222 = i73222;
                            GWVbJ gWVbJ4222 = gWVbJ322;
                            final ArrayList arrayList56222 = arrayList13;
                            SM6IXxI sM6IXxI7222 = sM6IXxI6222;
                            ArrayList arrayList57222 = arrayList54222;
                            KEWwzdu kEWwzdu6222 = kEWwzdu2;
                            ?? r142222 = i72222;
                            if (xkk1a3 != null) {
                            }
                            ArrayList arrayList58222 = new ArrayList();
                            size6 = arrayList55222.size();
                            i18 = 0;
                            while (i18 < size6) {
                            }
                            float[] fArr26222 = fArr5;
                            A9fVfH659[] a9fVfH659Arr8222 = a9fVfH659Arr6222;
                            size7 = arrayList58222.size();
                            i19 = 0;
                            while (i19 < size7) {
                            }
                            q04ayw = this;
                            ArrayList arrayList60222 = arrayList57222;
                            GLRender_HBgMvx hBgMvx9222 = hBgMvx3;
                            GWVbJ gWVbJ5222 = gWVbJ4222;
                            SM6IXxI sM6IXxI8222 = sM6IXxI7222;
                            xKk1A xkk1a11222 = xkk1a3;
                            float[] fArr27222 = fArr26222;
                            ArrayList arrayList61222 = arrayList56222;
                            eyVXRY = eyVXRY5;
                            int i75222 = 15;
                            if (!tXEfk32.ADIKda) {
                            }
                            System.nanoTime();
                            Graphics_k91.RJNeFuOXC(lg0Var, arrayList61222, 1, new GLRender_N2FX9(8, gWVbJ5222));
                            System.nanoTime();
                            DataModel_aPtHE apthe2222 = new DataModel_aPtHE();
                            DataModel_aPtHE apthe3222 = new DataModel_aPtHE();
                            yluyeVar5 = yluyeVar4;
                            if (yluyeVar5 != null) {
                            }
                            j6 = q04ayw.CaRhJh1 + 1;
                            q04ayw.CaRhJh1 = j6;
                            if (j6 != 1) {
                            }
                            arrayList18.size();
                            arrayList17.size();
                            arrayList14.size();
                            if (!arrayList18.isEmpty()) {
                            }
                            if (udFZ2CUi != null) {
                            }
                            if (yluyeVar6 != null) {
                            }
                            System.nanoTime();
                            int UgSSdblux2222 = gWVbJ.UgSSdblux();
                            int i85222 = sM6IXxI8222.f6rOkeW;
                            int i86222 = sM6IXxI8222.whjgU;
                            float whjgU3222 = bC2Y2x3.whjgU();
                            float ezDzCv65222 = bC2Y2x3.ezDzCv6();
                            float ul9uLJUM7222 = bC2Y2x3.ul9uLJUM();
                            float f6rOkeW7222 = bC2Y2x3.f6rOkeW();
                            long j10222 = q04ayw.LjzdkTaiR + 1;
                            q04ayw.LjzdkTaiR = j10222;
                            return new yWXPk(new LPY1tlpd(UgSSdblux2222, i85222, i86222, whjgU3222, ezDzCv65222, ul9uLJUM7222, f6rOkeW7222, j10222), i20, apthe2222.ADIKda, apthe.ADIKda, hbXNwAu == HbXNwAu.QVd7WzeM);
                        }
                    }
                    ArrayList arrayList582222 = new ArrayList();
                    size6 = arrayList55222.size();
                    i18 = 0;
                    while (i18 < size6) {
                    }
                    float[] fArr262222 = fArr5;
                    A9fVfH659[] a9fVfH659Arr82222 = a9fVfH659Arr6222;
                    size7 = arrayList582222.size();
                    i19 = 0;
                    while (i19 < size7) {
                    }
                    q04ayw = this;
                    ArrayList arrayList602222 = arrayList57222;
                    GLRender_HBgMvx hBgMvx92222 = hBgMvx3;
                    GWVbJ gWVbJ52222 = gWVbJ4222;
                    SM6IXxI sM6IXxI82222 = sM6IXxI7222;
                    xKk1A xkk1a112222 = xkk1a3;
                    float[] fArr272222 = fArr262222;
                    ArrayList arrayList612222 = arrayList56222;
                    eyVXRY = eyVXRY5;
                    int i752222 = 15;
                    if (!tXEfk32.ADIKda) {
                    }
                    System.nanoTime();
                    Graphics_k91.RJNeFuOXC(lg0Var, arrayList612222, 1, new GLRender_N2FX9(8, gWVbJ52222));
                    System.nanoTime();
                    DataModel_aPtHE apthe22222 = new DataModel_aPtHE();
                    DataModel_aPtHE apthe32222 = new DataModel_aPtHE();
                    yluyeVar5 = yluyeVar4;
                    if (yluyeVar5 != null) {
                    }
                    j6 = q04ayw.CaRhJh1 + 1;
                    q04ayw.CaRhJh1 = j6;
                    if (j6 != 1) {
                    }
                    arrayList18.size();
                    arrayList17.size();
                    arrayList14.size();
                    if (!arrayList18.isEmpty()) {
                    }
                    if (udFZ2CUi != null) {
                    }
                    if (yluyeVar6 != null) {
                    }
                    System.nanoTime();
                    int UgSSdblux22222 = gWVbJ.UgSSdblux();
                    int i852222 = sM6IXxI82222.f6rOkeW;
                    int i862222 = sM6IXxI82222.whjgU;
                    float whjgU32222 = bC2Y2x3.whjgU();
                    float ezDzCv652222 = bC2Y2x3.ezDzCv6();
                    float ul9uLJUM72222 = bC2Y2x3.ul9uLJUM();
                    float f6rOkeW72222 = bC2Y2x3.f6rOkeW();
                    long j102222 = q04ayw.LjzdkTaiR + 1;
                    q04ayw.LjzdkTaiR = j102222;
                    return new yWXPk(new LPY1tlpd(UgSSdblux22222, i852222, i862222, whjgU32222, ezDzCv652222, ul9uLJUM72222, f6rOkeW72222, j102222), i20, apthe22222.ADIKda, apthe.ADIKda, hbXNwAu == HbXNwAu.QVd7WzeM);
                } catch (OutOfMemoryError e56) {
                    e = e56;
                    q04ayw = this;
                    eyVXRY = eyVXRY5;
                    z3 = z5;
                    ywxpk = null;
                    q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                    return ywxpk;
                }
                float[] fArr232222 = new float[4];
                Ads_z4 = false;
                fArr232222[0] = f16222;
                fArr232222[i72222] = f17222;
                fArr232222[c] = f4;
                int i732222 = 3;
                fArr232222[3] = f5;
                ArrayList arrayList502222 = new ArrayList();
                size4 = arrayList10.size();
                i16 = 0;
                while (i16 < size4) {
                }
                ArrayList arrayList532222 = arrayList10;
                r17 = hBgMvx;
                ArrayList arrayList542222 = arrayList15;
                size5 = arrayList502222.size();
                i17 = 0;
                while (i17 < size5) {
                }
                final rE0U8N lg0Var62222 = lg0Var322;
                GLRender_HBgMvx hBgMvx82222 = hBgMvx2;
                ArrayList arrayList552222 = arrayList532222;
                DataModel_EyVXRY eyVXRY122222 = eyVXRY;
                A9fVfH659[] a9fVfH659Arr62222 = a9fVfH659Arr2;
                DataModel_EyVXRY eyVXRY132222 = eyVXRY4;
                int i742222 = i732222;
                GWVbJ gWVbJ42222 = gWVbJ322;
                final ArrayList arrayList562222 = arrayList13;
                SM6IXxI sM6IXxI72222 = sM6IXxI6222;
                ArrayList arrayList572222 = arrayList542222;
                KEWwzdu kEWwzdu62222 = kEWwzdu2;
                ?? r1422222 = i72222;
                if (xkk1a3 != null) {
                }
            } catch (OutOfMemoryError e57) {
                e = e57;
                q04ayw = this;
                z3 = z5;
                ywxpk = null;
                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, true, z3);
                return ywxpk;
            }
            qLct9R1Ik = null;
            if (LyrUgTu == null) {
            }
            z6 = false;
            if (LyrUgTu == null) {
            }
            if (kEWwzdu != null) {
            }
            yLL1s udFZ2CUi222 = oq9Xze3p.udFZ2CUi(arrayList2);
            ArrayList arrayList3422 = new ArrayList();
            it = udFZ2CUi222.iterator();
            while (true) {
                vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.hasNext()) {
                }
                e = e4;
                q04ayw = this;
                eyVXRY = eyVXRY10;
                Ads_z4 = false;
                z5 = z20;
                q04ayw.nxY6Wnl((bRV89UL) eyVXRY.ADIKda, e, Ads_z4, z5);
                return null;
                q04ayw = this;
                arrayList2 = arrayList36;
                z6 = z21;
                ul9uLJUM2 = arrayList35;
            }
            ArrayList arrayList3722 = ul9uLJUM2;
            boolean z2222 = z6;
            ArrayList arrayList3822 = arrayList2;
            num2 = (Integer) BVWVeKmIb.Jtx7w0m(arrayList3422);
            if (num2 != null) {
            }
            if (yzolvGg == null) {
            }
            j3 = j2;
            arrayList4 = arrayList3;
            if (yzolvGg != null) {
            }
            if (xkk1a6 == null) {
            }
            long j722 = f6rOkeW2 / 32;
            long j822 = f6rOkeW2 / 16;
            DataModel_yluye VIhQS322 = EffectDef_AzTh91e.VIhQS3(f6rOkeW2, i3, i5);
            if (z8) {
            }
            xkk1a = xkk1a6;
            kEWwzdu3 = LyrUgTu;
            intValue = 0;
            if (z15) {
            }
            long j9222 = j5 - ((j4 + longValue) * 4);
            if (Ads_z) {
            }
            DataModel_yluye ETXmI222 = ETXmI(q04ayw, UI_i9, Ads_i8, arrayList5, j9222, i10);
            arrayList6 = arrayList5;
            SM6IXxI sM6IXxI4222 = (SM6IXxI) ETXmI222.f6rOkeW();
            GWVbJ gWVbJ3222 = (GWVbJ) ETXmI222.whjgU();
            if (z8) {
            }
            if (z15) {
            }
            yluyeVar2 = null;
            yLL1s udFZ2CUi4222 = oq9Xze3p.udFZ2CUi(arrayList4);
            arrayList7 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi4222, 10));
            it2 = udFZ2CUi4222.iterator();
            while (((vga4y9f) it2).hasNext()) {
            }
            sM6IXxI = sM6IXxI4222;
            fArr2 = jFnKp;
            ArrayList arrayList40222 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
            size = arrayList7.size();
            i11 = 0;
            while (i11 < size) {
            }
            ArrayList arrayList41222 = new ArrayList(vughN.nRQYckxJL(arrayList7, 10));
            size2 = arrayList7.size();
            i12 = 0;
            while (i12 < size2) {
            }
            QVd7WzeM = EffectDef_FnJjO.QVd7WzeM(arrayList40222, arrayList41222);
            arrayList8 = new ArrayList();
            size3 = arrayList7.size();
            i13 = 0;
            while (i13 < size3) {
            }
            q04ayw.u7AVZt5 = null;
            a9fVfH659Arr = new A9fVfH659[arrayList7.size()];
            if (kEWwzdu3 == null) {
            }
            a9fVfH659Arr2 = a9fVfH659Arr;
            yluyeVar3 = yluyeVar2;
            arrayList9 = arrayList4;
            arrayList10 = QVd7WzeM;
            sM6IXxI2 = sM6IXxI;
            xkk1a2 = xkk1a;
            nOXDWhz3 = nOXDWhz2;
            arrayList11 = arrayList6;
            a9fVfH659 = null;
            DataModel_TXEfk3 tXEfk33222 = new DataModel_TXEfk3();
            eyVXRY3 = new DataModel_EyVXRY();
            srdR2Jx6 = q04ayw.NypfFTf;
            if (yzolvGg == null) {
            }
            eyVXRY4 = eyVXRY3;
            srdR2Jx62 = srdR2Jx6;
            arrayList12 = arrayList7;
            eyVXRY = eyVXRY2;
            fArr3 = DeqBrqJkz;
            arrayList13 = arrayList11;
            arrayList14 = arrayList9;
            hBgMvx = q04ayw.nRQYckxJL;
            if (xkk1a2 != null) {
            }
            if (yluyeVar3 != null) {
            }
            if (udFZ2CUi == null) {
            }
            DataModel_TXEfk3 tXEfk35222 = tXEfk33222;
            r17 = 0;
            r17 = 0;
            r17 = 0;
            r17 = 0;
            ArrayList arrayList45222 = arrayList12;
            final rE0U8N lg0Var3222 = q04ayw.IexGxNR;
            if (udFZ2CUi != null) {
            }
            yluyeVar4 = yluyeVar3;
            fArr4 = fArr3;
            arrayList15 = arrayList45222;
            hBgMvx2 = hBgMvx;
            arrayList16 = arrayList8;
            hBgMvx = null;
            arrayList17 = arrayList;
            tXEfk3 = tXEfk35222;
            nOXDWhz4 = nOXDWhz3;
            f3 = 1.0f;
            c = 2;
            xkk1a3 = xkk1a2;
            i14 = 1;
            i15 = 0;
            float f152222 = f3;
            tXEfk32 = new DataModel_TXEfk3();
            SM6IXxI sM6IXxI62222 = sM6IXxI2;
            float f162222 = f152222 / sM6IXxI62222.f6rOkeW;
            float f172222 = f152222 / sM6IXxI62222.whjgU;
            DataModel_TXEfk3 tXEfk372222 = tXEfk3;
            z9 = tXEfk372222.ADIKda;
            if (z9) {
            }
            if (z9) {
            }
            int i722222 = i14;
        } catch (OutOfMemoryError e58) {
            e = e58;
        }
    }

    public final ArrayList ezDzCv6(Map map, boolean Ads_z, boolean z2) {
        yLL1s yll1s = new yLL1s(0, z2 ? 7 : Ads_z ? 6 : 4, 1);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
        Iterator it = yll1s.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList;
            }
            int nextInt = vga4y9fVar.nextInt();
            int UgSSdblux = UgSSdblux(nextInt, 34975);
            FloatBuffer floatBuffer = this.krCyMP;
            floatBuffer.getClass();
            if (UgSSdblux != 0) {
                GLES20.glDisableVertexAttribArray(nextInt);
                GLES20.glBindBuffer(34962, 0);
                GLES20.glVertexAttribPointer(nextInt, 4, 5126, false, 0, (Buffer) floatBuffer);
                boolean[] zArr = this.IlzY9q;
                if (!zArr[nextInt]) {
                    zArr[nextInt] = true;
                }
                UgSSdblux = UgSSdblux(nextInt, 34975);
            }
            int i = UgSSdblux;
            float[] fArr = null;
            if (i != 0) {
                Analytics_xd5R7wH.UgSSdblux("Compositor mesh entry requires its client-array boundary");
                return null;
            }
            if (this.rj2oTU.pCMOplmOO(nextInt) && !map.containsKey(Integer.valueOf(nextInt))) {
                MLInfer_w0AmcI.UgSSdblux(lwH0w.pCMOplmOO(nextInt, "Untracked enabled client attribute "));
                return null;
            }
            int UgSSdblux2 = UgSSdblux(nextInt, 34339);
            int UgSSdblux3 = UgSSdblux(nextInt, 34341);
            boolean z3 = UgSSdblux(nextInt, 34922) != 0;
            int UgSSdblux4 = UgSSdblux(nextInt, 34340);
            if (i == 0) {
                fArr = new float[]{TimelineKeyframeEngine.ezDzCv6};
            }
            arrayList.add(new tSE6O(nextInt, i, UgSSdblux2, UgSSdblux3, z3, UgSSdblux4, 0, fArr));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0181, code lost:
    
        if ((r14.AAWjF6fH + r11) <= java.lang.Math.min(16777216L, EffectDef_r20.LyrUgTu / 4)) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:239:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0407 A[LOOP:20: B:252:0x0405->B:253:0x0407, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x039a  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [GLRender_BgcmFTZeR, GWVbJ] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j8bBm6Bc(Set set) {
        NUDm3ByB nUDm3ByB;
        ?? UI_r6;
        boolean f6rOkeW;
        GWVbJ gWVbJ;
        int size;
        int i;
        int size2;
        int i2;
        Object obj;
        gmEdy1 gmedy1;
        LinkedHashMap linkedHashMap;
        NUDm3ByB nUDm3ByB2;
        Set set2 = set;
        HashSet hashSet = new HashSet();
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            hashSet.add(rDKpR1((PoseTrack_gUo9vfan) it.next()));
        }
        HashSet hashSet2 = new HashSet();
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            hashSet2.add(((PoseTrack_gUo9vfan) it2.next()).f6rOkeW);
        }
        Set set3 = this.qLct9R1Ik;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : set3) {
            if (hashSet2.contains(((PoseTrack_WS0kg) obj2).f6rOkeW)) {
                arrayList.add(obj2);
            }
        }
        hashSet.addAll(arrayList);
        this.qLct9R1Ik = u3kuG.ADIKda;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : set2) {
            if (EffectDef_P7QN3tBz.jFnKp((PoseTrack_gUo9vfan) obj3)) {
                arrayList2.add(obj3);
            }
        }
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj4 = arrayList2.get(i3);
            i3++;
            hashSet.add(rDKpR1(EffectDef_P7QN3tBz.rj2oTU((PoseTrack_gUo9vfan) obj4, null)));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = set2.iterator();
        while (true) {
            boolean hasNext = it3.hasNext();
            nUDm3ByB = this.VqSO4Lt;
            if (!hasNext) {
                break;
            }
            Object next = it3.next();
            PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) next;
            if (guo9vfan.rj2oTU != null || guo9vfan.v1apS != null) {
                PoseTrack_WS0kg rDKpR1 = rDKpR1(guo9vfan);
                Collection<uIPuN> whjgU = nUDm3ByB.whjgU();
                if (!(whjgU instanceof Collection) || !whjgU.isEmpty()) {
                    for (uIPuN uipun : whjgU) {
                        if (!uipun.f6rOkeW.equals(rDKpR1) || uipun.l844Z == null) {
                        }
                    }
                }
                arrayList3.add(next);
            }
        }
        HashSet hashSet3 = new HashSet();
        int size4 = arrayList3.size();
        int i4 = 0;
        while (i4 < size4) {
            Object obj5 = arrayList3.get(i4);
            i4++;
            hashSet3.add(((PoseTrack_gUo9vfan) obj5).f6rOkeW);
        }
        Collection whjgU2 = nUDm3ByB.whjgU();
        LinkedHashMap linkedHashMap2 = nUDm3ByB.f6rOkeW;
        lfRFENUDn lfrfenudn = new lfRFENUDn(BVWVeKmIb.ChGta(whjgU2));
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = lfrfenudn.iterator();
        long j = 0;
        while (true) {
            ListIterator listIterator = (ListIterator) ((rjm8YnxOG) it4).AAWjF6fH;
            boolean Ads_z = true;
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            uIPuN uipun2 = (uIPuN) previous;
            if (!hashSet2.contains(uipun2.whjgU.f6rOkeW) || !HFMOOd6dn(uipun2.whjgU) || uipun2.l844Z == null || hashSet.contains(uipun2.f6rOkeW)) {
                linkedHashMap = linkedHashMap2;
                nUDm3ByB2 = nUDm3ByB;
            } else {
                nUDm3ByB2 = nUDm3ByB;
                linkedHashMap = linkedHashMap2;
            }
            Ads_z = false;
            if (Ads_z) {
                j += uipun2.AAWjF6fH;
            }
            if (Ads_z) {
                arrayList4.add(previous);
            }
            nUDm3ByB = nUDm3ByB2;
            linkedHashMap2 = linkedHashMap;
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap2;
        NUDm3ByB nUDm3ByB3 = nUDm3ByB;
        List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList4, 8);
        HashSet hashSet4 = new HashSet();
        Iterator it5 = tDwmhV29.iterator();
        while (it5.hasNext()) {
            hashSet4.add(((uIPuN) it5.next()).f6rOkeW);
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it6 = hashSet3.iterator();
        while (it6.hasNext()) {
            String str = (String) it6.next();
            Object obj6 = null;
            for (Object obj7 : nUDm3ByB3.whjgU()) {
                uIPuN uipun3 = (uIPuN) obj7;
                if (EffectDef_kpF3wsvz.efpUr(uipun3.whjgU.f6rOkeW, str) && uipun3.l844Z != null) {
                    obj6 = obj7;
                }
            }
            uIPuN uipun4 = (uIPuN) obj6;
            PoseTrack_WS0kg wS0kg = uipun4 != null ? uipun4.f6rOkeW : null;
            if (wS0kg != null) {
                arrayList5.add(wS0kg);
            }
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj8 : set2) {
            if (HFMOOd6dn((PoseTrack_gUo9vfan) obj8)) {
                arrayList6.add(obj8);
            }
        }
        ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
        int size5 = arrayList6.size();
        int i5 = 0;
        while (i5 < size5) {
            Object obj9 = arrayList6.get(i5);
            i5++;
            arrayList7.add(((PoseTrack_gUo9vfan) obj9).f6rOkeW);
        }
        Set<String> veVFw0SX2 = BVWVeKmIb.veVFw0SX(arrayList7);
        ArrayList arrayList8 = new ArrayList();
        for (String str2 : veVFw0SX2) {
            Iterator it7 = nUDm3ByB3.whjgU().iterator();
            while (true) {
                if (!it7.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it7.next();
                uIPuN uipun5 = (uIPuN) obj;
                if (EffectDef_kpF3wsvz.efpUr(uipun5.whjgU.f6rOkeW, str2) && uipun5.l844Z == null && !uipun5.QVd7WzeM && (gmedy1 = uipun5.ul9uLJUM) != null && gmedy1.whjgU()) {
                    break;
                }
            }
            uIPuN uipun6 = (uIPuN) obj;
            PoseTrack_WS0kg wS0kg2 = uipun6 != null ? uipun6.f6rOkeW : null;
            if (wS0kg2 != null) {
                arrayList8.add(wS0kg2);
            }
        }
        Set veVFw0SX3 = BVWVeKmIb.veVFw0SX(arrayList8);
        Set keySet = linkedHashMap3.keySet();
        keySet.getClass();
        ArrayList arrayList9 = new ArrayList();
        for (Object obj10 : keySet) {
            PoseTrack_WS0kg wS0kg3 = (PoseTrack_WS0kg) obj10;
            if (!hashSet.contains(wS0kg3) && !hashSet4.contains(wS0kg3) && !veVFw0SX.contains(wS0kg3) && !veVFw0SX3.contains(wS0kg3)) {
                arrayList9.add(obj10);
            }
        }
        int size6 = arrayList9.size();
        int i6 = 0;
        while (i6 < size6) {
            Object obj11 = arrayList9.get(i6);
            i6++;
            PoseTrack_WS0kg wS0kg4 = (PoseTrack_WS0kg) obj11;
            wS0kg4.getClass();
            Object remove = linkedHashMap3.remove(wS0kg4);
            remove.getClass();
            O6GpiiET((uIPuN) remove);
        }
        HashSet hashSet5 = new HashSet();
        Iterator it8 = set2.iterator();
        while (it8.hasNext()) {
            moqyAYg moqyayg = ((PoseTrack_gUo9vfan) it8.next()).ETXmI.l844Z;
            String str3 = moqyayg != null ? moqyayg.f6rOkeW : null;
            if (str3 != null) {
                hashSet5.add(str3);
            }
        }
        this.K9OlLG.lfEweIeJ(hashSet5);
        this.efpUr.clear();
        if (this.w1oFEcp8.f6rOkeW()) {
            this.nxY6Wnl.f6rOkeW();
        }
        if (this.UhKhm3qDn.f6rOkeW()) {
            this.NypfFTf.whjgU();
        }
        boolean f6rOkeW2 = this.EdgpIq.f6rOkeW();
        UI_un0 un0Var = this.DeqBrqJkz;
        if (f6rOkeW2) {
            un0Var.ETXmI = null;
            ((WorkMgr_w0) un0Var.QVd7WzeM).HFMOOd6dn();
        } else {
            WorkMgr_w0 w0Var = (WorkMgr_w0) un0Var.QVd7WzeM;
            w0Var.ETXmI();
            WfefWIz4 wfefWIz4 = (WfefWIz4) un0Var.ETXmI;
            if (wfefWIz4 == null || !w0Var.pCMOplmOO(wfefWIz4)) {
                UI_r6 = 0;
                un0Var.ETXmI = null;
                f6rOkeW = this.vm8bbaTX.f6rOkeW();
                GLRender_HBgMvx hBgMvx = this.nRQYckxJL;
                if (f6rOkeW) {
                    WorkMgr_w0 w0Var2 = hBgMvx.HFMOOd6dn;
                    w0Var2.ETXmI();
                    WorkMgr_w0 w0Var3 = hBgMvx.pCMOplmOO;
                    w0Var3.ETXmI();
                    GLRender_BgcmFTZeR bgcmFTZeR = hBgMvx.ADIKda;
                    if (bgcmFTZeR == null || !w0Var2.pCMOplmOO(bgcmFTZeR)) {
                        gWVbJ = null;
                        hBgMvx.ADIKda = null;
                    } else {
                        gWVbJ = null;
                    }
                    GWVbJ gWVbJ2 = hBgMvx.AAWjF6fH;
                    if (gWVbJ2 == null || !w0Var3.pCMOplmOO(gWVbJ2)) {
                        hBgMvx.AAWjF6fH = gWVbJ;
                    }
                } else {
                    hBgMvx.ADIKda = UI_r6;
                    hBgMvx.AAWjF6fH = UI_r6;
                    hBgMvx.HFMOOd6dn.HFMOOd6dn();
                    hBgMvx.pCMOplmOO.HFMOOd6dn();
                }
                LinkedHashMap linkedHashMap4 = (LinkedHashMap) this.BeCsUfuE.ezDzCv6;
                Set entrySet = linkedHashMap4.entrySet();
                entrySet.getClass();
                ArrayList arrayList10 = new ArrayList();
                for (Object obj12 : entrySet) {
                    if (((s2M3Pjp) ((Map.Entry) obj12).getValue()).whjgU.f6rOkeW()) {
                        arrayList10.add(obj12);
                    }
                }
                ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(arrayList10, 10));
                size = arrayList10.size();
                i = 0;
                while (i < size) {
                    Object obj13 = arrayList10.get(i);
                    i++;
                    arrayList11.add((SM6IXxI) ((Map.Entry) obj13).getKey());
                }
                size2 = arrayList11.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj14 = arrayList11.get(i2);
                    i2++;
                    s2M3Pjp s2m3pjp = (s2M3Pjp) linkedHashMap4.remove((SM6IXxI) obj14);
                    if (s2m3pjp != null) {
                        s2m3pjp.f6rOkeW.whjgU();
                    }
                }
            }
        }
        UI_r6 = 0;
        f6rOkeW = this.vm8bbaTX.f6rOkeW();
        GLRender_HBgMvx hBgMvx2 = this.nRQYckxJL;
        if (f6rOkeW) {
        }
        LinkedHashMap linkedHashMap42 = (LinkedHashMap) this.BeCsUfuE.ezDzCv6;
        Set entrySet2 = linkedHashMap42.entrySet();
        entrySet2.getClass();
        ArrayList arrayList102 = new ArrayList();
        while (r1.hasNext()) {
        }
        ArrayList arrayList112 = new ArrayList(vughN.nRQYckxJL(arrayList102, 10));
        size = arrayList102.size();
        i = 0;
        while (i < size) {
        }
        size2 = arrayList112.size();
        i2 = 0;
        while (i2 < size2) {
        }
    }

    public final Integer kYyJL6z(DPBdyMu dPBdyMu, int i, int i2, float f, float f2, HashMap hashMap, boolean Ads_z) {
        int i3;
        GLRender_NOXDWhz nOXDWhz = this.rj2oTU;
        float[] fArr = dPBdyMu.whjgU;
        GLRender_HBgMvx hBgMvx = this.nRQYckxJL;
        hashMap.getClass();
        if (this.kYyJL6z) {
            Analytics_xd5R7wH.UgSSdblux("Model renderer closed");
            return null;
        }
        daMj3 whjgU = whjgU(dPBdyMu.f6rOkeW, dPBdyMu.l844Z, hashMap, Ads_z, dPBdyMu.ezDzCv6);
        if (whjgU != null) {
            ArrayList arrayList = whjgU.l844Z;
            uIPuN uipun = whjgU.ezDzCv6;
            PoseTrack_gUo9vfan guo9vfan = dPBdyMu.f6rOkeW;
            try {
                PXmJg rGxYDgGQl = rGxYDgGQl(whjgU, guo9vfan, fArr, whjgU.UgSSdblux.f6rOkeW, dPBdyMu.l844Z, (guo9vfan.rj2oTU != null && uipun == whjgU.f6rOkeW && uipun.ETXmI == null) ? dPBdyMu.UgSSdblux : null);
                i3 = i;
                Graphics_k91.RJNeFuOXC(nOXDWhz, BVWVeKmIb.tDwmhV29(arrayList, 5), 1, new GLRender_rCug6mX1(this, i3, i2, 1));
                this.vm8bbaTX.whjgU();
                nOXDWhz.AAWjF6fH(arrayList, ADIKda(arrayList, hashMap));
                GLRender_NOXDWhz nOXDWhz2 = this.rj2oTU;
                GWVbJ gWVbJ = hBgMvx.AAWjF6fH;
                try {
                    if (gWVbJ == null) {
                        throw new IllegalStateException("Scene depth not ensured");
                    }
                    try {
                        Graphics_yhKfRoIU.j8bBm6Bc(nOXDWhz2, arrayList, gWVbJ.l844Z(), fArr, whjgU.UgSSdblux, rGxYDgGQl.ezDzCv6, dPBdyMu.ul9uLJUM, new Graphics_EP5YqZ(this, 13, rGxYDgGQl), rGxYDgGQl.ADIKda, rGxYDgGQl.pCMOplmOO, rGxYDgGQl.HFMOOd6dn, rGxYDgGQl.whjgU, true, (r36 & 8192) != 0 ? new float[]{1.0f, 1.0f, 1.0f, 1.0f} : ICM9sxe, (r36 & 16384) != 0 ? null : new EXcUavk(f, f2, 2, this), 1.0f, new Billing_d7QC5z58(rGxYDgGQl, this, uipun, 15));
                        GWVbJ gWVbJ2 = hBgMvx.AAWjF6fH;
                        if (gWVbJ2 != null) {
                            return Integer.valueOf(gWVbJ2.UgSSdblux());
                        }
                        throw new IllegalStateException("Scene depth not ensured");
                    } catch (Exception e) {
                        e = e;
                        i3 = 16;
                        for (int i4 = 0; i4 < i3 && GLES20.glGetError() != 0; i4++) {
                        }
                        if (Ads_z) {
                            throw new j1bB5("3D model depth failed", e);
                        }
                        return null;
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                        i3 = 16;
                        for (int i5 = 0; i5 < i3 && GLES20.glGetError() != 0; i5++) {
                        }
                        if (Ads_z) {
                            throw new j1bB5("3D model depth ran out Ads_of memory", e);
                        }
                        return null;
                    }
                } catch (Exception e3) {
                    e = e3;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                }
            } catch (Exception e5) {
                e = e5;
                i3 = 16;
            } catch (OutOfMemoryError PoseTrack_e6) {
                e = PoseTrack_e6;
                i3 = 16;
            }
        }
        return null;
    }

    public final PoseTrack_WS0kg lfEweIeJ(PoseTrack_gUo9vfan guo9vfan, boolean Ads_z) {
        return Timeline_lw0.ABtCvv(guo9vfan, this.QVd7WzeM, new SLua6ZE(1, PoseTrack_enhMgvW.f6rOkeW, PoseTrack_enhMgvW.class, "stamp", "stamp(Ljava/lang/String;)Lcom/angkin/keyflow/model3d/ModelFileStamp;", 0, 0, 28), Ads_z && ((VJErO4) this.JYycKj.getValue()).f6rOkeW == e1tzrtY.ADIKda);
    }

    public final LPY1tlpd nccOKIk2y(DPBdyMu dPBdyMu, int i, int i2, BC2Y2x bC2Y2x, HashMap hashMap, boolean Ads_z, jled6n jled6nVar, float[] fArr, float[] fArr2) {
        boolean z2;
        iBO9FsVB ibo9fsvb;
        boolean z3;
        hashMap.getClass();
        boolean Ads_z4 = this.tGbU5au;
        this.tGbU5au = false;
        try {
            PoseTrack_gUo9vfan guo9vfan = dPBdyMu.f6rOkeW;
            float[] fArr3 = dPBdyMu.whjgU;
            float f = bC2Y2x.whjgU;
            float f2 = bC2Y2x.ezDzCv6;
            float f3 = bC2Y2x.ul9uLJUM;
            float f4 = bC2Y2x.l844Z;
            boolean z5 = dPBdyMu.ul9uLJUM;
            JPznM1 jPznM1 = dPBdyMu.ezDzCv6;
            Float f5 = dPBdyMu.l844Z;
            iBO9FsVB ibo9fsvb2 = dPBdyMu.UgSSdblux;
            List<R0EH4gGPy> list = jled6nVar.whjgU;
            DataModel_yluye yluyeVar = new DataModel_yluye(list, fArr);
            if (list == null || !list.isEmpty()) {
                for (R0EH4gGPy r0EH4gGPy : list) {
                    r0EH4gGPy.getClass();
                    ibo9fsvb = ibo9fsvb2;
                    if ((r0EH4gGPy.f6rOkeW.f6rOkeW(fArr2) >= TimelineKeyframeEngine.ezDzCv6) != r0EH4gGPy.whjgU) {
                        z3 = false;
                        break;
                    }
                    ibo9fsvb2 = ibo9fsvb;
                }
            }
            ibo9fsvb = ibo9fsvb2;
            z3 = true;
            z2 = Ads_z4;
            try {
                LPY1tlpd LjzdkTaiR = LjzdkTaiR(this, guo9vfan, fArr3, i, i2, f, f2, f3, f4, z5, hashMap, Ads_z, jPznM1, f5, ibo9fsvb, 0, yluyeVar, z3, 16384);
                if (LjzdkTaiR != null) {
                    Graphics_k91.RJNeFuOXC(this.rj2oTU, BVWVeKmIb.tDwmhV29(ezDzCv6(hashMap, false, false), 5), 1, new GLRender_N2FX9(7, LjzdkTaiR));
                } else {
                    LjzdkTaiR = null;
                }
                this.tGbU5au = z2;
                return LjzdkTaiR;
            } catch (Throwable th) {
                th = th;
                this.tGbU5au = z2;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z2 = Ads_z4;
        }
    }

    public final void nxY6Wnl(bRV89UL brv89ul, Throwable th, boolean Ads_z, boolean z2) {
        GLRender_q04aYW q04ayw;
        String f6rOkeW;
        for (int i = 0; i < 16 && GLES20.glGetError() != 0; i++) {
        }
        if (brv89ul != null) {
            daMj3 damj3 = brv89ul.whjgU;
            uIPuN uipun = damj3.f6rOkeW;
            uIPuN uipun2 = damj3.ezDzCv6;
            q04ayw = this;
            if (q04ayw.IexGxNR(uipun, uipun2.wG8XtF != null, Ads_z ? e1tzrtY.ETXmI : e1tzrtY.yzolvGg, "GPU draw bytes", uipun2.AAWjF6fH)) {
                return;
            } else {
                uipun.QVd7WzeM = true;
            }
        } else {
            q04ayw = this;
            String message = th.getMessage();
            if (message != null) {
                f6rOkeW = FrFCZD.DVehOvVpO(240, message);
            } else {
                f6rOkeW = DHsPDwe.f6rOkeW(th.getClass()).f6rOkeW();
                if (f6rOkeW == null) {
                    f6rOkeW = "Scene pass failed";
                }
            }
            q04ayw.QsFrG = f6rOkeW;
        }
        if (Ads_z) {
            PoseTrack_enhMgvW enhmgvw = PoseTrack_enhMgvW.f6rOkeW;
            PoseTrack_enhMgvW.f6rOkeW();
        }
        EffectDef_kpF3wsvz.EdgpIq(Ads_z ? EffectDef_kpF3wsvz.UhKhm3qDn() : new Lo1wW3vo(ODAl9zR2E.qLct9R1Ik, new VF0DVqz(brv89ul != null ? "GPU_draw" : "GPU_scene", null, null)), "unknown");
        q04ayw.AAWjF6fH.f6rOkeW();
        if (z2) {
            throw new j1bB5(Ads_z ? "3D scene ran out Ads_of memory" : "3D scene drawing failed", th);
        }
    }

    public final KEWwzdu qLct9R1Ik(PoseTrack_gUo9vfan guo9vfan, JPznM1 jPznM1, ArrayList arrayList) {
        if (!NypfFTf(guo9vfan, jPznM1)) {
            return null;
        }
        Graphics_k91.RJNeFuOXC(this.rj2oTU, BVWVeKmIb.tDwmhV29(arrayList, 5), 1, new GLRender_UDlHfB1nZ(this, 2));
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        try {
            KEWwzdu A05T2PMh = EffectDef_AzTh91e.A05T2PMh(this.LyrUgTu, iArr[0], this.nxY6Wnl.whjgU);
            this.w1oFEcp8.whjgU();
            return A05T2PMh;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final PoseTrack_WS0kg rDKpR1(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        return lfEweIeJ(guo9vfan, EffectDef_P7QN3tBz.DeqBrqJkz(guo9vfan) || (EffectDef_kpF3wsvz.efpUr(guo9vfan.ezDzCv6, "glb") && !guo9vfan.LjzdkTaiR.isEmpty()));
    }

    public final LPY1tlpd u7AVZt5(DPBdyMu dPBdyMu, final List list, final int i, final int i2, final BC2Y2x bC2Y2x, HashMap hashMap, boolean Ads_z) {
        Object invoke;
        hashMap.getClass();
        ArrayList UwABhz = BVWVeKmIb.UwABhz(list, Timeline_xc1.LjzdkTaiR(dPBdyMu));
        ArrayList arrayList = new ArrayList();
        int size = UwABhz.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = UwABhz.get(i3);
            i3++;
            if (HFMOOd6dn(((DPBdyMu) obj).f6rOkeW)) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            hashSet.add(rDKpR1(((DPBdyMu) obj2).f6rOkeW));
        }
        this.qLct9R1Ik = hashSet;
        final DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        GLRender_y6W7x y6w7x = this.HyZdy;
        xfipftt.ADIKda = y6w7x.AAWjF6fH ? 8 : 4;
        final zB7jps zb7jps = new zB7jps(this, i, i2, bC2Y2x, hashMap, Ads_z, xfipftt);
        final HashMap hashMap2 = hashMap;
        if (!list.isEmpty() && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!EffectDef_kpF3wsvz.efpUr(((DPBdyMu) it.next()).HFMOOd6dn, dPBdyMu.HFMOOd6dn)) {
                    final ArrayList ezDzCv6 = ezDzCv6(hashMap2, false, false);
                    this.rj2oTU.AAWjF6fH(ezDzCv6, ADIKda(ezDzCv6, hashMap2));
                    final long nanoTime = System.nanoTime();
                    invoke = (LPY1tlpd) EffectDef_dw.WfEYtijf(y6w7x, Boolean.TRUE, new OeH2scV0n() { // from class: SL8i9c7Y
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            final GLRender_q04aYW q04ayw = this;
                            GLRender_y6W7x y6w7x2 = q04ayw.HyZdy;
                            final ArrayList arrayList2 = ezDzCv6;
                            List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList2, 5);
                            final int i5 = i;
                            final int i6 = i2;
                            final long j = nanoTime;
                            final BC2Y2x bC2Y2x2 = bC2Y2x;
                            final dLG4I dlg4i = zb7jps;
                            final DataModel_xFIPftT xfipftt2 = xfipftt;
                            final List list2 = list;
                            final Map map = hashMap2;
                            return (LPY1tlpd) Graphics_k91.RJNeFuOXC(y6w7x2, tDwmhV29, 1, new OeH2scV0n(i5, i6, j, bC2Y2x2, dlg4i, q04ayw, xfipftt2, arrayList2, list2, map) { // from class: YRgZ2l2o
                                public final /* synthetic */ GLRender_q04aYW AAWjF6fH;
                                public final /* synthetic */ List ADIKda;
                                public final /* synthetic */ int ETXmI;
                                public final /* synthetic */ Map K9OlLG;
                                public final /* synthetic */ ArrayList LyrUgTu;
                                public final /* synthetic */ DataModel_xFIPftT QVd7WzeM;
                                public final /* synthetic */ dLG4I VqSO4Lt;
                                public final /* synthetic */ BC2Y2x wZgCypW;
                                public final /* synthetic */ int yzolvGg;

                                {
                                    this.ADIKda = list2;
                                    this.AAWjF6fH = q04ayw;
                                    this.QVd7WzeM = xfipftt2;
                                    this.LyrUgTu = arrayList2;
                                    this.wZgCypW = bC2Y2x2;
                                    this.K9OlLG = map;
                                    this.VqSO4Lt = dlg4i;
                                }

                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    ArrayList arrayList3;
                                    GLRender_NOXDWhz nOXDWhz;
                                    Object obj3;
                                    Object obj4;
                                    int i7;
                                    gSV5U gsv5u;
                                    int Ads_i8;
                                    SM6IXxI sM6IXxI;
                                    LPY1tlpd lPY1tlpd;
                                    KEWwzdu qLct9R1Ik;
                                    List list3 = this.ADIKda;
                                    GLRender_q04aYW q04ayw2 = this.AAWjF6fH;
                                    GLRender_NOXDWhz nOXDWhz2 = q04ayw2.rj2oTU;
                                    DataModel_xFIPftT xfipftt3 = this.QVd7WzeM;
                                    ArrayList arrayList4 = this.LyrUgTu;
                                    BC2Y2x bC2Y2x3 = this.wZgCypW;
                                    Map map2 = this.K9OlLG;
                                    dLG4I dlg4i2 = this.VqSO4Lt;
                                    try {
                                        Iterator it2 = list3.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                obj3 = null;
                                                break;
                                            }
                                            obj3 = it2.next();
                                            DPBdyMu dPBdyMu2 = (DPBdyMu) obj3;
                                            if (GLRender_q04aYW.NypfFTf(dPBdyMu2.f6rOkeW, dPBdyMu2.ezDzCv6)) {
                                                break;
                                            }
                                        }
                                        DPBdyMu dPBdyMu3 = (DPBdyMu) obj3;
                                        long j2 = (dPBdyMu3 == null || (qLct9R1Ik = q04ayw2.qLct9R1Ik(dPBdyMu3.f6rOkeW, dPBdyMu3.ezDzCv6, arrayList4)) == null) ? q04ayw2.LyrUgTu : qLct9R1Ik.ezDzCv6;
                                        Iterator it3 = list3.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                obj4 = null;
                                                break;
                                            }
                                            obj4 = it3.next();
                                            if (EffectDef_uz.UhKhm3qDn(((DPBdyMu) obj4).f6rOkeW)) {
                                                break;
                                            }
                                        }
                                        DPBdyMu dPBdyMu4 = (DPBdyMu) obj4;
                                        int UI_i9 = this.ETXmI;
                                        int i10 = this.yzolvGg;
                                        if (dPBdyMu4 != null) {
                                            gsv5u = q04ayw2.yzolvGg(dPBdyMu4.f6rOkeW, UI_i9, i10, j2);
                                            UI_i9 = UI_i9;
                                            i7 = i10;
                                        } else {
                                            i7 = i10;
                                            gsv5u = null;
                                        }
                                        q04ayw2.ABtCvv = gsv5u;
                                        UI_un0 un0Var = q04ayw2.DeqBrqJkz;
                                        GLRender_y6W7x y6w7x3 = q04ayw2.HyZdy;
                                        if (gsv5u != null) {
                                            j2 = gsv5u.ul9uLJUM;
                                        }
                                        q04ayw2.rinpGNjq6 = Long.valueOf(j2);
                                        int i11 = y6w7x3.AAWjF6fH ? 8 : 4;
                                        xfipftt3.ADIKda = i11;
                                        arrayList3 = arrayList4;
                                        try {
                                            SM6IXxI sM6IXxI2 = (SM6IXxI) q04ayw2.QVd7WzeM(UI_i9, i7, arrayList3, j2, i11, null).ADIKda;
                                            try {
                                                un0Var.VqSO4Lt(sM6IXxI2.f6rOkeW, sM6IXxI2.whjgU, y6w7x3.AAWjF6fH);
                                                sM6IXxI = sM6IXxI2;
                                                Ads_i8 = 0;
                                            } catch (Exception e) {
                                                if (!y6w7x3.AAWjF6fH) {
                                                    nOXDWhz = nOXDWhz2;
                                                    try {
                                                        throw e;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        q04ayw2.rinpGNjq6 = null;
                                                        q04ayw2.ABtCvv = null;
                                                        nOXDWhz.AAWjF6fH(arrayList3, q04ayw2.ADIKda(arrayList3, map2));
                                                        throw th;
                                                    }
                                                }
                                                for (int i12 = 0; i12 < 16 && GLES20.glGetError() != 0; i12++) {
                                                }
                                                y6w7x3.AAWjF6fH = false;
                                                xfipftt3.ADIKda = 4;
                                                Ads_i8 = 0;
                                                sM6IXxI = (SM6IXxI) q04ayw2.QVd7WzeM(UI_i9, i7, arrayList3, j2, 4, null).ADIKda;
                                                un0Var.VqSO4Lt(sM6IXxI.f6rOkeW, sM6IXxI.whjgU, false);
                                            }
                                            q04ayw2.EdgpIq.whjgU();
                                            int i13 = 1;
                                            if (un0Var.ul9uLJUM(oq9Xze3p.udFZ2CUi(list3), new DZhHX(q04ayw2, arrayList3, i13), new Ubrh8(i13, dlg4i2, list3))) {
                                                if (q04ayw2.YjE2wtb2 % 120 < list3.size()) {
                                                    list3.size();
                                                    System.nanoTime();
                                                }
                                                WfefWIz4 wfefWIz4 = (WfefWIz4) un0Var.ETXmI;
                                                int i14 = wfefWIz4 != null ? wfefWIz4.ezDzCv6 : Ads_i8;
                                                int i15 = sM6IXxI.f6rOkeW;
                                                int i16 = sM6IXxI.whjgU;
                                                float f = bC2Y2x3.whjgU;
                                                float f2 = bC2Y2x3.ezDzCv6;
                                                float f3 = bC2Y2x3.ul9uLJUM;
                                                float f4 = bC2Y2x3.l844Z;
                                                long j3 = q04ayw2.LjzdkTaiR + 1;
                                                q04ayw2.LjzdkTaiR = j3;
                                                lPY1tlpd = new LPY1tlpd(i14, i15, i16, f, f2, f3, f4, j3);
                                            } else {
                                                lPY1tlpd = null;
                                            }
                                            q04ayw2.rinpGNjq6 = null;
                                            q04ayw2.ABtCvv = null;
                                            nOXDWhz2.AAWjF6fH(arrayList3, q04ayw2.ADIKda(arrayList3, map2));
                                            return lPY1tlpd;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            nOXDWhz = nOXDWhz2;
                                            q04ayw2.rinpGNjq6 = null;
                                            q04ayw2.ABtCvv = null;
                                            nOXDWhz.AAWjF6fH(arrayList3, q04ayw2.ADIKda(arrayList3, map2));
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        arrayList3 = arrayList4;
                                        nOXDWhz = nOXDWhz2;
                                    }
                                }
                            });
                        }
                    });
                    break;
                }
                hashMap2 = hashMap;
            }
        }
        invoke = zb7jps.invoke(dPBdyMu);
        return (LPY1tlpd) invoke;
    }

    public final void v1apS(uIPuN uipun) {
        this.u7AVZt5 = null;
        List<tCjCjJDw9> list = uipun.l844Z;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (list == null) {
            list = isrlw8zyg;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            tCjCjJDw9 tcjcjjdw9 = (tCjCjJDw9) it.next();
            Integer valueOf = Integer.valueOf(tcjcjjdw9.f6rOkeW);
            Integer valueOf2 = Integer.valueOf(tcjcjjdw9.whjgU);
            Integer valueOf3 = Integer.valueOf(tcjcjjdw9.pCMOplmOO);
            nYA1WYP nya1wyp = tcjcjjdw9.AAWjF6fH;
            if (nya1wyp != null) {
                i = nya1wyp.whjgU;
            }
            kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(valueOf, valueOf2, valueOf3, Integer.valueOf(i)), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((Number) obj).intValue() != 0) {
                arrayList2.add(obj);
            }
        }
        int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (tCjCjJDw9 tcjcjjdw92 : list) {
            Integer valueOf4 = Integer.valueOf(tcjcjjdw92.l844Z);
            Integer valueOf5 = Integer.valueOf(tcjcjjdw92.UgSSdblux);
            nYA1WYP nya1wyp2 = tcjcjjdw92.AAWjF6fH;
            kD6XDyk.rinpGNjq6(BVWVeKmIb.UwABhz(tcjcjjdw92.HFMOOd6dn.values(), oq9Xze3p.w1oFEcp8(valueOf4, valueOf5, Integer.valueOf(nya1wyp2 != null ? nya1wyp2.f6rOkeW : 0))), arrayList3);
        }
        ArrayList Iae6nVod2 = BVWVeKmIb.Iae6nVod2(arrayList3, Integer.valueOf(uipun.LyrUgTu));
        ArrayList arrayList4 = new ArrayList();
        int size2 = Iae6nVod2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = Iae6nVod2.get(i3);
            i3++;
            if (((Number) obj2).intValue() != 0) {
                arrayList4.add(obj2);
            }
        }
        int[] VlVBNV4cW2 = BVWVeKmIb.VlVBNV4cW(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList4)));
        GLES20.glDeleteBuffers(VlVBNV4cW.length, VlVBNV4cW, 0);
        GLES20.glDeleteTextures(VlVBNV4cW2.length, VlVBNV4cW2, 0);
        uipun.l844Z = null;
        uipun.UgSSdblux = null;
        uipun.HFMOOd6dn = isrlw8zyg;
        uipun.pCMOplmOO = null;
        uipun.ETXmI = null;
        uipun.wG8XtF = null;
        uipun.yzolvGg = null;
        uipun.LyrUgTu = 0;
        uipun.wZgCypW = null;
        uipun.K9OlLG = null;
        uipun.VqSO4Lt = null;
        uipun.rj2oTU = null;
        uipun.rGxYDgGQl = null;
        uipun.O6GpiiET = null;
        uipun.v1apS = isrlw8zyg;
        uipun.LjzdkTaiR = isrlw8zyg;
        uipun.kYyJL6z = null;
        uipun.u7AVZt5 = null;
        uipun.nccOKIk2y = null;
        uipun.efpUr = null;
        uipun.AAWjF6fH = 0L;
    }

    public final int vnhhF08tq(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        PoseTrack_WS0kg rDKpR1 = rDKpR1(guo9vfan);
        LinkedHashMap linkedHashMap = this.VqSO4Lt.f6rOkeW;
        Object remove = linkedHashMap.remove(rDKpR1);
        if (remove != null) {
            linkedHashMap.put(rDKpR1, remove);
        } else {
            remove = null;
        }
        uIPuN uipun = (uIPuN) remove;
        int hashCode = rDKpR1.hashCode() * 31;
        int i = 1;
        if (uipun == null || !uipun.QVd7WzeM) {
            if ((uipun != null ? uipun.l844Z : null) != null) {
                i = 2;
            } else if (uipun == null) {
                i = 0;
            }
        } else {
            i = 3;
        }
        return hashCode + i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x029a, code lost:
    
        if (r3 == null) goto L149;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0254  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3, types: [daMj3, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [Pi26iq7t, Skjdi, URTwCe9Pt] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final daMj3 whjgU(PoseTrack_gUo9vfan guo9vfan, Float f, Map map, boolean Ads_z, JPznM1 jPznM1) {
        Object obj;
        NUDm3ByB nUDm3ByB;
        uIPuN uipun;
        ArrayList arrayList;
        String str;
        HashSet hashSet;
        PoseTrack_gUo9vfan guo9vfan2;
        Object obj2;
        boolean z2;
        daMj3 damj3;
        uIPuN uipun2;
        ArrayList arrayList2;
        yCftPInf ycftpinf;
        GLRender_lv1 lv1Var;
        daMj3 damj32;
        char c;
        char c2;
        yCftPInf ycftpinf2;
        ODAl9zR2E oDAl9zR2E;
        OeH2scV0n oeH2scV0n;
        boolean z3;
        boolean Ads_z4;
        boolean z5;
        GLRender_q04aYW q04ayw = this;
        yCftPInf ycftpinf3 = GLRender_lv1.K9OlLG;
        PoseTrack_gUo9vfan rj2oTU = EffectDef_P7QN3tBz.rj2oTU(guo9vfan, f);
        boolean z6 = (EffectDef_P7QN3tBz.DeqBrqJkz(rj2oTU) || (EffectDef_kpF3wsvz.efpUr(rj2oTU.ezDzCv6, "glb") && !rj2oTU.LjzdkTaiR.isEmpty())) && !(!EffectDef_P7QN3tBz.jFnKp(guo9vfan) && guo9vfan.LjzdkTaiR.isEmpty() && f == null);
        e1tzrtY e1tzrty = e1tzrtY.ADIKda;
        xTCUf4aI xtcuf4ai = q04ayw.JYycKj;
        if (z6 && ((VJErO4) xtcuf4ai.getValue()).f6rOkeW != e1tzrty && !q04ayw.OR3ZV9Ue) {
            q04ayw.OR3ZV9Ue = true;
        }
        if (z6 && ((VJErO4) xtcuf4ai.getValue()).f6rOkeW != e1tzrty) {
            O9qLqebju.f6rOkeW.whjgU(guo9vfan, (VJErO4) xtcuf4ai.getValue());
        }
        PoseTrack_WS0kg lfEweIeJ = q04ayw.lfEweIeJ(rj2oTU, z6);
        Integer num = lfEweIeJ.LyrUgTu;
        NUDm3ByB nUDm3ByB2 = q04ayw.VqSO4Lt;
        nUDm3ByB2.getClass();
        LinkedHashMap linkedHashMap = nUDm3ByB2.f6rOkeW;
        Object remove = linkedHashMap.remove(lfEweIeJ);
        if (remove != null) {
            linkedHashMap.put(lfEweIeJ, remove);
            obj = remove;
        } else {
            obj = null;
        }
        Object obj3 = obj;
        if (obj == null) {
            uIPuN uipun3 = new uIPuN(rj2oTU, lfEweIeJ);
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(3379, iArr, 0);
            uipun3.ul9uLJUM = EffectDef_kpF3wsvz.udFZ2CUi(q04ayw.wZgCypW, null, null, new Graphics_lwI86kj(uipun3, Math.min(2048, iArr[0]), q04ayw, null), 3);
            linkedHashMap.put(lfEweIeJ, uipun3);
            obj3 = uipun3;
        }
        uIPuN uipun4 = (uIPuN) obj3;
        if (uipun4.QVd7WzeM) {
            if (Ads_z) {
                throw new j1bB5("3D model asset could not be loaded", (Throwable) null);
            }
            return null;
        }
        HashSet hashSet2 = q04ayw.efpUr;
        hashSet2.add(lfEweIeJ);
        ArrayList ezDzCv6 = q04ayw.ezDzCv6(map, num != null, num != null);
        LinkedHashMap ADIKda = q04ayw.ADIKda(ezDzCv6, map);
        GLRender_NOXDWhz nOXDWhz = q04ayw.rj2oTU;
        nOXDWhz.AAWjF6fH(ezDzCv6, ADIKda);
        DataModel_YFwOZ yFwOZ = (DataModel_YFwOZ) ((AtomicReference) uipun4.ezDzCv6.AAWjF6fH).getAndSet(null);
        if (yFwOZ != null) {
            Object obj4 = yFwOZ.ADIKda;
            Throwable f6rOkeW = DataModel_YFwOZ.f6rOkeW(obj4);
            guo9vfan2 = rj2oTU;
            OeH2scV0n oeH2scV0n2 = q04ayw.AAWjF6fH;
            if (f6rOkeW == null) {
                SuirMGP suirMGP = (SuirMGP) obj4;
                try {
                    SystemClock.elapsedRealtime();
                    nUDm3ByB = nUDm3ByB2;
                    try {
                        arrayList = ezDzCv6;
                        try {
                            Graphics_k91.RJNeFuOXC(nOXDWhz, BVWVeKmIb.tDwmhV29(ezDzCv6, 5), 1, new GLRender_p0i3W26S(21, q04ayw, uipun4, suirMGP));
                            try {
                                SystemClock.elapsedRealtime();
                                Iterator it = nUDm3ByB.whjgU().iterator();
                                while (it.hasNext()) {
                                    Iterator it2 = it;
                                    long j = ((uIPuN) it.next()).AAWjF6fH;
                                    it = it2;
                                }
                                suirMGP.f6rOkeW.size();
                                q04ayw = this;
                                uipun = uipun4;
                                str = "3D model asset could not be loaded";
                                hashSet = hashSet2;
                                z5 = false;
                                Ads_z4 = true;
                            } catch (Exception e) {
                                e = e;
                                z2 = true;
                                uipun = uipun4;
                                hashSet = hashSet2;
                                str = "3D model asset could not be loaded";
                                damj3 = 0;
                                z5 = false;
                                if (IexGxNR(uipun, suirMGP.l844Z != null, e1tzrtY.yzolvGg, "GPU upload bytes", suirMGP.f6rOkeW())) {
                                    q04ayw = this;
                                    if (uipun.QVd7WzeM) {
                                    }
                                    return damj3;
                                }
                                EffectDef_kpF3wsvz.EdgpIq(new Lo1wW3vo(ODAl9zR2E.qLct9R1Ik, new VF0DVqz("GPU_upload", null, null)), "unknown");
                                uipun.QVd7WzeM = true;
                                oeH2scV0n2.f6rOkeW();
                                if (Ads_z) {
                                    throw new j1bB5("3D model upload failed", e);
                                }
                                q04ayw = this;
                                Ads_z4 = z2;
                                z2 = Ads_z4;
                                damj3 = z5;
                                if (uipun.QVd7WzeM) {
                                }
                                return damj3;
                            } catch (OutOfMemoryError e2) {
                                e = e2;
                                uipun = uipun4;
                                str = "3D model asset could not be loaded";
                                hashSet = hashSet2;
                                oeH2scV0n = oeH2scV0n2;
                                z3 = false;
                                Ads_z4 = true;
                                q04ayw = this;
                                z5 = z3;
                                if (!q04ayw.IexGxNR(uipun, suirMGP.l844Z == null, e1tzrtY.ETXmI, "GPU upload bytes", suirMGP.f6rOkeW())) {
                                    EffectDef_kpF3wsvz.EdgpIq(EffectDef_kpF3wsvz.UhKhm3qDn(), "unknown");
                                    uipun.QVd7WzeM = true;
                                    oeH2scV0n.f6rOkeW();
                                    z5 = z3;
                                    if (Ads_z) {
                                        throw new j1bB5("3D model upload ran out Ads_of memory", e);
                                    }
                                }
                                z2 = Ads_z4;
                                damj3 = z5;
                                if (uipun.QVd7WzeM) {
                                }
                                return damj3;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            z2 = false;
                            uipun = uipun4;
                            hashSet = hashSet2;
                            str = "3D model asset could not be loaded";
                            damj3 = 0;
                            z5 = false;
                            if (IexGxNR(uipun, suirMGP.l844Z != null, e1tzrtY.yzolvGg, "GPU upload bytes", suirMGP.f6rOkeW())) {
                            }
                        } catch (OutOfMemoryError e4) {
                            e = e4;
                            uipun = uipun4;
                            str = "3D model asset could not be loaded";
                            hashSet = hashSet2;
                            oeH2scV0n = oeH2scV0n2;
                            Ads_z4 = false;
                            z3 = false;
                            q04ayw = this;
                            z5 = z3;
                            if (!q04ayw.IexGxNR(uipun, suirMGP.l844Z == null, e1tzrtY.ETXmI, "GPU upload bytes", suirMGP.f6rOkeW())) {
                            }
                            z2 = Ads_z4;
                            damj3 = z5;
                            if (uipun.QVd7WzeM) {
                            }
                            return damj3;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        arrayList = ezDzCv6;
                        z2 = false;
                        uipun = uipun4;
                        hashSet = hashSet2;
                        str = "3D model asset could not be loaded";
                        damj3 = 0;
                        z5 = false;
                        if (IexGxNR(uipun, suirMGP.l844Z != null, e1tzrtY.yzolvGg, "GPU upload bytes", suirMGP.f6rOkeW())) {
                        }
                    } catch (OutOfMemoryError PoseTrack_e6) {
                        e = PoseTrack_e6;
                        arrayList = ezDzCv6;
                    }
                } catch (Exception e7) {
                    e = e7;
                    nUDm3ByB = nUDm3ByB2;
                } catch (OutOfMemoryError e8) {
                    e = e8;
                    nUDm3ByB = nUDm3ByB2;
                    uipun = uipun4;
                    arrayList = ezDzCv6;
                    str = "3D model asset could not be loaded";
                    hashSet = hashSet2;
                    oeH2scV0n = oeH2scV0n2;
                    z3 = false;
                    Ads_z4 = false;
                }
                z2 = Ads_z4;
                damj3 = z5;
                if (uipun.QVd7WzeM) {
                    if (z2 && num != null) {
                        q04ayw.ADIKda.f6rOkeW();
                        return damj3;
                    }
                    if (uipun.l844Z == null && !Ads_z && (guo9vfan.rj2oTU != null || guo9vfan.v1apS != null)) {
                        Object obj5 = damj3;
                        for (Object obj6 : nUDm3ByB.whjgU()) {
                            uIPuN uipun5 = (uIPuN) obj6;
                            if (uipun5.l844Z != null && EffectDef_kpF3wsvz.efpUr(uipun5.whjgU.f6rOkeW, guo9vfan.f6rOkeW)) {
                                obj5 = obj6;
                            }
                        }
                        uipun2 = (uIPuN) obj5;
                    }
                    uipun2 = uipun;
                    List list = uipun2.l844Z;
                    if (list != null) {
                        hashSet.add(uipun2.f6rOkeW);
                        boolean z7 = uipun2.ETXmI != null;
                        if (z7 == (num != null)) {
                            arrayList2 = arrayList;
                        } else {
                            ArrayList ezDzCv62 = q04ayw.ezDzCv6(map, z7, z7);
                            nOXDWhz.AAWjF6fH(ezDzCv62, q04ayw.ADIKda(ezDzCv62, map));
                            arrayList2 = ezDzCv62;
                        }
                        moqyAYg moqyayg = guo9vfan.ETXmI.l844Z;
                        if (moqyayg != null) {
                            GLRender_lv1 lv1Var2 = q04ayw.K9OlLG;
                            lv1Var2.getClass();
                            HashMap hashMap = (HashMap) lv1Var2.ETXmI;
                            String str2 = moqyayg.f6rOkeW;
                            Object obj7 = hashMap.get(str2);
                            if (obj7 == null) {
                                hCqrQxGr hcqrqxgr = new hCqrQxGr();
                                AW1fgN aW1fgN = (AW1fgN) lv1Var2.AAWjF6fH;
                                ?? r8 = damj3;
                                JmGljJ jmGljJ = new JmGljJ(moqyayg, hcqrqxgr, lv1Var2, r8, 9);
                                lv1Var = lv1Var2;
                                c = 3;
                                hcqrqxgr.whjgU = EffectDef_kpF3wsvz.udFZ2CUi(aW1fgN, r8, r8, jmGljJ, 3);
                                hashMap.put(str2, hcqrqxgr);
                                obj7 = hcqrqxgr;
                                damj32 = r8;
                            } else {
                                lv1Var = lv1Var2;
                                damj32 = damj3;
                                c = 3;
                            }
                            hCqrQxGr hcqrqxgr2 = (hCqrQxGr) obj7;
                            DataModel_YFwOZ yFwOZ2 = (DataModel_YFwOZ) ((AtomicReference) hcqrqxgr2.f6rOkeW.AAWjF6fH).getAndSet(damj32);
                            if (yFwOZ2 != null) {
                                Object obj8 = yFwOZ2.ADIKda;
                                if (DataModel_YFwOZ.f6rOkeW(obj8) == null) {
                                    hzOIza hzoiza = (hzOIza) obj8;
                                    try {
                                        c2 = 2;
                                        try {
                                            Graphics_k91.RJNeFuOXC(nOXDWhz, BVWVeKmIb.tDwmhV29(arrayList2, 5), 1, new GLRender_yfKa3Cq9(11, new GLRender_p0i3W26S(19, hcqrqxgr2, lv1Var, hzoiza)));
                                            float f2 = hzoiza.ul9uLJUM;
                                            float f3 = hzoiza.l844Z;
                                            float f4 = hzoiza.UgSSdblux;
                                            float[] fArr = new float[4];
                                            fArr[0] = f2;
                                            fArr[1] = f3;
                                            fArr[2] = f4;
                                            fArr[c] = 0.5f / hzoiza.whjgU;
                                            hcqrqxgr2.ul9uLJUM = fArr;
                                        } catch (Exception unused) {
                                            int i = hzoiza.f6rOkeW;
                                            hcqrqxgr2.l844Z = true;
                                            if (hcqrqxgr2.l844Z) {
                                            }
                                            if (ycftpinf2 != ycftpinf3) {
                                            }
                                        }
                                    } catch (Exception unused2) {
                                        c2 = 2;
                                    }
                                } else {
                                    c2 = 2;
                                    hcqrqxgr2.l844Z = true;
                                }
                            } else {
                                c2 = 2;
                            }
                            if (hcqrqxgr2.l844Z) {
                                int i2 = hcqrqxgr2.ezDzCv6;
                                if (i2 == 0) {
                                    ycftpinf2 = ycftpinf3;
                                } else {
                                    float[] fArr2 = hcqrqxgr2.ul9uLJUM;
                                    ycftpinf2 = new yCftPInf(i2, moqyayg.ezDzCv6, moqyayg.ul9uLJUM / 360.0f, moqyayg.whjgU, fArr2[0], fArr2[1], fArr2[c2], fArr2[c]);
                                }
                            } else {
                                ycftpinf2 = damj32;
                            }
                            if (ycftpinf2 != ycftpinf3) {
                                return damj32;
                            }
                            ycftpinf = ycftpinf2;
                        } else {
                            ycftpinf = damj3;
                        }
                        return new daMj3(uipun, lfEweIeJ, guo9vfan2, uipun2, list, arrayList2, ycftpinf == null ? jPznM1 : JPznM1.f6rOkeW(jPznM1, null, null, null, TimelineKeyframeEngine.ezDzCv6, ycftpinf, null, 47));
                    }
                } else if (Ads_z) {
                    throw new j1bB5(str, (Throwable) damj3);
                }
                return damj3;
            }
            nUDm3ByB = nUDm3ByB2;
            uipun = uipun4;
            arrayList = ezDzCv6;
            str = "3D model asset could not be loaded";
            hashSet = hashSet2;
            obj2 = null;
            boolean z8 = f6rOkeW instanceof ryLm9ErVE;
            ryLm9ErVE rylm9erve = z8 ? (ryLm9ErVE) f6rOkeW : null;
            if (rylm9erve == null || (oDAl9zR2E = rylm9erve.ADIKda) == null) {
                oDAl9zR2E = ODAl9zR2E.ADIKda;
            }
            ryLm9ErVE rylm9erve2 = z8 ? (ryLm9ErVE) f6rOkeW : null;
            EffectDef_kpF3wsvz.EdgpIq(new Lo1wW3vo(oDAl9zR2E, rylm9erve2 != null ? rylm9erve2.AAWjF6fH : null), "unknown");
            uipun.QVd7WzeM = true;
            oeH2scV0n2.f6rOkeW();
        } else {
            nUDm3ByB = nUDm3ByB2;
            uipun = uipun4;
            arrayList = ezDzCv6;
            str = "3D model asset could not be loaded";
            hashSet = hashSet2;
            guo9vfan2 = rj2oTU;
            obj2 = null;
        }
        z2 = false;
        damj3 = obj2;
        if (uipun.QVd7WzeM) {
        }
        return damj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gSV5U yzolvGg(PoseTrack_gUo9vfan guo9vfan, int i, int i2, long j) {
        gSV5U gsv5u;
        gSV5U gsv5u2;
        boolean UhKhm3qDn = EffectDef_uz.UhKhm3qDn(guo9vfan);
        String str = this.yzolvGg;
        if (!UhKhm3qDn) {
            IYQy8QpL iYQy8QpL = guo9vfan.ETXmI.AAWjF6fH.f6rOkeW ? IYQy8QpL.yzolvGg : IYQy8QpL.ADIKda;
            gUgBW1mY gugbw1my = sSFW472l.f6rOkeW;
            sSFW472l.f6rOkeW(guo9vfan, str, new zeXYztq(iYQy8QpL, ""));
            return null;
        }
        boolean booleanValue = ((Boolean) this.A05T2PMh.getValue()).booleanValue();
        GLRender_SrdR2Jx6 srdR2Jx6 = this.NypfFTf;
        if (!booleanValue || srdR2Jx6.yzolvGg != null) {
            String str2 = srdR2Jx6.yzolvGg;
            if (str2 == null) {
                str2 = "Fragment highp unavailable";
            }
            gUgBW1mY gugbw1my2 = sSFW472l.f6rOkeW;
            sSFW472l.f6rOkeW(guo9vfan, str, new zeXYztq(IYQy8QpL.ETXmI, str2));
            return null;
        }
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i3 = iArr[0];
        if (i < 1 || i2 < 1 || i3 < 16) {
            gsv5u = null;
        } else {
            long j2 = j / 16;
            gsv5u = null;
            double min = Math.min(1.0d, Math.min(i3 / Math.max(i, i2), Math.sqrt(j2 / ((i * i2) * 10))));
            int i4 = (int) (i * min);
            int i5 = (int) (i2 * min);
            if (i4 >= 16 && i5 >= 16) {
                long j3 = (((i4 + 1) / 2) * ((i5 + 1) / 2) * 8) + (i4 * i5 * 6);
                if (j3 <= j2) {
                    long j4 = j - (4 * j3);
                    if (j4 >= 24) {
                        gsv5u2 = new gSV5U(i4, i5, j3, j4);
                        if (gsv5u2 == null) {
                            this.UhKhm3qDn.whjgU();
                            return gsv5u2;
                        }
                        gUgBW1mY gugbw1my3 = sSFW472l.f6rOkeW;
                        sSFW472l.f6rOkeW(guo9vfan, str, new zeXYztq(IYQy8QpL.QVd7WzeM, "AO depth target would be smaller than 16 pixels"));
                        return gsv5u2;
                    }
                }
            }
        }
        gsv5u2 = gsv5u;
        if (gsv5u2 == null) {
        }
    }
}
