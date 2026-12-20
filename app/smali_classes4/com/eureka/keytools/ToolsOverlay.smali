.class public final Lcom/eureka/keytools/ToolsOverlay;
.super Ljava/lang/Object;
.source "ToolsOverlay.java"


# static fields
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
    .line 21
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .prologue
    .line 24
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
    .line 27
    if-eqz p0, :cond_f

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_f

    .line 28
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    .line 30
    :cond_f
    return-void
.end method

.method private static emptySlot(Landroid/app/Activity;)Landroid/view/View;
    .registers 10

    .prologue
    const v8, -0x717682

    const/high16 v4, 0x41800000    # 16.0f

    const/high16 v3, 0x41600000    # 14.0f

    const/high16 v7, 0x40800000    # 4.0f

    const/4 v6, 0x0

    .line 203
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 204
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 205
    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 206
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 207
    invoke-virtual {v1, v6}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 208
    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v2

    mul-float/2addr v2, v7

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 209
    const/4 v2, 0x1

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    const v3, -0xc4c7cd

    const/high16 v4, 0x40a00000    # 5.0f

    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v5

    mul-float/2addr v4, v5

    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v5

    mul-float/2addr v5, v7

    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/graphics/drawable/GradientDrawable;->setStroke(IIFF)V

    .line 210
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 211
    const-string v1, "\u8fd1\u65e5"

    const/high16 v2, 0x41500000    # 13.0f

    sget-object v3, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    invoke-static {p0, v1, v2, v8, v3}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    .line 212
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 213
    const-string v1, "More plugins will rest here"

    const/high16 v2, 0x41400000    # 12.0f

    sget-object v3, Ldev/palettelab/Zen;->SANS:Landroid/graphics/Typeface;

    invoke-static {p0, v1, v2, v8, v3}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    .line 214
    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-virtual {v1, v2, v6, v6, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 215
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 216
    return-object v0
.end method

.method private static openPaletteLab(Landroid/app/Activity;)V
    .registers 3

    .prologue
    .line 44
    :try_start_0
    invoke-static {p0}, Ldev/palettelab/PaletteDock;->show(Landroid/app/Activity;)V
    :try_end_3
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_3} :catch_4

    .line 48
    :goto_3
    return-void

    .line 45
    :catch_4
    move-exception v0

    .line 46
    const-string v0, "Palette Lab is unavailable in this build."

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_3
.end method

.method private static pluginRow(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;
    .registers 14

    .prologue
    .line 167
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 168
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 169
    const/16 v1, 0x10

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 170
    const/high16 v1, 0x41600000    # 14.0f

    invoke-static {p0, v1}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    const/high16 v2, 0x41600000    # 14.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    const/high16 v3, 0x41600000    # 14.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    const/high16 v4, 0x41600000    # 14.0f

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 171
    const v1, -0xe3e4e7

    const/high16 v2, 0x40800000    # 4.0f

    const v3, -0xc4c7cd

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {p0, v1, v2, v3, v4}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 172
    invoke-virtual {v0, p6}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 173
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v2, -0x1

    const/4 v3, -0x2

    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 174
    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 175
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 177
    const/high16 v1, 0x42300000    # 44.0f

    invoke-static {p0, p1, v1}, Ldev/palettelab/Zen;->hanko(Landroid/content/Context;Ljava/lang/String;F)Landroid/widget/TextView;

    move-result-object v1

    .line 178
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x42300000    # 44.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    const/high16 v4, 0x42300000    # 44.0f

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 179
    const/16 v3, 0x30

    iput v3, v2, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 180
    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 182
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 183
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 184
    const/high16 v2, 0x41600000    # 14.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    const/4 v3, 0x0

    const/high16 v4, 0x41200000    # 10.0f

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    const/4 v5, 0x0

    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 185
    const/high16 v2, 0x41900000    # 18.0f

    const v3, -0x101624

    sget-object v4, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    invoke-static {p0, p2, v2, v3, v4}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 186
    const v2, -0x27bcd6

    invoke-static {p0, p3, v2}, Ldev/palettelab/Zen;->kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;

    move-result-object v2

    .line 187
    const/high16 v3, 0x41000000    # 8.0f

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setTextSize(F)V

    .line 188
    const/4 v3, 0x0

    const/high16 v4, 0x40800000    # 4.0f

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    const/4 v5, 0x0

    const/high16 v6, 0x40c00000    # 6.0f

    invoke-static {p0, v6}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v6

    invoke-virtual {v2, v3, v4, v5, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 189
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 190
    const/high16 v2, 0x41400000    # 12.0f

    const v3, -0x717682

    sget-object v4, Ldev/palettelab/Zen;->SANS:Landroid/graphics/Typeface;

    invoke-static {p0, p4, v2, v3, v4}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v2

    .line 191
    const/4 v3, 0x0

    const v4, 0x3f99999a    # 1.2f

    invoke-virtual {v2, v3, v4}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 192
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 193
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, 0x0

    const/4 v4, -0x2

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-direct {v2, v3, v4, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 195
    const/4 v1, 0x1

    invoke-static {p0, p5, v1}, Ldev/palettelab/Zen;->button(Landroid/content/Context;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v1

    .line 196
    invoke-virtual {v1, p6}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 197
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v3, -0x2

    const/4 v4, -0x2

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 198
    return-object v0
.end method

.method public static show()V
    .registers 2

    .prologue
    .line 33
    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->activityRef:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    .line 34
    if-eqz v0, :cond_16

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-nez v1, :cond_16

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v1

    if-eqz v1, :cond_17

    .line 38
    :cond_16
    :goto_16
    return-void

    .line 35
    :cond_17
    new-instance v1, Lcom/eureka/keytools/ToolsOverlay$1;

    invoke-direct {v1, v0}, Lcom/eureka/keytools/ToolsOverlay$1;-><init>(Landroid/app/Activity;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_16
.end method

.method private static showOnUiThread(Landroid/app/Activity;)V
    .registers 16

    .prologue
    const/4 v5, 0x0

    const/4 v14, -0x1

    const/4 v13, -0x2

    const/4 v12, 0x1

    const/4 v11, 0x0

    .line 53
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 163
    :goto_b
    return-void

    .line 54
    :cond_c
    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    if-eqz v0, :cond_1d

    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1d

    sget-object v0, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 56
    :cond_1d
    new-instance v7, Landroid/app/Dialog;

    invoke-direct {v7, p0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 57
    sput-object v7, Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;

    .line 58
    invoke-virtual {v7, v12}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 59
    invoke-static {p0}, Ldev/palettelab/Zen;->d(Landroid/content/Context;)F

    move-result v0

    .line 61
    new-instance v8, Landroid/widget/LinearLayout;

    invoke-direct {v8, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 62
    invoke-virtual {v8, v12}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 63
    const/high16 v1, 0x41a00000    # 20.0f

    invoke-static {p0, v1}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v1

    const/high16 v2, 0x41200000    # 10.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    const/high16 v3, 0x41a00000    # 20.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    const/high16 v4, 0x41b00000    # 22.0f

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v8, v1, v2, v3, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 64
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 65
    const v2, -0xebebed

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 66
    const/16 v2, 0x8

    new-array v2, v2, [F

    const/high16 v3, 0x41600000    # 14.0f

    mul-float/2addr v3, v0

    aput v3, v2, v11

    const/high16 v3, 0x41600000    # 14.0f

    mul-float/2addr v3, v0

    aput v3, v2, v12

    const/4 v3, 0x2

    const/high16 v4, 0x41600000    # 14.0f

    mul-float/2addr v4, v0

    aput v4, v2, v3

    const/4 v3, 0x3

    const/high16 v4, 0x41600000    # 14.0f

    mul-float/2addr v4, v0

    aput v4, v2, v3

    const/4 v3, 0x4

    aput v5, v2, v3

    const/4 v3, 0x5

    aput v5, v2, v3

    const/4 v3, 0x6

    aput v5, v2, v3

    const/4 v3, 0x7

    aput v5, v2, v3

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    .line 67
    float-to-int v0, v0

    invoke-static {v12, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const v2, -0xc4c7cd

    invoke-virtual {v1, v0, v2}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 68
    invoke-virtual {v8, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 71
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 72
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 73
    new-instance v1, Landroid/view/View;

    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 74
    const v2, -0xc4c7cd

    const/high16 v3, 0x40000000    # 2.0f

    invoke-static {p0, v2, v3, v11, v5}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 75
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x42100000    # 36.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    const/high16 v4, 0x40400000    # 3.0f

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 76
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v2, 0x41400000    # 12.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    invoke-direct {v1, v14, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 80
    const/16 v1, 0x10

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 81
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 82
    invoke-virtual {v1, v12}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 83
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 84
    const/16 v3, 0x10

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 85
    const-string v3, "\u9053\u5177"

    const/high16 v4, 0x41500000    # 13.0f

    const v5, -0x27bcd6

    sget-object v6, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    invoke-static {p0, v3, v4, v5, v6}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 86
    const-string v3, "PLUGIN SHELF"

    const v4, -0x717682

    invoke-static {p0, v3, v4}, Ldev/palettelab/Zen;->kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;

    move-result-object v3

    .line 87
    const/high16 v4, 0x41000000    # 8.0f

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-virtual {v3, v4, v11, v11, v11}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 88
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 89
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 90
    const-string v2, "Tools"

    const/high16 v3, 0x41f00000    # 30.0f

    const v4, -0x101624

    sget-object v5, Ldev/palettelab/Zen;->SERIF:Landroid/graphics/Typeface;

    invoke-static {p0, v2, v3, v4, v5}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v2

    .line 91
    const/high16 v3, 0x40c00000    # 6.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v2, v11, v3, v11, v11}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 92
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 93
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-direct {v2, v11, v13, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    const-string v1, "\u00d7"

    const/high16 v2, 0x41b00000    # 22.0f

    const v3, -0x101624

    sget-object v4, Ldev/palettelab/Zen;->SANS:Landroid/graphics/Typeface;

    invoke-static {p0, v1, v2, v3, v4}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    .line 96
    const/16 v2, 0x11

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setGravity(I)V

    .line 97
    const/high16 v2, 0x40400000    # 3.0f

    const v3, -0xc4c7cd

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {p0, v11, v2, v3, v4}, Ldev/palettelab/Zen;->box(Landroid/content/Context;IFIF)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 98
    new-instance v2, Lcom/eureka/keytools/ToolsOverlay$2;

    invoke-direct {v2, v7}, Lcom/eureka/keytools/ToolsOverlay$2;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 101
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x42180000    # 38.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    const/high16 v4, 0x42180000    # 38.0f

    invoke-static {p0, v4}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v4

    invoke-direct {v2, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 102
    invoke-virtual {v8, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 104
    const-string v0, "Plugins open as panels over your editor."

    const/high16 v1, 0x41400000    # 12.0f

    const v2, -0x717682

    sget-object v3, Ldev/palettelab/Zen;->SANS:Landroid/graphics/Typeface;

    invoke-static {p0, v0, v1, v2, v3}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    .line 105
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v14, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 106
    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 107
    const/high16 v2, 0x41800000    # 16.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 108
    invoke-virtual {v8, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 112
    const/16 v1, 0x10

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 113
    const-string v1, "\u62e1\u5f35"

    const/high16 v2, 0x41400000    # 12.0f

    const v3, -0x27bcd6

    sget-object v4, Ldev/palettelab/Zen;->SERIF_BOLD:Landroid/graphics/Typeface;

    invoke-static {p0, v1, v2, v3, v4}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v1

    .line 114
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 115
    const-string v1, "PLUGINS"

    const v2, -0x717682

    invoke-static {p0, v1, v2}, Ldev/palettelab/Zen;->kicker(Landroid/content/Context;Ljava/lang/String;I)Landroid/widget/TextView;

    move-result-object v1

    .line 116
    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    const/high16 v3, 0x41200000    # 10.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    invoke-virtual {v1, v2, v11, v3, v11}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 117
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 118
    new-instance v1, Landroid/view/View;

    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 119
    const v2, -0xc4c7cd

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 120
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {p0, v3}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v3

    div-int/lit8 v3, v3, 0x2

    add-int/lit8 v3, v3, 0x1

    invoke-static {v12, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v2, v11, v3, v4}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 121
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v14, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 122
    const/high16 v2, 0x41400000    # 12.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 123
    invoke-virtual {v8, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 125
    new-instance v9, Landroid/widget/ScrollView;

    invoke-direct {v9, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 126
    invoke-virtual {v9, v11}, Landroid/widget/ScrollView;->setVerticalScrollBarEnabled(Z)V

    .line 127
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 128
    invoke-virtual {v10, v12}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 129
    const-string v1, "\u8272"

    const-string v2, "Palette Lab"

    const-string v3, "COLOUR  \u00b7  DETECT  \u00b7  PALETTES"

    const-string v4, "Scans your live preview, finds the shapes and colours in it, then builds about 1,400 matching palettes. Export as ASE, HEX, CSS or After Effects."

    const-string v5, "Open"

    new-instance v6, Lcom/eureka/keytools/ToolsOverlay$3;

    invoke-direct {v6, v7, p0}, Lcom/eureka/keytools/ToolsOverlay$3;-><init>(Landroid/app/Dialog;Landroid/app/Activity;)V

    move-object v0, p0

    invoke-static/range {v0 .. v6}, Lcom/eureka/keytools/ToolsOverlay;->pluginRow(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 134
    invoke-static {p0}, Lcom/eureka/keytools/ToolsOverlay;->emptySlot(Landroid/app/Activity;)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v10, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 135
    invoke-virtual {v9, v10}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 136
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v0, v14, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v9, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 138
    const-string v0, "Panels float over the editor. Your project and timeline are never touched."

    const/high16 v1, 0x41200000    # 10.0f

    const v2, -0x717682

    sget-object v3, Ldev/palettelab/Zen;->SANS:Landroid/graphics/Typeface;

    invoke-static {p0, v0, v1, v2, v3}, Ldev/palettelab/Zen;->text(Landroid/content/Context;Ljava/lang/String;FILandroid/graphics/Typeface;)Landroid/widget/TextView;

    move-result-object v0

    .line 139
    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 140
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v1, v14, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 141
    const/high16 v2, 0x41600000    # 14.0f

    invoke-static {p0, v2}, Ldev/palettelab/Zen;->dp(Landroid/content/Context;F)I

    move-result v2

    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 142
    invoke-virtual {v8, v0, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 144
    invoke-virtual {v7, v8}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 145
    new-instance v0, Lcom/eureka/keytools/ToolsOverlay$4;

    invoke-direct {v0, v7}, Lcom/eureka/keytools/ToolsOverlay$4;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v7, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 151
    invoke-virtual {v7}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 152
    if-eqz v0, :cond_292

    .line 153
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v1, v11}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 154
    invoke-virtual {v0, v14, v13}, Landroid/view/Window;->setLayout(II)V

    .line 155
    const/16 v1, 0x50

    invoke-virtual {v0, v1}, Landroid/view/Window;->setGravity(I)V

    .line 156
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    .line 157
    const v2, 0x3f0ccccd    # 0.55f

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    .line 158
    const/4 v2, 0x2

    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 159
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 160
    const v1, 0x1030056

    invoke-virtual {v0, v1}, Landroid/view/Window;->setWindowAnimations(I)V

    .line 162
    :cond_292
    invoke-virtual {v7}, Landroid/app/Dialog;->show()V

    goto/16 :goto_b
.end method
