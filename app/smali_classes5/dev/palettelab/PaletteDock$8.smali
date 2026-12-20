.class Ldev/palettelab/PaletteDock$8;
.super Ljava/lang/Object;
.source "PaletteDock.java"

# interfaces
.implements Ldev/palettelab/PaletteDock$BmCb;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteDock;->snapshot(Landroid/app/Activity;[FZLdev/palettelab/PaletteDock$Result;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$a:Landroid/app/Activity;

.field final synthetic val$cb:Ldev/palettelab/PaletteDock$Result;

.field final synthetic val$decor:Landroid/view/View;

.field final synthetic val$forceArea:Z

.field final synthetic val$pv:Landroid/view/View;

.field final synthetic val$savedCrop:[F


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteDock$Result;Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZ)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 175
    iput-object p1, p0, Ldev/palettelab/PaletteDock$8;->val$cb:Ldev/palettelab/PaletteDock$Result;

    iput-object p2, p0, Ldev/palettelab/PaletteDock$8;->val$a:Landroid/app/Activity;

    iput-object p3, p0, Ldev/palettelab/PaletteDock$8;->val$decor:Landroid/view/View;

    iput-object p4, p0, Ldev/palettelab/PaletteDock$8;->val$pv:Landroid/view/View;

    iput-object p5, p0, Ldev/palettelab/PaletteDock$8;->val$savedCrop:[F

    iput-boolean p6, p0, Ldev/palettelab/PaletteDock$8;->val$forceArea:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public done(Landroid/graphics/Bitmap;)V
    .registers 8

    .prologue
    .line 177
    if-eqz p1, :cond_11

    # invokes: Ldev/palettelab/PaletteDock;->blank(Landroid/graphics/Bitmap;)Z
    invoke-static {p1}, Ldev/palettelab/PaletteDock;->access$200(Landroid/graphics/Bitmap;)Z

    move-result v0

    if-nez v0, :cond_11

    iget-object v0, p0, Ldev/palettelab/PaletteDock$8;->val$cb:Ldev/palettelab/PaletteDock$Result;

    const-string v1, "Editor preview"

    const/4 v2, 0x0

    invoke-interface {v0, p1, v1, v2}, Ldev/palettelab/PaletteDock$Result;->done(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V

    .line 179
    :goto_10
    return-void

    .line 178
    :cond_11
    iget-object v0, p0, Ldev/palettelab/PaletteDock$8;->val$a:Landroid/app/Activity;

    iget-object v1, p0, Ldev/palettelab/PaletteDock$8;->val$decor:Landroid/view/View;

    iget-object v2, p0, Ldev/palettelab/PaletteDock$8;->val$pv:Landroid/view/View;

    iget-object v3, p0, Ldev/palettelab/PaletteDock$8;->val$savedCrop:[F

    iget-boolean v4, p0, Ldev/palettelab/PaletteDock$8;->val$forceArea:Z

    iget-object v5, p0, Ldev/palettelab/PaletteDock$8;->val$cb:Ldev/palettelab/PaletteDock$Result;

    # invokes: Ldev/palettelab/PaletteDock;->windowCopy(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZLdev/palettelab/PaletteDock$Result;)V
    invoke-static/range {v0 .. v5}, Ldev/palettelab/PaletteDock;->access$300(Landroid/app/Activity;Landroid/view/View;Landroid/view/View;[FZLdev/palettelab/PaletteDock$Result;)V

    goto :goto_10
.end method
