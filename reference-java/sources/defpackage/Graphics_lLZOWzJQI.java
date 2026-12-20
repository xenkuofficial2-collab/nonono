package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.work.CoroutineWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.Ads_io.BufferedInputStream;
import java.Ads_io.DataInputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_lLZOWzJQI implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Graphics_lLZOWzJQI(Dx7yLpgp dx7yLpgp, String str, ilvUW61U ilvuw61u) {
        this.ADIKda = 9;
        this.AAWjF6fH = dx7yLpgp;
    }

    private final void f6rOkeW() {
        xMZZR xmzzr = (xMZZR) this.AAWjF6fH;
        synchronized (xmzzr.ETXmI) {
            try {
                if (xmzzr.K9OlLG == null) {
                    return;
                }
                try {
                    EOUJD ezDzCv6 = xmzzr.ezDzCv6();
                    int i = ezDzCv6.l844Z;
                    if (i == 2) {
                        synchronized (xmzzr.ETXmI) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result Net_is not OK. (" + i + ")");
                    }
                    try {
                        int i2 = BeQCw1DZC.f6rOkeW;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        ss1 ss1Var = xmzzr.QVd7WzeM;
                        Context context = xmzzr.ADIKda;
                        ss1Var.getClass();
                        EOUJD[] eoujdArr = {ezDzCv6};
                        BitmapEffectRenderer_Merged bfODZc = cog5hp36.f6rOkeW;
                        PoseTrack_fr1.ezDzCv6("TypefaceCompat.createFromFontInfo");
                        try {
                            Typeface ETXmI = cog5hp36.f6rOkeW.ETXmI(context, eoujdArr, 0);
                            Trace.endSection();
                            MappedByteBuffer qLct9R1Ik = PoseTrack_qaKvrPKX.qLct9R1Ik(xmzzr.ADIKda, ezDzCv6.f6rOkeW);
                            if (qLct9R1Ik == null || ETXmI == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                Graphics_hp hpVar = new Graphics_hp(ETXmI, EffectDef_Vc02bE4.UhKhm3qDn(qLct9R1Ik));
                                Trace.endSection();
                                synchronized (xmzzr.ETXmI) {
                                    try {
                                        EffectDef_a21 a21Var = xmzzr.K9OlLG;
                                        if (a21Var != null) {
                                            a21Var.oi1me3gJ(hpVar);
                                        }
                                    } finally {
                                    }
                                }
                                xmzzr.f6rOkeW();
                            } finally {
                                int i3 = BeQCw1DZC.f6rOkeW;
                            }
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (xmzzr.ETXmI) {
                        try {
                            EffectDef_a21 a21Var2 = xmzzr.K9OlLG;
                            if (a21Var2 != null) {
                                a21Var2.rinpGNjq6(th2);
                            }
                            xmzzr.f6rOkeW();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    private final void whjgU() {
        dFMsijD dfmsijd = (dFMsijD) this.AAWjF6fH;
        Map map = null;
        ((AtomicReference) dfmsijd.QVd7WzeM).set(null);
        synchronized (dfmsijd) {
            if (((AtomicMarkableReference) dfmsijd.AAWjF6fH).isMarked()) {
                EGfFHTl eGfFHTl = (EGfFHTl) ((AtomicMarkableReference) dfmsijd.AAWjF6fH).getReference();
                synchronized (eGfFHTl) {
                    map = Collections.unmodifiableMap(new HashMap(eGfFHTl.f6rOkeW));
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) dfmsijd.AAWjF6fH;
                atomicMarkableReference.set((EGfFHTl) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            Ads_VXsn68o vXsn68o = (Ads_VXsn68o) dfmsijd.ETXmI;
            ((o2Sz4x) vXsn68o.AAWjF6fH).HFMOOd6dn((String) vXsn68o.ADIKda, map, dfmsijd.ADIKda);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:415:0x05fc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x0600, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a6 A[LOOP:2: B:198:0x0267->B:220:0x02a6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v12 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        MediaExtractor mediaExtractor;
        MediaFormat mediaFormat;
        Object qTFpCLH;
        DataModel_ghIqyIBc ghiqyibc;
        boolean isEmpty;
        DataModel_QTFpCLH qTFpCLH2;
        boolean Ads_z;
        List list;
        DataInputStream dataInputStream;
        int readInt;
        ArrayList arrayList;
        Object qTFpCLH3;
        boolean z2;
        View findFocus;
        MediaCodec mediaCodec = null;
        Boolean bool = null;
        mediaCodec = null;
        int i2 = 0;
        switch (this.ADIKda) {
            case 0:
                Graphics_x1Yof7A x1yof7a = (Graphics_x1Yof7A) this.AAWjF6fH;
                x1yof7a.ZcicS = false;
                MotionEvent motionEvent = x1yof7a.qKXwb9;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    x1yof7a.rDKpR1(motionEvent);
                    return;
                } else {
                    Analytics_xd5R7wH.UgSSdblux("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            case 1:
                UI_XLz1l xLz1l = (UI_XLz1l) this.AAWjF6fH;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                try {
                    xLz1l.f6rOkeW();
                    return;
                } finally {
                }
            case 2:
                PoseTrack_iiBFhl6 iibfhl6 = (PoseTrack_iiBFhl6) this.AAWjF6fH;
                Trace.beginSection("measureAndLayout");
                try {
                    iibfhl6.ul9uLJUM.rGxYDgGQl(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        iibfhl6.ADIKda();
                        Trace.endSection();
                        iibfhl6.jFnKp = false;
                        return;
                    } finally {
                    }
                } finally {
                }
            case 3:
                UI_GDNnJe gDNnJe = (UI_GDNnJe) this.AAWjF6fH;
                boolean pCMOplmOO = gDNnJe.pCMOplmOO();
                Graphics_x1Yof7A x1yof7a2 = gDNnJe.ADIKda;
                if (pCMOplmOO) {
                    Trace.beginSection("ContentCapture:changeChecker");
                    try {
                        x1yof7a2.rGxYDgGQl(true);
                        Gd97N gd97N = gDNnJe.rGxYDgGQl;
                        int[] iArr = gd97N.whjgU;
                        long[] jArr = gd97N.f6rOkeW;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    int i5 = i2;
                                    while (i5 < i4) {
                                        if ((255 & j) < 128) {
                                            int i6 = iArr[(i3 << 3) + i5];
                                            if (!gDNnJe.HFMOOd6dn().f6rOkeW(i6)) {
                                                i = length;
                                                gDNnJe.ETXmI.add(new i9CcDWfuo(i6, gDNnJe.rj2oTU, KbE1GJrs8.AAWjF6fH, null));
                                                gDNnJe.K9OlLG.qLct9R1Ik(RHta768t.f6rOkeW);
                                                j >>= 8;
                                                i5++;
                                                length = i;
                                            }
                                        }
                                        i = length;
                                        j >>= 8;
                                        i5++;
                                        length = i;
                                    }
                                    int i7 = length;
                                    if (i4 == 8) {
                                        length = i7;
                                    }
                                }
                                if (i3 != length) {
                                    i3++;
                                    i2 = 0;
                                }
                            }
                        }
                        Trace.beginSection("ContentCapture:sendAppearEvents");
                        gDNnJe.AAWjF6fH(x1yof7a2.getSemanticsOwner().f6rOkeW(), gDNnJe.O6GpiiET);
                        Trace.endSection();
                        gDNnJe.UgSSdblux(gDNnJe.HFMOOd6dn());
                        gDNnJe.LyrUgTu();
                        gDNnJe.v1apS = false;
                        return;
                    } finally {
                    }
                }
                return;
            case 4:
                Iterator it = ((List) this.AAWjF6fH).iterator();
                while (it.hasNext()) {
                    ((OeH2scV0n) it.next()).f6rOkeW();
                }
                return;
            case 5:
                MediaCodec_N3R6yINNc n3R6yINNc = (MediaCodec_N3R6yINNc) this.AAWjF6fH;
                n3R6yINNc.getClass();
                try {
                    mediaExtractor = new MediaExtractor();
                    try {
                        mediaExtractor.setDataSource(n3R6yINNc.f6rOkeW);
                        int trackCount = mediaExtractor.getTrackCount();
                        int Ads_i8 = 0;
                        while (true) {
                            if (Ads_i8 < trackCount) {
                                mediaFormat = mediaExtractor.getTrackFormat(Ads_i8);
                                mediaFormat.getClass();
                                String string = mediaFormat.getString("mime");
                                if (string == null || !string.startsWith("audio/")) {
                                    Ads_i8++;
                                }
                            } else {
                                Ads_i8 = -1;
                                mediaFormat = null;
                            }
                        }
                        if (Ads_i8 >= 0 && mediaFormat != null) {
                            mediaExtractor.selectTrack(Ads_i8);
                            String string2 = mediaFormat.getString("mime");
                            string2.getClass();
                            if (string2.equals("audio/mpeg")) {
                                File file = GZJKf1Pc.f6rOkeW;
                                String str = n3R6yINNc.f6rOkeW;
                                str.getClass();
                                GZJKf1Pc.f6rOkeW(str, true);
                                JAvXTOIr7 jAvXTOIr7 = u0PklcW1.f6rOkeW;
                                String str2 = n3R6yINNc.f6rOkeW;
                                u0PklcW1.f6rOkeW("MP3 read from head until PCM ready for " + FrFCZD.qKXwb9(str2, '/', str2));
                            }
                            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
                            try {
                                createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                                createDecoderByType.start();
                                try {
                                    qTFpCLH = createDecoderByType.getName();
                                } catch (Throwable th) {
                                    qTFpCLH = new DataModel_QTFpCLH(th);
                                }
                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                    qTFpCLH = "?";
                                }
                                qTFpCLH.getClass();
                                String str3 = (String) qTFpCLH;
                                if (MediaCodec_N3R6yINNc.nxY6Wnl.add(str3)) {
                                    JAvXTOIr7 jAvXTOIr72 = u0PklcW1.f6rOkeW;
                                    u0PklcW1.f6rOkeW("audio decoder for " + string2 + ": " + str3);
                                }
                                n3R6yINNc.jFnKp.set(new DataModel_ghIqyIBc(mediaExtractor, createDecoderByType, string2));
                                if ((n3R6yINNc.ETXmI || n3R6yINNc.UgSSdblux != null) && (ghiqyibc = (DataModel_ghIqyIBc) n3R6yINNc.jFnKp.getAndSet(null)) != null) {
                                    n3R6yINNc.l844Z((MediaExtractor) ghiqyibc.ADIKda, (MediaCodec) ghiqyibc.AAWjF6fH);
                                    return;
                                }
                                return;
                            } catch (Exception unused) {
                                mediaCodec = createDecoderByType;
                                if (mediaCodec != null) {
                                    try {
                                        mediaCodec.release();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                if (mediaExtractor != null) {
                                    try {
                                        mediaExtractor.release();
                                    } catch (Throwable unused3) {
                                    }
                                }
                                if (n3R6yINNc.ETXmI || n3R6yINNc.UgSSdblux != null) {
                                    return;
                                }
                                n3R6yINNc.AAWjF6fH = true;
                                return;
                            }
                        }
                        mediaExtractor.release();
                        n3R6yINNc.QVd7WzeM = true;
                        return;
                    } catch (Exception unused4) {
                    }
                } catch (Exception unused5) {
                    mediaExtractor = null;
                }
                break;
            case 6:
                ((UI_tFO73nW) this.AAWjF6fH).invalidateOptionsMenu();
                return;
            case 7:
                UI_wa7yqk wa7yqkVar = (UI_wa7yqk) this.AAWjF6fH;
                Runnable runnable = wa7yqkVar.AAWjF6fH;
                if (runnable != null) {
                    runnable.run();
                    wa7yqkVar.AAWjF6fH = null;
                    return;
                }
                return;
            case 8:
                UI_oIgjXG.ul9uLJUM((UI_oIgjXG) this.AAWjF6fH);
                return;
            case 9:
                if (((LBGuNyY) ((Dx7yLpgp) this.AAWjF6fH).f6rOkeW.AAWjF6fH).get() == null) {
                    return;
                }
                Analytics_hLre3N.K9OlLG();
                return;
            case 10:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.AAWjF6fH;
                if (constraintTrackingWorker.K9OlLG.ADIKda instanceof xzWoyMrVq) {
                    return;
                }
                String whjgU = constraintTrackingWorker.getInputData().whjgU("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                DepthMeshTextureRenderer.wDcZsq().getClass();
                if (whjgU == null || whjgU.length() == 0) {
                    int UI_i9 = a8lKkRI.f6rOkeW;
                    takxJWGp5 takxjwgp5 = constraintTrackingWorker.K9OlLG;
                    takxjwgp5.getClass();
                    takxjwgp5.AAWjF6fH(new KZiv2iC9());
                    return;
                }
                WorkMgr_MI3qQ f6rOkeW = constraintTrackingWorker.getWorkerFactory().f6rOkeW(constraintTrackingWorker.getApplicationContext(), whjgU, constraintTrackingWorker.yzolvGg);
                constraintTrackingWorker.VqSO4Lt = f6rOkeW;
                if (f6rOkeW == null) {
                    int i10 = a8lKkRI.f6rOkeW;
                    takxJWGp5 takxjwgp52 = constraintTrackingWorker.K9OlLG;
                    takxjwgp52.getClass();
                    takxjwgp52.AAWjF6fH(new KZiv2iC9());
                    return;
                }
                WorkMgr_w6epFAJOX whjgU2 = WorkMgr_w6epFAJOX.whjgU(constraintTrackingWorker.getApplicationContext());
                WorkMgr_xPpWBp rGxYDgGQl = whjgU2.ezDzCv6.rGxYDgGQl();
                String uuid = constraintTrackingWorker.getId().toString();
                uuid.getClass();
                WorkMgr_JfxwV LyrUgTu = rGxYDgGQl.LyrUgTu(uuid);
                if (LyrUgTu == null) {
                    takxJWGp5 takxjwgp53 = constraintTrackingWorker.K9OlLG;
                    takxjwgp53.getClass();
                    int i11 = a8lKkRI.f6rOkeW;
                    takxjwgp53.AAWjF6fH(new KZiv2iC9());
                    return;
                }
                vjrotf vjrotfVar = whjgU2.AAWjF6fH;
                vjrotfVar.getClass();
                R37qge r37qge = new R37qge(vjrotfVar);
                ypHWXh yphwxh = ((OfzvRP) whjgU2.ul9uLJUM).whjgU;
                yphwxh.getClass();
                constraintTrackingWorker.K9OlLG.l844Z(new Graphics_lLZOWzJQI(11, AKjqNSzP.f6rOkeW(r37qge, LyrUgTu, yphwxh, constraintTrackingWorker)), new YX9p0MOML(1));
                if (!r37qge.f6rOkeW(LyrUgTu)) {
                    int i12 = a8lKkRI.f6rOkeW;
                    takxJWGp5 takxjwgp54 = constraintTrackingWorker.K9OlLG;
                    takxjwgp54.getClass();
                    takxjwgp54.AAWjF6fH(new mLE4kSA());
                    return;
                }
                int i13 = a8lKkRI.f6rOkeW;
                try {
                    WorkMgr_MI3qQ mI3qQ = constraintTrackingWorker.VqSO4Lt;
                    mI3qQ.getClass();
                    h2YQEP startWork = mI3qQ.startWork();
                    startWork.getClass();
                    startWork.l844Z(new Graphics_gSRIzyH7(constraintTrackingWorker, 6, startWork), constraintTrackingWorker.getBackgroundExecutor());
                    return;
                } catch (Throwable unused6) {
                    int i14 = a8lKkRI.f6rOkeW;
                    synchronized (constraintTrackingWorker.LyrUgTu) {
                        try {
                            boolean z3 = constraintTrackingWorker.wZgCypW;
                            takxJWGp5 takxjwgp55 = constraintTrackingWorker.K9OlLG;
                            if (z3) {
                                takxjwgp55.getClass();
                                takxjwgp55.AAWjF6fH(new mLE4kSA());
                                return;
                            } else {
                                takxjwgp55.getClass();
                                takxjwgp55.AAWjF6fH(new KZiv2iC9());
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            case 11:
                ((ZArS6CTfJ) this.AAWjF6fH).f6rOkeW(null);
                return;
            case 12:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.AAWjF6fH;
                if (coroutineWorker.LyrUgTu.ADIKda instanceof xzWoyMrVq) {
                    coroutineWorker.yzolvGg.f6rOkeW(null);
                    return;
                }
                return;
            case 13:
                f6rOkeW();
                return;
            case 14:
                ((OeH2scV0n) ((bcOBOeMNL) this.AAWjF6fH).getValue()).f6rOkeW();
                return;
            case 15:
                ((GLRender_Liogb) this.AAWjF6fH).f6rOkeW();
                return;
            case 16:
                BRbRmh4 bRbRmh4 = (BRbRmh4) this.AAWjF6fH;
                long j2 = 500;
                while (!bRbRmh4.l844Z) {
                    try {
                        try {
                            bRbRmh4.whjgU();
                            return;
                        } catch (OutOfMemoryError unused7) {
                            zDpElX zdpelx = bRbRmh4.pCMOplmOO;
                            if (zdpelx != null) {
                                zdpelx.ezDzCv6();
                            }
                            try {
                                bRbRmh4.ul9uLJUM();
                            } catch (Throwable unused8) {
                            }
                            try {
                                JAvXTOIr7 jAvXTOIr73 = u0PklcW1.f6rOkeW;
                                u0PklcW1.f6rOkeW("out Ads_of memory: preview audio restarted after " + j2 + "ms");
                            } catch (Throwable unused9) {
                            }
                            try {
                                Thread.sleep(j2);
                                j2 *= 2;
                                if (j2 > 8000) {
                                    j2 = 8000;
                                }
                                if (!bRbRmh4.l844Z) {
                                    return;
                                }
                                zDpElX zdpelx2 = new zDpElX(bRbRmh4);
                                zdpelx2.start();
                                bRbRmh4.pCMOplmOO = zdpelx2;
                            } catch (InterruptedException unused10) {
                                Thread.currentThread().interrupt();
                                return;
                            }
                        }
                    } catch (Throwable unused11) {
                        bRbRmh4.ul9uLJUM();
                        JAvXTOIr7 jAvXTOIr732 = u0PklcW1.f6rOkeW;
                        u0PklcW1.f6rOkeW("out Ads_of memory: preview audio restarted after " + j2 + "ms");
                        Thread.sleep(j2);
                        j2 *= 2;
                        if (j2 > 8000) {
                        }
                        if (!bRbRmh4.l844Z) {
                        }
                    }
                }
                return;
            case 17:
                DUAqSB1e dUAqSB1e = (DUAqSB1e) this.AAWjF6fH;
                Map map = GLRender_lIOc7qPJY.f6rOkeW;
                Object obj = GLRender_lIOc7qPJY.qLct9R1Ik;
                synchronized (obj) {
                    isEmpty = dUAqSB1e.QVd7WzeM.isEmpty();
                }
                if (isEmpty && !dUAqSB1e.l844Z) {
                    File efpUr = DepthMeshTextureRenderer.UhKhm3qDn.efpUr(dUAqSB1e.ezDzCv6, dUAqSB1e.f6rOkeW, dUAqSB1e.whjgU);
                    if (efpUr != null && efpUr.isFile()) {
                        synchronized (obj) {
                            if (dUAqSB1e.QVd7WzeM.isEmpty()) {
                                HashMap hashMap = GLRender_lIOc7qPJY.rj2oTU;
                                if (hashMap.get(dUAqSB1e.whjgU) == dUAqSB1e) {
                                    hashMap.remove(dUAqSB1e.whjgU);
                                }
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        if (z2) {
                            return;
                        }
                    }
                }
                File efpUr2 = DepthMeshTextureRenderer.UhKhm3qDn.efpUr(dUAqSB1e.ezDzCv6, dUAqSB1e.f6rOkeW, dUAqSB1e.whjgU);
                if (efpUr2 != null && efpUr2.isFile()) {
                    try {
                        dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(efpUr2)));
                    } catch (Throwable th3) {
                        qTFpCLH2 = new DataModel_QTFpCLH(th3);
                    }
                    try {
                        if (dataInputStream.readInt() == 1262900290 && (readInt = dataInputStream.readInt()) >= 1 && readInt <= 256) {
                            arrayList = new ArrayList(readInt);
                            for (int i15 = 0; i15 < readInt; i15++) {
                                int readInt2 = dataInputStream.readInt();
                                if (readInt2 >= 1 && readInt2 <= 4194304) {
                                    byte[] bArr = new byte[readInt2];
                                    dataInputStream.readFully(bArr);
                                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, readInt2);
                                    if (decodeByteArray != null && decodeByteArray.getWidth() == 256 && decodeByteArray.getHeight() == 256) {
                                        arrayList.add(decodeByteArray);
                                    }
                                }
                            }
                            dataInputStream.close();
                            qTFpCLH2 = arrayList;
                            Ads_z = qTFpCLH2 instanceof DataModel_QTFpCLH;
                            Object obj2 = qTFpCLH2;
                            if (Ads_z) {
                                obj2 = null;
                            }
                            list = (List) obj2;
                            if (list == null) {
                                efpUr2.delete();
                            }
                        }
                        arrayList = 0;
                        dataInputStream.close();
                        qTFpCLH2 = arrayList;
                        Ads_z = qTFpCLH2 instanceof DataModel_QTFpCLH;
                        Object obj22 = qTFpCLH2;
                        if (Ads_z) {
                        }
                        list = (List) obj22;
                        if (list == null) {
                        }
                    } finally {
                    }
                } else {
                    list = null;
                }
                if (list != null) {
                    GLRender_lIOc7qPJY.qLct9R1Ik(dUAqSB1e, list, false);
                    return;
                }
                if (dUAqSB1e.l844Z) {
                    try {
                        qTFpCLH3 = (List) dUAqSB1e.HFMOOd6dn.f6rOkeW();
                    } catch (Throwable th4) {
                        qTFpCLH3 = new DataModel_QTFpCLH(th4);
                    }
                    List list2 = (List) (qTFpCLH3 instanceof DataModel_QTFpCLH ? null : qTFpCLH3);
                    GLRender_lIOc7qPJY.qLct9R1Ik(dUAqSB1e, list2, list2 != null);
                    return;
                }
                synchronized (GLRender_lIOc7qPJY.qLct9R1Ik) {
                    if (GLRender_lIOc7qPJY.rj2oTU.get(dUAqSB1e.whjgU) == dUAqSB1e) {
                        dUAqSB1e.ADIKda = true;
                    } else {
                        r4 = false;
                    }
                }
                if (r4) {
                    Handler handler = GLRender_lIOc7qPJY.HFMOOd6dn;
                    GLRender_jWmbC7V0 jwmbc7v0 = GLRender_lIOc7qPJY.YjE2wtb2;
                    handler.removeCallbacks(jwmbc7v0);
                    handler.post(jwmbc7v0);
                    return;
                }
                return;
            case 18:
                RT9CvVFh rT9CvVFh = (RT9CvVFh) this.AAWjF6fH;
                jS1gP9Y js1gp9y = rT9CvVFh.LyrUgTu;
                if (rT9CvVFh.AAWjF6fH == 0) {
                    rT9CvVFh.QVd7WzeM = true;
                    js1gp9y.ul9uLJUM(uWFZd8.ON_PAUSE);
                }
                if (rT9CvVFh.ADIKda == 0 && rT9CvVFh.QVd7WzeM) {
                    js1gp9y.ul9uLJUM(uWFZd8.ON_STOP);
                    rT9CvVFh.ETXmI = true;
                    return;
                }
                return;
            case 19:
                Graphics_ZoajxBLm.setRippleState$lambda$2((Graphics_ZoajxBLm) this.AAWjF6fH);
                return;
            case 20:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) ((g6) this.AAWjF6fH).AAWjF6fH;
                int i16 = sideSheetBehavior.wG8XtF;
                if (i16 != 2 || i16 == 0) {
                    return;
                }
                sideSheetBehavior.wG8XtF = 0;
                return;
            case 21:
                View view = (View) this.AAWjF6fH;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 22:
                UI_B85RScQ1 b85RScQ1 = (UI_B85RScQ1) this.AAWjF6fH;
                UI_un0 un0Var = (UI_un0) b85RScQ1.ezDzCv6;
                b85RScQ1.LyrUgTu = null;
                vu2EyTO vu2eyto = (vu2EyTO) b85RScQ1.yzolvGg;
                View view2 = (View) b85RScQ1.whjgU;
                if (!view2.isFocused() && (findFocus = view2.getRootView().findFocus()) != null && findFocus.onCheckIsTextEditor()) {
                    vu2eyto.ADIKda();
                    return;
                }
                Object[] objArr = vu2eyto.ADIKda;
                int i17 = vu2eyto.QVd7WzeM;
                Boolean bool2 = null;
                for (int i18 = 0; i18 < i17; i18++) {
                    wRZSZm38e wrzszm38e = (wRZSZm38e) objArr[i18];
                    int ordinal = wrzszm38e.ordinal();
                    if (ordinal == 0) {
                        bool = Boolean.TRUE;
                    } else if (ordinal == 1) {
                        bool = Boolean.FALSE;
                    } else if (ordinal != 2 && ordinal != 3) {
                        Analytics_hLre3N.ADIKda();
                        return;
                    } else {
                        if (!EffectDef_kpF3wsvz.efpUr(bool, Boolean.FALSE)) {
                            bool2 = Boolean.valueOf(wrzszm38e == wRZSZm38e.QVd7WzeM);
                        }
                    }
                    bool2 = bool;
                }
                vu2eyto.ADIKda();
                if (EffectDef_kpF3wsvz.efpUr(bool, Boolean.TRUE)) {
                    ((InputMethodManager) ((DAfRLw) un0Var.QVd7WzeM).getValue()).restartInput((View) un0Var.AAWjF6fH);
                }
                if (bool2 != null) {
                    if (bool2.booleanValue()) {
                        ((UI_UCRH6ME) ((UI_ld9AgrP2i) un0Var.ETXmI).AAWjF6fH).efpUr();
                    } else {
                        ((UI_UCRH6ME) ((UI_ld9AgrP2i) un0Var.ETXmI).AAWjF6fH).LyrUgTu();
                    }
                }
                if (EffectDef_kpF3wsvz.efpUr(bool, Boolean.FALSE)) {
                    ((InputMethodManager) ((DAfRLw) un0Var.QVd7WzeM).getValue()).restartInput((View) un0Var.AAWjF6fH);
                    return;
                }
                return;
            case 23:
                whjgU();
                return;
            default:
                Graphics_hp hpVar = (Graphics_hp) this.AAWjF6fH;
                ((pcD6QGD1) hpVar.yzolvGg).HFMOOd6dn(new Net_UkNN4wF(16, hpVar));
                return;
        }
    }

    public /* synthetic */ Graphics_lLZOWzJQI(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }
}
