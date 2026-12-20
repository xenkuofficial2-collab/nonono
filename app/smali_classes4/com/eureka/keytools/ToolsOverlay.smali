.class public final Lcom/eureka/keytools/ToolsOverlay;
.super Ljava/lang/Object;
.source "ToolsOverlay.java"


# static fields
.field private static final ACCENT:I = -0x625101

.field private static final BG:I = -0xefeee7

.field private static final BORDER:I = -0xcfccb6

.field private static final MUTED:I = -0x554b3d

.field private static final OK:I = -0x801f58

.field private static final ON_ACCENT:I = -0xebe9c6

.field private static final SURFACE:I = -0xe4e3d8

.field private static final SURFACE_ALT:I = -0xdcdaca

.field private static final TEXT:I = -0xb0b06

.field private static activityRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference",
            "<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private static currentDialog:Landroid/app/Dialog;


# direct methods
.method static constructor <clinit>()V
    .registers 2

    .prologue
    .line 31
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .prologue
    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/app/Activity;)V
    .registers 1

    .prologue
    .line 20
    invoke-static {p0}, Lcom/eureka/keytools/ToolsOverlay;->showOnUiThread(Landroid/app/Activity;)V

    return-void
.end method

.method static synthetic access$100(Landroid/app/Activity;)V
    .registers 1

    .prologue
    .line 20
    invoke-static {p0}, Lcom/eureka/keytools/ToolsOverlay;->openPaletteLab(Landroid/app/Activity;)V

    return-void
.end method

.method static synthetic access$200()Landroid/app/Dialog;
    .registers 1

    .prologue
    .line 20
    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    return-object v0
.end method

.method static synthetic access$202(Landroid/app/Dialog;)Landroid/app/Dialog;
    .registers 1

    .prologue
    .line 20
    sput-object p0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    return-object p0
.end method

.method public static attach(Landroid/app/Activity;)V
    .registers 2

    .prologue
    .line 37
    if-eqz p0, :cond_f

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_f

    .line 38
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    .line 40
    :cond_f
    return-void
.end method

.method private static dp(Landroid/app/Activity;I)I
    .registers 4

    .prologue
    .line 203
    int-to-float v0, p1

    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    return v0
.end method

.method private static openPaletteLab(Landroid/app/Activity;)V
    .registers 3

    .prologue
    .line 54
    :try_start_0
    invoke-static {p0}, Ldev/palettelab/PaletteDock;->show(Landroid/app/Activity;)V
    :try_end_3
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_3} :catch_4

    .line 58
    :goto_3
    return-void

    .line 55
    :catch_4
    move-exception v0

    .line 56
    const-string v0, "Palette Lab is unavailable in this build."

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_3
.end method

.method private static panel(IFII)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    .prologue
    .line 207
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 208
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 209
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 210
    if-lez p3, :cond_10

    invoke-virtual {v0, p3, p2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 211
    :cond_10
    return-object v0
.end method

.method private static pluginRow(Landroid/app/Activity;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 18

    .prologue
    .line 164
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 165
    const/4 v1, 0x0

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 166
    const/16 v1, 0x10

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 167
    const/16 v1, 0xc

    invoke-static {p0, v1}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v1

    const/16 v3, 0xc

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    const/16 v4, 0xc

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    const/16 v5, 0xc

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    invoke-virtual {v2, v1, v3, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 168
    const v1, -0xe4e3d8

    const/16 v3, 0x10

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    int-to-float v3, v3

    const v4, -0xcfccb6

    const/4 v5, 0x1

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    invoke-static {v1, v3, v4, v5}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 169
    move-object/from16 v0, p8

    invoke-virtual {v2, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 170
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x1

    const/4 v4, -0x2

    invoke-direct {v1, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 171
    const/16 v3, 0xa

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    iput v3, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 172
    invoke-virtual {v2, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 174
    const/16 v1, 0xf

    const/4 v3, 0x1

    invoke-static {p0, p1, v1, p2, v3}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 175
    const/16 v3, 0x11

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setGravity(I)V

    .line 176
    const v3, 0xffffff

    and-int/2addr v3, p2

    const/high16 v4, 0x26000000

    or-int/2addr v3, v4

    const/16 v4, 0xe

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    int-to-float v4, v4

    const v5, 0xffffff

    and-int/2addr v5, p2

    const/high16 v6, 0x66000000

    or-int/2addr v5, v6

    const/4 v6, 0x1

    invoke-static {p0, v6}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v6

    invoke-static {v3, v4, v5, v6}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 177
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v4, 0x2e

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    const/16 v5, 0x2e

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    invoke-direct {v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 179
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 180
    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 181
    const/16 v3, 0xc

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    const/4 v4, 0x0

    const/16 v5, 0xa

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    const/4 v6, 0x0

    invoke-virtual {v1, v3, v4, v5, v6}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 182
    const/16 v3, 0x10

    const v4, -0xb0b06

    const/4 v5, 0x1

    invoke-static {p0, p3, v3, v4, v5}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v3

    .line 183
    const/16 v4, 0x9

    const v5, -0x625101

    const/4 v6, 0x1

    invoke-static {p0, p4, v4, v5, v6}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v4

    .line 184
    const v5, 0x3dcccccd    # 0.1f

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 185
    const/4 v5, 0x0

    const/4 v6, 0x2

    invoke-static {p0, v6}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v6

    const/4 v7, 0x0

    const/4 v8, 0x3

    invoke-static {p0, v8}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v8

    invoke-virtual {v4, v5, v6, v7, v8}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 186
    const/16 v5, 0xc

    const v6, -0x554b3d

    const/4 v7, 0x0

    invoke-static {p0, p5, v5, v6, v7}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v5

    .line 187
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 188
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 189
    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 190
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, 0x0

    const/4 v5, -0x2

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-direct {v3, v4, v5, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v2, v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 192
    const/16 v3, 0xd

    if-eqz p7, :cond_14f

    const v1, -0xebe9c6

    :goto_103
    const/4 v4, 0x1

    invoke-static {p0, p6, v3, v1, v4}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v3

    .line 193
    const/16 v1, 0x11

    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 194
    const/16 v1, 0xe

    invoke-static {p0, v1}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v1

    const/16 v4, 0x9

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    const/16 v5, 0xe

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    const/16 v6, 0x9

    invoke-static {p0, v6}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v6

    invoke-virtual {v3, v1, v4, v5, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 195
    if-eqz p7, :cond_153

    const v1, -0x625101

    const/16 v4, 0xc

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    int-to-float v4, v4

    const v5, -0x625101

    const/4 v6, 0x0

    invoke-static {v1, v4, v5, v6}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    :goto_13c
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 197
    move-object/from16 v0, p8

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 198
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v4, -0x2

    const/4 v5, -0x2

    invoke-direct {v1, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v2, v3, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 199
    return-object v2

    .line 192
    :cond_14f
    const v1, -0xb0b06

    goto :goto_103

    .line 196
    :cond_153
    const v1, -0xdcdaca

    const/16 v4, 0xc

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    int-to-float v4, v4

    const v5, -0xcfccb6

    const/4 v6, 0x1

    invoke-static {p0, v6}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v6

    invoke-static {v1, v4, v5, v6}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    goto :goto_13c
.end method

.method private static sectionLabel(Landroid/app/Activity;Ljava/lang/String;)Landroid/view/View;
    .registers 7

    .prologue
    const/16 v4, 0x8

    .line 156
    const/16 v0, 0xa

    const v1, -0x554b3d

    const/4 v2, 0x1

    invoke-static {p0, p1, v0, v1, v2}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v0

    .line 157
    const v1, 0x3e19999a    # 0.15f

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 158
    const/4 v1, 0x2

    invoke-static {p0, v1}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v1

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    const/4 v3, 0x0

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 159
    return-object v0
.end method

.method public static show()V
    .registers 2

    .prologue
    .line 43
    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    .line 44
    if-eqz v0, :cond_16

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-nez v1, :cond_16

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v1

    if-eqz v1, :cond_17

    .line 48
    :cond_16
    :goto_16
    return-void

    .line 45
    :cond_17
    new-instance v1, Lcom/eureka/keytools/ToolsOverlay$1;

    invoke-direct {v1, v0}, Lcom/eureka/keytools/ToolsOverlay$1;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_16
.end method

.method private static showOnUiThread(Landroid/app/Activity;)V
    .registers 14

    .prologue
    .line 63
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 153
    :goto_6
    return-void

    .line 64
    :cond_7
    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    if-eqz v0, :cond_18

    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_18

    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 66
    :cond_18
    new-instance v9, Landroid/app/Dialog;

    invoke-direct {v9, p0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 67
    sput-object v9, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    .line 68
    const/4 v0, 0x1

    invoke-virtual {v9, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 70
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 71
    const/4 v0, 0x1

    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 72
    const/16 v0, 0x10

    invoke-static {p0, v0}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v0

    const/16 v1, 0x10

    invoke-static {p0, v1}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v1

    const/16 v2, 0x10

    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    const/16 v3, 0xc

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    invoke-virtual {v10, v0, v1, v2, v3}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 73
    const v0, -0xefeee7

    const/16 v1, 0x16

    invoke-static {p0, v1}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v1

    int-to-float v1, v1

    const v2, -0xcfccb6

    const/4 v3, 0x1

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    invoke-static {v0, v1, v2, v3}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v0

    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 76
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 77
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 78
    const/16 v1, 0x10

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 80
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 81
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 82
    const-string v2, "PLUGIN SHELF"

    const/16 v3, 0xa

    const v4, -0x554b3d

    const/4 v5, 0x1

    invoke-static {p0, v2, v3, v4, v5}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v2

    .line 83
    const v3, 0x3e19999a    # 0.15f

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 84
    const-string v3, "Tools"

    const/16 v4, 0x1a

    const v5, -0xb0b06

    const/4 v6, 0x1

    invoke-static {p0, v3, v4, v5, v6}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v3

    .line 85
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 86
    invoke-virtual {v1, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 87
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, 0x0

    const/4 v4, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v2, v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 89
    const-string v1, "\u00d7"

    const/16 v2, 0x18

    const v3, -0xb0b06

    const/4 v4, 0x0

    invoke-static {p0, v1, v2, v3, v4}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v1

    .line 90
    const/16 v2, 0x11

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 91
    const v2, -0xdcdaca

    const/16 v3, 0xc

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    int-to-float v3, v3

    const v4, -0xcfccb6

    const/4 v5, 0x1

    invoke-static {p0, v5}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v5

    invoke-static {v2, v3, v4, v5}, Lcom/eureka/keytools/ToolsOverlay;->panel(IFII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 92
    new-instance v2, Lcom/eureka/keytools/ToolsOverlay$2;

    invoke-direct {v2, v9}, Lcom/eureka/keytools/ToolsOverlay$2;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 95
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v3, 0x28

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    const/16 v4, 0x28

    invoke-static {p0, v4}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 96
    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 98
    const-string v0, "Plugins open as panels over your editor."

    const/16 v1, 0xc

    const v2, -0x554b3d

    const/4 v3, 0x0

    invoke-static {p0, v0, v1, v2, v3}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v0

    .line 99
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 100
    const/16 v2, 0x8

    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 101
    const/16 v2, 0xa

    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 102
    invoke-virtual {v10, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 105
    new-instance v11, Landroid/widget/ScrollView;

    invoke-direct {v11, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 106
    const/4 v0, 0x0

    invoke-virtual {v11, v0}, Landroid/widget/ScrollView;->setClipToPadding(Z)V

    .line 107
    const/4 v0, 0x0

    invoke-virtual {v11, v0}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 108
    new-instance v12, Landroid/widget/LinearLayout;

    invoke-direct {v12, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 109
    const/4 v0, 0x1

    invoke-virtual {v12, v0}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 111
    const-string v0, "PLUGINS"

    invoke-static {p0, v0}, Lcom/eureka/keytools/ToolsOverlay;->sectionLabel(Landroid/app/Activity;Ljava/lang/String;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 112
    const-string v1, "PL"

    const/16 v2, -0x759b

    const-string v3, "Palette Lab"

    const-string v4, "COLOUR  \u00b7  DOCKED PANEL"

    const-string v5, "Pick one colour and get ~1,400 matching palettes. Opens as a panel over the editor, and can sample colours straight from your live preview. Export as ASE, HEX, CSS or After Effects."

    const-string v6, "Open"

    const/4 v7, 0x1

    new-instance v8, Lcom/eureka/keytools/ToolsOverlay$3;

    invoke-direct {v8, v9, p0}, Lcom/eureka/keytools/ToolsOverlay$3;-><init>(Landroid/app/Dialog;Landroid/app/Activity;)V

    move-object v0, p0

    invoke-static/range {v0 .. v8}, Lcom/eureka/keytools/ToolsOverlay;->pluginRow(Landroid/app/Activity;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v12, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 118
    invoke-virtual {v11, v12}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 119
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x1

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v10, v11, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 121
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 122
    const v1, -0xcfccb6

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 123
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, 0x1

    invoke-static {p0, v3}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v3

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 124
    const/16 v2, 0xa

    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 125
    const/16 v2, 0x8

    invoke-static {p0, v2}, Lcom/eureka/keytools/ToolsOverlay;->dp(Landroid/app/Activity;I)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 126
    invoke-virtual {v10, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 128
    const-string v0, "Panels float over the editor. Your project and timeline are left unchanged."

    const/16 v1, 0xa

    const v2, -0x554b3d

    const/4 v3, 0x0

    invoke-static {p0, v0, v1, v2, v3}, Lcom/eureka/keytools/ToolsOverlay;->text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v0

    .line 129
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 130
    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 132
    invoke-virtual {v9, v10}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 133
    new-instance v0, Lcom/eureka/keytools/ToolsOverlay$4;

    invoke-direct {v0, v9}, Lcom/eureka/keytools/ToolsOverlay$4;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v9, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 139
    invoke-virtual {v9}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 140
    if-eqz v0, :cond_1e4

    .line 141
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 142
    const/4 v1, -0x1

    const/4 v2, -0x2

    invoke-virtual {v0, v1, v2}, Landroid/view/Window;->setLayout(II)V

    .line 143
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/view/Window;->setGravity(I)V

    .line 144
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    .line 145
    const v2, 0x3f19999a    # 0.6f

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    .line 146
    const/4 v2, 0x2

    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 147
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 148
    int-to-float v2, v2

    const v3, 0x3f51eb85    # 0.82f

    mul-float/2addr v2, v3

    float-to-int v2, v2

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 149
    const/4 v2, 0x0

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->horizontalMargin:F

    .line 150
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 152
    :cond_1e4
    invoke-virtual {v9}, Landroid/app/Dialog;->show()V

    goto/16 :goto_6
.end method

.method private static text(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;
    .registers 9

    .prologue
    const/4 v1, 0x0

    .line 215
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 216
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 217
    int-to-float v0, p2

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 218
    invoke-virtual {v2, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 219
    const-string v3, "sans-serif"

    if-eqz p4, :cond_20

    const/4 v0, 0x1

    :goto_15
    invoke-static {v3, v0}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 220
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 221
    return-object v2

    :cond_20
    move v0, v1

    .line 219
    goto :goto_15
.end method
