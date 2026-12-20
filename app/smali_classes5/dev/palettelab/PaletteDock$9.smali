.class Ldev/palettelab/PaletteDock$9;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Ldev/palettelab/PaletteDock$BmCb;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->windowCopy(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZLdev/palettelab/PaletteDock$Result;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$bh:I

.field final synthetic val$bw:I

.field final synthetic val$cb:Ldev/palettelab/PaletteDock$Result;

.field final synthetic val$forceArea:Z

.field final synthetic val$h:I

.field final synthetic val$havePv:Z

.field final synthetic val$pr:Landroid/graphics/Rect;

.field final synthetic val$s:F

.field final synthetic val$savedCrop:[F

.field final synthetic val$w:I


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteDock$Result;ZZLandroid/graphics/Rect;[FIIFII)V
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 195
    iput-object p1, p0, Ldev/palettelab/PaletteDock$9;->val$cb:Ldev/palettelab/PaletteDock$Result;

    iput-boolean p2, p0, Ldev/palettelab/PaletteDock$9;->val$forceArea:Z

    iput-boolean p3, p0, Ldev/palettelab/PaletteDock$9;->val$havePv:Z

    iput-object p4, p0, Ldev/palettelab/PaletteDock$9;->val$pr:Landroid/graphics/Rect;

    iput-object p5, p0, Ldev/palettelab/PaletteDock$9;->val$savedCrop:[F

    iput p6, p0, Ldev/palettelab/PaletteDock$9;->val$w:I

    iput p7, p0, Ldev/palettelab/PaletteDock$9;->val$h:I

    iput p8, p0, Ldev/palettelab/PaletteDock$9;->val$s:F

    iput p9, p0, Ldev/palettelab/PaletteDock$9;->val$bw:I

    iput p10, p0, Ldev/palettelab/PaletteDock$9;->val$bh:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public done(Landroid/graphics/Bitmap;)V
    .registers 12

    .prologue
    const/16 v9, 0x8

    const/4 v1, 0x0

    const/4 v8, 0x0

    const/4 v7, 0x1

    .line 197
    if-nez p1, :cond_d

    iget-object v0, p0, Ldev/palettelab/PaletteDock$9;->val$cb:Ldev/palettelab/PaletteDock$Result;

    invoke-interface {v0, v1, v1, v8}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 214
    :goto_c
    return-void

    .line 198
    :cond_d
    iget-boolean v0, p0, Ldev/palettelab/PaletteDock$9;->val$forceArea:Z

    if-eqz v0, :cond_19

    iget-object v0, p0, Ldev/palettelab/PaletteDock$9;->val$cb:Ldev/palettelab/PaletteDock$Result;

    const-string v1, "Editor"

    invoke-interface {v0, p1, v1, v7}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    goto :goto_c

    .line 201
    :cond_19
    iget-boolean v0, p0, Ldev/palettelab/PaletteDock$9;->val$havePv:Z

    if-eqz v0, :cond_2c

    iget-object v1, p0, Ldev/palettelab/PaletteDock$9;->val$pr:Landroid/graphics/Rect;

    const-string v0, "Editor preview"

    move-object v2, v1

    .line 206
    :goto_22
    if-nez v2, :cond_5f

    iget-object v0, p0, Ldev/palettelab/PaletteDock$9;->val$cb:Ldev/palettelab/PaletteDock$Result;

    const-string v1, "Editor"

    invoke-interface {v0, p1, v1, v7}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    goto :goto_c

    .line 202
    :cond_2c
    iget-object v0, p0, Ldev/palettelab/PaletteDock$9;->val$savedCrop:[F

    if-eqz v0, :cond_d6

    .line 203
    new-instance v1, Landroid/graphics/Rect;

    iget-object v0, p0, Ldev/palettelab/PaletteDock$9;->val$savedCrop:[F

    aget v0, v0, v8

    iget v2, p0, Ldev/palettelab/PaletteDock$9;->val$w:I

    int-to-float v2, v2

    mul-float/2addr v0, v2

    float-to-int v0, v0

    iget-object v2, p0, Ldev/palettelab/PaletteDock$9;->val$savedCrop:[F

    aget v2, v2, v7

    iget v3, p0, Ldev/palettelab/PaletteDock$9;->val$h:I

    int-to-float v3, v3

    mul-float/2addr v2, v3

    float-to-int v2, v2

    iget-object v3, p0, Ldev/palettelab/PaletteDock$9;->val$savedCrop:[F

    const/4 v4, 0x2

    aget v3, v3, v4

    iget v4, p0, Ldev/palettelab/PaletteDock$9;->val$w:I

    int-to-float v4, v4

    mul-float/2addr v3, v4

    float-to-int v3, v3

    iget-object v4, p0, Ldev/palettelab/PaletteDock$9;->val$savedCrop:[F

    const/4 v5, 0x3

    aget v4, v4, v5

    iget v5, p0, Ldev/palettelab/PaletteDock$9;->val$h:I

    int-to-float v5, v5

    mul-float/2addr v4, v5

    float-to-int v4, v4

    invoke-direct {v1, v0, v2, v3, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 204
    const-string v0, "Editor (your area)"

    move-object v2, v1

    goto :goto_22

    .line 207
    :cond_5f
    iget v1, v2, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget v3, p0, Ldev/palettelab/PaletteDock$9;->val$s:F

    mul-float/2addr v1, v3

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    invoke-static {v8, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    iget v3, v2, Landroid/graphics/Rect;->top:I

    int-to-float v3, v3

    iget v4, p0, Ldev/palettelab/PaletteDock$9;->val$s:F

    mul-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    invoke-static {v8, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 208
    iget v4, p0, Ldev/palettelab/PaletteDock$9;->val$bw:I

    sub-int/2addr v4, v1

    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    move-result v5

    int-to-float v5, v5

    iget v6, p0, Ldev/palettelab/PaletteDock$9;->val$s:F

    mul-float/2addr v5, v6

    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    move-result v5

    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    move-result v4

    iget v5, p0, Ldev/palettelab/PaletteDock$9;->val$bh:I

    sub-int/2addr v5, v3

    invoke-virtual {v2}, Landroid/graphics/Rect;->height()I

    move-result v2

    int-to-float v2, v2

    iget v6, p0, Ldev/palettelab/PaletteDock$9;->val$s:F

    mul-float/2addr v2, v6

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    .line 209
    if-lt v4, v9, :cond_a5

    if-ge v2, v9, :cond_ae

    :cond_a5
    iget-object v0, p0, Ldev/palettelab/PaletteDock$9;->val$cb:Ldev/palettelab/PaletteDock$Result;

    const-string v1, "Editor"

    invoke-interface {v0, p1, v1, v7}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    goto/16 :goto_c

    .line 211
    :cond_ae
    :try_start_ae
    invoke-static {p1, v1, v3, v4, v2}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;
    :try_end_b1
    .catch Ljava/lang/Throwable; {:try_start_ae .. :try_end_b1} :catch_c5

    move-result-object v1

    .line 212
    iget-boolean v2, p0, Ldev/palettelab/PaletteDock$9;->val$havePv:Z

    if-eqz v2, :cond_cf

    # invokes: Ldev/palettelab/PaletteDock;->blank(Landroid/graphics/Bitmap;)Z
    invoke-static {v1}, Ldev/palettelab/PaletteDock;->access$200(Landroid/graphics/Bitmap;)Z

    move-result v2

    if-eqz v2, :cond_cf

    iget-object v0, p0, Ldev/palettelab/PaletteDock$9;->val$cb:Ldev/palettelab/PaletteDock$Result;

    const-string v1, "Editor"

    invoke-interface {v0, p1, v1, v7}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    goto/16 :goto_c

    .line 211
    :catch_c5
    move-exception v0

    iget-object v0, p0, Ldev/palettelab/PaletteDock$9;->val$cb:Ldev/palettelab/PaletteDock$Result;

    const-string v1, "Editor"

    invoke-interface {v0, p1, v1, v7}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    goto/16 :goto_c

    .line 213
    :cond_cf
    iget-object v2, p0, Ldev/palettelab/PaletteDock$9;->val$cb:Ldev/palettelab/PaletteDock$Result;

    invoke-interface {v2, v1, v0, v8}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    goto/16 :goto_c

    :cond_d6
    move-object v0, v1

    move-object v2, v1

    goto/16 :goto_22
.end method
