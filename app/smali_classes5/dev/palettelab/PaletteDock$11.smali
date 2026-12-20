.class Ldev/palettelab/PaletteDock$11;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->copySurface(Landroid/view/SurfaceView;Ldev/palettelab/PaletteDock$BmCb;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$bm:Landroid/graphics/Bitmap;

.field final synthetic val$cb:Ldev/palettelab/PaletteDock$BmCb;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteDock$BmCb;Landroid/graphics/Bitmap;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 243
    iput-object p1, p0, Ldev/palettelab/PaletteDock$11;->val$cb:Ldev/palettelab/PaletteDock$BmCb;

    iput-object p2, p0, Ldev/palettelab/PaletteDock$11;->val$bm:Landroid/graphics/Bitmap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .registers 7

    .prologue
    const/4 v1, 0x0

    .line 245
    const-string v0, "onPixelCopyFinished"

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1f

    iget-object v2, p0, Ldev/palettelab/PaletteDock$11;->val$cb:Ldev/palettelab/PaletteDock$BmCb;

    const/4 v0, 0x0

    aget-object v0, p3, v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-nez v0, :cond_20

    iget-object v0, p0, Ldev/palettelab/PaletteDock$11;->val$bm:Landroid/graphics/Bitmap;

    :goto_1c
    invoke-interface {v2, v0}, Ldev/palettelab/PaletteDock$BmCb;->done(Landroid/graphics/Bitmap;)V

    .line 246
    :cond_1f
    return-object v1

    :cond_20
    move-object v0, v1

    .line 245
    goto :goto_1c
.end method
