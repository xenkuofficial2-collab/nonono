.class public final Ldev/palettelab/PaletteDock;
.super Ljava/lang/Object;
.source "PaletteDock.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/palettelab/PaletteDock$Result;
    }
.end annotation


# static fields
.field private static current:Landroid/app/Dialog;


# direct methods
.method private constructor <init>()V
    .registers 1

    .prologue
    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/app/Activity;Ldev/palettelab/PaletteDock$Result;)V
    .registers 2

    .prologue
    .line 29
    invoke-static {p0, p1}, Ldev/palettelab/PaletteDock;->snapshot(Landroid/app/Activity;Ldev/palettelab/PaletteDock$Result;)V

    return-void
.end method

.method static synthetic access$100()Landroid/app/Dialog;
    .registers 1

    .prologue
    .line 29
    sget-object v0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    return-object v0
.end method

.method static synthetic access$102(Landroid/app/Dialog;)Landroid/app/Dialog;
    .registers 1

    .prologue
    .line 29
    sput-object p0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    return-object p0
.end method

.method static synthetic access$200(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    .registers 4

    .prologue
    .line 29
    invoke-static {p0, p1, p2}, Ldev/palettelab/PaletteDock;->drawFallback(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    move-result-object v0

    return-object v0
.end method

.method private static chip(Landroid/app/Activity;Ljava/lang/String;Z)Landroid/widget/TextView;
    .registers 11

    .prologue
    const/16 v2, 0xa

    const/4 v7, 0x0

    const/high16 v6, 0x42080000    # 34.0f

    const/16 v1, 0xc

    .line 162
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v3, v0, Landroid/util/DisplayMetrics;->density:F

    .line 163
    if-eqz p2, :cond_5c

    move v0, v1

    :goto_14
    const v4, -0x121213

    const/4 v5, 0x1

    invoke-static {p0, p1, v0, v4, v5}, Ldev/palettelab/PaletteDock;->tv(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v4

    .line 164
    const/16 v0, 0x11

    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setGravity(I)V

    .line 165
    if-eqz p2, :cond_5f

    move v0, v1

    :goto_24
    int-to-float v0, v0

    mul-float/2addr v0, v3

    float-to-int v0, v0

    if-eqz p2, :cond_61

    :goto_29
    int-to-float v1, v1

    mul-float/2addr v1, v3

    float-to-int v1, v1

    invoke-virtual {v4, v0, v7, v1, v7}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 166
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 167
    const v1, -0xd9d8d3

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 168
    const/high16 v1, 0x41600000    # 14.0f

    mul-float/2addr v1, v3

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 169
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 170
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    mul-float v2, v6, v3

    float-to-int v2, v2

    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 171
    const/high16 v1, 0x40c00000    # 6.0f

    mul-float/2addr v1, v3

    float-to-int v1, v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 172
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 173
    mul-float v0, v6, v3

    float-to-int v0, v0

    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setMinWidth(I)V

    .line 174
    return-object v4

    .line 163
    :cond_5c
    const/16 v0, 0x10

    goto :goto_14

    :cond_5f
    move v0, v2

    .line 165
    goto :goto_24

    :cond_61
    move v1, v2

    goto :goto_29
.end method

.method private static drawFallback(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    .registers 5

    .prologue
    .line 144
    :try_start_0
    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 145
    const/high16 v1, -0x1000000

    invoke-virtual {v0, v1}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 146
    invoke-virtual {v0, p2, p2}, Landroid/graphics/Canvas;->scale(FF)V

    .line 147
    invoke-virtual {p0, v0}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_10
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_10} :catch_11

    .line 149
    :goto_10
    return-object p1

    :catch_11
    move-exception v0

    const/4 p1, 0x0

    goto :goto_10
.end method

.method public static show(Landroid/app/Activity;)V
    .registers 16

    .prologue
    const/4 v14, -0x1

    const/high16 v13, 0x41b00000    # 22.0f

    const/4 v10, 0x0

    const/4 v11, 0x1

    const/4 v12, 0x0

    .line 34
    if-eqz p0, :cond_e

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 108
    :cond_e
    :goto_e
    return-void

    .line 35
    :cond_f
    sget-object v0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    if-eqz v0, :cond_20

    sget-object v0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_20

    sget-object v0, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 37
    :cond_20
    new-instance v0, Ldev/palettelab/PaletteLabPanel;

    invoke-direct {v0, p0}, Ldev/palettelab/PaletteLabPanel;-><init>(Landroid/app/Activity;)V

    .line 38
    new-instance v1, Ldev/palettelab/PaletteDock$1;

    invoke-direct {v1, p0, v0}, Ldev/palettelab/PaletteDock$1;-><init>(Landroid/content/Context;Ldev/palettelab/PaletteLabPanel;)V

    .line 41
    sput-object v1, Ldev/palettelab/PaletteDock;->current:Landroid/app/Dialog;

    .line 42
    invoke-virtual {v1, v11}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 44
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 45
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 46
    new-array v4, v11, [Z

    aput-boolean v12, v4, v12

    .line 48
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 49
    invoke-virtual {v5, v11}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 50
    invoke-virtual {v5, v11}, Landroid/widget/LinearLayout;->setFitsSystemWindows(Z)V

    .line 51
    new-instance v6, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v6}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 52
    const v7, -0xefeeec

    invoke-virtual {v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 53
    const/16 v7, 0x8

    new-array v7, v7, [F

    mul-float v8, v13, v2

    aput v8, v7, v12

    mul-float v8, v13, v2

    aput v8, v7, v11

    const/4 v8, 0x2

    mul-float v9, v13, v2

    aput v9, v7, v8

    const/4 v8, 0x3

    mul-float v9, v13, v2

    aput v9, v7, v8

    const/4 v8, 0x4

    aput v10, v7, v8

    const/4 v8, 0x5

    aput v10, v7, v8

    const/4 v8, 0x6

    aput v10, v7, v8

    const/4 v8, 0x7

    aput v10, v7, v8

    invoke-virtual {v6, v7}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadii([F)V

    .line 54
    float-to-int v7, v2

    const v8, -0xcfcdc6

    invoke-virtual {v6, v7, v8}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 55
    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 57
    new-instance v6, Landroid/widget/LinearLayout;

    invoke-direct {v6, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 58
    const/16 v7, 0x10

    invoke-virtual {v6, v7}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 59
    const/high16 v7, 0x41600000    # 14.0f

    mul-float/2addr v7, v2

    float-to-int v7, v7

    const/high16 v8, 0x40c00000    # 6.0f

    mul-float/2addr v8, v2

    float-to-int v8, v8

    const/high16 v9, 0x41000000    # 8.0f

    mul-float/2addr v9, v2

    float-to-int v9, v9

    const/high16 v10, 0x40000000    # 2.0f

    mul-float/2addr v10, v2

    float-to-int v10, v10

    invoke-virtual {v6, v7, v8, v9, v10}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 60
    const-string v7, "PALETTE LAB"

    const/16 v8, 0xb

    const v9, -0x65635b

    invoke-static {p0, v7, v8, v9, v11}, Ldev/palettelab/PaletteDock;->tv(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;

    move-result-object v7

    .line 61
    const v8, 0x3e19999a    # 0.15f

    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 62
    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v9, -0x2

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-direct {v8, v12, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v6, v7, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 63
    const-string v7, "Pick from editor"

    invoke-static {p0, v7, v11}, Ldev/palettelab/PaletteDock;->chip(Landroid/app/Activity;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v7

    .line 64
    const-string v8, "\u25b2"

    invoke-static {p0, v8, v12}, Ldev/palettelab/PaletteDock;->chip(Landroid/app/Activity;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v8

    .line 65
    const-string v9, "\u00d7"

    invoke-static {p0, v9, v12}, Ldev/palettelab/PaletteDock;->chip(Landroid/app/Activity;Ljava/lang/String;Z)Landroid/widget/TextView;

    move-result-object v9

    .line 66
    invoke-virtual {v6, v7}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 67
    invoke-virtual {v6, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 68
    invoke-virtual {v6, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 69
    new-instance v10, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v11, 0x42380000    # 46.0f

    mul-float/2addr v2, v11

    float-to-int v2, v2

    invoke-direct {v10, v14, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v6, v10}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 70
    invoke-virtual {v0}, Ldev/palettelab/PaletteLabPanel;->create()Landroid/view/View;

    move-result-object v2

    new-instance v6, Landroid/widget/LinearLayout$LayoutParams;

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-direct {v6, v14, v12, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v5, v2, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 71
    invoke-virtual {v1, v5}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 73
    new-instance v2, Ldev/palettelab/PaletteDock$2;

    invoke-direct {v2, v1}, Ldev/palettelab/PaletteDock$2;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v9, v2}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    new-instance v2, Ldev/palettelab/PaletteDock$3;

    invoke-direct {v2, v4, v8, v1, v3}, Ldev/palettelab/PaletteDock$3;-><init>([ZLandroid/widget/TextView;Landroid/app/Dialog;I)V

    invoke-virtual {v8, v2}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 84
    new-instance v2, Ldev/palettelab/PaletteDock$4;

    invoke-direct {v2, p0, v0}, Ldev/palettelab/PaletteDock$4;-><init>(Landroid/app/Activity;Ldev/palettelab/PaletteLabPanel;)V

    invoke-virtual {v7, v2}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 94
    new-instance v0, Ldev/palettelab/PaletteDock$5;

    invoke-direct {v0, v1}, Ldev/palettelab/PaletteDock$5;-><init>(Landroid/app/Dialog;)V

    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 98
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 99
    if-eqz v0, :cond_146

    .line 100
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    invoke-direct {v2, v12}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v2}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 101
    const/16 v2, 0x50

    invoke-virtual {v0, v2}, Landroid/view/Window;->setGravity(I)V

    .line 102
    int-to-float v2, v3

    const/high16 v3, 0x3f000000    # 0.5f

    mul-float/2addr v2, v3

    float-to-int v2, v2

    invoke-virtual {v0, v14, v2}, Landroid/view/Window;->setLayout(II)V

    .line 103
    const/4 v2, 0x2

    invoke-virtual {v0, v2}, Landroid/view/Window;->clearFlags(I)V

    .line 104
    const/16 v2, 0x20

    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 105
    const/16 v2, 0x10

    invoke-virtual {v0, v2}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 107
    :cond_146
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    goto/16 :goto_e
.end method

.method private static snapshot(Landroid/app/Activity;Ldev/palettelab/PaletteDock$Result;)V
    .registers 12

    .prologue
    const/4 v6, 0x1

    .line 116
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    .line 117
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v2

    .line 118
    if-lez v1, :cond_15

    if-gtz v2, :cond_1a

    :cond_15
    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;)V

    .line 140
    :goto_19
    return-void

    .line 119
    :cond_1a
    const/high16 v3, 0x3f800000    # 1.0f

    const/high16 v4, 0x44960000    # 1200.0f

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v4, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    move-result v3

    .line 120
    int-to-float v1, v1

    mul-float/2addr v1, v3

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v6, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    int-to-float v2, v2

    mul-float/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v6, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    .line 121
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v1, v2, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    .line 124
    :try_start_42
    const-string v2, "android.view.PixelCopy"

    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    .line 125
    const-string v4, "android.view.PixelCopy$OnPixelCopyFinishedListener"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    .line 126
    invoke-virtual {v4}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v5

    const/4 v6, 0x1

    new-array v6, v6, [Ljava/lang/Class;

    const/4 v7, 0x0

    aput-object v4, v6, v7

    new-instance v7, Ldev/palettelab/PaletteDock$6;

    invoke-direct {v7, p1, v1, v0, v3}, Ldev/palettelab/PaletteDock$6;-><init>(Ldev/palettelab/PaletteDock$Result;Landroid/graphics/Bitmap;Landroid/view/View;F)V

    invoke-static {v5, v6, v7}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v5

    .line 135
    const-string v6, "request"

    const/4 v7, 0x4

    new-array v7, v7, [Ljava/lang/Class;

    const/4 v8, 0x0

    const-class v9, Landroid/view/Window;

    aput-object v9, v7, v8

    const/4 v8, 0x1

    const-class v9, Landroid/graphics/Bitmap;

    aput-object v9, v7, v8

    const/4 v8, 0x2

    aput-object v4, v7, v8

    const/4 v4, 0x3

    const-class v8, Landroid/os/Handler;

    aput-object v8, v7, v4

    invoke-virtual {v2, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v4, 0x0

    const/4 v6, 0x4

    new-array v6, v6, [Ljava/lang/Object;

    const/4 v7, 0x0

    .line 136
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v8

    aput-object v8, v6, v7

    const/4 v7, 0x1

    aput-object v1, v6, v7

    const/4 v7, 0x2

    aput-object v5, v6, v7

    const/4 v5, 0x3

    new-instance v7, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v8

    invoke-direct {v7, v8}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    aput-object v7, v6, v5

    invoke-virtual {v2, v4, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_9c
    .catch Ljava/lang/Throwable; {:try_start_42 .. :try_end_9c} :catch_9e

    goto/16 :goto_19

    .line 137
    :catch_9e
    move-exception v2

    .line 138
    invoke-static {v0, v1, v3}, Ldev/palettelab/PaletteDock;->drawFallback(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-interface {p1, v0}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;)V

    goto/16 :goto_19
.end method

.method private static tv(Landroid/app/Activity;Ljava/lang/String;IIZ)Landroid/widget/TextView;
    .registers 8

    .prologue
    .line 155
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 156
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    int-to-float v0, p2

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 157
    const-string v2, "sans-serif"

    if-eqz p4, :cond_1c

    const/4 v0, 0x1

    :goto_14
    invoke-static {v2, v0}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 158
    return-object v1

    .line 157
    :cond_1c
    const/4 v0, 0x0

    goto :goto_14
.end method
