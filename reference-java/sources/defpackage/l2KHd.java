package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class l2KHd extends EffectDef_uz {
    public final int rGxYDgGQl;

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (r0 >= 2) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l2KHd() {
        int pickImagesMaxLimit;
        int extensionVersion;
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            if (i >= 30) {
                extensionVersion = SdkExtensions.getExtensionVersion(30);
            }
            pickImagesMaxLimit = Integer.MAX_VALUE;
            this.rGxYDgGQl = pickImagesMaxLimit;
            if (pickImagesMaxLimit <= 1) {
                return;
            }
            Analytics_hLre3N.wZgCypW("Max items must be higher than 1");
            throw null;
        }
        pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
        this.rGxYDgGQl = pickImagesMaxLimit;
        if (pickImagesMaxLimit <= 1) {
        }
    }

    @Override // defpackage.EffectDef_uz
    public final Object jFnKp(Intent intent, int i) {
        if (i != -1) {
            intent = null;
        }
        if (intent != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Uri data = intent.getData();
            if (data != null) {
                linkedHashSet.add(data);
            }
            ClipData clipData = intent.getClipData();
            if (clipData != null || !linkedHashSet.isEmpty()) {
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i2 = 0; i2 < itemCount; i2++) {
                        Uri uri = clipData.getItemAt(i2).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            }
        }
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.EffectDef_uz
    public final UI_ld9AgrP2i wDcZsq(Context context, Object obj) {
        ((umkzn53g0) obj).getClass();
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r0 >= 2) goto L9;
     */
    @Override // defpackage.EffectDef_uz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent wZgCypW(Context context, Object obj) {
        int pickImagesMaxLimit;
        int extensionVersion;
        umkzn53g0 umkzn53g0Var = (umkzn53g0) obj;
        umkzn53g0Var.getClass();
        int i = Build.VERSION.SDK_INT;
        int i2 = this.rGxYDgGQl;
        if (i < 33) {
            if (i >= 30) {
                extensionVersion = SdkExtensions.getExtensionVersion(30);
            }
            if (EffectDef_r20.j8bBm6Bc(context) != null) {
                ResolveInfo j8bBm6Bc = EffectDef_r20.j8bBm6Bc(context);
                if (j8bBm6Bc == null) {
                    Analytics_xd5R7wH.UgSSdblux("Required value was null.");
                    return null;
                }
                ActivityInfo activityInfo = j8bBm6Bc.activityInfo;
                Intent intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent.setType(EffectDef_r20.Nz1TwXGk(umkzn53g0Var.f6rOkeW));
                intent.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", i2);
                return intent;
            }
            if (EffectDef_r20.JDp16(context) == null) {
                Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent2.setType(EffectDef_r20.Nz1TwXGk(umkzn53g0Var.f6rOkeW));
                intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                if (intent2.getType() == null) {
                    intent2.setType("*/*");
                    intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                }
                return intent2;
            }
            ResolveInfo JDp16 = EffectDef_r20.JDp16(context);
            if (JDp16 == null) {
                Analytics_xd5R7wH.UgSSdblux("Required value was null.");
                return null;
            }
            ActivityInfo activityInfo2 = JDp16.activityInfo;
            Intent intent3 = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
            intent3.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
            intent3.putExtra("com.google.android.gms.provider.extra.PICK_IMAGES_MAX", i2);
            return intent3;
        }
        Intent intent4 = new Intent("android.provider.action.PICK_IMAGES");
        intent4.setType(EffectDef_r20.Nz1TwXGk(umkzn53g0Var.f6rOkeW));
        pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
        if (i2 <= pickImagesMaxLimit) {
            intent4.putExtra("android.provider.extra.PICK_IMAGES_MAX", i2);
            return intent4;
        }
        Analytics_hLre3N.wZgCypW("Max items must be less or equals MediaStore.getPickImagesMaxLimit()");
        return null;
    }
}
