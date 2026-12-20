.class Ldev/palettelab/PaletteDock$10;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->windowCopy(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZLdev/palettelab/PaletteDock$Result;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$bm:Landroid/graphics/Bitmap;

.field final synthetic val$decor:Landroid/view/View;

.field final synthetic val$done:Ldev/palettelab/PaletteDock$BmCb;

.field final synthetic val$s:F


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteDock$BmCb;Landroid/graphics/Bitmap;Landroid/view/View;F)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 219
    iput-object p1, p0, Ldev/palettelab/PaletteDock$10;->val$done:Ldev/palettelab/PaletteDock$BmCb;

    iput-object p2, p0, Ldev/palettelab/PaletteDock$10;->val$bm:Landroid/graphics/Bitmap;

    iput-object p3, p0, Ldev/palettelab/PaletteDock$10;->val$decor:Landroid/view/View;

    iput p4, p0, Ldev/palettelab/PaletteDock$10;->val$s:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .registers 8

    .prologue
    .line 221
    const-string v0, "onPixelCopyFinished"

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 222
    const/4 v0, 0x0

    aget-object v0, p3, v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 223
    iget-object v1, p0, Ldev/palettelab/PaletteDock$10;->val$done:Ldev/palettelab/PaletteDock$BmCb;

    if-nez v0, :cond_20

    iget-object v0, p0, Ldev/palettelab/PaletteDock$10;->val$bm:Landroid/graphics/Bitmap;

    :goto_1b
    invoke-interface {v1, v0}, Ldev/palettelab/PaletteDock$BmCb;->done(Landroid/graphics/Bitmap;)V

    .line 225
    :cond_1e
    const/4 v0, 0x0

    return-object v0

    .line 223
    :cond_20
    iget-object v0, p0, Ldev/palettelab/PaletteDock$10;->val$decor:Landroid/view/View;

    iget-object v2, p0, Ldev/palettelab/PaletteDock$10;->val$bm:Landroid/graphics/Bitmap;

    iget v3, p0, Ldev/palettelab/PaletteDock$10;->val$s:F

    # invokes: Ldev/palettelab/PaletteDock;->drawFallback(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;
    invoke-static {v0, v2, v3}, Ldev/palettelab/PaletteDock;->access$400(Landroid/view/View;Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;

    move-result-object v0

    goto :goto_1b
.end method
