package defpackage;

import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.Ads_io.BufferedOutputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.DataOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_gSRIzyH7 implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Graphics_gSRIzyH7(WorkMgr_xPpWBp xppwbp, Throwable th) {
        this.ADIKda = 8;
        Map map = Collections.EMPTY_MAP;
        this.AAWjF6fH = xppwbp;
        this.QVd7WzeM = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ZNNyVyLl zNNyVyLl;
        File parentFile;
        Object qTFpCLH;
        DataOutputStream dataOutputStream;
        int i = 2;
        switch (this.ADIKda) {
            case 0:
                EffectDef_kpF3wsvz.IexGxNR((UI_GDNnJe) this.AAWjF6fH, (LongSparseArray) this.QVd7WzeM);
                return;
            case 1:
                List list = (List) this.AAWjF6fH;
                vqhVF1g vqhvf1g = (vqhVF1g) this.QVd7WzeM;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((dLG4I) it.next()).invoke(vqhvf1g);
                }
                return;
            case 2:
                MediaCodec mediaCodec = (MediaCodec) this.AAWjF6fH;
                MediaExtractor mediaExtractor = (MediaExtractor) this.QVd7WzeM;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                }
                if (mediaCodec != null) {
                    try {
                        mediaCodec.release();
                    } catch (Throwable unused2) {
                    }
                }
                if (mediaExtractor != null) {
                    try {
                        mediaExtractor.release();
                        return;
                    } catch (Throwable unused3) {
                        return;
                    }
                }
                return;
            case 3:
                llfS79duH llfs79duh = (llfS79duH) this.AAWjF6fH;
                LBGuNyY lBGuNyY = (LBGuNyY) this.QVd7WzeM;
                if (llfs79duh.whjgU != llfS79duH.ul9uLJUM) {
                    Analytics_xd5R7wH.UgSSdblux("provide() can be called only once.");
                    return;
                }
                synchronized (llfs79duh) {
                    zNNyVyLl = llfs79duh.f6rOkeW;
                    llfs79duh.f6rOkeW = null;
                    llfs79duh.whjgU = lBGuNyY;
                }
                zNNyVyLl.ul9uLJUM(lBGuNyY);
                return;
            case 4:
                kJLNwZHL kjlnwzhl = (kJLNwZHL) this.AAWjF6fH;
                LBGuNyY lBGuNyY2 = (LBGuNyY) this.QVd7WzeM;
                synchronized (kjlnwzhl) {
                    try {
                        if (kjlnwzhl.whjgU == null) {
                            kjlnwzhl.f6rOkeW.add(lBGuNyY2);
                        } else {
                            kjlnwzhl.whjgU.add(lBGuNyY2.get());
                        }
                    } finally {
                    }
                }
                return;
            case 5:
                List<v7rfFB40a> list2 = (List) this.AAWjF6fH;
                zlQjrEX5 zlqjrex5 = (zlQjrEX5) this.QVd7WzeM;
                for (v7rfFB40a v7rffb40a : list2) {
                    Object obj = zlqjrex5.l844Z;
                    IoEzyb ioEzyb = v7rffb40a.f6rOkeW;
                    Object f4633Var = ioEzyb.ezDzCv6(obj) ? new f4633(ioEzyb.f6rOkeW()) : qGw80CP.f6rOkeW;
                    j02jqM j02jqm = v7rffb40a.whjgU;
                    j02jqm.getClass();
                    j02jqm.qLct9R1Ik(f4633Var);
                }
                return;
            case 6:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.AAWjF6fH;
                h2YQEP h2yqep = (h2YQEP) this.QVd7WzeM;
                synchronized (constraintTrackingWorker.LyrUgTu) {
                    try {
                        boolean Ads_z = constraintTrackingWorker.wZgCypW;
                        takxJWGp5 takxjwgp5 = constraintTrackingWorker.K9OlLG;
                        if (Ads_z) {
                            takxjwgp5.getClass();
                            int i2 = a8lKkRI.f6rOkeW;
                            takxjwgp5.AAWjF6fH(new mLE4kSA());
                        } else {
                            takxjwgp5.ETXmI(h2yqep);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 7:
                ((Analytics_TUrrQLH) this.AAWjF6fH).ezDzCv6((String) this.QVd7WzeM, Boolean.FALSE);
                return;
            case 8:
                WorkMgr_xPpWBp xppwbp = (WorkMgr_xPpWBp) this.AAWjF6fH;
                Throwable th2 = (Throwable) this.QVd7WzeM;
                Map map = Collections.EMPTY_MAP;
                Analytics_TUrrQLH tUrrQLH = (Analytics_TUrrQLH) xppwbp.UgSSdblux;
                Thread currentThread = Thread.currentThread();
                tUrrQLH.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                Waw5eRKpW waw5eRKpW = tUrrQLH.LyrUgTu;
                if (waw5eRKpW == null || !waw5eRKpW.l844Z.get()) {
                    long j = currentTimeMillis / 1000;
                    String l844Z = tUrrQLH.l844Z();
                    if (l844Z == null) {
                        return;
                    }
                    xRXz3OJ xrxz3oj = new xRXz3OJ(l844Z, j, map);
                    Graphics_vIPEtc6 vipetc6 = tUrrQLH.yzolvGg;
                    vipetc6.getClass();
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    vipetc6.VqSO4Lt(th2, currentThread, "error", xrxz3oj, false);
                    return;
                }
                return;
            case 9:
                y5r0X y5r0x = (y5r0X) this.AAWjF6fH;
                Runnable runnable = (Runnable) this.QVd7WzeM;
                Process.setThreadPriority(y5r0x.ezDzCv6);
                StrictMode.ThreadPolicy threadPolicy = y5r0x.ul9uLJUM;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 10:
                Callable callable = (Callable) this.AAWjF6fH;
                YpY8B0z0B ypY8B0z0B = (YpY8B0z0B) ((UI_UCRH6ME) this.QVd7WzeM).AAWjF6fH;
                try {
                    ypY8B0z0B.QVd7WzeM(callable.call());
                    return;
                } catch (Exception e) {
                    ypY8B0z0B.ETXmI(e);
                    return;
                }
            case 11:
                EAtHAUGGw eAtHAUGGw = (EAtHAUGGw) this.AAWjF6fH;
                w3ntnzMd w3ntnzmd = (w3ntnzMd) this.QVd7WzeM;
                dLG4I dlg4i = eAtHAUGGw.v1apS;
                if (dlg4i != null) {
                    dlg4i.invoke(w3ntnzmd);
                    return;
                }
                return;
            case 12:
                List list3 = (List) this.AAWjF6fH;
                List list4 = (List) this.QVd7WzeM;
                dLG4I dlg4i2 = (dLG4I) BVWVeKmIb.Jtx7w0m(list3);
                if (dlg4i2 != null) {
                    dlg4i2.invoke(list4);
                    return;
                }
                return;
            case 13:
                ((JobInfoSchedulerService) this.AAWjF6fH).jobFinished((JobParameters) this.QVd7WzeM, false);
                return;
            case 14:
                String str = (String) this.AAWjF6fH;
                Graphics_EP5YqZ eP5YqZ = (Graphics_EP5YqZ) this.QVd7WzeM;
                HashMap hashMap = GLRender_QgPGI.ezDzCv6;
                if (!GLRender_QgPGI.ul9uLJUM) {
                    GLRender_QgPGI.ul9uLJUM = true;
                    try {
                        hashMap.putAll(GLRender_QgPGI.f6rOkeW());
                    } catch (Exception | OutOfMemoryError unused4) {
                    }
                }
                GLRender_QgPGI.whjgU.post(new Graphics_gSRIzyH7(eP5YqZ, 15, (Bitmap) hashMap.get(str)));
                return;
            case 15:
                ((Graphics_EP5YqZ) this.AAWjF6fH).invoke((Bitmap) this.QVd7WzeM);
                return;
            case 16:
                File file = (File) this.AAWjF6fH;
                File file2 = (File) this.QVd7WzeM;
                File file3 = VideoFileProbe.f6rOkeW;
                try {
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file4 : listFiles) {
                            if (!EffectDef_kpF3wsvz.efpUr(file4, file2)) {
                                file4.getClass();
                                GQ54eJClC.Jtx7w0m(file4);
                            }
                        }
                    }
                    File[] listFiles2 = file2.listFiles(new VfysDNL(i));
                    if (listFiles2 != null) {
                        for (File file5 : listFiles2) {
                            file5.delete();
                        }
                    }
                    VideoFileProbe.HFMOOd6dn(file2);
                    return;
                } catch (Throwable unused5) {
                    return;
                }
            case 17:
                ((CeyymnWu) this.AAWjF6fH).invoke((U8xC5s) this.QVd7WzeM);
                return;
            case 18:
                DUAqSB1e dUAqSB1e = (DUAqSB1e) this.AAWjF6fH;
                List<Bitmap> list5 = (List) this.QVd7WzeM;
                DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.UhKhm3qDn;
                Context context = dUAqSB1e.f6rOkeW;
                String str2 = dUAqSB1e.whjgU;
                int i3 = dUAqSB1e.ezDzCv6;
                boolean z2 = dUAqSB1e.ul9uLJUM;
                list5.getClass();
                File efpUr = mxOrvpb7.efpUr(i3, context, str2);
                if (efpUr != null && (parentFile = efpUr.getParentFile()) != null) {
                    File file6 = new File(parentFile, efpUr.getName() + "." + Thread.currentThread().getId() + ".tmp");
                    Bitmap.CompressFormat compressFormat = z2 ? Bitmap.CompressFormat.PNG : Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP;
                    try {
                        parentFile.mkdirs();
                        dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file6)));
                    } catch (Throwable th3) {
                        qTFpCLH = new DataModel_QTFpCLH(th3);
                    }
                    try {
                        dataOutputStream.writeInt(1262900290);
                        dataOutputStream.writeInt(list5.size());
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(32768);
                        for (Bitmap bitmap : list5) {
                            byteArrayOutputStream.reset();
                            if (!bitmap.compress(compressFormat, z2 ? 100 : 92, byteArrayOutputStream)) {
                                throw new IOException("compress failed");
                            }
                            dataOutputStream.writeInt(byteArrayOutputStream.size());
                            byteArrayOutputStream.writeTo(dataOutputStream);
                        }
                        dataOutputStream.close();
                        String nxY6Wnl = DepthMeshTextureRenderer.nxY6Wnl(str2);
                        File[] listFiles3 = parentFile.listFiles();
                        if (listFiles3 != null) {
                            for (File file7 : listFiles3) {
                                String name = file7.getName();
                                name.getClass();
                                if (name.startsWith(nxY6Wnl)) {
                                    String name2 = file7.getName();
                                    name2.getClass();
                                    if (T2AXuk0.BeCsUfuE(name2, ".kft", false) && !EffectDef_kpF3wsvz.efpUr(file7.getName(), efpUr.getName())) {
                                        file7.delete();
                                    }
                                }
                            }
                        }
                        qTFpCLH = Boolean.valueOf(file6.renameTo(efpUr));
                        Object obj2 = Boolean.FALSE;
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = obj2;
                        }
                        if (!((Boolean) qTFpCLH).booleanValue()) {
                            file6.delete();
                        }
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            EffectDef_ts0.DeqBrqJkz(dataOutputStream, th);
                        }
                    }
                }
                GLRender_lIOc7qPJY.kYyJL6z.remove(str2);
                return;
            case 19:
                ((Graphics_yhNhGH) this.AAWjF6fH).invoke((List) this.QVd7WzeM);
                return;
            case 20:
                dLG4I dlg4i3 = (dLG4I) this.AAWjF6fH;
                List list6 = (List) this.QVd7WzeM;
                dlg4i3.invoke(list6 != null ? (Bitmap) BVWVeKmIb.Jtx7w0m(list6) : null);
                return;
            case 21:
                WorkMgr_QuMH90fp quMH90fp = (WorkMgr_QuMH90fp) this.AAWjF6fH;
                eXpGV3HnN expgv3hnn = (eXpGV3HnN) this.QVd7WzeM;
                synchronized (quMH90fp.QVd7WzeM) {
                    try {
                        ArrayList arrayList = quMH90fp.AAWjF6fH;
                        int size = arrayList.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList.get(i4);
                            i4++;
                            ((ICRoRX9Qm) obj3).whjgU(expgv3hnn, false);
                        }
                    } finally {
                    }
                }
                return;
            case 22:
                LyYQMOGGk lyYQMOGGk = (LyYQMOGGk) this.AAWjF6fH;
                CountDownLatch countDownLatch = (CountDownLatch) this.QVd7WzeM;
                try {
                    HJNK3PWbq.f6rOkeW().ul9uLJUM.ADIKda(((nq7dCf) lyYQMOGGk.pCMOplmOO.AAWjF6fH).whjgU(lQsc9bML5.QVd7WzeM), 1);
                } catch (Exception unused6) {
                }
                countDownLatch.countDown();
                return;
            case 23:
                ((UI_gvdXcGa4) this.AAWjF6fH).QVd7WzeM((Typeface) this.QVd7WzeM);
                return;
            case 24:
                ((Analytics_xm) ((PoseTrack_BwRocq) this.AAWjF6fH).AAWjF6fH).QVd7WzeM((tWQNJN) this.QVd7WzeM, 3);
                return;
            case 25:
                Ads_VXsn68o vXsn68o = (Ads_VXsn68o) this.AAWjF6fH;
                ((o2Sz4x) vXsn68o.AAWjF6fH).pCMOplmOO((String) vXsn68o.ADIKda, (List) this.QVd7WzeM);
                return;
            case 26:
                MediaCodec_KRZW7r8 kRZW7r8 = (MediaCodec_KRZW7r8) this.AAWjF6fH;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.QVd7WzeM;
                try {
                    MediaCodec mediaCodec2 = kRZW7r8.BeCsUfuE;
                    if (mediaCodec2 != null) {
                        mediaCodec2.stop();
                    }
                } catch (Throwable unused7) {
                }
                try {
                    MediaCodec mediaCodec3 = kRZW7r8.BeCsUfuE;
                    if (mediaCodec3 != null) {
                        mediaCodec3.release();
                    }
                } catch (Throwable unused8) {
                }
                try {
                    MediaExtractor mediaExtractor2 = kRZW7r8.lfEweIeJ;
                    if (mediaExtractor2 != null) {
                        mediaExtractor2.release();
                    }
                } catch (Throwable unused9) {
                }
                try {
                    MediaExtractor mediaExtractor3 = kRZW7r8.Nz1TwXGk;
                    if (mediaExtractor3 != null) {
                        mediaExtractor3.release();
                    }
                } catch (Throwable unused10) {
                }
                kRZW7r8.BeCsUfuE = null;
                kRZW7r8.lfEweIeJ = null;
                kRZW7r8.Nz1TwXGk = null;
                if (oeH2scV0n != null) {
                    try {
                        oeH2scV0n.f6rOkeW();
                        return;
                    } catch (Throwable unused11) {
                        return;
                    }
                }
                return;
            case 27:
                List list7 = (List) this.AAWjF6fH;
                Graphics_TPxUs2i tPxUs2i = (Graphics_TPxUs2i) this.QVd7WzeM;
                Iterator it2 = list7.iterator();
                while (it2.hasNext()) {
                    ((dLG4I) it2.next()).invoke(tPxUs2i);
                }
                return;
            case 28:
                BS7ZrDz bS7ZrDz = (BS7ZrDz) this.AAWjF6fH;
                takxJWGp5 takxjwgp52 = (takxJWGp5) this.QVd7WzeM;
                if (bS7ZrDz.ADIKda.ADIKda instanceof xzWoyMrVq) {
                    takxjwgp52.cancel(true);
                    return;
                } else {
                    takxjwgp52.ETXmI(bS7ZrDz.ETXmI.getForegroundInfoAsync());
                    return;
                }
            default:
                WorkMgr_vCFGrxQ vcfgrxq = (WorkMgr_vCFGrxQ) this.AAWjF6fH;
                h2YQEP h2yqep2 = (h2YQEP) this.QVd7WzeM;
                if (vcfgrxq.u7AVZt5.ADIKda instanceof xzWoyMrVq) {
                    h2yqep2.cancel(true);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ Graphics_gSRIzyH7(MediaCodec_N3R6yINNc n3R6yINNc, MediaCodec mediaCodec, MediaExtractor mediaExtractor) {
        this.ADIKda = 2;
        this.AAWjF6fH = mediaCodec;
        this.QVd7WzeM = mediaExtractor;
    }

    public /* synthetic */ Graphics_gSRIzyH7(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }
}
