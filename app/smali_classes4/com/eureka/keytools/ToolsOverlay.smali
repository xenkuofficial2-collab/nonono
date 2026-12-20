.class public final Lcom/eureka/keytools/ToolsOverlay;
.super Ljava/lang/Object;
.source "ToolsOverlay.java"


# static fields
.field private static final ACCENT:I = -0x625201

.field private static final BG:I = -0xefece7

.field private static final BORDER:I = -0xcfc4b6

.field private static final MUTED:I = -0x554b3d

.field private static final RELIGHT_URL:Ljava/lang/String; = "https://raw.githubusercontent.com/ummlsjnjans/plugins/main/Relight_Lite_Studio/Relight_Lite_Studio_1.0.0.kfplug"

.field private static final SURFACE:I = -0xe4dfd6

.field private static final SURFACE_ALT:I = -0xdfd8cb

.field private static final TEXT:I = -0xc0a06

.field private static activityRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private static currentDialog:Landroid/app/Dialog;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 29
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/app/Activity;)V
    .locals 0

    .line 28
    invoke-static {p0}, Lcom/eureka/keytools/ToolsOverlay;->showOnUiThread(Landroid/app/Activity;)V

    return-void
.end method

.method static synthetic access$100(Landroid/app/Activity;)V
    .locals 0

    .line 28
    invoke-static {p0}, Lcom/eureka/keytools/ToolsOverlay;->openNativeSuiteManager(Landroid/app/Activity;)V

    return-void
.end method

.method static synthetic access$200(Landroid/app/Activity;)V
    .locals 0

    .line 28
    invoke-static {p0}, Lcom/eureka/keytools/ToolsOverlay;->openRelightDownload(Landroid/app/Activity;)V

    return-void
.end method

.method static synthetic access$300()Landroid/app/Dialog;
    .locals 1

    .line 28
    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    return-object v0
.end method

.method static synthetic access$302(Landroid/app/Dialog;)Landroid/app/Dialog;
    .locals 0

    .line 28
    sput-object p0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    return-object p0
.end method

.method private static addInfoBlock(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 4

    .line 248
    const v0, -0x625201

    const/4 v1, 0x1

    const/16 v2, 0x9

    invoke-static {p0, p2, v2, v0, v1}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p2

    .line 249
    const v0, 0x3da3d70a    # 0.08f

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 250
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v3, -0x2

    invoke-direct {v0, v1, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 251
    if-eqz p4, :cond_0

    const/16 v2, 0xa

    :cond_0
    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p4

    iput p4, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 252
    invoke-virtual {p1, p2, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 254
    const p2, -0x554b3d

    const/4 p4, 0x0

    const/16 v0, 0xb

    invoke-static {p0, p3, v0, p2, p4}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p2

    .line 255
    const/4 p3, 0x2

    invoke-static {p0, p3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p3

    int-to-float p3, p3

    const/high16 p4, 0x3f800000    # 1.0f

    invoke-virtual {p2, p3, p4}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 256
    new-instance p3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {p3, v1, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 257
    const/4 p4, 0x3

    invoke-static {p0, p4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p0

    iput p0, p3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 258
    invoke-virtual {p1, p2, p3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 259
    return-void
.end method

.method public static attach(Landroid/app/Activity;)V
    .locals 1

    .line 45
    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_0

    .line 46
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    .line 48
    :cond_0
    return-void
.end method

.method private static dp(Landroid/app/Activity;I)I
    .locals 0

    .line 337
    int-to-float p1, p1

    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p0

    const/high16 p0, 0x3f000000    # 0.5f

    add-float/2addr p1, p0

    float-to-int p0, p1

    return p0
.end method

.method private static moduleCard(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;
    .locals 6

    .line 213
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 214
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 215
    const/16 v2, 0xe

    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    const/16 v4, 0xd

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    invoke-virtual {v0, v3, v5, v2, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 216
    const/16 v2, 0xf

    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    int-to-float v2, v2

    const v3, -0xcfc4b6

    invoke-static {p0, v1}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    const v5, -0xe4dfd6

    invoke-static {v5, v2, v3, v4}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 218
    const/16 v2, 0x9

    const v3, -0x625201

    invoke-static {p0, p1, v2, v3, v1}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p1

    .line 219
    const v2, 0x3de147ae    # 0.11f

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 220
    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 222
    const/16 p1, 0x12

    const v2, -0xc0a06

    invoke-static {p0, p2, p1, v2, v1}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p1

    .line 223
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v4, -0x2

    invoke-direct {p2, v2, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 224
    const/4 v5, 0x3

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    iput v5, p2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 225
    invoke-virtual {v0, p1, p2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 227
    invoke-static {p0, v0, p3, p4, v1}, Lcom/eureka/keytools/ToolsOverlay;->addInfoBlock(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 228
    const/4 p1, 0x0

    invoke-static {p0, v0, p5, p6, p1}, Lcom/eureka/keytools/ToolsOverlay;->addInfoBlock(Landroid/app/Activity;Landroid/widget/LinearLayout;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 230
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string p3, "   \u203a"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const p3, -0xede8de

    const/16 p4, 0xc

    invoke-static {p0, p2, p4, p3, v1}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object p2

    .line 231
    const/16 p3, 0x11

    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setGravity(I)V

    .line 232
    invoke-static {p0, p4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p3

    const/16 p5, 0xb

    invoke-static {p0, p5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p6

    invoke-static {p0, p4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p7

    invoke-static {p0, p5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p5

    invoke-virtual {p2, p3, p6, p7, p5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 233
    const/16 p3, 0xa

    invoke-static {p0, p3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p5

    int-to-float p5, p5

    invoke-static {v3, p5, v3, p1}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 234
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setClickable(Z)V

    .line 235
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setFocusable(Z)V

    .line 236
    invoke-virtual {p2, p8}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 237
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {p1, v2, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 238
    invoke-static {p0, p4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p4

    iput p4, p1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 239
    invoke-virtual {v0, p2, p1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 241
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {p1, v2, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 242
    invoke-static {p0, p3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p0

    iput p0, p1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 243
    invoke-virtual {v0, p1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 244
    return-object v0
.end method

.method private static openNativeSuiteManager(Landroid/app/Activity;)V
    .locals 5

    .line 263
    :try_start_0
    const-string v0, "com.alluka.keyflawx.effects.loader.SuiteOnClick"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 264
    const-string v1, "INSTANCE"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    .line 265
    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 266
    const-string v2, "f6rOkeW"

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Class;

    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 267
    new-array v2, v3, [Ljava/lang/Object;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 270
    goto :goto_0

    .line 268
    :catchall_0
    move-exception v0

    .line 269
    const-string v0, "Effect Suites is unavailable in this build."

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 271
    :goto_0
    return-void
.end method

.method private static openRelightDownload(Landroid/app/Activity;)V
    .locals 3

    .line 275
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    const-string v2, "https://raw.githubusercontent.com/ummlsjnjans/plugins/main/Relight_Lite_Studio/Relight_Lite_Studio_1.0.0.kfplug"

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 276
    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 277
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 278
    const-string v0, "Downloaded file: Relight_Lite_Studio_1.0.0.kfplug. Install it in Settings \u2192 Plugins \u2192 Install from file."

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    .line 280
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 283
    goto :goto_0

    .line 281
    :catchall_0
    move-exception v0

    .line 282
    invoke-static {p0}, Lcom/eureka/keytools/ToolsOverlay;->showRelightInstallGuide(Landroid/app/Activity;)V

    .line 284
    :goto_0
    return-void
.end method

.method private static panel(IFII)Landroid/graphics/drawable/GradientDrawable;
    .locals 1

    .line 329
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 330
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 331
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 332
    if-lez p3, :cond_0

    invoke-virtual {v0, p3, p2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 333
    :cond_0
    return-object v0
.end method

.method public static show()V
    .locals 2

    .line 51
    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    .line 52
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    .line 53
    :cond_0
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    .line 54
    :cond_1
    new-instance v1, Lcom/eureka/keytools/ToolsOverlay$1;

    invoke-direct {v1, v0}, Lcom/eureka/keytools/ToolsOverlay$1;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 57
    return-void

    .line 52
    :cond_2
    :goto_0
    return-void
.end method

.method private static showOnUiThread(Landroid/app/Activity;)V
    .locals 23

    .line 60
    move-object/from16 v9, p0

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 61
    :cond_0
    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    if-eqz v0, :cond_1

    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 63
    :cond_1
    new-instance v10, Landroid/app/Dialog;

    invoke-direct {v10, v9}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 64
    sput-object v10, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    .line 65
    const/4 v11, 0x1

    invoke-virtual {v10, v11}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 67
    new-instance v12, Landroid/widget/LinearLayout;

    invoke-direct {v12, v9}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 68
    invoke-virtual {v12, v11}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 69
    const/16 v13, 0x11

    invoke-static {v9, v13}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v0

    invoke-static {v9, v13}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v1

    invoke-static {v9, v13}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    const/16 v14, 0xd

    invoke-static {v9, v14}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    invoke-virtual {v12, v0, v1, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 70
    const/16 v0, 0x16

    invoke-static {v9, v0}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v0

    int-to-float v0, v0

    invoke-static {v9, v11}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v1

    const v2, -0xefece7

    const v15, -0xcfc4b6

    invoke-static {v2, v0, v15, v1}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {v12, v0}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 72
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, v9}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 73
    const/4 v8, 0x0

    invoke-virtual {v0, v8}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 74
    const/16 v1, 0x10

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 76
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v9}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 77
    invoke-virtual {v1, v13}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 78
    const/16 v2, 0xc

    invoke-static {v9, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    int-to-float v3, v3

    const v4, -0xb7a888

    invoke-static {v9, v11}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    const v6, -0xd6cdb6

    invoke-static {v6, v3, v4, v5}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 79
    const-string v3, "FX"

    const v4, -0x625201

    invoke-static {v9, v3, v14, v4, v11}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v3

    .line 80
    invoke-virtual {v3, v13}, Landroid/widget/TextView;->setGravity(I)V

    .line 81
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 82
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v4, 0x2a

    invoke-static {v9, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    invoke-static {v9, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    invoke-direct {v3, v5, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 84
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v9}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 85
    invoke-virtual {v1, v11}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 86
    const/16 v3, 0xb

    invoke-static {v9, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    invoke-virtual {v1, v4, v8, v8, v8}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 87
    const-string v4, "EDITOR WORKSPACE"

    const/16 v7, 0x9

    const v6, -0x554b3d

    invoke-static {v9, v4, v7, v6, v11}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v4

    .line 88
    const v5, 0x3e19999a    # 0.15f

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 89
    const-string v5, "Tools"

    const/16 v7, 0x19

    const v14, -0xc0a06

    invoke-static {v9, v5, v7, v14, v11}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v5

    .line 90
    const/4 v3, 0x2

    invoke-static {v9, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v6

    invoke-virtual {v5, v8, v6, v8, v8}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 91
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 92
    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 93
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v5, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v4, v8, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    const-string v1, "\u00d7"

    invoke-static {v9, v1, v7, v14, v8}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 96
    invoke-virtual {v1, v13}, Landroid/widget/TextView;->setGravity(I)V

    .line 97
    invoke-static {v9, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    int-to-float v4, v4

    invoke-static {v9, v11}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v7

    const v14, -0xdfd8cb

    invoke-static {v14, v4, v15, v7}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 98
    new-instance v4, Lcom/eureka/keytools/ToolsOverlay$2;

    invoke-direct {v4, v10}, Lcom/eureka/keytools/ToolsOverlay$2;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 101
    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v7, 0x28

    invoke-static {v9, v7}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v14

    invoke-static {v9, v7}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v7

    invoke-direct {v4, v14, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 102
    invoke-virtual {v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 104
    const-string v0, "Depth, background removal and lighting workflows."

    const v7, -0x554b3d

    invoke-static {v9, v0, v2, v7, v8}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v0

    .line 106
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v14, -0x1

    invoke-direct {v1, v14, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 107
    const/16 v2, 0xb

    invoke-static {v9, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 108
    const/16 v2, 0xf

    invoke-static {v9, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 109
    invoke-virtual {v12, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    new-instance v5, Landroid/widget/ScrollView;

    invoke-direct {v5, v9}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 112
    invoke-virtual {v5, v8}, Landroid/widget/ScrollView;->setFillViewport(Z)V

    .line 113
    invoke-virtual {v5, v8}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 114
    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, v9}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 115
    invoke-virtual {v4, v11}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 117
    new-instance v2, Lcom/eureka/keytools/ToolsOverlay$3;

    invoke-direct {v2, v10, v9}, Lcom/eureka/keytools/ToolsOverlay$3;-><init>(Landroid/app/Dialog;Landroid/app/Activity;)V

    const-string v1, "01  /  DEPTH"

    const-string v16, "Depth"

    const-string v17, "STILL IMAGE  \u00b7  DETAILED"

    const-string v18, "Depth Anything V2 Small is used for the Detailed model. It is a higher-capacity relative-depth model intended to improve fine structure; it does not measure real-world metres."

    const-string v19, "VIDEO PREVIEW  \u00b7  REALTIME"

    const-string v20, "Keep Realtime selected while editing video. The existing 256 \u00d7 256 fast model stays in place, and the editor can reuse depth when nearby frames are almost identical. Detailed depth on every frame can reduce playback speed on Mali-G52."

    const-string v21, "Manage effect suites"

    move-object/from16 v0, p0

    move-object/from16 v22, v2

    move-object/from16 v2, v16

    move-object/from16 v3, v17

    move-object v13, v4

    move-object/from16 v4, v18

    move-object v11, v5

    move-object/from16 v5, v19

    move v7, v6

    move-object/from16 v6, v20

    move v15, v7

    move-object/from16 v7, v21

    move-object/from16 v18, v12

    move v12, v8

    move-object/from16 v8, v22

    invoke-static/range {v0 .. v8}, Lcom/eureka/keytools/ToolsOverlay;->moduleCard(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v13, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 132
    new-instance v8, Lcom/eureka/keytools/ToolsOverlay$4;

    invoke-direct {v8, v10, v9}, Lcom/eureka/keytools/ToolsOverlay$4;-><init>(Landroid/app/Dialog;Landroid/app/Activity;)V

    const-string v1, "02  /  CUTOUT"

    const-string v2, "Background Remover"

    const-string v3, "IMAGE LAYERS"

    const-string v4, "Use the built-in Interactive Segmenter to tap or mark the subject and create a selection mask. Then use AI Matte Refine to clean its edge."

    const-string v5, "VIDEO LAYERS"

    const-string v6, "Use the native Roto Brush: paint the subject and background, then choose Track whole clip. This is the existing temporal video workflow; it is not an automatic remover for every arbitrary object."

    const-string v7, "Open cutout effects"

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lcom/eureka/keytools/ToolsOverlay;->moduleCard(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v13, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 147
    new-instance v8, Lcom/eureka/keytools/ToolsOverlay$5;

    invoke-direct {v8, v9}, Lcom/eureka/keytools/ToolsOverlay$5;-><init>(Landroid/app/Activity;)V

    const-string v1, "03  /  LIGHTING"

    const-string v2, "Relight Lite"

    const-string v3, "IMAGE + VIDEO LAYERS  \u00b7  ONE GPU PASS"

    const-string v4, "13 controls for light direction, height, colour, ambient fill, specular and rim. The fast 2.5D shader derives shape cues from image luminance; it is not true depth-geometry relighting."

    const-string v5, "INSTALL"

    const-string v6, "Get Relight Lite Studio 1.0.0, then open Settings \u2192 Plugins \u2192 Install from file. After installation, add Relight Lite from the Plugin shelf."

    const-string v7, "Get Relight Lite plugin"

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v8}, Lcom/eureka/keytools/ToolsOverlay;->moduleCard(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v13, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 161
    invoke-virtual {v11, v13}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 162
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, v14, v12, v15}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    move-object/from16 v1, v18

    invoke-virtual {v1, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 164
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, v9}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 165
    const v2, -0xcfc4b6

    invoke-virtual {v0, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 166
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, 0x1

    invoke-static {v9, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    invoke-direct {v2, v14, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 167
    const/16 v3, 0xd

    invoke-static {v9, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 168
    const/16 v3, 0x9

    invoke-static {v9, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 169
    invoke-virtual {v1, v0, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 171
    const-string v0, "Your current project and timeline are left unchanged. Rendering starts only after you apply an effect."

    const/16 v2, 0xa

    const v3, -0x554b3d

    invoke-static {v9, v0, v2, v3, v12}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v0

    .line 174
    const/16 v2, 0x11

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 175
    const/4 v2, 0x2

    invoke-static {v9, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v0, v3, v15}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 176
    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 178
    invoke-virtual {v10, v1}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 179
    const/4 v0, 0x1

    invoke-virtual {v10, v0}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 180
    new-instance v0, Lcom/eureka/keytools/ToolsOverlay$6;

    invoke-direct {v0, v10}, Lcom/eureka/keytools/ToolsOverlay$6;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v10, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 186
    invoke-virtual {v10}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 187
    if-eqz v0, :cond_2

    .line 188
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v1, v12}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 189
    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 190
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    .line 191
    const v2, 0x3f23d70a    # 0.64f

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    .line 192
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 194
    :cond_2
    invoke-virtual {v10}, Landroid/app/Dialog;->show()V

    .line 195
    if-eqz v0, :cond_3

    .line 196
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    const/16 v2, 0x18

    invoke-static {v9, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    sub-int/2addr v1, v2

    const/16 v2, 0x21c

    invoke-static {v9, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    .line 197
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-float v2, v2

    const v3, 0x3f6147ae    # 0.88f

    mul-float/2addr v2, v3

    float-to-int v2, v2

    .line 198
    const/16 v3, 0x118

    invoke-static {v9, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-virtual {v0, v1, v2}, Landroid/view/Window;->setLayout(II)V

    .line 200
    :cond_3
    return-void
.end method

.method private static showRelightInstallGuide(Landroid/app/Activity;)V
    .locals 11

    .line 287
    new-instance v0, Landroid/app/Dialog;

    invoke-direct {v0, p0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 288
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 289
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 290
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 291
    const/16 v3, 0x14

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    const/16 v5, 0x12

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v6

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    const/16 v7, 0x10

    invoke-static {p0, v7}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v7

    invoke-virtual {v2, v4, v6, v3, v7}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 292
    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    int-to-float v3, v3

    const v4, -0xcfc4b6

    invoke-static {p0, v1}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    const v6, -0xefece7

    invoke-static {v6, v3, v4, v5}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 293
    const/16 v3, 0x13

    const v4, -0xc0a06

    const-string v5, "Install Relight Lite"

    invoke-static {p0, v5, v3, v4, v1}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v3

    .line 294
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 295
    const-string v3, "1. Download Relight_Lite_Studio_1.0.0.kfplug from the project repository.\n\n2. Open Settings \u2192 Plugins \u2192 Install from file.\n\n3. Select the .kfplug file.\n\n4. Add Relight Lite from the Plugin shelf on an image or video layer."

    const/16 v4, 0xc

    const v5, -0x554b3d

    const/4 v6, 0x0

    invoke-static {p0, v3, v4, v5, v6}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v3

    .line 298
    const/4 v5, 0x3

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    int-to-float v5, v5

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-virtual {v3, v5, v7}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 299
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v7, -0x1

    const/4 v8, -0x2

    invoke-direct {v5, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 300
    const/16 v9, 0xa

    invoke-static {p0, v9}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v10

    iput v10, v5, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 301
    invoke-virtual {v2, v3, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 302
    const/16 v3, 0xd

    const v5, -0xede8de

    const-string v10, "Done"

    invoke-static {p0, v10, v3, v5, v1}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 303
    const/16 v3, 0x11

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 304
    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    invoke-static {p0, v9}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    invoke-static {p0, v9}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v10

    invoke-virtual {v1, v3, v5, v4, v10}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 305
    invoke-static {p0, v9}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    int-to-float v3, v3

    const v4, -0x625201

    invoke-static {v4, v3, v4, v6}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 306
    new-instance v3, Lcom/eureka/keytools/ToolsOverlay$7;

    invoke-direct {v3, v0}, Lcom/eureka/keytools/ToolsOverlay$7;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 309
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v3, v7, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 310
    const/16 v4, 0xf

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result p0

    iput p0, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 311
    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 312
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 313
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p0

    .line 314
    if-eqz p0, :cond_0

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v1, v6}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {p0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 315
    :cond_0
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 316
    return-void
.end method

.method private static text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;
    .locals 1

    .line 319
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 320
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 321
    int-to-float p0, p2

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 322
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 323
    const-string p0, "sans-serif"

    invoke-static {p0, p4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 324
    const/4 p0, 0x1

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 325
    return-object v0
.end method
