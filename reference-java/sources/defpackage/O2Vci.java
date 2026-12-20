package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class O2Vci implements es1 {
    public static O2Vci wG8XtF;
    public final r51 AAWjF6fH;
    public final Context ADIKda;
    public final aTQs3 ETXmI;
    public long K9OlLG;
    public long LyrUgTu;
    public String O6GpiiET;
    public final Ads_rg0 QVd7WzeM;
    public long VqSO4Lt;
    public long qLct9R1Ik;
    public int rGxYDgGQl;
    public long rj2oTU;
    public long wZgCypW;
    public int yzolvGg;
    public static final l51 v1apS = h41.rj2oTU(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
    public static final l51 LjzdkTaiR = h41.rj2oTU(1500000L, 980000L, 750000L, 520000L, 290000L);
    public static final l51 kYyJL6z = h41.rj2oTU(2000000L, 1300000L, 1000000L, 860000L, 610000L);
    public static final l51 u7AVZt5 = h41.rj2oTU(2500000L, 1700000L, 1200000L, 970000L, 680000L);
    public static final l51 nccOKIk2y = h41.rj2oTU(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
    public static final l51 efpUr = h41.rj2oTU(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    public O2Vci(Context context, HashMap hashMap) {
        boolean Ads_z;
        this.ADIKda = context == null ? null : context.getApplicationContext();
        this.AAWjF6fH = r51.f6rOkeW(hashMap);
        this.QVd7WzeM = new Ads_rg0(20);
        this.ETXmI = new aTQs3();
        if (context == null) {
            this.rGxYDgGQl = 0;
            this.qLct9R1Ik = 1000000L;
            return;
        }
        GLRender_lg0 yzolvGg = GLRender_lg0.yzolvGg(context);
        int LyrUgTu = yzolvGg.LyrUgTu();
        this.rGxYDgGQl = LyrUgTu;
        this.qLct9R1Ik = f6rOkeW(LyrUgTu);
        r1yAAYot r1yaayot = new r1yAAYot(this);
        Executor rinpGNjq6 = EffectDef_r20.rinpGNjq6();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) yzolvGg.ETXmI;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            cf0 cf0Var = (cf0) it.next();
            if (cf0Var.f6rOkeW.get() == null) {
                copyOnWriteArrayList.remove(cf0Var);
            }
        }
        cf0 cf0Var2 = new cf0(yzolvGg, r1yaayot, rinpGNjq6);
        synchronized (yzolvGg.yzolvGg) {
            ((CopyOnWriteArrayList) yzolvGg.ETXmI).add(cf0Var2);
            Ads_z = yzolvGg.ADIKda;
        }
        if (Ads_z) {
            cf0Var2.whjgU.execute(new UI_n50(11, cf0Var2));
        }
    }

    @Override // defpackage.es1
    public final synchronized void AAWjF6fH(hc1 hc1Var, ek1 ek1Var, boolean Ads_z) {
        boolean z2;
        if (Ads_z) {
            ek1Var.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (this.yzolvGg == 0) {
                this.LyrUgTu = SystemClock.elapsedRealtime();
            }
            this.yzolvGg++;
        }
    }

    @Override // defpackage.es1
    public final synchronized void ETXmI(ek1 ek1Var, boolean Ads_z) {
        boolean z2;
        if (Ads_z) {
            ek1Var.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            PoseTrack_ATPsxy9L.QsFrG(this.yzolvGg > 0);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int i = (int) (elapsedRealtime - this.LyrUgTu);
            this.K9OlLG += i;
            long j = this.VqSO4Lt;
            long j2 = this.wZgCypW;
            this.VqSO4Lt = j + j2;
            if (i > 0) {
                aTQs3 atqs3 = this.ETXmI;
                atqs3.ul9uLJUM((j2 * 8000.0f) / i, (int) Math.sqrt(j2));
                if (this.K9OlLG >= 2000 || this.VqSO4Lt >= 524288) {
                    this.qLct9R1Ik = (long) atqs3.l844Z();
                }
                long j3 = this.wZgCypW;
                long j4 = this.qLct9R1Ik;
                this.rj2oTU = j4;
                this.QVd7WzeM.rj2oTU(j3, j4, i);
                this.LyrUgTu = elapsedRealtime;
                this.wZgCypW = 0L;
            }
            this.yzolvGg--;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x011b, code lost:
    
        if (r9.equals("BL") != false) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x072d, code lost:
    
        r4 = 74897;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0131, code lost:
    
        if (r9.equals("AT") != false) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0a0a, code lost:
    
        r4 = org.mozilla.javascript.Parser.ARGC_LIMIT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0155, code lost:
    
        if (r9.equals("AQ") != false) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x062c, code lost:
    
        r4 = 74900;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x016c, code lost:
    
        if (r9.equals("GQ") != false) goto L692;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0a95, code lost:
    
        r4 = 76068;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0190, code lost:
    
        if (r9.equals("GM") != false) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0474, code lost:
    
        r4 = 75932;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x019a, code lost:
    
        if (r9.equals("GL") != false) goto L512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x07b3, code lost:
    
        r4 = 73873;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01a4, code lost:
    
        if (r9.equals("GI") != false) goto L611;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0941, code lost:
    
        r4 = 74256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01ef, code lost:
    
        if (r9.equals("FK") != false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0681, code lost:
    
        r4 = 74899;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x022c, code lost:
    
        if (r9.equals("ER") != false) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0250, code lost:
    
        if (r9.equals("CX") != false) goto L755;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0b97, code lost:
    
        r4 = 74896;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x025a, code lost:
    
        if (r9.equals("CW") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0271, code lost:
    
        if (r9.equals("CU") != false) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0895, code lost:
    
        r4 = 76052;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0295, code lost:
    
        if (r9.equals("CM") != false) goto L473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0713, code lost:
    
        r4 = 75996;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x029f, code lost:
    
        if (r9.equals("CL") != false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x040b, code lost:
    
        r4 = 74888;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x02a9, code lost:
    
        if (r9.equals("CK") != false) goto L743;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0b67, code lost:
    
        r4 = 74386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x02b3, code lost:
    
        if (r9.equals("ZW") != false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0512, code lost:
    
        r4 = 75540;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x02d7, code lost:
    
        if (r9.equals("YT") != false) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0698, code lost:
    
        r4 = 75994;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x02e1, code lost:
    
        if (r9.equals("YE") != false) goto L692;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x02f8, code lost:
    
        if (r9.equals("WS") != false) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x06b2, code lost:
    
        r4 = 74891;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0302, code lost:
    
        if (r9.equals("WF") != false) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0775, code lost:
    
        r4 = 75924;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x030c, code lost:
    
        if (r9.equals("VU") != false) goto L566;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0888, code lost:
    
        r4 = 74972;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x033d, code lost:
    
        if (r9.equals("VE") != false) goto L692;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0347, code lost:
    
        if (r9.equals("VC") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0351, code lost:
    
        if (r9.equals("VA") != false) goto L755;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x038f, code lost:
    
        if (r9.equals("UA") != false) goto L683;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0a6e, code lost:
    
        r4 = 111696;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x03a6, code lost:
    
        if (r9.equals("TW") != false) goto L766;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x03b0, code lost:
    
        if (r9.equals("TV") != false) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x03c7, code lost:
    
        if (r9.equals("TR") != false) goto L752;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0b8b, code lost:
    
        r4 = 74313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x03eb, code lost:
    
        if (r9.equals("TM") != false) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x03f5, code lost:
    
        if (r9.equals("TL") != false) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x03ff, code lost:
    
        if (r9.equals("TJ") != false) goto L665;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0a23, code lost:
    
        r4 = 76059;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0409, code lost:
    
        if (r9.equals("TH") != false) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0423, code lost:
    
        if (r9.equals("TD") != false) goto L701;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0abc, code lost:
    
        r4 = 76060;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x043a, code lost:
    
        if (r9.equals("SZ") != false) goto L734;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0b44, code lost:
    
        r4 = 76004;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0444, code lost:
    
        if (r9.equals("SY") != false) goto L701;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x044e, code lost:
    
        if (r9.equals("SX") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0472, code lost:
    
        if (r9.equals("SS") != false) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x04a6, code lost:
    
        if (r9.equals("SM") != false) goto L755;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x04b0, code lost:
    
        if (r9.equals("SL") != false) goto L728;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0b2a, code lost:
    
        r4 = 75476;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x04c7, code lost:
    
        if (r9.equals("SJ") != false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x04d1, code lost:
    
        if (r9.equals("SI") != false) goto L698;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0aaf, code lost:
    
        r4 = 69632;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x04db, code lost:
    
        if (r9.equals("SH") != false) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x04f2, code lost:
    
        if (r9.equals("SE") != false) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x04fc, code lost:
    
        if (r9.equals("SD") != false) goto L701;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0506, code lost:
    
        if (r9.equals("SC") != false) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0510, code lost:
    
        if (r9.equals("SB") != false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0577, code lost:
    
        if (r9.equals("PY") != false) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x058e, code lost:
    
        if (r9.equals("PT") != false) goto L698;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x05b1, code lost:
    
        if (r9.equals("PM") != false) goto L755;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x05e2, code lost:
    
        if (r9.equals("PG") != false) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x07fb, code lost:
    
        r4 = 75484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x0606, code lost:
    
        if (r9.equals("PA") != false) goto L761;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0baf, code lost:
    
        r4 = 75418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x062a, code lost:
    
        if (r9.equals("NU") != false) goto L416;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x0637, code lost:
    
        if (r9.equals("NR") != false) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0668, code lost:
    
        if (r9.equals("NI") != false) goto L677;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0a54, code lost:
    
        r4 = 76066;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x067f, code lost:
    
        if (r9.equals("NF") != false) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x068c, code lost:
    
        if (r9.equals("NE") != false) goto L692;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0696, code lost:
    
        if (r9.equals("NC") != false) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x06b0, code lost:
    
        if (r9.equals("MZ") != false) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x06fd, code lost:
    
        if (r9.equals("MT") != false) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x0707, code lost:
    
        if (r9.equals("MS") != false) goto L755;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0711, code lost:
    
        if (r9.equals("MR") != false) goto L473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x072b, code lost:
    
        if (r9.equals("MP") != false) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0752, code lost:
    
        if (r9.equals("MM") != false) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0812, code lost:
    
        r4 = 83667;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x075c, code lost:
    
        if (r9.equals("ML") != false) goto L680;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x0a61, code lost:
    
        r4 = 74907;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x0773, code lost:
    
        if (r9.equals("MH") != false) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0780, code lost:
    
        if (r9.equals("MG") != false) goto L656;
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x07b1, code lost:
    
        if (r9.equals("MC") != false) goto L512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x07cb, code lost:
    
        if (r9.equals("LY") != false) goto L728;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x07d5, code lost:
    
        if (r9.equals("LV") != false) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x07f9, code lost:
    
        if (r9.equals("LS") != false) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0806, code lost:
    
        if (r9.equals("LR") != false) goto L668;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0a30, code lost:
    
        r4 = 76067;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0810, code lost:
    
        if (r9.equals("LK") != false) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x081d, code lost:
    
        if (r9.equals("LI") != false) goto L755;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0095, code lost:
    
        if (r9.equals("CI") != false) goto L731;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x085b, code lost:
    
        if (r9.equals("KY") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0865, code lost:
    
        if (r9.equals("KW") != false) goto L629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x0989, code lost:
    
        r4 = 65537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0b37, code lost:
    
        r4 = 76002;
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x087c, code lost:
    
        if (r9.equals("KN") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x0886, code lost:
    
        if (r9.equals("KM") != false) goto L566;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x0893, code lost:
    
        if (r9.equals("KI") != false) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x08d4, code lost:
    
        if (r9.equals("JO") != false) goto L752;
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x08eb, code lost:
    
        if (r9.equals("JE") != false) goto L611;
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x0901, code lost:
    
        if (r9.equals("IS") != false) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x093f, code lost:
    
        if (r9.equals("IM") != false) goto L611;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x0973, code lost:
    
        if (r9.equals("HU") != false) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x097d, code lost:
    
        if (r9.equals("HT") != false) goto L692;
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x0987, code lost:
    
        if (r9.equals("HR") != false) goto L629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:626:0x09fb, code lost:
    
        if (r9.equals("EG") != false) goto L656;
     */
    /* JADX WARN: Code restructure failed: missing block: B:628:0x0a08, code lost:
    
        if (r9.equals("EE") != false) goto L659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:633:0x0a21, code lost:
    
        if (r9.equals("DZ") != false) goto L665;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x0a2e, code lost:
    
        if (r9.equals("DO") != false) goto L668;
     */
    /* JADX WARN: Code restructure failed: missing block: B:637:0x0a3b, code lost:
    
        if (r9.equals("DM") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x0a52, code lost:
    
        if (r9.equals("CR") != false) goto L677;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x0a5f, code lost:
    
        if (r9.equals("CD") != false) goto L680;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x0a6c, code lost:
    
        if (r9.equals("CA") != false) goto L683;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x0a93, code lost:
    
        if (r9.equals("BI") != false) goto L692;
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:0x0aad, code lost:
    
        if (r9.equals("BG") != false) goto L698;
     */
    /* JADX WARN: Code restructure failed: missing block: B:661:0x0aba, code lost:
    
        if (r9.equals("BF") != false) goto L701;
     */
    /* JADX WARN: Code restructure failed: missing block: B:669:0x0ae1, code lost:
    
        if (r9.equals("AZ") != false) goto L728;
     */
    /* JADX WARN: Code restructure failed: missing block: B:674:0x0af7, code lost:
    
        if (r9.equals("AI") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:685:0x0b28, code lost:
    
        if (r9.equals("DJ") != false) goto L728;
     */
    /* JADX WARN: Code restructure failed: missing block: B:687:0x0b35, code lost:
    
        if (r9.equals("AG") != false) goto L731;
     */
    /* JADX WARN: Code restructure failed: missing block: B:689:0x0b42, code lost:
    
        if (r9.equals("AF") != false) goto L734;
     */
    /* JADX WARN: Code restructure failed: missing block: B:694:0x0b5c, code lost:
    
        if (r9.equals("AD") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:696:0x0b65, code lost:
    
        if (r9.equals("BZ") != false) goto L743;
     */
    /* JADX WARN: Code restructure failed: missing block: B:701:0x0b7d, code lost:
    
        if (r9.equals("BB") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:703:0x0b89, code lost:
    
        if (r9.equals("BA") != false) goto L752;
     */
    /* JADX WARN: Code restructure failed: missing block: B:705:0x0b95, code lost:
    
        if (r9.equals("AX") != false) goto L755;
     */
    /* JADX WARN: Code restructure failed: missing block: B:710:0x0bad, code lost:
    
        if (r9.equals("AM") != false) goto L761;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00ac, code lost:
    
        if (r9.equals("CG") != false) goto L656;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x09fd, code lost:
    
        r4 = 75491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00ea, code lost:
    
        if (r9.equals("BQ") != false) goto L749;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0b7f, code lost:
    
        r4 = 73745;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0bc6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long f6rOkeW(int i) {
        long longValue;
        Integer valueOf = Integer.valueOf(i);
        r51 r51Var = this.AAWjF6fH;
        Long l = (Long) r51Var.get(valueOf);
        int i2 = 0;
        if (l == null) {
            l = (Long) r51Var.get(0);
        } else if (l.longValue() == -9223372036854775807L) {
            String str = this.O6GpiiET;
            if (str == null) {
                str = "";
            }
            int hashCode = str.hashCode();
            if (hashCode != 2091) {
                if (hashCode != 2092) {
                    if (hashCode == 2102) {
                        if (str.equals("AW")) {
                            i2 = 75986;
                        }
                        i2 = 74898;
                    } else if (hashCode != 2103) {
                        if (hashCode != 2111) {
                            if (hashCode != 2112) {
                                if (hashCode == 2135) {
                                    if (str.equals("BY")) {
                                        i2 = 75473;
                                    }
                                    i2 = 74898;
                                } else if (hashCode != 2136) {
                                    switch (hashCode) {
                                        case 2083:
                                            break;
                                        case 2084:
                                            if (str.equals("AE")) {
                                                i2 = 50849;
                                                break;
                                            }
                                            i2 = 74898;
                                            break;
                                        case 2085:
                                            break;
                                        case 2086:
                                            break;
                                        default:
                                            if (hashCode == 2182) {
                                                break;
                                            } else if (hashCode == 2183) {
                                                if (str.equals("DK")) {
                                                    i2 = 65664;
                                                    break;
                                                }
                                                i2 = 74898;
                                            } else if (hashCode == 2266) {
                                                if (str.equals("GA")) {
                                                    i2 = 73763;
                                                    break;
                                                }
                                                i2 = 74898;
                                            } else if (hashCode != 2267) {
                                                switch (hashCode) {
                                                    case 2088:
                                                        break;
                                                    case 2094:
                                                        if (str.equals("AO")) {
                                                            i2 = 75555;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2105:
                                                        break;
                                                    case 2114:
                                                        if (str.equals("BD")) {
                                                            i2 = 83146;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2115:
                                                        if (str.equals("BE")) {
                                                            i2 = 69696;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2116:
                                                        break;
                                                    case 2117:
                                                        break;
                                                    case 2118:
                                                        if (str.equals("BH")) {
                                                            i2 = 83545;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2119:
                                                        break;
                                                    case 2120:
                                                        if (str.equals("BJ")) {
                                                            i2 = 75428;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2133:
                                                        if (str.equals("BW")) {
                                                            i2 = 73811;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2142:
                                                        break;
                                                    case 2145:
                                                        break;
                                                    case 2159:
                                                        break;
                                                    case 2177:
                                                        if (str.equals("DE")) {
                                                            i2 = 42248;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2185:
                                                        break;
                                                    case 2187:
                                                        break;
                                                    case 2198:
                                                        break;
                                                    case 2206:
                                                        if (str.equals("EC")) {
                                                            i2 = 74393;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2208:
                                                        break;
                                                    case 2210:
                                                        break;
                                                    case 2247:
                                                        if (str.equals("FM")) {
                                                            i2 = 74004;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2249:
                                                        if (str.equals("FO")) {
                                                            i2 = 73872;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2252:
                                                        if (str.equals("FR")) {
                                                            i2 = 66121;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2285:
                                                        if (str.equals("GT")) {
                                                            i2 = 74378;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2286:
                                                        if (str.equals("GU")) {
                                                            i2 = 79634;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2288:
                                                        if (str.equals("GW")) {
                                                            i2 = 74852;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2290:
                                                        if (str.equals("GY")) {
                                                            i2 = 75339;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2307:
                                                        if (str.equals("HK")) {
                                                            i2 = 4616;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2314:
                                                        break;
                                                    case 2316:
                                                        break;
                                                    case 2317:
                                                        break;
                                                    case 2331:
                                                        if (str.equals("ID")) {
                                                            i2 = 141003;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2332:
                                                        if (str.equals("IE")) {
                                                            i2 = 70217;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2339:
                                                        if (str.equals("IL")) {
                                                            i2 = 83601;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2340:
                                                        break;
                                                    case 2341:
                                                        if (str.equals("IN")) {
                                                            i2 = 107721;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2342:
                                                        if (str.equals("IO")) {
                                                            i2 = 73875;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2344:
                                                        if (str.equals("IQ")) {
                                                            i2 = 74963;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2345:
                                                        if (str.equals("IR")) {
                                                            i2 = 116436;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2346:
                                                        break;
                                                    case 2347:
                                                        if (str.equals("IT")) {
                                                            i2 = 70728;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2363:
                                                        break;
                                                    case 2371:
                                                        if (str.equals("JM")) {
                                                            i2 = 74466;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2373:
                                                        break;
                                                    case 2374:
                                                        if (str.equals("JP")) {
                                                            i2 = 83608;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2394:
                                                        if (str.equals("KE")) {
                                                            i2 = 70227;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2396:
                                                        if (str.equals("KG")) {
                                                            i2 = 74826;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2397:
                                                        if (str.equals("KH")) {
                                                            i2 = 75009;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2398:
                                                        break;
                                                    case 2402:
                                                        break;
                                                    case 2403:
                                                        break;
                                                    case 2407:
                                                        if (str.equals("KR")) {
                                                            i2 = 149648;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2412:
                                                        break;
                                                    case 2414:
                                                        break;
                                                    case 2415:
                                                        if (str.equals("KZ")) {
                                                            i2 = 78986;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2421:
                                                        if (str.equals("LA")) {
                                                            i2 = 75345;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2422:
                                                        if (str.equals("LB")) {
                                                            i2 = 74827;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2423:
                                                        if (str.equals("LC")) {
                                                            i2 = 74322;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2429:
                                                        break;
                                                    case 2431:
                                                        break;
                                                    case 2438:
                                                        break;
                                                    case 2439:
                                                        break;
                                                    case 2440:
                                                        if (str.equals("LT")) {
                                                            i2 = 66056;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2441:
                                                        if (str.equals("LU")) {
                                                            i2 = 103620;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2442:
                                                        break;
                                                    case 2445:
                                                        break;
                                                    case 2452:
                                                        if (str.equals("MA")) {
                                                            i2 = 74331;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2454:
                                                        break;
                                                    case 2455:
                                                        if (str.equals("MD")) {
                                                            i2 = 73729;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2456:
                                                        if (str.equals("ME")) {
                                                            i2 = 78338;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2457:
                                                        if (str.equals("MF")) {
                                                            i2 = 75409;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2458:
                                                        break;
                                                    case 2459:
                                                        break;
                                                    case 2462:
                                                        if (str.equals("MK")) {
                                                            i2 = 78337;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2463:
                                                        break;
                                                    case 2464:
                                                        break;
                                                    case 2465:
                                                        if (str.equals("MN")) {
                                                            i2 = 74882;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2466:
                                                        if (str.equals("MO")) {
                                                            i2 = 47376;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2467:
                                                        break;
                                                    case 2468:
                                                        if (str.equals("MQ")) {
                                                            i2 = 75402;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2469:
                                                        break;
                                                    case 2470:
                                                        break;
                                                    case 2471:
                                                        break;
                                                    case 2472:
                                                        if (str.equals("MU")) {
                                                            i2 = 74763;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2473:
                                                        if (str.equals("MV")) {
                                                            i2 = 83539;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2474:
                                                        if (str.equals("MW")) {
                                                            i2 = 74387;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2475:
                                                        if (str.equals("MX")) {
                                                            i2 = 80162;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2476:
                                                        if (str.equals("MY")) {
                                                            i2 = 4865;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2477:
                                                        break;
                                                    case 2483:
                                                        if (str.equals("NA")) {
                                                            i2 = 74979;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2485:
                                                        break;
                                                    case 2487:
                                                        break;
                                                    case 2488:
                                                        break;
                                                    case 2489:
                                                        if (str.equals("NG")) {
                                                            i2 = 74403;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2491:
                                                        break;
                                                    case 2494:
                                                        if (str.equals("NL")) {
                                                            i2 = 132874;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2497:
                                                        if (str.equals("NO")) {
                                                            i2 = 65728;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2498:
                                                        if (str.equals("NP")) {
                                                            i2 = 75538;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2500:
                                                        break;
                                                    case 2503:
                                                        break;
                                                    case 2508:
                                                        if (str.equals("NZ")) {
                                                            i2 = 83008;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2526:
                                                        if (str.equals("OM")) {
                                                            i2 = 83034;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2545:
                                                        break;
                                                    case 2549:
                                                        if (str.equals("PE")) {
                                                            i2 = 80145;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2550:
                                                        if (str.equals("PF")) {
                                                            i2 = 74450;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2551:
                                                        break;
                                                    case 2552:
                                                        if (str.equals("PH")) {
                                                            i2 = 42634;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2555:
                                                        if (str.equals("PK")) {
                                                            i2 = 75483;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2556:
                                                        if (str.equals("PL")) {
                                                            i2 = 148609;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2557:
                                                        break;
                                                    case 2562:
                                                        if (str.equals("PR")) {
                                                            i2 = 8834;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2563:
                                                        if (str.equals("PS")) {
                                                            i2 = 75363;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2564:
                                                        break;
                                                    case 2567:
                                                        if (str.equals("PW")) {
                                                            i2 = 74514;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2569:
                                                        break;
                                                    case 2576:
                                                        if (str.equals("QA")) {
                                                            i2 = 84257;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2611:
                                                        if (str.equals("RE")) {
                                                            i2 = 71320;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2621:
                                                        if (str.equals("RO")) {
                                                            i2 = 78400;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2625:
                                                        if (str.equals("RS")) {
                                                            i2 = 74241;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2627:
                                                        if (str.equals("RU")) {
                                                            i2 = 111105;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2629:
                                                        if (str.equals("RW")) {
                                                            i2 = 73883;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2638:
                                                        if (str.equals("SA")) {
                                                            i2 = 9291;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2639:
                                                        break;
                                                    case 2640:
                                                        break;
                                                    case 2641:
                                                        break;
                                                    case 2642:
                                                        break;
                                                    case 2644:
                                                        if (str.equals("SG")) {
                                                            i2 = 38618;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2645:
                                                        break;
                                                    case 2646:
                                                        break;
                                                    case 2647:
                                                        break;
                                                    case 2648:
                                                        if (str.equals("SK")) {
                                                            i2 = 74312;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2649:
                                                        break;
                                                    case 2650:
                                                        break;
                                                    case 2651:
                                                        if (str.equals("SN")) {
                                                            i2 = 74980;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2652:
                                                        if (str.equals("SO")) {
                                                            i2 = 84178;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2655:
                                                        if (str.equals("SR")) {
                                                            i2 = 74530;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2656:
                                                        break;
                                                    case 2657:
                                                        if (str.equals("ST")) {
                                                            i2 = 74834;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2659:
                                                        if (str.equals("SV")) {
                                                            i2 = 74394;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2661:
                                                        break;
                                                    case 2662:
                                                        break;
                                                    case 2663:
                                                        break;
                                                    case 2671:
                                                        if (str.equals("TC")) {
                                                            i2 = 74835;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2672:
                                                        break;
                                                    case 2675:
                                                        if (str.equals("TG")) {
                                                            i2 = 73827;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2676:
                                                        break;
                                                    case 2678:
                                                        break;
                                                    case 2680:
                                                        break;
                                                    case 2681:
                                                        break;
                                                    case 2682:
                                                        if (str.equals("TN")) {
                                                            i2 = 74315;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2683:
                                                        if (str.equals("TO")) {
                                                            i2 = 75539;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2686:
                                                        break;
                                                    case 2688:
                                                        if (str.equals("TT")) {
                                                            i2 = 73826;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2690:
                                                        break;
                                                    case 2691:
                                                        break;
                                                    case 2694:
                                                        if (str.equals("TZ")) {
                                                            i2 = 78499;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2700:
                                                        break;
                                                    case 2706:
                                                        if (str.equals("UG")) {
                                                            i2 = 83611;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2718:
                                                        if (str.equals("US")) {
                                                            i2 = 45842;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2724:
                                                        if (str.equals("UY")) {
                                                            i2 = 70730;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2725:
                                                        if (str.equals("UZ")) {
                                                            i2 = 80081;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2731:
                                                        break;
                                                    case 2733:
                                                        break;
                                                    case 2735:
                                                        break;
                                                    case 2737:
                                                        if (str.equals("VG")) {
                                                            i2 = 139858;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2739:
                                                        if (str.equals("VI")) {
                                                            i2 = 74832;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2744:
                                                        if (str.equals("VN")) {
                                                            i2 = 74816;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2751:
                                                        break;
                                                    case 2767:
                                                        break;
                                                    case 2780:
                                                        break;
                                                    case 2803:
                                                        if (str.equals("XK")) {
                                                            i2 = 74321;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2828:
                                                        break;
                                                    case 2843:
                                                        break;
                                                    case 2855:
                                                        if (str.equals("ZA")) {
                                                            i2 = 70306;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2867:
                                                        if (str.equals("ZM")) {
                                                            i2 = 75556;
                                                            break;
                                                        }
                                                        i2 = 74898;
                                                        break;
                                                    case 2877:
                                                        break;
                                                    default:
                                                        switch (hashCode) {
                                                            case 2152:
                                                                break;
                                                            case 2153:
                                                                break;
                                                            case 2154:
                                                                break;
                                                            case 2155:
                                                                if (str.equals("CN")) {
                                                                    i2 = 45634;
                                                                    break;
                                                                }
                                                                i2 = 74898;
                                                                break;
                                                            case 2156:
                                                                if (str.equals("CO")) {
                                                                    i2 = 74970;
                                                                    break;
                                                                }
                                                                i2 = 74898;
                                                                break;
                                                            default:
                                                                switch (hashCode) {
                                                                    case 2162:
                                                                        break;
                                                                    case 2163:
                                                                        if (str.equals("CV")) {
                                                                            i2 = 74266;
                                                                            break;
                                                                        }
                                                                        i2 = 74898;
                                                                        break;
                                                                    case 2164:
                                                                        break;
                                                                    case 2165:
                                                                        break;
                                                                    case 2166:
                                                                        if (str.equals("CY")) {
                                                                            i2 = 65601;
                                                                            break;
                                                                        }
                                                                        i2 = 74898;
                                                                        break;
                                                                    case 2167:
                                                                        if (str.equals("CZ")) {
                                                                            i2 = 69760;
                                                                            break;
                                                                        }
                                                                        i2 = 74898;
                                                                        break;
                                                                    default:
                                                                        switch (hashCode) {
                                                                            case 2221:
                                                                                break;
                                                                            case 2222:
                                                                                if (str.equals("ES")) {
                                                                                    i2 = 4096;
                                                                                    break;
                                                                                }
                                                                                i2 = 74898;
                                                                                break;
                                                                            case 2223:
                                                                                if (str.equals("ET")) {
                                                                                    i2 = 84252;
                                                                                    break;
                                                                                }
                                                                                i2 = 74898;
                                                                                break;
                                                                            default:
                                                                                switch (hashCode) {
                                                                                    case 2243:
                                                                                        if (str.equals("FI")) {
                                                                                            i2 = 66048;
                                                                                            break;
                                                                                        }
                                                                                        i2 = 74898;
                                                                                        break;
                                                                                    case 2244:
                                                                                        if (str.equals("FJ")) {
                                                                                            i2 = 75411;
                                                                                            break;
                                                                                        }
                                                                                        i2 = 74898;
                                                                                        break;
                                                                                    case 2245:
                                                                                        break;
                                                                                    default:
                                                                                        switch (hashCode) {
                                                                                            case 2269:
                                                                                                if (str.equals("GD")) {
                                                                                                    i2 = 73746;
                                                                                                    break;
                                                                                                }
                                                                                                i2 = 74898;
                                                                                                break;
                                                                                            case 2270:
                                                                                                if (str.equals("GE")) {
                                                                                                    i2 = 74761;
                                                                                                    break;
                                                                                                }
                                                                                                i2 = 74898;
                                                                                                break;
                                                                                            case 2271:
                                                                                                if (str.equals("GF")) {
                                                                                                    i2 = 75475;
                                                                                                    break;
                                                                                                }
                                                                                                i2 = 74898;
                                                                                                break;
                                                                                            case 2272:
                                                                                                if (str.equals("GG")) {
                                                                                                    i2 = 74320;
                                                                                                    break;
                                                                                                }
                                                                                                i2 = 74898;
                                                                                                break;
                                                                                            case 2273:
                                                                                                if (str.equals("GH")) {
                                                                                                    i2 = 74971;
                                                                                                    break;
                                                                                                }
                                                                                                i2 = 74898;
                                                                                                break;
                                                                                            case 2274:
                                                                                                break;
                                                                                            default:
                                                                                                switch (hashCode) {
                                                                                                    case 2277:
                                                                                                        break;
                                                                                                    case 2278:
                                                                                                        break;
                                                                                                    case 2279:
                                                                                                        if (str.equals("GN")) {
                                                                                                            i2 = 75043;
                                                                                                            break;
                                                                                                        }
                                                                                                        i2 = 74898;
                                                                                                        break;
                                                                                                    default:
                                                                                                        switch (hashCode) {
                                                                                                            case 2281:
                                                                                                                if (str.equals("GP")) {
                                                                                                                    i2 = 75338;
                                                                                                                    break;
                                                                                                                }
                                                                                                                i2 = 74898;
                                                                                                                break;
                                                                                                            case 2282:
                                                                                                                break;
                                                                                                            case 2283:
                                                                                                                if (str.equals("GR")) {
                                                                                                                    i2 = 69633;
                                                                                                                    break;
                                                                                                                }
                                                                                                                i2 = 74898;
                                                                                                                break;
                                                                                                            default:
                                                                                                                switch (hashCode) {
                                                                                                                    case 2096:
                                                                                                                        break;
                                                                                                                    case 2097:
                                                                                                                        if (str.equals("AR")) {
                                                                                                                            i2 = 70802;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        i2 = 74898;
                                                                                                                        break;
                                                                                                                    case 2098:
                                                                                                                        if (str.equals("AS")) {
                                                                                                                            i2 = 75474;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        i2 = 74898;
                                                                                                                        break;
                                                                                                                    case 2099:
                                                                                                                        break;
                                                                                                                    case 2100:
                                                                                                                        if (str.equals("AU")) {
                                                                                                                            i2 = 12888;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        i2 = 74898;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        switch (hashCode) {
                                                                                                                            case 2122:
                                                                                                                                break;
                                                                                                                            case 2123:
                                                                                                                                if (str.equals("BM")) {
                                                                                                                                    i2 = 73744;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                i2 = 74898;
                                                                                                                                break;
                                                                                                                            case 2124:
                                                                                                                                if (str.equals("BN")) {
                                                                                                                                    i2 = 73747;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                i2 = 74898;
                                                                                                                                break;
                                                                                                                            case 2125:
                                                                                                                                if (str.equals("BO")) {
                                                                                                                                    i2 = 76049;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                i2 = 74898;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                switch (hashCode) {
                                                                                                                                    case 2127:
                                                                                                                                        break;
                                                                                                                                    case 2128:
                                                                                                                                        if (str.equals("BR")) {
                                                                                                                                            i2 = 139849;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        i2 = 74898;
                                                                                                                                        break;
                                                                                                                                    case 2129:
                                                                                                                                        if (str.equals("BS")) {
                                                                                                                                            i2 = 74323;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        i2 = 74898;
                                                                                                                                        break;
                                                                                                                                    case 2130:
                                                                                                                                        if (str.equals("BT")) {
                                                                                                                                            i2 = 78987;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        i2 = 74898;
                                                                                                                                        break;
                                                                                                                                    default:
                                                                                                                                        switch (hashCode) {
                                                                                                                                            case 2147:
                                                                                                                                                if (str.equals("CF")) {
                                                                                                                                                    i2 = 75028;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                i2 = 74898;
                                                                                                                                                break;
                                                                                                                                            case 2148:
                                                                                                                                                break;
                                                                                                                                            case 2149:
                                                                                                                                                if (str.equals("CH")) {
                                                                                                                                                    i2 = 65544;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                i2 = 74898;
                                                                                                                                                break;
                                                                                                                                            case 2150:
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                i2 = 74898;
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                }
                                                                                                                        }
                                                                                                                }
                                                                                                        }
                                                                                                }
                                                                                        }
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                            } else {
                                                if (str.equals("GB")) {
                                                    i2 = 74953;
                                                    break;
                                                }
                                                i2 = 74898;
                                            }
                                    }
                                }
                            }
                        }
                    }
                }
                if (i != 2) {
                    if (i == 3) {
                        longValue = ((Long) LjzdkTaiR.get((i2 >> 3) & 7)).longValue();
                    } else if (i == 4) {
                        longValue = ((Long) kYyJL6z.get((i2 >> 6) & 7)).longValue();
                    } else if (i == 5) {
                        longValue = ((Long) u7AVZt5.get((i2 >> 9) & 7)).longValue();
                    } else if (i != 7) {
                        if (i == 9) {
                            longValue = ((Long) efpUr.get(i2 >> 15)).longValue();
                        } else if (i != 10) {
                            longValue = 1000000;
                        } else {
                            longValue = ((Long) nccOKIk2y.get((i2 >> 12) & 7)).longValue();
                        }
                    }
                    l = Long.valueOf(longValue);
                }
                longValue = ((Long) v1apS.get(i2 & 7)).longValue();
                l = Long.valueOf(longValue);
            } else {
                if (str.equals("AL")) {
                    i2 = 74825;
                    if (i != 2) {
                    }
                    longValue = ((Long) v1apS.get(i2 & 7)).longValue();
                    l = Long.valueOf(longValue);
                }
                i2 = 74898;
                if (i != 2) {
                }
                longValue = ((Long) v1apS.get(i2 & 7)).longValue();
                l = Long.valueOf(longValue);
            }
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    @Override // defpackage.es1
    public final synchronized void ul9uLJUM(ek1 ek1Var, boolean Ads_z, int i) {
        boolean z2;
        if (Ads_z) {
            ek1Var.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.wZgCypW += i;
        }
    }
}
